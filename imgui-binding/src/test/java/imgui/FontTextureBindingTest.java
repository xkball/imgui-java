package imgui;

import imgui.flag.ImGuiBackendFlags;
import imgui.flag.ImTextureFormat;
import imgui.flag.ImTextureStatus;
import imgui.internal.ImFontAtlasTools;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

@EnabledIfSystemProperty(named = "imgui.library.path", matches = ".+")
class FontTextureBindingTest {
    @Test
    void textureRefResolvesAtDrawTime() {
        ImGui.createContext();
        final ImTextureData texture = new ImTextureData();
        try {
            initFrame();
            texture.create(ImTextureFormat.Alpha8, 5, 3);
            final ImTextureRef ref = texture.getTexRef();
            Assertions.assertEquals(0, ref.getTexID());
            Assertions.assertEquals(texture.ptr, ref.getTexData().ptr);
            Assertions.assertTrue(new ImTextureRef(7).getTexData().isNotValidPtr());
            final ByteBuffer offset = texture.getPixelsAt(2, 1);
            Assertions.assertEquals(8, offset.capacity());
            offset.put(0, (byte) 37);
            Assertions.assertEquals(37, texture.getPixels().get(7));
            Assertions.assertThrows(IndexOutOfBoundsException.class, () -> texture.getPixelsAt(5, 0));

            ImGui.newFrame();
            ImGui.getForegroundDrawList().addImage(ref, 0, 0, 20, 20);
            ImGui.render();

            final long id = 0xfedcba9876543210L;
            texture.setTexID(id);
            final ImDrawData data = ImGui.getDrawData();
            final ImDrawCmd cmd = data.getCmdList(data.getCmdListsCount() - 1).getCmd(0);
            Assertions.assertEquals(ref, cmd.getTexRef());
            Assertions.assertEquals(id, cmd.getTexID());
            Assertions.assertEquals(id, ref.getTexID());
            Assertions.assertEquals(id, new ImTextureRef(id).getTexID());
            final ImTextureDataList frameTextures = data.getTextures();
            Assertions.assertTrue(frameTextures.isValidPtr());
            Assertions.assertTrue(frameTextures.iterator().hasNext());
            data.setTextures(null);
            Assertions.assertTrue(data.getTextures().isNotValidPtr());
            data.setTextures(frameTextures);
            Assertions.assertEquals(frameTextures.size(), data.getTextures().size());
            texture.setStatus(ImTextureStatus.Destroyed);
            Assertions.assertEquals(ImTextureStatus.WantCreate, texture.getStatus());
        } finally {
            ImGui.destroyContext();
            texture.destroy();
        }
    }

    @Test
    void copiedFontAndUtf8OffsetsSurviveSourceDisposal() {
        ImGui.createContext();
        try {
            initFrame();
            final ImFontAtlas atlas = ImGui.getIO().getFonts();
            ImGui.getIO().setFontDefault(null);
            Assertions.assertTrue(ImGui.getIO().getFontDefault().isNotValidPtr());
            atlas.addFontDefaultVector();
            final ImFontConfig cfg = new ImFontConfig();
            final ImFont font;
            try {
                cfg.setFontData(atlas.getSource(0).getFontData());
                cfg.setGlyphRanges(new short[] {32, 126});
                cfg.setGlyphExcludeRanges(new short[] {65, 65, 0});
                font = atlas.addFont(cfg);
                cfg.setFontData(null);
                cfg.setGlyphRanges(null);
            } finally {
                cfg.destroy();
            }
            System.gc();
            ImGui.newFrame();
            Assertions.assertEquals(atlas.getSource(0).ptr, atlas.getSources().iterator().next().ptr);
            Assertions.assertArrayEquals(new short[] {32, 126, 0}, atlas.getSource(1).getGlyphRanges());
            final ImFontBaked baked = font.getFontBaked(17);
            Assertions.assertTrue(baked.findGlyphNoFallback('B').isValidPtr());
            Assertions.assertTrue(baked.findGlyphNoFallback('A').isNotValidPtr());
            final byte[] bytes = "!B茅B?".getBytes(StandardCharsets.UTF_8);
            final ByteBuffer text = ByteBuffer.allocateDirect(bytes.length);
            text.put(bytes);
            final ImVec2 measured = new ImVec2();
            Assertions.assertEquals(bytes.length - 1, font.calcTextSizeA(17, Float.MAX_VALUE, 0, text, 1, bytes.length - 1, measured));
            Assertions.assertTrue(measured.x > 0);
            ImGui.pushFont(null, 17);
            Assertions.assertEquals(17, ImGui.getFontSizeFloat());
            ImGui.popFont();
            ImGui.endFrame();
        } finally {
            ImGui.destroyContext();
        }
    }

    @Test
    void sourceLoaderSurvivesRegistrationAndConfigRelease() {
        ImGui.createContext();
        final Loader callbacks = new Loader();
        try {
            initFrame();
            final ImFontAtlas atlas = ImGui.getIO().getFonts();
            final ImFont font = atlas.addFontDefaultVector();
            final ImFontConfig cfg = new ImFontConfig();
            try (ImFontLoader.Registration loader = ImFontLoader.forSource("Test loader", Integer.BYTES, callbacks)) {
                cfg.setMergeMode(true);
                cfg.setFontLoader(loader);
                atlas.addFont(cfg);
            } finally {
                cfg.destroy();
            }
            System.gc();
            ImGui.newFrame();
            Assertions.assertTrue(font.isGlyphInFont(0x4E2D));
            final ImFontBaked baked = font.getFontBaked(19);
            baked.setLoadNoRenderOnLayout(true);
            Assertions.assertEquals(9, baked.getCharAdvance(0x4E2D));
            Assertions.assertEquals(1, callbacks.measured);
            final ImFontGlyph glyph = baked.findGlyphNoFallback(0x4E2D);
            Assertions.assertTrue(glyph.isValidPtr());
            Assertions.assertEquals(9, glyph.getAdvanceX());
            Assertions.assertEquals(1, callbacks.loaded);
            Assertions.assertTrue(atlas.getTexData().getPixels().isDirect());
            ImGui.endFrame();
        } finally {
            ImGui.destroyContext();
        }
        Assertions.assertTrue(callbacks.destroyed > 0);
    }

    @Test
    void atlasLoaderIsRetainedUntilReplacement() {
        final int[] calls = new int[2];
        ImGui.createContext();
        final ImFontAtlas atlas = new ImFontAtlas();
        try {
            final ImFontLoader.Callbacks callbacks = new Loader() {
                @Override
                public boolean loaderInit(final ImFontAtlas owner) {
                    calls[0]++;
                    return true;
                }

                @Override
                public void loaderShutdown(final ImFontAtlas owner) {
                    calls[1]++;
                }
            };
            try (ImFontLoader.Registration registration = ImFontLoader.forAtlas("Atlas loader", 0, callbacks)) {
                atlas.setFontLoader(registration);
            }
            ImFontAtlasTools.buildInit(atlas);
            Assertions.assertEquals("Atlas loader", atlas.getFontLoader().getName());
            atlas.setFontLoader(null);
            Assertions.assertTrue(atlas.getFontLoader().isNotValidPtr());
            Assertions.assertTrue(ImFontAtlasTools.packGetRectSafe(atlas, -1).isNotValidPtr());
            atlas.setFontLoader(ImFontLoader.getStbTruetype());
            Assertions.assertArrayEquals(new int[] {1, 1}, calls);
        } finally {
            atlas.destroy();
            ImGui.destroyContext();
        }
    }

    @Test
    void freeTypeCanUseJavaAllocators() {
        final ImFontLoader loader = ImFontLoader.getFreeType();
        org.junit.jupiter.api.Assumptions.assumeTrue(loader.isValidPtr());
        final int[] calls = new int[2];
        final long cookie = 0x123456789abcdefL;
        ImFontLoader.setFreeTypeAllocator(new ImFontLoader.FreeTypeAllocator() {
            @Override
            public long allocate(final long size, final long userData) {
                Assertions.assertEquals(cookie, userData);
                calls[0]++;
                return ImGui.memAlloc(size);
            }

            @Override
            public void free(final long address, final long userData) {
                Assertions.assertEquals(cookie, userData);
                if (address != 0) {
                    calls[1]++;
                }
                ImGui.memFree(address);
            }
        }, cookie);
        try {
            ImGui.createContext();
            try {
                initFrame();
                final ImFontAtlas atlas = ImGui.getIO().getFonts();
                atlas.setFontLoader(loader);
                final ImFont font = atlas.addFontDefaultVector();
                ImGui.newFrame();
                Assertions.assertTrue(font.getFontBaked(16).findGlyphNoFallback('A').isValidPtr());
                ImGui.endFrame();
            } finally {
                ImGui.destroyContext();
            }
        } finally {
            ImFontLoader.setFreeTypeAllocator(null, 0);
        }
        Assertions.assertTrue(calls[0] > 0);
        Assertions.assertEquals(calls[0], calls[1]);
    }

    private static void initFrame() {
        final ImGuiIO io = ImGui.getIO();
        io.setIniFilename(null);
        io.setDisplaySize(320, 240);
        io.setDeltaTime(1.0f / 60);
        io.addBackendFlags(ImGuiBackendFlags.RendererHasTextures);
    }

    private static class Loader implements ImFontLoader.Callbacks {
        private int measured;
        private int loaded;
        private int destroyed;

        @Override
        public boolean fontSrcContainsGlyph(final ImFontAtlas atlas, final ImFontConfig source, final int codepoint) {
            return codepoint == 0x4E2D;
        }

        @Override
        public boolean fontBakedInit(final ImFontAtlas atlas, final ImFontConfig source, final ImFontBaked baked, final ByteBuffer data) {
            data.putInt(0, 9);
            return true;
        }

        @Override
        public void fontBakedDestroy(final ImFontAtlas atlas, final ImFontConfig source, final ImFontBaked baked, final ByteBuffer data) {
            this.destroyed++;
        }

        @Override
        public boolean fontBakedLoadGlyph(final ImFontAtlas atlas, final ImFontConfig source, final ImFontBaked baked, final ByteBuffer data,
                                         final int codepoint, final ImFontGlyph glyph, final FloatBuffer advance) {
            if (codepoint != 0x4E2D) {
                return false;
            }
            if (advance != null) {
                Assertions.assertTrue(glyph.isNotValidPtr());
                this.measured++;
                advance.put(0, data.getInt(0));
                return true;
            }
            Assertions.assertTrue(glyph.isValidPtr());
            this.loaded++;
            final int id = ImFontAtlasTools.packAddRect(atlas, 2, 2);
            final ImTextureRect rect = ImFontAtlasTools.packGetRect(atlas, id);
            glyph.setPackId(id);
            glyph.setVisible(1);
            glyph.setX1(2);
            glyph.setY1(2);
            glyph.setAdvanceX(data.getInt(0));
            ImFontAtlasTools.bakedSetFontGlyphBitmap(atlas, baked, source, glyph, rect, ByteBuffer.allocateDirect(4), ImTextureFormat.Alpha8, 2);
            return true;
        }
    }
}

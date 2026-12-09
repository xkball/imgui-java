package imgui;

import imgui.binding.ImGuiStruct;
import imgui.type.ImInt;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

public class ImFontLoader extends ImGuiStruct {
    public ImFontLoader(final long ptr) {
        super(ptr);
    }

    public static Registration forAtlas(final String name, final int bakedSourceBytes, final Callbacks callbacks) {
        return new Registration(name, bakedSourceBytes, callbacks, true);
    }

    public static Registration forSource(final String name, final int bakedSourceBytes, final Callbacks callbacks) {
        return new Registration(name, bakedSourceBytes, callbacks, false);
    }

    public interface Callbacks {
        default boolean loaderInit(ImFontAtlas atlas) { return true; }
        default void loaderShutdown(ImFontAtlas atlas) { }
        default boolean fontSrcInit(ImFontAtlas atlas, ImFontConfig source) { return true; }
        default void fontSrcDestroy(ImFontAtlas atlas, ImFontConfig source) { }
        default boolean fontSrcContainsGlyph(ImFontAtlas atlas, ImFontConfig source, int codepoint) { return false; }
        default boolean fontBakedInit(ImFontAtlas atlas, ImFontConfig source, ImFontBaked baked, ByteBuffer data) { return true; }
        default void fontBakedDestroy(ImFontAtlas atlas, ImFontConfig source, ImFontBaked baked, ByteBuffer data) { }
        boolean fontBakedLoadGlyph(ImFontAtlas atlas, ImFontConfig source, ImFontBaked baked, ByteBuffer data,
                                  int codepoint, ImFontGlyph glyph, FloatBuffer advance);
    }

    public static final class Registration extends ImFontLoader implements AutoCloseable {
        private Registration(final String name, final int bakedSourceBytes, final Callbacks callbacks, final boolean atlasLoader) {
            super(0);
            if (bakedSourceBytes < 0) {
                throw new IllegalArgumentException("Negative baked source size");
            }
            this.ptr = nCreate(java.util.Objects.requireNonNull(name), bakedSourceBytes, new Bridge(callbacks), atlasLoader);
        }

        @Override
        public void close() {
            nRelease(this.ptr);
            this.ptr = 0;
        }
    }

    private static final class Bridge {
        private final Callbacks callbacks;

        Bridge(final Callbacks callbacks) {
            this.callbacks = java.util.Objects.requireNonNull(callbacks);
        }

        private boolean loaderInit(final long atlas) {
            return this.callbacks.loaderInit(new ImFontAtlas(atlas));
        }

        private void loaderShutdown(final long atlas) {
            this.callbacks.loaderShutdown(new ImFontAtlas(atlas));
        }

        private boolean fontSrcInit(final long atlas, final long src) {
            return this.callbacks.fontSrcInit(new ImFontAtlas(atlas), new ImFontConfig(src));
        }

        private void fontSrcDestroy(final long atlas, final long src) {
            this.callbacks.fontSrcDestroy(new ImFontAtlas(atlas), new ImFontConfig(src));
        }

        private boolean fontSrcContainsGlyph(final long atlas, final long src, final int codepoint) {
            return this.callbacks.fontSrcContainsGlyph(new ImFontAtlas(atlas), new ImFontConfig(src), codepoint);
        }

        private boolean fontBakedInit(final long atlas, final long src, final long baked, final ByteBuffer data) {
            return this.callbacks.fontBakedInit(new ImFontAtlas(atlas), new ImFontConfig(src), new ImFontBaked(baked), nativeOrder(data));
        }

        private void fontBakedDestroy(final long atlas, final long src, final long baked, final ByteBuffer data) {
            this.callbacks.fontBakedDestroy(new ImFontAtlas(atlas), new ImFontConfig(src), new ImFontBaked(baked), nativeOrder(data));
        }

        private boolean fontBakedLoadGlyph(final long atlas, final long src, final long baked, final ByteBuffer data,
                                           final int codepoint, final long glyph, final ByteBuffer advance) {
            return this.callbacks.fontBakedLoadGlyph(new ImFontAtlas(atlas), new ImFontConfig(src), new ImFontBaked(baked), nativeOrder(data),
                codepoint, new ImFontGlyph(glyph), advance == null ? null : advance.order(ByteOrder.nativeOrder()).asFloatBuffer());
        }

        private static ByteBuffer nativeOrder(final ByteBuffer buffer) {
            return buffer == null ? null : buffer.order(ByteOrder.nativeOrder());
        }
    }

    /*JNI
        #include "jni_font_loader.h"
        #define THIS ((ImFontLoader*)STRUCT_PTR)
    */

    private static native long nCreate(String name, int size, Bridge callbacks, boolean atlasLoader); /*
        return (uintptr_t)new Jni::FontLoader(env, name, size, callbacks, atlasLoader);
    */

    private static native void nRelease(long address); /*
        Jni::ReleaseFontLoader((ImFontLoader*)(uintptr_t)address);
    */

    public native String getName(); /*
        return THIS->Name ? env->NewStringUTF(THIS->Name) : nullptr;
    */

    public native long getFontBakedSrcLoaderDataSize(); /*
        return (jlong)THIS->FontBakedSrcLoaderDataSize;
    */

    public static ImFontLoader getStbTruetype() {
        ImGui.init();
        return new ImFontLoader(nGetStbTruetype());
    }

    private static native long nGetStbTruetype(); /*
        return (uintptr_t)ImFontAtlasGetFontLoaderForStbTruetype();
    */

    public static ImFontLoader getFreeType() {
        ImGui.init();
        return new ImFontLoader(nGetFreeType());
    }

    private static native long nGetFreeType(); /*
        #ifdef IMGUI_ENABLE_FREETYPE
        return (uintptr_t)ImGuiFreeType::GetFontLoader();
        #else
        return 0;
        #endif
    */
    public interface FreeTypeAllocator {
        long allocate(long size, long userData);
        void free(long address, long userData);
    }

    public static void setFreeTypeAllocator(final FreeTypeAllocator allocator, final long userData) {
        ImGui.init();
        nSetFreeTypeAllocator(allocator, userData);
    }

    private static native void nSetFreeTypeAllocator(FreeTypeAllocator allocator, long userData); /*
        #ifdef IMGUI_ENABLE_FREETYPE
        Jni::SetFreeTypeAllocator(env, allocator, userData);
        #else
        env->ThrowNew(env->FindClass("java/lang/UnsupportedOperationException"), "FreeType is disabled");
        #endif
    */

    public static boolean debugEditFreeTypeLoaderFlags(final ImInt flags) {
        ImGui.init();
        return nDebugEditFreeTypeLoaderFlags(flags.getData());
    }

    private static native boolean nDebugEditFreeTypeLoaderFlags(int[] flags); /*
        #ifdef IMGUI_ENABLE_FREETYPE
        unsigned int value = (unsigned int)flags[0];
        bool changed = ImGuiFreeType::DebugEditFontLoaderFlags(&value);
        flags[0] = (jint)value;
        return changed;
        #else
        env->ThrowNew(env->FindClass("java/lang/UnsupportedOperationException"), "FreeType is disabled");
        return false;
        #endif
    */

}

package imgui;

import imgui.binding.ImGuiOwnedStruct;
import imgui.binding.ImVectorView;
import imgui.internal.ImDrawListSharedData;
import imgui.internal.ImFontAtlasBuilder;
import imgui.internal.ImGuiContext;
import imgui.type.ImInt;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * Load and rasterize multiple TTF/OTF fonts into a same texture. The font atlas will build a single texture holding:
 *  - One or more fonts.
 *  - Custom graphics data needed to render the shapes needed by Dear ImGui.
 *  - Mouse cursor shapes for software cursor rendering (unless setting 'Flags |= ImFontAtlasFlags_NoMouseCursors' in the font atlas).
 * It is the user-code responsibility to setup/build the atlas, then upload the pixel data into a texture accessible by your graphics api.
 *  - Optionally, call any of the AddFont*** functions. If you don't call any, the default font embedded in the code will be loaded for you.
 *  - Call GetTexDataAsAlpha8() or GetTexDataAsRGBA32() to build and retrieve pixels data.
 *  - Upload the pixels data into a texture within your graphics system (see imgui_impl_xxxx.cpp examples)
 *  - Call SetTexID(my_tex_id); and pass the pointer/identifier to your texture in a format natural to your graphics API.
 *    This value will be passed back to you during rendering to identify the texture. Read FAQ entry about ImTextureID for more details.
 * Common pitfalls:
 * - Even though many functions are suffixed with "TTF", OTF data is supported just as well.
 * - This is an old API and it is currently awkward for those and and various other reasons! We will address them in the future!
 */
public final class ImFontAtlas extends ImGuiOwnedStruct {
    private ByteBuffer alpha8pixels = null;
    private ByteBuffer rgba32pixels = null;

    public ImFontAtlas() {
        super();
    }

    public ImFontAtlas(final long ptr) {
        super(ptr);
    }

    @Override
    protected long create() {
        return nCreate();
    }

    /*JNI
        #include "_common.h"
        #include "jni_font_input.h"
        #define THIS ((ImFontAtlas*)STRUCT_PTR)

        jmethodID jImFontAtlasCreateAlpha8PixelsMID;
        jmethodID jImFontAtlasCreateRgba32PixelsMID;
     */

    static native void nInit(); /*
        jclass jImFontAtlasClass = env->FindClass("imgui/ImFontAtlas");
        jImFontAtlasCreateAlpha8PixelsMID = env->GetMethodID(jImFontAtlasClass, "createAlpha8Pixels", "(I)Ljava/nio/ByteBuffer;");
        jImFontAtlasCreateRgba32PixelsMID = env->GetMethodID(jImFontAtlasClass, "createRgba32Pixels", "(I)Ljava/nio/ByteBuffer;");
    */

    private native long nCreate(); /*
        return (uintptr_t)(new ImFontAtlas());
    */

    public ImFont addFont(final ImFontConfig config) {
        return new ImFont(nAddFont(config.ptr));
    }

    private native long nAddFont(long config); /*
        ImFontConfig input = *(ImFontConfig*)(uintptr_t)config;
        if (input.FontData && input.FontDataSize > 0) {
            input.FontData = ImMemdup(input.FontData, input.FontDataSize);
            input.FontDataOwnedByAtlas = true;
        }
        return (uintptr_t)THIS->AddFont(&input);
    */

    public ImFont addFontDefault() {
        return new ImFont(nAddFontDefault());
    }

    public ImFont addFontDefault(final ImFontConfig imFontConfig) {
        return new ImFont(nAddFontDefault(imFontConfig.ptr));
    }

    private native long nAddFontDefault(); /*
        return (uintptr_t)THIS->AddFontDefault();
    */

    private native long nAddFontDefault(long imFontConfig); /*
        return (uintptr_t)THIS->AddFontDefault(reinterpret_cast<ImFontConfig*>(imFontConfig));
    */

    /**
     * Embedded scalable (vector) default font — recommended at any higher size. (since imgui 1.92)
     */
    public ImFont addFontDefaultVector() {
        return new ImFont(nAddFontDefaultVector());
    }

    /**
     * Embedded scalable (vector) default font — recommended at any higher size. (since imgui 1.92)
     */
    public ImFont addFontDefaultVector(final ImFontConfig imFontConfig) {
        return new ImFont(nAddFontDefaultVector(imFontConfig.ptr));
    }

    private native long nAddFontDefaultVector(); /*
        return (uintptr_t)THIS->AddFontDefaultVector();
    */

    private native long nAddFontDefaultVector(long imFontConfig); /*
        return (uintptr_t)THIS->AddFontDefaultVector(reinterpret_cast<ImFontConfig*>(imFontConfig));
    */

    /**
     * Embedded classic pixel-clean bitmap default font — recommended at size 13px with no scaling.
     * (since imgui 1.92)
     */
    public ImFont addFontDefaultBitmap() {
        return new ImFont(nAddFontDefaultBitmap());
    }

    /**
     * Embedded classic pixel-clean bitmap default font — recommended at size 13px with no scaling.
     * (since imgui 1.92)
     */
    public ImFont addFontDefaultBitmap(final ImFontConfig imFontConfig) {
        return new ImFont(nAddFontDefaultBitmap(imFontConfig.ptr));
    }

    private native long nAddFontDefaultBitmap(); /*
        return (uintptr_t)THIS->AddFontDefaultBitmap();
    */

    private native long nAddFontDefaultBitmap(long imFontConfig); /*
        return (uintptr_t)THIS->AddFontDefaultBitmap(reinterpret_cast<ImFontConfig*>(imFontConfig));
    */

    public ImFont addFontFromFileTTF(final String filename, final float sizePixels) {
        return new ImFont(nAddFontFromFileTTF(filename, sizePixels, 0, null));
    }

    public ImFont addFontFromFileTTF(final String filename, final float sizePixels, final ImFontConfig config) {
        return new ImFont(nAddFontFromFileTTF(filename, sizePixels, config == null ? 0 : config.ptr, null));
    }

    public ImFont addFontFromFileTTF(final String filename, final float sizePixels, final short[] ranges) {
        return new ImFont(nAddFontFromFileTTF(filename, sizePixels, 0, ranges));
    }

    public ImFont addFontFromFileTTF(final String filename, final float sizePixels, final ImFontConfig config, final short[] ranges) {
        return new ImFont(nAddFontFromFileTTF(filename, sizePixels, config == null ? 0 : config.ptr, ranges));
    }

    private native long nAddFontFromFileTTF(String filename, float sizePixels, long config, short[] glyphRanges); /*MANUAL
        std::vector<ImWchar> ranges;
        if (!Jni::CopyRanges(env, glyphRanges, ranges)) return 0;
        ImFontConfig cfg = config ? *(ImFontConfig*)(uintptr_t)config : ImFontConfig();
        const ImWchar* range = ranges.empty() ? nullptr : ranges.data();
        cfg.FontDataOwnedByAtlas = true;
        const char* str = env->GetStringUTFChars(filename, nullptr);
        if (!str) return 0;
        ImFont* font = THIS->AddFontFromFileTTF(str, sizePixels, &cfg, range);
        env->ReleaseStringUTFChars(filename, str);
        return (uintptr_t)font;
    */

    public ImFont addFontFromMemoryTTF(final byte[] data, final float sizePixels) {
        return new ImFont(nAddFontFromMemoryTTF(data, data.length, sizePixels, 0, null));
    }

    public ImFont addFontFromMemoryTTF(final byte[] data, final float sizePixels, final ImFontConfig config) {
        return new ImFont(nAddFontFromMemoryTTF(data, data.length, sizePixels, config == null ? 0 : config.ptr, null));
    }

    public ImFont addFontFromMemoryTTF(final byte[] data, final float sizePixels, final short[] ranges) {
        return new ImFont(nAddFontFromMemoryTTF(data, data.length, sizePixels, 0, ranges));
    }

    public ImFont addFontFromMemoryTTF(final byte[] data, final float sizePixels, final ImFontConfig config, final short[] ranges) {
        return new ImFont(nAddFontFromMemoryTTF(data, data.length, sizePixels, config == null ? 0 : config.ptr, ranges));
    }

    public ImFont addFontFromMemoryTTF(final byte[] data, final int dataSize, final float sizePixels) {
        return new ImFont(nAddFontFromMemoryTTF(data, dataSize, sizePixels, 0, null));
    }

    public ImFont addFontFromMemoryTTF(final byte[] data, final int dataSize, final float sizePixels, final ImFontConfig config) {
        return new ImFont(nAddFontFromMemoryTTF(data, dataSize, sizePixels, config == null ? 0 : config.ptr, null));
    }

    public ImFont addFontFromMemoryTTF(final byte[] data, final int dataSize, final float sizePixels, final short[] ranges) {
        return new ImFont(nAddFontFromMemoryTTF(data, dataSize, sizePixels, 0, ranges));
    }

    public ImFont addFontFromMemoryTTF(final byte[] data, final int dataSize, final float sizePixels, final ImFontConfig config, final short[] ranges) {
        return new ImFont(nAddFontFromMemoryTTF(data, dataSize, sizePixels, config == null ? 0 : config.ptr, ranges));
    }

    private native long nAddFontFromMemoryTTF(byte[] data, int dataSize, float sizePixels, long config, short[] glyphRanges); /*MANUAL
        std::vector<ImWchar> ranges;
        if (!Jni::CopyRanges(env, glyphRanges, ranges)) return 0;
        ImFontConfig cfg = config ? *(ImFontConfig*)(uintptr_t)config : ImFontConfig();
        const ImWchar* range = ranges.empty() ? nullptr : ranges.data();
        if (dataSize <= 0 || dataSize > env->GetArrayLength(data)) {
            env->ThrowNew(env->FindClass("java/lang/IllegalArgumentException"), "Invalid font data size");
            return 0;
        }
        auto* bytes = (jbyte*)IM_ALLOC(dataSize);
        env->GetByteArrayRegion(data, 0, dataSize, bytes);
        cfg.FontDataOwnedByAtlas = true;
        return (uintptr_t)THIS->AddFontFromMemoryTTF(bytes, dataSize, sizePixels, &cfg, range);
    */

    /**
     * 'compressed_font_data' still owned by caller. Compress with binary_to_compressed_c.cpp.
     */
    public ImFont addFontFromMemoryCompressedTTF(final byte[] data, final float sizePixels) {
        return new ImFont(nAddFontFromMemoryCompressedTTF(data, data.length, sizePixels, 0, null));
    }

    public ImFont addFontFromMemoryCompressedTTF(final byte[] data, final float sizePixels, final ImFontConfig config) {
        return new ImFont(nAddFontFromMemoryCompressedTTF(data, data.length, sizePixels, config == null ? 0 : config.ptr, null));
    }

    public ImFont addFontFromMemoryCompressedTTF(final byte[] data, final float sizePixels, final short[] ranges) {
        return new ImFont(nAddFontFromMemoryCompressedTTF(data, data.length, sizePixels, 0, ranges));
    }

    public ImFont addFontFromMemoryCompressedTTF(final byte[] data, final float sizePixels, final ImFontConfig config, final short[] ranges) {
        return new ImFont(nAddFontFromMemoryCompressedTTF(data, data.length, sizePixels, config == null ? 0 : config.ptr, ranges));
    }

    public ImFont addFontFromMemoryCompressedTTF(final byte[] data, final int dataSize, final float sizePixels) {
        return new ImFont(nAddFontFromMemoryCompressedTTF(data, dataSize, sizePixels, 0, null));
    }

    public ImFont addFontFromMemoryCompressedTTF(final byte[] data, final int dataSize, final float sizePixels, final ImFontConfig config) {
        return new ImFont(nAddFontFromMemoryCompressedTTF(data, dataSize, sizePixels, config == null ? 0 : config.ptr, null));
    }

    public ImFont addFontFromMemoryCompressedTTF(final byte[] data, final int dataSize, final float sizePixels, final short[] ranges) {
        return new ImFont(nAddFontFromMemoryCompressedTTF(data, dataSize, sizePixels, 0, ranges));
    }

    public ImFont addFontFromMemoryCompressedTTF(final byte[] data, final int dataSize, final float sizePixels, final ImFontConfig config, final short[] ranges) {
        return new ImFont(nAddFontFromMemoryCompressedTTF(data, dataSize, sizePixels, config == null ? 0 : config.ptr, ranges));
    }

    private native long nAddFontFromMemoryCompressedTTF(byte[] data, int dataSize, float sizePixels, long config, short[] glyphRanges); /*MANUAL
        std::vector<ImWchar> ranges;
        if (!Jni::CopyRanges(env, glyphRanges, ranges)) return 0;
        ImFontConfig cfg = config ? *(ImFontConfig*)(uintptr_t)config : ImFontConfig();
        const ImWchar* range = ranges.empty() ? nullptr : ranges.data();
        if (dataSize <= 0 || dataSize > env->GetArrayLength(data)) {
            env->ThrowNew(env->FindClass("java/lang/IllegalArgumentException"), "Invalid font data size");
            return 0;
        }
        std::vector<jbyte> bytes(dataSize);
        env->GetByteArrayRegion(data, 0, dataSize, bytes.data());
        return (uintptr_t)THIS->AddFontFromMemoryCompressedTTF(bytes.data(), dataSize, sizePixels, &cfg, range);
    */

    /**
     * 'compressed_font_data_base85' still owned by caller. Compress with binary_to_compressed_c.cpp with -base85 parameter.
     */
    public ImFont addFontFromMemoryCompressedBase85TTF(final String data, final float sizePixels, final ImFontConfig config) {
        return new ImFont(nAddFontFromMemoryCompressedBase85TTF(data, sizePixels, config == null ? 0 : config.ptr, null));
    }

    public ImFont addFontFromMemoryCompressedBase85TTF(final String data, final float sizePixels, final ImFontConfig config, final short[] ranges) {
        return new ImFont(nAddFontFromMemoryCompressedBase85TTF(data, sizePixels, config == null ? 0 : config.ptr, ranges));
    }

    private native long nAddFontFromMemoryCompressedBase85TTF(String data, float sizePixels, long config, short[] glyphRanges); /*MANUAL
        std::vector<ImWchar> ranges;
        if (!Jni::CopyRanges(env, glyphRanges, ranges)) return 0;
        ImFontConfig cfg = config ? *(ImFontConfig*)(uintptr_t)config : ImFontConfig();
        const ImWchar* range = ranges.empty() ? nullptr : ranges.data();
        const char* str = env->GetStringUTFChars(data, nullptr);
        if (!str) return 0;
        ImFont* font = THIS->AddFontFromMemoryCompressedBase85TTF(str, sizePixels, &cfg, range);
        env->ReleaseStringUTFChars(data, str);
        return (uintptr_t)font;
    */

    /**
     * Clear input data (all ImFontConfig structures including sizes, TTF data, glyph ranges, etc.) = all the data used to build the texture and fonts.
     */
    public void clearInputData() {
        nClearInputData();
    }

    private native void nClearInputData(); /*
        THIS->ClearInputData();
    */

    /**
     * Clear output texture data (CPU side). Saves RAM once the texture has been copied to graphics memory.
     */
    public void clearTexData() {
        nClearTexData();
    }

    private native void nClearTexData(); /*
        THIS->ClearTexData();
    */

    /**
     * Clear output font data (glyphs storage, UV coordinates).
     */
    public void clearFonts() {
        nClearFonts();
    }

    private native void nClearFonts(); /*
        THIS->ClearFonts();
    */

    /**
     * Clear all input and output.
     */
    public void clear() {
        nClear();
    }

    private native void nClear(); /*
        THIS->Clear();
    */

    // Build atlas, retrieve pixel data.
    // User is in charge of copying the pixels into graphics memory (e.g. create a texture with your engine). Then store your texture handle with SetTexID().
    // The pitch is always = Width * BytesPerPixels (1 or 4)
    // Building in RGBA32 format is provided for convenience and compatibility, but note that unless you manually manipulate or copy color data into
    // the texture (e.g. when using the AddCustomRect*** api), then the RGB pixels emitted will always be white (~75% of memory/bandwidth waste.

    /*JNI
        #ifdef IMGUI_ENABLE_FREETYPE
        #include "misc/freetype/imgui_freetype.h"
        #endif
     */

    /**
     * <b>BINDING NOTICE:</b> This method is specific to the imgui-java binding.
     * <p>
     * Since FreeType is included in the final build, it's possible to use both font renderers (STB_TrueType and FreeType) simultaneously without needing to rebuild the library.
     * By default, we use small hacks to set STB_TrueType as the default font renderer. However, this method allows you to enforce the use of the FreeType renderer.
     * <p>
     * This method MUST be called before invoking the "#build" or "#getTexData*" methods.
     *
     * @param enabled true to enable the FreeType font renderer
     */
    public native void setFreeTypeRenderer(boolean enabled); /*
        #ifdef IMGUI_ENABLE_FREETYPE
        extern const ImFontLoader* ImFontAtlasGetFontLoaderForStbTruetype();
        if (enabled) {
            THIS->SetFontLoader(ImGuiFreeType::GetFontLoader());
        } else {
            THIS->SetFontLoader(ImFontAtlasGetFontLoaderForStbTruetype());
        }
        #endif
    */

    /**
     * Build pixels data. This is called automatically for you by the GetTexData*** functions.
     */
    public boolean build() {
        return nBuild();
    }

    private native boolean nBuild(); /*
        return THIS->Build();
    */

    /**
     * 1 byte-per-pixel
     */
    public ByteBuffer getTexDataAsAlpha8(final ImInt outWidth, final ImInt outHeight) {
        return getTexDataAsAlpha8(outWidth, outHeight, new ImInt());
    }

    /**
     * 1 byte-per-pixel
     */
    public ByteBuffer getTexDataAsAlpha8(final ImInt outWidth, final ImInt outHeight, final ImInt outBytesPerPixel) {
        getTexDataAsAlpha8(outWidth.getData(), outHeight.getData(), outBytesPerPixel.getData());
        return alpha8pixels;
    }

    private ByteBuffer createAlpha8Pixels(final int size) {
        if (alpha8pixels == null || alpha8pixels.limit() != size) {
            alpha8pixels = ByteBuffer.allocateDirect(size).order(ByteOrder.nativeOrder());
        } else {
            alpha8pixels.clear();
        }
        return alpha8pixels;
    }

    private native void getTexDataAsAlpha8(int[] outWidth, int[] outHeight, int[] outBytesPerPixel); /*
        unsigned char* pixels;
        THIS->GetTexDataAsAlpha8(&pixels, &outWidth[0], &outHeight[0], &outBytesPerPixel[0]);
        int size = outWidth[0] * outHeight[0] * outBytesPerPixel[0];
        jobject jBuffer = env->CallObjectMethod(object, jImFontAtlasCreateAlpha8PixelsMID, size);
        char* buffer = (char*)env->GetDirectBufferAddress(jBuffer);
        memcpy(buffer, pixels, size);
    */

    /**
     * 4 bytes-per-pixel
     */
    public ByteBuffer getTexDataAsRGBA32(final ImInt outWidth, final ImInt outHeight) {
        return getTexDataAsRGBA32(outWidth, outHeight, new ImInt());
    }

    /**
     * 4 bytes-per-pixel
     */
    public ByteBuffer getTexDataAsRGBA32(final ImInt outWidth, final ImInt outHeight, final ImInt outBytesPerPixel) {
        nGetTexDataAsRGBA32(outWidth.getData(), outHeight.getData(), outBytesPerPixel.getData());
        return rgba32pixels;
    }

    private ByteBuffer createRgba32Pixels(final int size) {
        if (rgba32pixels == null || rgba32pixels.limit() != size) {
            rgba32pixels = ByteBuffer.allocateDirect(size).order(ByteOrder.nativeOrder());
        } else {
            rgba32pixels.clear();
        }
        return rgba32pixels;
    }

    private native void nGetTexDataAsRGBA32(int[] outWidth, int[] outHeight, int[] outBytesPerPixel); /*
        unsigned char* pixels;
        THIS->GetTexDataAsRGBA32(&pixels, &outWidth[0], &outHeight[0], &outBytesPerPixel[0]);
        int size = outWidth[0] * outHeight[0] * outBytesPerPixel[0];
        jobject jBuffer = env->CallObjectMethod(object, jImFontAtlasCreateRgba32PixelsMID, size);
        char* buffer = (char*)env->GetDirectBufferAddress(jBuffer);
        memcpy(buffer, pixels, size);
    */

    public boolean isBuilt() {
        return nIsBuilt();
    }

    private native boolean nIsBuilt(); /*
        return THIS->IsBuilt();
    */

    /**
     * User data to refer to the texture once it has been uploaded to user's graphic systems.
     * It is passed back to you during rendering via the ImDrawCmd structure.
     */
    public void setTexID(final long textureID) {
        nSetTexID(textureID);
    }

    private native void nSetTexID(long textureID); /*
        THIS->SetTexID((ImTextureID)(uintptr_t)textureID);
    */

    //-------------------------------------------
    // Glyph Ranges
    //-------------------------------------------

    // Helpers to retrieve list of common Unicode ranges (2 value per range, values are inclusive, zero-terminated list)
    // NB: Make sure that your string are UTF-8 and NOT in your local code page. In C++11, you can create UTF-8 string literal using the u8"Hello world" syntax. See FAQ for details.
    // NB: Consider using ImFontGlyphRangesBuilder to build glyph ranges from textual data.

    /*JNI
        #define RETURN_GLYPH_2_SHORT(glyphs) \
            const ImWchar* ranges = glyphs; \
            int size = 0; \
            for (; ranges[0]; ranges += 2) \
                size += 2; \
            jshortArray jShorts = env->NewShortArray(size); \
            env->SetShortArrayRegion(jShorts, 0, size, (jshort*)glyphs); \
            return jShorts;
     */

    /**
     * Basic Latin, Extended Latin
     */
    public native short[] getGlyphRangesDefault(); /*
        RETURN_GLYPH_2_SHORT(THIS->GetGlyphRangesDefault());
    */

    /**
     * Default + Greek and Coptic
     */
    public native short[] getGlyphRangesGreek(); /*
        RETURN_GLYPH_2_SHORT(THIS->GetGlyphRangesGreek());
    */

    /**
     * Default + Korean characters
     */
    public native short[] getGlyphRangesKorean(); /*
        RETURN_GLYPH_2_SHORT(THIS->GetGlyphRangesKorean());
    */

    /**
     * Default + Hiragana, Katakana, Half-Width, Selection of 2999 Ideographs
     */
    public native short[] getGlyphRangesJapanese(); /*
        RETURN_GLYPH_2_SHORT(THIS->GetGlyphRangesJapanese());
    */

    /**
     * Default + Half-Width + Japanese Hiragana/Katakana + full set of about 21000 CJK Unified Ideographs
     */
    public native short[] getGlyphRangesChineseFull(); /*
        RETURN_GLYPH_2_SHORT(THIS->GetGlyphRangesChineseFull());
    */

    /**
     * Default + Half-Width + Japanese Hiragana/Katakana + set of 2500 CJK Unified Ideographs for common simplified Chinese
     */
    public native short[] getGlyphRangesChineseSimplifiedCommon(); /*
        RETURN_GLYPH_2_SHORT(THIS->GetGlyphRangesChineseSimplifiedCommon());
    */

    /**
     * Default + about 400 Cyrillic characters
     */
    public native short[] getGlyphRangesCyrillic(); /*
        RETURN_GLYPH_2_SHORT(THIS->GetGlyphRangesCyrillic());
    */

    /**
     * Default + Thai characters
     */
    public native short[] getGlyphRangesThai(); /*
        RETURN_GLYPH_2_SHORT(THIS->GetGlyphRangesThai());
    */

    /**
     * Default + Vietnamese characters
     */
    public native short[] getGlyphRangesVietnamese(); /*
        RETURN_GLYPH_2_SHORT(THIS->GetGlyphRangesVietnamese());
    */

    /*JNI
        #undef RETURN_GLYPH_2_SHORT
     */

    //-------------------------------------------
    // [BETA] Custom Rectangles/Glyphs API
    //-------------------------------------------

    // You can request arbitrary rectangles to be packed into the atlas, for your own purposes.
    // - After calling Build(), you can query the rectangle position and render your pixels.
    // - If you render colored output, set 'atlas->TexPixelsUseColors = true' as this may help some backends decide of preferred texture format.
    // - You can also request your rectangles to be mapped as font glyph (given a font + Unicode point),
    //   so you can render e.g. custom colorful icons and use them as regular glyphs.
    // - Read docs/FONTS.md for more details about using colorful icons.
    // - Note: this API may be redesigned later in order to support multi-monitor varying DPI settings.

    public int addCustomRectRegular(final int width, final int height) {
        return nAddCustomRectRegular(width, height);
    }

    private native int nAddCustomRectRegular(int width, int height); /*
        return THIS->AddCustomRectRegular(width, height);
    */

    /**
     * Id needs to be {@code <} 0x110000 to register a rectangle to map into a specific font.
     */
    public int addCustomRectFontGlyph(final ImFont imFont, final short id, final int width, final int height, final float advanceX) {
        return nAddCustomRectFontGlyph(imFont.ptr, id, width, height, advanceX);
    }

    /**
     * Id needs to be {@code <} 0x110000 to register a rectangle to map into a specific font.
     */
    public int addCustomRectFontGlyph(final ImFont imFont, final short id, final int width, final int height, final float advanceX, final ImVec2 offset) {
        return nAddCustomRectFontGlyph(imFont.ptr, id, width, height, advanceX, offset.x, offset.y);
    }

    /**
     * Id needs to be {@code <} 0x110000 to register a rectangle to map into a specific font.
     */
    public int addCustomRectFontGlyph(final ImFont imFont, final short id, final int width, final int height, final float advanceX, final float offsetX, final float offsetY) {
        return nAddCustomRectFontGlyph(imFont.ptr, id, width, height, advanceX, offsetX, offsetY);
    }

    private native int nAddCustomRectFontGlyph(long imFont, short id, int width, int height, float advanceX); /*
        return THIS->AddCustomRectFontGlyph(reinterpret_cast<ImFont*>(imFont), (ImWchar)id, width, height, advanceX);
    */

    private native int nAddCustomRectFontGlyph(long imFont, short id, int width, int height, float advanceX, float offsetX, float offsetY); /*MANUAL
        ImVec2 offset = ImVec2(offsetX, offsetY);
        auto _result = THIS->AddCustomRectFontGlyph(reinterpret_cast<ImFont*>(imFont), (ImWchar)id, width, height, advanceX, offset);
        return _result;
    */

    // TODO GetCustomRectByIndex

    //-------------------------------------------
    // Members
    //-------------------------------------------

    /**
     * Build flags (see {@link imgui.flag.ImFontAtlasFlags})
     */
    public int getFlags() {
        return nGetFlags();
    }

    /**
     * Build flags (see {@link imgui.flag.ImFontAtlasFlags})
     */
    public void setFlags(final int value) {
        nSetFlags(value);
    }

    /**
     * Build flags (see {@link imgui.flag.ImFontAtlasFlags})
     */
    public void addFlags(final int flags) {
        setFlags(getFlags() | flags);
    }

    /**
     * Build flags (see {@link imgui.flag.ImFontAtlasFlags})
     */
    public void removeFlags(final int flags) {
        setFlags(getFlags() & ~(flags));
    }

    /**
     * Build flags (see {@link imgui.flag.ImFontAtlasFlags})
     */
    public boolean hasFlags(final int flags) {
        return (getFlags() & flags) != 0;
    }

    private native int nGetFlags(); /*
        return THIS->Flags;
    */

    private native void nSetFlags(int value); /*
        THIS->Flags = value;
    */

    // TexID implemented as SetTexID function

    /**
     * Minimum desired atlas texture width (must be power of two). Default 512. (since imgui 1.92 —
     * replaces the old TexDesiredWidth; set TexMinWidth = TexMaxWidth to pin a specific width.)
     */
    public int getTexMinWidth() {
        return nGetTexMinWidth();
    }

    /**
     * Minimum desired atlas texture width (must be power of two). Default 512. (since imgui 1.92 —
     * replaces the old TexDesiredWidth; set TexMinWidth = TexMaxWidth to pin a specific width.)
     */
    public void setTexMinWidth(final int value) {
        nSetTexMinWidth(value);
    }

    private native int nGetTexMinWidth(); /*
        return THIS->TexMinWidth;
    */

    private native void nSetTexMinWidth(int value); /*
        THIS->TexMinWidth = value;
    */

    /**
     * Minimum desired atlas texture height (must be power of two). Default 128. (since imgui 1.92)
     */
    public int getTexMinHeight() {
        return nGetTexMinHeight();
    }

    /**
     * Minimum desired atlas texture height (must be power of two). Default 128. (since imgui 1.92)
     */
    public void setTexMinHeight(final int value) {
        nSetTexMinHeight(value);
    }

    private native int nGetTexMinHeight(); /*
        return THIS->TexMinHeight;
    */

    private native void nSetTexMinHeight(int value); /*
        THIS->TexMinHeight = value;
    */

    /**
     * Maximum desired atlas texture width (must be power of two). Default 8192. (since imgui 1.92)
     * Increase when loading large glyph sets (e.g. full CJK) on legacy backends without
     * {@code ImGuiBackendFlags_RendererHasTextures} support.
     */
    public int getTexMaxWidth() {
        return nGetTexMaxWidth();
    }

    /**
     * Maximum desired atlas texture width (must be power of two). Default 8192. (since imgui 1.92)
     * Increase when loading large glyph sets (e.g. full CJK) on legacy backends without
     * {@code ImGuiBackendFlags_RendererHasTextures} support.
     */
    public void setTexMaxWidth(final int value) {
        nSetTexMaxWidth(value);
    }

    private native int nGetTexMaxWidth(); /*
        return THIS->TexMaxWidth;
    */

    private native void nSetTexMaxWidth(int value); /*
        THIS->TexMaxWidth = value;
    */

    /**
     * Maximum desired atlas texture height (must be power of two). Default 8192. (since imgui 1.92)
     */
    public int getTexMaxHeight() {
        return nGetTexMaxHeight();
    }

    /**
     * Maximum desired atlas texture height (must be power of two). Default 8192. (since imgui 1.92)
     */
    public void setTexMaxHeight(final int value) {
        nSetTexMaxHeight(value);
    }

    private native int nGetTexMaxHeight(); /*
        return THIS->TexMaxHeight;
    */

    private native void nSetTexMaxHeight(int value); /*
        THIS->TexMaxHeight = value;
    */

    /**
     * Padding between glyphs within texture in pixels. Defaults to 1.
     * If your rendering method doesn't rely on bilinear filtering you may set this to 0.
     */
    public int getTexGlyphPadding() {
        return nGetTexGlyphPadding();
    }

    /**
     * Padding between glyphs within texture in pixels. Defaults to 1.
     * If your rendering method doesn't rely on bilinear filtering you may set this to 0.
     */
    public void setTexGlyphPadding(final int value) {
        nSetTexGlyphPadding(value);
    }

    private native int nGetTexGlyphPadding(); /*
        return THIS->TexGlyphPadding;
    */

    private native void nSetTexGlyphPadding(int value); /*
        THIS->TexGlyphPadding = value;
    */

    /**
     * Marked as Locked by ImGui::NewFrame() so attempt to modify the atlas will assert.
     */
    public boolean getLocked() {
        return nGetLocked();
    }

    /**
     * Marked as Locked by ImGui::NewFrame() so attempt to modify the atlas will assert.
     */
    public void setLocked(final boolean value) {
        nSetLocked(value);
    }

    private native boolean nGetLocked(); /*
        return THIS->Locked;
    */

    private native void nSetLocked(boolean value); /*
        THIS->Locked = value;
    */

    public native ImTextureRef getTexRef(); /*
        return Jni::NewTextureRef(env, THIS->TexRef);
    */

    public native int getFontsSize(); /*
        return THIS->Fonts.Size;
    */

    public ImFont getFont(int index) {
        return new ImFont(nGetFont(index));
    }

    private native long nGetFont(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->Fonts.Size)) return 0;
        return (uintptr_t)(THIS->Fonts[index]);
    */

    public native int getSourcesSize(); /*
        return THIS->Sources.Size;
    */

    public ImFontConfig getSource(int index) {
        return new ImFontConfig(nGetSource(index));
    }

    private native long nGetSource(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->Sources.Size)) return 0;
        return (uintptr_t)(&THIS->Sources[index]);
    */

    public native int getTexListSize(); /*
        return THIS->TexList.Size;
    */

    public ImTextureData getTexList(int index) {
        return new ImTextureData(nGetTexList(index));
    }

    private native long nGetTexList(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->TexList.Size)) return 0;
        return (uintptr_t)(THIS->TexList[index]);
    */

    public native int getDrawListSharedDataSize(); /*
        return THIS->DrawListSharedDatas.Size;
    */

    public ImDrawListSharedData getDrawListSharedData(int index) {
        return new ImDrawListSharedData(nGetDrawListSharedData(index));
    }

    private native long nGetDrawListSharedData(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->DrawListSharedDatas.Size)) return 0;
        return (uintptr_t)(THIS->DrawListSharedDatas[index]);
    */

    public ImTextureData getTexData() {
        return new ImTextureData(nGetTexData());
    }

    private native long nGetTexData(); /*
        return (uintptr_t)(THIS->TexData);
    */

    public ImFontAtlasBuilder getBuilder() {
        return new ImFontAtlasBuilder(nGetBuilder());
    }

    private native long nGetBuilder(); /*
        return (uintptr_t)(THIS->Builder);
    */

    public ImGuiContext getOwnerContext() {
        return new ImGuiContext(nGetOwnerContext());
    }

    private native long nGetOwnerContext(); /*
        return (uintptr_t)(THIS->OwnerContext);
    */

    public ImFontLoader getFontLoader() {
        return new ImFontLoader(nGetFontLoader());
    }

    private native long nGetFontLoader(); /*
        return (uintptr_t)(THIS->FontLoader);
    */

    public native long getUserData(); /*
        return (uintptr_t)THIS->UserData;
    */

    public native void setUserData(long address); /*
        THIS->UserData = (void*)(uintptr_t)address;
    */

    public native long getFontLoaderData(); /*
        return (uintptr_t)THIS->FontLoaderData;
    */

    public native void setFontLoaderData(long address); /*
        THIS->FontLoaderData = (void*)(uintptr_t)address;
    */

    public int getTexNextUniqueID() {
        return nGetTexNextUniqueID();
    }

    private native int nGetTexNextUniqueID(); /*
        return THIS->TexNextUniqueID;
    */

    public int getFontNextUniqueID() {
        return nGetFontNextUniqueID();
    }

    private native int nGetFontNextUniqueID(); /*
        return THIS->FontNextUniqueID;
    */

    public int getRefCount() {
        return nGetRefCount();
    }

    private native int nGetRefCount(); /*
        return THIS->RefCount;
    */

    public int getFontLoaderFlags() {
        return nGetFontLoaderFlags();
    }

    public void setFontLoaderFlags(final int value) {
        nSetFontLoaderFlags(value);
    }

    private native int nGetFontLoaderFlags(); /*
        return THIS->FontLoaderFlags;
    */

    private native void nSetFontLoaderFlags(int value); /*
        THIS->FontLoaderFlags = value;
    */

    public boolean getRendererHasTextures() {
        return nGetRendererHasTextures();
    }

    private native boolean nGetRendererHasTextures(); /*
        return THIS->RendererHasTextures;
    */

    public boolean getTexIsBuilt() {
        return nGetTexIsBuilt();
    }

    private native boolean nGetTexIsBuilt(); /*
        return THIS->TexIsBuilt;
    */

    public boolean getTexPixelsUseColors() {
        return nGetTexPixelsUseColors();
    }

    private native boolean nGetTexPixelsUseColors(); /*
        return THIS->TexPixelsUseColors;
    */

    public ImVec2 getTexUvScale() {
        final ImVec2 dst = new ImVec2();
        nGetTexUvScale(dst);
        return dst;
    }

    public float getTexUvScaleX() {
        return nGetTexUvScaleX();
    }

    public float getTexUvScaleY() {
        return nGetTexUvScaleY();
    }

    public void getTexUvScale(final ImVec2 dst) {
        nGetTexUvScale(dst);
    }

    private native void nGetTexUvScale(ImVec2 dst); /*
        Jni::ImVec2Cpy(env, THIS->TexUvScale, dst);
    */

    private native float nGetTexUvScaleX(); /*
        return THIS->TexUvScale.x;
    */

    private native float nGetTexUvScaleY(); /*
        return THIS->TexUvScale.y;
    */

    public ImVec2 getTexUvWhitePixel() {
        final ImVec2 dst = new ImVec2();
        nGetTexUvWhitePixel(dst);
        return dst;
    }

    public float getTexUvWhitePixelX() {
        return nGetTexUvWhitePixelX();
    }

    public float getTexUvWhitePixelY() {
        return nGetTexUvWhitePixelY();
    }

    public void getTexUvWhitePixel(final ImVec2 dst) {
        nGetTexUvWhitePixel(dst);
    }

    private native void nGetTexUvWhitePixel(ImVec2 dst); /*
        Jni::ImVec2Cpy(env, THIS->TexUvWhitePixel, dst);
    */

    private native float nGetTexUvWhitePixelX(); /*
        return THIS->TexUvWhitePixel.x;
    */

    private native float nGetTexUvWhitePixelY(); /*
        return THIS->TexUvWhitePixel.y;
    */

    public native int getTexUvLinesSize(); /*
        return IM_DRAWLIST_TEX_LINES_WIDTH_MAX + 1;
    */

    public void getTexUvLine(final int index, final ImVec4 out) {
        nGetTexUvLine(index, out);
    }

    private native void nGetTexUvLine(int index, ImVec4 out); /*
        if (!Jni::CheckIndex(env, index, IM_DRAWLIST_TEX_LINES_WIDTH_MAX + 1)) return;
        Jni::ImVec4Cpy(env, THIS->TexUvLines[index], out);
    */

    public native String getFontLoaderName(); /*
        return THIS->FontLoaderName ? env->NewStringUTF(THIS->FontLoaderName) : nullptr;
    */

    public native int getTexDesiredFormat(); /*
        return THIS->TexDesiredFormat;
    */

    public native void setTexDesiredFormat(int format); /*
        THIS->TexDesiredFormat = (ImTextureFormat)format;
    */

    public void removeFont(final ImFont font) {
        nRemoveFont(font.ptr);
    }

    private native void nRemoveFont(long font); /*
        THIS->RemoveFont(reinterpret_cast<ImFont*>(font));
    */

    public void compactCache() {
        nCompactCache();
    }

    private native void nCompactCache(); /*
        THIS->CompactCache();
    */

    public void setFontLoader(final ImFontLoader loader) {
        nSetFontLoader(loader == null ? 0 : loader.ptr);
    }

    private native void nSetFontLoader(long loader); /*
        THIS->SetFontLoader((const ImFontLoader*)(uintptr_t)loader);
    */

    public int addCustomRect(final int width, final int height) {
        return nAddCustomRect(width, height);
    }

    public int addCustomRect(final int width, final int height, final ImFontAtlasRect outRect) {
        return nAddCustomRect(width, height, outRect.ptr);
    }

    private native int nAddCustomRect(int width, int height); /*
        return THIS->AddCustomRect(width, height);
    */

    private native int nAddCustomRect(int width, int height, long outRect); /*
        return THIS->AddCustomRect(width, height, reinterpret_cast<ImFontAtlasRect*>(outRect));
    */

    public boolean getCustomRect(final int id, final ImFontAtlasRect outRect) {
        return nGetCustomRect(id, outRect == null ? 0 : outRect.ptr);
    }

    private native boolean nGetCustomRect(int id, long outRect); /*
        return THIS->GetCustomRect(id, (ImFontAtlasRect*)(uintptr_t)outRect);
    */

    public void removeCustomRect(final int id) {
        nRemoveCustomRect(id);
    }

    private native void nRemoveCustomRect(int id); /*
        THIS->RemoveCustomRect(id);
    */

    @Override
    protected native void delete(); /*
        delete THIS;
    */

    public ImFont addFontFromFileTTF(final String filename) {
        return addFontFromFileTTF(filename, 0.0f);
    }

    public ImFont addFontFromMemoryTTF(final byte[] data) {
        return addFontFromMemoryTTF(data, 0.0f);
    }

    public ImFont addFontFromMemoryCompressedTTF(final byte[] data) {
        return addFontFromMemoryCompressedTTF(data, 0.0f);
    }

    public ImFont addFontFromMemoryCompressedBase85TTF(final String data) {
        return addFontFromMemoryCompressedBase85TTF(data, 0.0f);
    }

    public ImFont addFontFromMemoryCompressedBase85TTF(final String data, final float sizePixels) {
        return new ImFont(nAddFontFromMemoryCompressedBase85TTF(data, sizePixels, 0, null));
    }

    public ImVectorView<ImFont> getFonts() {
        return new ImVectorView<>(this::getFontsSize, this::getFont);
    }

    public ImVectorView<ImFontConfig> getSources() {
        return new ImVectorView<>(this::getSourcesSize, this::getSource);
    }

    public ImVectorView<ImDrawListSharedData> getDrawListSharedData() {
        return new ImVectorView<>(this::getDrawListSharedDataSize, this::getDrawListSharedData);
    }

    public ImVectorView<ImTextureData> getTexList() {
        return new ImVectorView<>(this::getTexListSize, this::getTexList);
    }

    /*JNI
        #undef THIS
     */
}

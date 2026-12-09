package imgui;

import imgui.binding.ImGuiOwnedStruct;
import imgui.binding.annotation.BindingField;
import imgui.binding.annotation.BindingSource;

import java.nio.ByteBuffer;

@BindingSource
public final class ImFontConfig extends ImGuiOwnedStruct {
    public ImFontConfig() {
        super();
    }

    public ImFontConfig(final long ptr) {
        super(ptr);
    }

    @Override
    protected long create() {
        return nCreate();
    }

    /*JNI
        #include "_common.h"
        #include "jni_font_input.h"
        #include "imgui_internal.h"
        #define THIS ((ImFontConfig*)STRUCT_PTR)
     */

    private native long nCreate(); /*
        ImFontConfig* cfg = new Jni::FontConfig();
        cfg->FontDataOwnedByAtlas = false;
        return (uintptr_t)cfg;
    */

    /**
     * TTF/OTF data
     */
    public native byte[] getFontData(); /*
        int size = THIS->FontDataSize;
        jbyteArray jBuf = env->NewByteArray(size);
        if (size) env->SetByteArrayRegion(jBuf, 0, size, (jbyte*)THIS->FontData);
        return jBuf;
    */

    /**
     * TTF/OTF data
     */
    public void setFontData(final byte[] fontData) {
        requireOwned();
        nSetFontBytes(fontData);
    }

    private native void nSetFontBytes(byte[] bytes); /*MANUAL
        auto* cfg = static_cast<Jni::FontConfig*>(THIS);
        cfg->bytes.resize(obj_bytes ? env->GetArrayLength(obj_bytes) : 0);
        if (!cfg->bytes.empty())
            env->GetByteArrayRegion(obj_bytes, 0, (jsize)cfg->bytes.size(), cfg->bytes.data());
        cfg->setBytes();
    */

    public void setFontDataBuffer(final ByteBuffer data) {
        requireOwned();
        if (!data.isDirect()) {
            throw new IllegalArgumentException("Expected a direct font buffer");
        }
        nSetFontBuffer(data.slice(), data.remaining());
    }

    private native void nSetFontBuffer(ByteBuffer data, int length); /*
        auto* cfg = static_cast<Jni::FontConfig*>(THIS);
        cfg->bytes.resize(length);
        if (length) memcpy(cfg->bytes.data(), data, length);
        cfg->setBytes();
    */

    /**
     * TTF/OTF data size
     */
    public native int getFontDataSize(); /*
        return THIS->FontDataSize;
    */

    public void setFontDataSize(final int size) {
        requireOwned();
        nSetFontDataSize(size);
    }

    private native void nSetFontDataSize(int size); /*
        auto* cfg = static_cast<Jni::FontConfig*>(THIS);
        if (size < 0 || (size_t)size > cfg->bytes.size()) {
            env->ThrowNew(env->FindClass("java/lang/IllegalArgumentException"), "Size exceeds font data");
            return;
        }
        cfg->FontDataSize = size;
    */

    /**
     * TTF/OTF data ownership taken by the container ImFontAtlas (will delete memory itself).
     */
    @BindingField
    public boolean FontDataOwnedByAtlas;

    /**
     * Index of font within TTF/OTF file
     */
    @BindingField
    public int FontNo;

    /**
     * Size in pixels for rasterizer (more or less maps to the resulting font height).
     */
    @BindingField
    public float SizePixels;

    /**
     * Rasterize at higher quality for sub-pixel positioning.
     * Note the difference between 2 and 3 is minimal so you can reduce this to 2 to save memory.
     * Read https://github.com/nothings/stb/blob/master/tests/oversample/README.md for details.
     */
    @BindingField
    public int OversampleH;

    /**
     * Rasterize at higher quality for sub-pixel positioning.
     * This is not really useful as we don't use sub-pixel positions on the Y axis.
     */
    @BindingField
    public int OversampleV;

    /**
     * Align every glyph to pixel boundary. Useful e.g. if you are merging a non-pixel aligned font with the default font.
     * If enabled, you can set OversampleH/V to 1.
     */
    @BindingField
    public boolean PixelSnapH;

    /**
     * Extra spacing (in pixels) between glyphs (added to glyph AdvanceX). Since imgui 1.92 this is a
     * scalar X-only value; the previous {@code GlyphExtraSpacing} ImVec2 was removed as largely obsolete.
     */
    @BindingField
    public float GlyphExtraAdvanceX;

    /**
     * Offset all glyphs from this font input.
     */
    @BindingField
    public ImVec2 GlyphOffset;

    /**
     * Pointer to a user-provided list of Unicode range (2 value per range, values are inclusive, zero-terminated list).
     * THE ARRAY DATA NEEDS TO PERSIST AS LONG AS THE FONT IS ALIVE.
     */
    public native short[] getGlyphRanges(); /*
        return Jni::ReadRanges(env, THIS->GlyphRanges);
    */

    /**
     * Pointer to a user-provided list of Unicode range (2 value per range, values are inclusive, zero-terminated list).
     * THE ARRAY DATA NEEDS TO PERSIST AS LONG AS THE FONT IS ALIVE.
     */
    public void setGlyphRanges(final short[] glyphRanges) {
        requireOwned();
        nSetGlyphRanges(glyphRanges);
    }

    private native void nSetGlyphRanges(short[] input); /*MANUAL
        auto* cfg = static_cast<Jni::FontConfig*>(THIS);
        if (Jni::CopyRanges(env, obj_input, cfg->ranges))
            cfg->GlyphRanges = cfg->ranges.empty() ? nullptr : cfg->ranges.data();
    */

    /**
     * Exclude ranges (list of Unicode range pairs, zero-terminated) from this font source when merging
     * multiple fonts -- useful to avoid one font's glyphs masking another's. New in imgui 1.92.
     * THE ARRAY DATA NEEDS TO PERSIST AS LONG AS THE FONT IS ALIVE.
     */
    public native short[] getGlyphExcludeRanges(); /*
        return Jni::ReadRanges(env, THIS->GlyphExcludeRanges);
    */

    /**
     * Exclude ranges (list of Unicode range pairs, zero-terminated) from this font source when merging
     * multiple fonts. New in imgui 1.92.
     * THE ARRAY DATA NEEDS TO PERSIST AS LONG AS THE FONT IS ALIVE.
     */
    public void setGlyphExcludeRanges(final short[] glyphExcludeRanges) {
        requireOwned();
        nSetGlyphExcludeRanges(glyphExcludeRanges);
    }

    private native void nSetGlyphExcludeRanges(short[] input); /*MANUAL
        auto* cfg = static_cast<Jni::FontConfig*>(THIS);
        if (Jni::CopyRanges(env, obj_input, cfg->exclusions))
            cfg->GlyphExcludeRanges = cfg->exclusions.empty() ? nullptr : cfg->exclusions.data();
    */

    /**
     * Minimum AdvanceX for glyphs, set Min to align font icons, set both Min/Max to enforce mono-space font
     */
    @BindingField
    public float GlyphMinAdvanceX;

    /**
     * Maximum AdvanceX for glyphs
     */
    @BindingField
    public float GlyphMaxAdvanceX;

    /**
     * Merge into previous ImFont, so you can combine multiple inputs font into one ImFont (e.g. ASCII font + icons + Japanese glyphs).
     * You may want to use GlyphOffset.y when merge font of different heights.
     */
    @BindingField
    public boolean MergeMode;

    /**
     * Settings for custom font loader. THIS IS LOADER IMPLEMENTATION DEPENDENT. Leave as zero if unsure.
     * (Renamed from {@code FontBuilderFlags} in imgui 1.92.)
     */
    @BindingField(isFlag = true)
    public int FontLoaderFlags;

    /**
     * Brighten ({@code >}1.0f) or darken ({@code <}1.0f) font output. Brightening small fonts may be a good workaround to make them more readable.
     */
    @BindingField
    public float RasterizerMultiply;

    /**
     * DPI scale for rasterization, not altering other font metrics: make it easy to swap between e.g. a 100% and a 400% fonts for a zooming display. IMPORTANT: If you increase this it is expected that you increase font scale accordingly, otherwise quality may look lowered.
     */
    @BindingField
    public float RasterizerDensity;

    /**
     * Explicitly specify unicode codepoint of ellipsis character. When fonts are being merged first specified ellipsis will be used.
     */
    @BindingField
    public short EllipsisChar;

    // [Internal]

    /**
     * Name (strictly to ease debugging)
     */
    public native void setName(String name); /*
        ImStrncpy(THIS->Name, name, IM_ARRAYSIZE(THIS->Name));
    */

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public ImFont DstFont;

    public void setDstFont(final ImFont font) {
        nSetDstFont(font == null ? 0 : font.ptr);
    }

    private native void nSetDstFont(long font); /*
        THIS->DstFont = (ImFont*)(uintptr_t)font;
    */

    @BindingField
    public float ExtraSizeScale;

    @BindingField
    public int Flags;

    public ImFontLoader getFontLoader() {
        return new ImFontLoader(nGetFontLoader());
    }

    private native long nGetFontLoader(); /*
        return (uintptr_t)(THIS->FontLoader);
    */

    public native long getFontLoaderData(); /*
        return (uintptr_t)THIS->FontLoaderData;
    */

    public native void setFontLoaderData(long address); /*
        THIS->FontLoaderData = (void*)(uintptr_t)address;
    */

    public void setFontLoader(final ImFontLoader loader) {
        requireOwned();
        nSetFontLoader(loader == null ? 0 : loader.ptr);
    }

    private native void nSetFontLoader(long address); /*
        auto* next = (const ImFontLoader*)(uintptr_t)address;
        Jni::RetainFontLoader(next);
        Jni::ReleaseFontLoader(THIS->FontLoader);
        THIS->FontLoader = next;
    */

    public native String getName(); /*
        return env->NewStringUTF(THIS->Name);
    */

    @Override
    protected native void delete(); /*
        delete static_cast<Jni::FontConfig*>(THIS);
    */

    /*JNI
        #undef THIS
     */
}

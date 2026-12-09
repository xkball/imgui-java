package imgui;

import imgui.binding.ImGuiOwnedStruct;

import java.nio.ByteBuffer;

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
    public boolean getFontDataOwnedByAtlas() {
        return nGetFontDataOwnedByAtlas();
    }

    /**
     * TTF/OTF data ownership taken by the container ImFontAtlas (will delete memory itself).
     */
    public void setFontDataOwnedByAtlas(final boolean value) {
        nSetFontDataOwnedByAtlas(value);
    }

    private native boolean nGetFontDataOwnedByAtlas(); /*
        return THIS->FontDataOwnedByAtlas;
    */

    private native void nSetFontDataOwnedByAtlas(boolean value); /*
        THIS->FontDataOwnedByAtlas = value;
    */

    /**
     * Index of font within TTF/OTF file
     */
    public int getFontNo() {
        return nGetFontNo();
    }

    /**
     * Index of font within TTF/OTF file
     */
    public void setFontNo(final int value) {
        nSetFontNo(value);
    }

    private native int nGetFontNo(); /*
        return THIS->FontNo;
    */

    private native void nSetFontNo(int value); /*
        THIS->FontNo = value;
    */

    /**
     * Size in pixels for rasterizer (more or less maps to the resulting font height).
     */
    public float getSizePixels() {
        return nGetSizePixels();
    }

    /**
     * Size in pixels for rasterizer (more or less maps to the resulting font height).
     */
    public void setSizePixels(final float value) {
        nSetSizePixels(value);
    }

    private native float nGetSizePixels(); /*
        return THIS->SizePixels;
    */

    private native void nSetSizePixels(float value); /*
        THIS->SizePixels = value;
    */

    /**
     * Rasterize at higher quality for sub-pixel positioning.
     * Note the difference between 2 and 3 is minimal so you can reduce this to 2 to save memory.
     * Read https://github.com/nothings/stb/blob/master/tests/oversample/README.md for details.
     */
    public int getOversampleH() {
        return nGetOversampleH();
    }

    /**
     * Rasterize at higher quality for sub-pixel positioning.
     * Note the difference between 2 and 3 is minimal so you can reduce this to 2 to save memory.
     * Read https://github.com/nothings/stb/blob/master/tests/oversample/README.md for details.
     */
    public void setOversampleH(final int value) {
        nSetOversampleH(value);
    }

    private native int nGetOversampleH(); /*
        return THIS->OversampleH;
    */

    private native void nSetOversampleH(int value); /*
        THIS->OversampleH = value;
    */

    /**
     * Rasterize at higher quality for sub-pixel positioning.
     * This is not really useful as we don't use sub-pixel positions on the Y axis.
     */
    public int getOversampleV() {
        return nGetOversampleV();
    }

    /**
     * Rasterize at higher quality for sub-pixel positioning.
     * This is not really useful as we don't use sub-pixel positions on the Y axis.
     */
    public void setOversampleV(final int value) {
        nSetOversampleV(value);
    }

    private native int nGetOversampleV(); /*
        return THIS->OversampleV;
    */

    private native void nSetOversampleV(int value); /*
        THIS->OversampleV = value;
    */

    /**
     * Align every glyph to pixel boundary. Useful e.g. if you are merging a non-pixel aligned font with the default font.
     * If enabled, you can set OversampleH/V to 1.
     */
    public boolean getPixelSnapH() {
        return nGetPixelSnapH();
    }

    /**
     * Align every glyph to pixel boundary. Useful e.g. if you are merging a non-pixel aligned font with the default font.
     * If enabled, you can set OversampleH/V to 1.
     */
    public void setPixelSnapH(final boolean value) {
        nSetPixelSnapH(value);
    }

    private native boolean nGetPixelSnapH(); /*
        return THIS->PixelSnapH;
    */

    private native void nSetPixelSnapH(boolean value); /*
        THIS->PixelSnapH = value;
    */

    /**
     * Extra spacing (in pixels) between glyphs (added to glyph AdvanceX). Since imgui 1.92 this is a
     * scalar X-only value; the previous {@code GlyphExtraSpacing} ImVec2 was removed as largely obsolete.
     */
    public float getGlyphExtraAdvanceX() {
        return nGetGlyphExtraAdvanceX();
    }

    /**
     * Extra spacing (in pixels) between glyphs (added to glyph AdvanceX). Since imgui 1.92 this is a
     * scalar X-only value; the previous {@code GlyphExtraSpacing} ImVec2 was removed as largely obsolete.
     */
    public void setGlyphExtraAdvanceX(final float value) {
        nSetGlyphExtraAdvanceX(value);
    }

    private native float nGetGlyphExtraAdvanceX(); /*
        return THIS->GlyphExtraAdvanceX;
    */

    private native void nSetGlyphExtraAdvanceX(float value); /*
        THIS->GlyphExtraAdvanceX = value;
    */

    /**
     * Offset all glyphs from this font input.
     */
    public ImVec2 getGlyphOffset() {
        final ImVec2 dst = new ImVec2();
        nGetGlyphOffset(dst);
        return dst;
    }

    /**
     * Offset all glyphs from this font input.
     */
    public float getGlyphOffsetX() {
        return nGetGlyphOffsetX();
    }

    /**
     * Offset all glyphs from this font input.
     */
    public float getGlyphOffsetY() {
        return nGetGlyphOffsetY();
    }

    /**
     * Offset all glyphs from this font input.
     */
    public void getGlyphOffset(final ImVec2 dst) {
        nGetGlyphOffset(dst);
    }

    /**
     * Offset all glyphs from this font input.
     */
    public void setGlyphOffset(final ImVec2 value) {
        nSetGlyphOffset(value.x, value.y);
    }

    /**
     * Offset all glyphs from this font input.
     */
    public void setGlyphOffset(final float valueX, final float valueY) {
        nSetGlyphOffset(valueX, valueY);
    }

    private native void nGetGlyphOffset(ImVec2 dst); /*
        Jni::ImVec2Cpy(env, THIS->GlyphOffset, dst);
    */

    private native float nGetGlyphOffsetX(); /*
        return THIS->GlyphOffset.x;
    */

    private native float nGetGlyphOffsetY(); /*
        return THIS->GlyphOffset.y;
    */

    private native void nSetGlyphOffset(float valueX, float valueY); /*MANUAL
        ImVec2 value = ImVec2(valueX, valueY);
        THIS->GlyphOffset = value;
    */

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
    public float getGlyphMinAdvanceX() {
        return nGetGlyphMinAdvanceX();
    }

    /**
     * Minimum AdvanceX for glyphs, set Min to align font icons, set both Min/Max to enforce mono-space font
     */
    public void setGlyphMinAdvanceX(final float value) {
        nSetGlyphMinAdvanceX(value);
    }

    private native float nGetGlyphMinAdvanceX(); /*
        return THIS->GlyphMinAdvanceX;
    */

    private native void nSetGlyphMinAdvanceX(float value); /*
        THIS->GlyphMinAdvanceX = value;
    */

    /**
     * Maximum AdvanceX for glyphs
     */
    public float getGlyphMaxAdvanceX() {
        return nGetGlyphMaxAdvanceX();
    }

    /**
     * Maximum AdvanceX for glyphs
     */
    public void setGlyphMaxAdvanceX(final float value) {
        nSetGlyphMaxAdvanceX(value);
    }

    private native float nGetGlyphMaxAdvanceX(); /*
        return THIS->GlyphMaxAdvanceX;
    */

    private native void nSetGlyphMaxAdvanceX(float value); /*
        THIS->GlyphMaxAdvanceX = value;
    */

    /**
     * Merge into previous ImFont, so you can combine multiple inputs font into one ImFont (e.g. ASCII font + icons + Japanese glyphs).
     * You may want to use GlyphOffset.y when merge font of different heights.
     */
    public boolean getMergeMode() {
        return nGetMergeMode();
    }

    /**
     * Merge into previous ImFont, so you can combine multiple inputs font into one ImFont (e.g. ASCII font + icons + Japanese glyphs).
     * You may want to use GlyphOffset.y when merge font of different heights.
     */
    public void setMergeMode(final boolean value) {
        nSetMergeMode(value);
    }

    private native boolean nGetMergeMode(); /*
        return THIS->MergeMode;
    */

    private native void nSetMergeMode(boolean value); /*
        THIS->MergeMode = value;
    */

    /**
     * Settings for custom font loader. THIS IS LOADER IMPLEMENTATION DEPENDENT. Leave as zero if unsure.
     * (Renamed from {@code FontBuilderFlags} in imgui 1.92.)
     */
    public int getFontLoaderFlags() {
        return nGetFontLoaderFlags();
    }

    /**
     * Settings for custom font loader. THIS IS LOADER IMPLEMENTATION DEPENDENT. Leave as zero if unsure.
     * (Renamed from {@code FontBuilderFlags} in imgui 1.92.)
     */
    public void setFontLoaderFlags(final int value) {
        nSetFontLoaderFlags(value);
    }

    /**
     * Settings for custom font loader. THIS IS LOADER IMPLEMENTATION DEPENDENT. Leave as zero if unsure.
     * (Renamed from {@code FontBuilderFlags} in imgui 1.92.)
     */
    public void addFontLoaderFlags(final int flags) {
        setFontLoaderFlags(getFontLoaderFlags() | flags);
    }

    /**
     * Settings for custom font loader. THIS IS LOADER IMPLEMENTATION DEPENDENT. Leave as zero if unsure.
     * (Renamed from {@code FontBuilderFlags} in imgui 1.92.)
     */
    public void removeFontLoaderFlags(final int flags) {
        setFontLoaderFlags(getFontLoaderFlags() & ~(flags));
    }

    /**
     * Settings for custom font loader. THIS IS LOADER IMPLEMENTATION DEPENDENT. Leave as zero if unsure.
     * (Renamed from {@code FontBuilderFlags} in imgui 1.92.)
     */
    public boolean hasFontLoaderFlags(final int flags) {
        return (getFontLoaderFlags() & flags) != 0;
    }

    private native int nGetFontLoaderFlags(); /*
        return THIS->FontLoaderFlags;
    */

    private native void nSetFontLoaderFlags(int value); /*
        THIS->FontLoaderFlags = value;
    */

    /**
     * Brighten ({@code >}1.0f) or darken ({@code <}1.0f) font output. Brightening small fonts may be a good workaround to make them more readable.
     */
    public float getRasterizerMultiply() {
        return nGetRasterizerMultiply();
    }

    /**
     * Brighten ({@code >}1.0f) or darken ({@code <}1.0f) font output. Brightening small fonts may be a good workaround to make them more readable.
     */
    public void setRasterizerMultiply(final float value) {
        nSetRasterizerMultiply(value);
    }

    private native float nGetRasterizerMultiply(); /*
        return THIS->RasterizerMultiply;
    */

    private native void nSetRasterizerMultiply(float value); /*
        THIS->RasterizerMultiply = value;
    */

    /**
     * DPI scale for rasterization, not altering other font metrics: make it easy to swap between e.g. a 100% and a 400% fonts for a zooming display. IMPORTANT: If you increase this it is expected that you increase font scale accordingly, otherwise quality may look lowered.
     */
    public float getRasterizerDensity() {
        return nGetRasterizerDensity();
    }

    /**
     * DPI scale for rasterization, not altering other font metrics: make it easy to swap between e.g. a 100% and a 400% fonts for a zooming display. IMPORTANT: If you increase this it is expected that you increase font scale accordingly, otherwise quality may look lowered.
     */
    public void setRasterizerDensity(final float value) {
        nSetRasterizerDensity(value);
    }

    private native float nGetRasterizerDensity(); /*
        return THIS->RasterizerDensity;
    */

    private native void nSetRasterizerDensity(float value); /*
        THIS->RasterizerDensity = value;
    */

    /**
     * Explicitly specify unicode codepoint of ellipsis character. When fonts are being merged first specified ellipsis will be used.
     */
    public short getEllipsisChar() {
        return nGetEllipsisChar();
    }

    /**
     * Explicitly specify unicode codepoint of ellipsis character. When fonts are being merged first specified ellipsis will be used.
     */
    public void setEllipsisChar(final short value) {
        nSetEllipsisChar(value);
    }

    private native short nGetEllipsisChar(); /*
        return THIS->EllipsisChar;
    */

    private native void nSetEllipsisChar(short value); /*
        THIS->EllipsisChar = value;
    */

    // [Internal]

    /**
     * Name (strictly to ease debugging)
     */
    public native void setName(String name); /*
        ImStrncpy(THIS->Name, name, IM_ARRAYSIZE(THIS->Name));
    */

    public ImFont getDstFont() {
        return new ImFont(nGetDstFont());
    }

    private native long nGetDstFont(); /*
        return (uintptr_t)THIS->DstFont;
    */

    public void setDstFont(final ImFont font) {
        nSetDstFont(font == null ? 0 : font.ptr);
    }

    private native void nSetDstFont(long font); /*
        THIS->DstFont = (ImFont*)(uintptr_t)font;
    */

    public float getExtraSizeScale() {
        return nGetExtraSizeScale();
    }

    public void setExtraSizeScale(final float value) {
        nSetExtraSizeScale(value);
    }

    private native float nGetExtraSizeScale(); /*
        return THIS->ExtraSizeScale;
    */

    private native void nSetExtraSizeScale(float value); /*
        THIS->ExtraSizeScale = value;
    */

    public int getFlags() {
        return nGetFlags();
    }

    public void setFlags(final int value) {
        nSetFlags(value);
    }

    private native int nGetFlags(); /*
        return THIS->Flags;
    */

    private native void nSetFlags(int value); /*
        THIS->Flags = value;
    */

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

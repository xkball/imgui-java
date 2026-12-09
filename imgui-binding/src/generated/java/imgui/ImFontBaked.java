package imgui;

import imgui.binding.ImGuiOwnedStruct;
import imgui.binding.ImVectorView;

public final class ImFontBaked extends ImGuiOwnedStruct {
    public ImFontBaked() {
    }

    public ImFontBaked(final long ptr) {
        super(ptr);
    }

    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
        #define THIS ((ImFontBaked*)STRUCT_PTR)
    */

    @Override
    protected native long create(); /*
        return (uintptr_t)new ImFontBaked();
    */

    @Override
    protected native void delete(); /*
        delete THIS;
    */

    public float getFallbackAdvanceX() {
        return nGetFallbackAdvanceX();
    }

    private native float nGetFallbackAdvanceX(); /*
        return THIS->FallbackAdvanceX;
    */

    public float getSize() {
        return nGetSize();
    }

    private native float nGetSize(); /*
        return THIS->Size;
    */

    public float getRasterizerDensity() {
        return nGetRasterizerDensity();
    }

    private native float nGetRasterizerDensity(); /*
        return THIS->RasterizerDensity;
    */

    public float getAscent() {
        return nGetAscent();
    }

    public void setAscent(final float value) {
        nSetAscent(value);
    }

    private native float nGetAscent(); /*
        return THIS->Ascent;
    */

    private native void nSetAscent(float value); /*
        THIS->Ascent = value;
    */

    public float getDescent() {
        return nGetDescent();
    }

    public void setDescent(final float value) {
        nSetDescent(value);
    }

    private native float nGetDescent(); /*
        return THIS->Descent;
    */

    private native void nSetDescent(float value); /*
        THIS->Descent = value;
    */

    public int getMetricsTotalSurface() {
        return nGetMetricsTotalSurface();
    }

    private native int nGetMetricsTotalSurface(); /*
        return THIS->MetricsTotalSurface;
    */

    public int getLastUsedFrame() {
        return nGetLastUsedFrame();
    }

    private native int nGetLastUsedFrame(); /*
        return THIS->LastUsedFrame;
    */

    public int getFallbackGlyphIndex() {
        return nGetFallbackGlyphIndex();
    }

    private native int nGetFallbackGlyphIndex(); /*
        return THIS->FallbackGlyphIndex;
    */

    public int getBakedId() {
        return nGetBakedId();
    }

    private native int nGetBakedId(); /*
        return THIS->BakedId;
    */

    public boolean getWantDestroy() {
        return nGetWantDestroy();
    }

    private native boolean nGetWantDestroy(); /*
        return THIS->WantDestroy;
    */

    public boolean getLoadNoFallback() {
        return nGetLoadNoFallback();
    }

    public void setLoadNoFallback(final boolean value) {
        nSetLoadNoFallback(value);
    }

    private native boolean nGetLoadNoFallback(); /*
        return THIS->LoadNoFallback;
    */

    private native void nSetLoadNoFallback(boolean value); /*
        THIS->LoadNoFallback = value;
    */

    public boolean getLoadNoRenderOnLayout() {
        return nGetLoadNoRenderOnLayout();
    }

    public void setLoadNoRenderOnLayout(final boolean value) {
        nSetLoadNoRenderOnLayout(value);
    }

    private native boolean nGetLoadNoRenderOnLayout(); /*
        return THIS->LoadNoRenderOnLayout;
    */

    private native void nSetLoadNoRenderOnLayout(boolean value); /*
        THIS->LoadNoRenderOnLayout = value;
    */

    public ImFont getOwnerFont() {
        return new ImFont(nGetOwnerFont());
    }

    private native long nGetOwnerFont(); /*
        return (uintptr_t)(THIS->OwnerFont);
    */

    public native long getFontLoaderDatas(); /*
        return (uintptr_t)THIS->FontLoaderDatas;
    */

    public native int getIndexAdvanceXSize(); /*
        return THIS->IndexAdvanceX.Size;
    */

    public native float getIndexAdvanceX(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->IndexAdvanceX.Size)) return 0;
        return THIS->IndexAdvanceX[index];
    */

    public native int getIndexLookupSize(); /*
        return THIS->IndexLookup.Size;
    */

    public native int getIndexLookup(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->IndexLookup.Size)) return 0;
        return THIS->IndexLookup[index];
    */

    public native int getGlyphsSize(); /*
        return THIS->Glyphs.Size;
    */

    public ImFontGlyph getGlyph(int index) {
        return new ImFontGlyph(nGetGlyph(index));
    }

    private native long nGetGlyph(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->Glyphs.Size)) return 0;
        return (uintptr_t)(&THIS->Glyphs[index]);
    */

    public void clearOutputData() {
        nClearOutputData();
    }

    private native void nClearOutputData(); /*
        THIS->ClearOutputData();
    */

    public ImFontGlyph findGlyph(final int codepoint) {
        return new ImFontGlyph(nFindGlyph(codepoint));
    }

    private native long nFindGlyph(int codepoint); /*
        return (uintptr_t)THIS->FindGlyph(codepoint);
    */

    public float getCharAdvance(final int codepoint) {
        return nGetCharAdvance(codepoint);
    }

    private native float nGetCharAdvance(int codepoint); /*
        return THIS->GetCharAdvance(codepoint);
    */

    public boolean isGlyphLoaded(final int codepoint) {
        return nIsGlyphLoaded(codepoint);
    }

    private native boolean nIsGlyphLoaded(int codepoint); /*
        return THIS->IsGlyphLoaded(codepoint);
    */

    public ImFontGlyph findGlyphNoFallback(final int codepoint) {
        return new ImFontGlyph(nFindGlyphNoFallback(codepoint));
    }

    private native long nFindGlyphNoFallback(int codepoint); /*
        return (uintptr_t)THIS->FindGlyphNoFallback(codepoint);
    */

    public ImVectorView<Float> getIndexAdvanceX() {
        return new ImVectorView<>(this::getIndexAdvanceXSize, this::getIndexAdvanceX);
    }

    public ImVectorView<Integer> getIndexLookup() {
        return new ImVectorView<>(this::getIndexLookupSize, this::getIndexLookup);
    }

    public ImVectorView<ImFontGlyph> getGlyphs() {
        return new ImVectorView<>(this::getGlyphsSize, this::getGlyph);
    }

    /*JNI
        #undef THIS
    */
}

package imgui;

import imgui.binding.ImGuiOwnedStruct;
import imgui.binding.ImVectorView;
import imgui.binding.annotation.BindingField;
import imgui.binding.annotation.BindingMethod;
import imgui.binding.annotation.BindingSource;

@BindingSource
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

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public float FallbackAdvanceX;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public float Size;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public float RasterizerDensity;

    @BindingField
    public float Ascent;

    @BindingField
    public float Descent;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int MetricsTotalSurface;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int LastUsedFrame;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int FallbackGlyphIndex;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int BakedId;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public boolean WantDestroy;

    @BindingField
    public boolean LoadNoFallback;

    @BindingField
    public boolean LoadNoRenderOnLayout;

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

    @BindingMethod
    public native void ClearOutputData();

    @BindingMethod
    public native ImFontGlyph FindGlyph(int codepoint);

    @BindingMethod
    public native float GetCharAdvance(int codepoint);

    @BindingMethod
    public native boolean IsGlyphLoaded(int codepoint);

    @BindingMethod
    public native ImFontGlyph FindGlyphNoFallback(int codepoint);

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

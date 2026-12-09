package imgui.internal;

import imgui.ImFont;
import imgui.ImFontAtlas;
import imgui.ImVec2;
import imgui.ImVec4;
import imgui.binding.ImGuiStruct;
import imgui.binding.annotation.BindingField;
import imgui.binding.annotation.BindingSource;

@BindingSource
public final class ImDrawListSharedData extends ImGuiStruct {
    public ImDrawListSharedData(final long ptr) {
        super(ptr);
    }

    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
        #define THIS ((ImDrawListSharedData*)STRUCT_PTR)
    */

    public ImFont getFont() {
        return new ImFont(nGetFont());
    }

    private native long nGetFont(); /*
        return (uintptr_t)(THIS->Font);
    */

    public ImFontAtlas getFontAtlas() {
        return new ImFontAtlas(nGetFontAtlas());
    }

    private native long nGetFontAtlas(); /*
        return (uintptr_t)(THIS->FontAtlas);
    */

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public float FontScale;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public float FontSize;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public ImVec2 TexUvWhitePixel;

    public native int getTexUvLinesSize(); /*
        return THIS->TexUvLines ? IM_DRAWLIST_TEX_LINES_WIDTH_MAX + 1 : 0;
    */

    public void getTexUvLine(final int index, final ImVec4 out) {
        nGetTexUvLine(index, out);
    }

    private native void nGetTexUvLine(int index, ImVec4 out); /*
        if (!Jni::CheckIndex(env, index, THIS->TexUvLines ? IM_DRAWLIST_TEX_LINES_WIDTH_MAX + 1 : 0)) return;
        Jni::ImVec4Cpy(env, THIS->TexUvLines[index], out);
    */

    /*JNI
        #undef THIS
    */
}

package imgui;

import imgui.binding.ImGuiOwnedStruct;
import imgui.binding.annotation.BindingField;
import imgui.binding.annotation.BindingSource;

@BindingSource
public final class ImFontAtlasRect extends ImGuiOwnedStruct {
    public ImFontAtlasRect() {
    }

    public ImFontAtlasRect(final long ptr) {
        super(ptr);
    }

    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
        #define THIS ((ImFontAtlasRect*)STRUCT_PTR)
    */

    @Override
    protected native long create(); /*
        return (uintptr_t)new ImFontAtlasRect();
    */

    @Override
    protected native void delete(); /*
        delete THIS;
    */

    @BindingField(callName = "x")
    public int X;

    @BindingField(callName = "y")
    public int Y;

    @BindingField(callName = "w")
    public int W;

    @BindingField(callName = "h")
    public int H;

    @BindingField(callName = "uv0")
    public ImVec2 Uv0;

    @BindingField(callName = "uv1")
    public ImVec2 Uv1;

    public static final int INVALID = -1;

    /*JNI
        #undef THIS
    */
}

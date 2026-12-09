package imgui;

import imgui.binding.ImGuiOwnedStruct;
import imgui.binding.annotation.BindingField;
import imgui.binding.annotation.BindingSource;

@BindingSource
public final class ImTextureRect extends ImGuiOwnedStruct {
    public ImTextureRect() {
    }

    public ImTextureRect(final long ptr) {
        super(ptr);
    }

    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
        #define THIS ((ImTextureRect*)STRUCT_PTR)
    */

    @Override
    protected native long create(); /*
        return (uintptr_t)new ImTextureRect();
    */

    @Override
    protected native void delete(); /*
        delete THIS;
    */

    @BindingField(callName = "x")
    public int X;

    @BindingField(callName = "y")
    public int Y;

    public native int getW(); /*
        return THIS->w;
    */

    public native void setW(int value); /*
        THIS->w = (unsigned short)value;
    */

    public native int getH(); /*
        return THIS->h;
    */

    public native void setH(int value); /*
        THIS->h = (unsigned short)value;
    */

    /*JNI
        #undef THIS
    */
}

package imgui;

import imgui.binding.ImGuiOwnedStruct;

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

    public int getX() {
        return nGetX();
    }

    public void setX(final int value) {
        nSetX(value);
    }

    private native int nGetX(); /*
        return THIS->x;
    */

    private native void nSetX(int value); /*
        THIS->x = value;
    */

    public int getY() {
        return nGetY();
    }

    public void setY(final int value) {
        nSetY(value);
    }

    private native int nGetY(); /*
        return THIS->y;
    */

    private native void nSetY(int value); /*
        THIS->y = value;
    */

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

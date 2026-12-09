package imgui;

import imgui.binding.ImGuiOwnedStruct;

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

    public int getW() {
        return nGetW();
    }

    public void setW(final int value) {
        nSetW(value);
    }

    private native int nGetW(); /*
        return THIS->w;
    */

    private native void nSetW(int value); /*
        THIS->w = value;
    */

    public int getH() {
        return nGetH();
    }

    public void setH(final int value) {
        nSetH(value);
    }

    private native int nGetH(); /*
        return THIS->h;
    */

    private native void nSetH(int value); /*
        THIS->h = value;
    */

    public ImVec2 getUv0() {
        final ImVec2 dst = new ImVec2();
        nGetUv0(dst);
        return dst;
    }

    public float getUv0X() {
        return nGetUv0X();
    }

    public float getUv0Y() {
        return nGetUv0Y();
    }

    public void getUv0(final ImVec2 dst) {
        nGetUv0(dst);
    }

    public void setUv0(final ImVec2 value) {
        nSetUv0(value.x, value.y);
    }

    public void setUv0(final float valueX, final float valueY) {
        nSetUv0(valueX, valueY);
    }

    private native void nGetUv0(ImVec2 dst); /*
        Jni::ImVec2Cpy(env, THIS->uv0, dst);
    */

    private native float nGetUv0X(); /*
        return THIS->uv0.x;
    */

    private native float nGetUv0Y(); /*
        return THIS->uv0.y;
    */

    private native void nSetUv0(float valueX, float valueY); /*MANUAL
        ImVec2 value = ImVec2(valueX, valueY);
        THIS->uv0 = value;
    */

    public ImVec2 getUv1() {
        final ImVec2 dst = new ImVec2();
        nGetUv1(dst);
        return dst;
    }

    public float getUv1X() {
        return nGetUv1X();
    }

    public float getUv1Y() {
        return nGetUv1Y();
    }

    public void getUv1(final ImVec2 dst) {
        nGetUv1(dst);
    }

    public void setUv1(final ImVec2 value) {
        nSetUv1(value.x, value.y);
    }

    public void setUv1(final float valueX, final float valueY) {
        nSetUv1(valueX, valueY);
    }

    private native void nGetUv1(ImVec2 dst); /*
        Jni::ImVec2Cpy(env, THIS->uv1, dst);
    */

    private native float nGetUv1X(); /*
        return THIS->uv1.x;
    */

    private native float nGetUv1Y(); /*
        return THIS->uv1.y;
    */

    private native void nSetUv1(float valueX, float valueY); /*MANUAL
        ImVec2 value = ImVec2(valueX, valueY);
        THIS->uv1 = value;
    */

    public static final int INVALID = -1;

    /*JNI
        #undef THIS
    */
}

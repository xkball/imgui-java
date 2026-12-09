package imgui;

import imgui.binding.ImGuiStruct;

public final class ImDrawCmdHeader extends ImGuiStruct {
    public ImDrawCmdHeader(final long ptr) {
        super(ptr);
    }

    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
        #define THIS ((ImDrawCmdHeader*)STRUCT_PTR)
    */

    public native ImTextureRef getTexRef(); /*
        return Jni::NewTextureRef(env, THIS->TexRef);
    */

    public ImVec4 getClipRect() {
        final ImVec4 dst = new ImVec4();
        nGetClipRect(dst);
        return dst;
    }

    public float getClipRectX() {
        return nGetClipRectX();
    }

    public float getClipRectY() {
        return nGetClipRectY();
    }

    public float getClipRectZ() {
        return nGetClipRectZ();
    }

    public float getClipRectW() {
        return nGetClipRectW();
    }

    public void getClipRect(final ImVec4 dst) {
        nGetClipRect(dst);
    }

    private native void nGetClipRect(ImVec4 dst); /*
        Jni::ImVec4Cpy(env, THIS->ClipRect, dst);
    */

    private native float nGetClipRectX(); /*
        return THIS->ClipRect.x;
    */

    private native float nGetClipRectY(); /*
        return THIS->ClipRect.y;
    */

    private native float nGetClipRectZ(); /*
        return THIS->ClipRect.z;
    */

    private native float nGetClipRectW(); /*
        return THIS->ClipRect.w;
    */

    public int getVtxOffset() {
        return nGetVtxOffset();
    }

    private native int nGetVtxOffset(); /*
        return THIS->VtxOffset;
    */

    public native long getTexID(); /*
        return (jlong)THIS->TexRef.GetTexID();
    */

    /*JNI
        #undef THIS
    */
}

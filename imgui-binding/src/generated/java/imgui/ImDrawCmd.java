package imgui;

import imgui.binding.ImGuiStruct;

public final class ImDrawCmd extends ImGuiStruct {
    public ImDrawCmd(final long ptr) {
        super(ptr);
    }

    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
        #define THIS ((ImDrawCmd*)STRUCT_PTR)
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

    public int getIdxOffset() {
        return nGetIdxOffset();
    }

    private native int nGetIdxOffset(); /*
        return THIS->IdxOffset;
    */

    public int getElemCount() {
        return nGetElemCount();
    }

    private native int nGetElemCount(); /*
        return THIS->ElemCount;
    */

    public int getUserCallbackDataSize() {
        return nGetUserCallbackDataSize();
    }

    private native int nGetUserCallbackDataSize(); /*
        return THIS->UserCallbackDataSize;
    */

    public int getUserCallbackDataOffset() {
        return nGetUserCallbackDataOffset();
    }

    private native int nGetUserCallbackDataOffset(); /*
        return THIS->UserCallbackDataOffset;
    */

    public native long getUserCallback(); /*
        return (uintptr_t)THIS->UserCallback;
    */

    public native long getUserCallbackData(); /*
        return (uintptr_t)THIS->UserCallbackData;
    */

    public long getTexID() {
        return nGetTexID();
    }

    private native long nGetTexID(); /*
        return THIS->GetTexID();
    */

    public native boolean isResetRenderState(); /*
        return THIS->UserCallback == ImDrawCallback_ResetRenderState;
    */

    public void invokeUserCallback(final ImDrawList parentList) {
        nInvokeUserCallback(parentList.ptr);
    }

    private native void nInvokeUserCallback(long parentList); /*
        ImDrawCmd* cmd = THIS;
        if (cmd->UserCallback && cmd->UserCallback != ImDrawCallback_ResetRenderState)
            cmd->UserCallback((ImDrawList*)(uintptr_t)parentList, cmd);
    */

    /*JNI
        #undef THIS
    */
}

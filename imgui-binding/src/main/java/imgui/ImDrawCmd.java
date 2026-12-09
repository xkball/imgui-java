package imgui;

import imgui.binding.ImGuiStruct;
import imgui.binding.annotation.BindingField;
import imgui.binding.annotation.BindingMethod;
import imgui.binding.annotation.BindingSource;

@BindingSource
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

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public ImVec4 ClipRect;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int VtxOffset;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int IdxOffset;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int ElemCount;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int UserCallbackDataSize;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int UserCallbackDataOffset;

    public native long getUserCallback(); /*
        return (uintptr_t)THIS->UserCallback;
    */

    public native long getUserCallbackData(); /*
        return (uintptr_t)THIS->UserCallbackData;
    */

    @BindingMethod
    public native long GetTexID();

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

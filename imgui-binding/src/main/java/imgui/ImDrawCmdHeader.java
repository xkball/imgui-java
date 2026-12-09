package imgui;

import imgui.binding.ImGuiStruct;
import imgui.binding.annotation.BindingField;
import imgui.binding.annotation.BindingSource;

@BindingSource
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

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public ImVec4 ClipRect;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int VtxOffset;

    public native long getTexID(); /*
        return (jlong)THIS->TexRef.GetTexID();
    */

    /*JNI
        #undef THIS
    */
}

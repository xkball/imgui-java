package imgui.internal;

import imgui.ImFont;
import imgui.binding.ImGuiStruct;
import imgui.binding.annotation.BindingField;
import imgui.binding.annotation.BindingSource;

@BindingSource
public final class ImFontStackData extends ImGuiStruct {
    public ImFontStackData(final long ptr) {
        super(ptr);
    }

    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
        #define THIS ((ImFontStackData*)STRUCT_PTR)
    */

    public ImFont getFont() {
        return new ImFont(nGetFont());
    }

    private native long nGetFont(); /*
        return (uintptr_t)(THIS->Font);
    */

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public float FontSizeBeforeScaling;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public float FontSizeAfterScaling;

    /*JNI
        #undef THIS
    */
}

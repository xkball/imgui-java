package imgui.internal;

import imgui.ImFont;
import imgui.binding.ImGuiStruct;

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

    public float getFontSizeBeforeScaling() {
        return nGetFontSizeBeforeScaling();
    }

    private native float nGetFontSizeBeforeScaling(); /*
        return THIS->FontSizeBeforeScaling;
    */

    public float getFontSizeAfterScaling() {
        return nGetFontSizeAfterScaling();
    }

    private native float nGetFontSizeAfterScaling(); /*
        return THIS->FontSizeAfterScaling;
    */

    /*JNI
        #undef THIS
    */
}

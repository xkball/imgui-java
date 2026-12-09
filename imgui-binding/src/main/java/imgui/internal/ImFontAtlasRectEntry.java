package imgui.internal;

import imgui.binding.ImGuiOwnedStruct;
import imgui.binding.annotation.BindingField;
import imgui.binding.annotation.BindingSource;

@BindingSource
public final class ImFontAtlasRectEntry extends ImGuiOwnedStruct {
    public ImFontAtlasRectEntry() {
    }

    public ImFontAtlasRectEntry(final long ptr) {
        super(ptr);
    }

    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
        #define THIS ((ImFontAtlasRectEntry*)STRUCT_PTR)
    */

    @Override
    protected native long create(); /*
        return (uintptr_t)new ImFontAtlasRectEntry();
    */

    @Override
    protected native void delete(); /*
        delete THIS;
    */

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int TargetIndex;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int Generation;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int IsUsed;

    /*JNI
        #undef THIS
    */
}

package imgui.internal;

import imgui.binding.ImGuiOwnedStruct;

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

    public int getTargetIndex() {
        return nGetTargetIndex();
    }

    private native int nGetTargetIndex(); /*
        return THIS->TargetIndex;
    */

    public int getGeneration() {
        return nGetGeneration();
    }

    private native int nGetGeneration(); /*
        return THIS->Generation;
    */

    public int getIsUsed() {
        return nGetIsUsed();
    }

    private native int nGetIsUsed(); /*
        return THIS->IsUsed;
    */

    /*JNI
        #undef THIS
    */
}

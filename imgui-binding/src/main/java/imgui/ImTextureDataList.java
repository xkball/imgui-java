package imgui;

import imgui.binding.ImGuiStruct;
import imgui.binding.annotation.BindingSource;

import java.util.Iterator;
import java.util.NoSuchElementException;

@BindingSource
public final class ImTextureDataList extends ImGuiStruct implements Iterable<ImTextureData> {
    public ImTextureDataList(final long ptr) {
        super(ptr);
    }

    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
        #define THIS ((ImVector<ImTextureData*>*)STRUCT_PTR)
    */

    public native int size(); /*
        return THIS->Size;
    */

    public ImTextureData get(int index) {
        return new ImTextureData(nGet(index));
    }

    private native long nGet(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->Size)) return 0;
        return (uintptr_t)((*THIS)[index]);
    */

    @Override
    public Iterator<ImTextureData> iterator() {
        return new Iterator<ImTextureData>() {
            private int index;

            @Override
            public boolean hasNext() {
                return this.index < size();
            }

            @Override
            public ImTextureData next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return get(this.index++);
            }
        };
    }

    /*JNI
        #undef THIS
    */
}

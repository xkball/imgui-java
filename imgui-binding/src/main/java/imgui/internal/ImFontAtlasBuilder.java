package imgui.internal;

import imgui.ImFontBaked;
import imgui.ImGuiStorage;
import imgui.ImTextureRect;
import imgui.binding.ImGuiStruct;
import imgui.binding.ImVectorView;
import imgui.binding.annotation.BindingField;
import imgui.binding.annotation.BindingSource;

@BindingSource
public final class ImFontAtlasBuilder extends ImGuiStruct {
    public ImFontAtlasBuilder(final long ptr) {
        super(ptr);
    }

    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
        #define THIS ((ImFontAtlasBuilder*)STRUCT_PTR)
    */

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int RectsIndexFreeListStart;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int RectsPackedCount;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int RectsPackedSurface;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int RectsDiscardedCount;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int RectsDiscardedSurface;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int FrameCount;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int BakedDiscardedCount;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int PackIdMouseCursors;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int PackIdLinesTexData;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public boolean LockDisableResize;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public boolean PreloadedAllGlyphsRanges;

    public native int getRectSize(); /*
        return THIS->Rects.Size;
    */

    public ImTextureRect getRect(int index) {
        return new ImTextureRect(nGetRect(index));
    }

    private native long nGetRect(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->Rects.Size)) return 0;
        return (uintptr_t)(&THIS->Rects[index]);
    */

    public native int getRectsIndexSize(); /*
        return THIS->RectsIndex.Size;
    */

    public ImFontAtlasRectEntry getRectsIndex(int index) {
        return new ImFontAtlasRectEntry(nGetRectsIndex(index));
    }

    private native long nGetRectsIndex(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->RectsIndex.Size)) return 0;
        return (uintptr_t)(&THIS->RectsIndex[index]);
    */

    public native int getBakedPoolSize(); /*
        return THIS->BakedPool.Size;
    */

    public ImFontBaked getBakedPool(int index) {
        return new ImFontBaked(nGetBakedPool(index));
    }

    private native long nGetBakedPool(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->BakedPool.Size)) return 0;
        return (uintptr_t)(&THIS->BakedPool[index]);
    */

    public native int getTempBufferSize(); /*
        return THIS->TempBuffer.Size;
    */

    public native int getTempBuffer(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->TempBuffer.Size)) return 0;
        return THIS->TempBuffer[index];
    */

    public ImGuiStorage getBakedMap() {
        return new ImGuiStorage(nGetBakedMap());
    }

    private native long nGetBakedMap(); /*
        return (uintptr_t)(&THIS->BakedMap);
    */

    public native int getMaxRectSizeX(); /*
        return THIS->MaxRectSize.x;
    */

    public native int getMaxRectSizeY(); /*
        return THIS->MaxRectSize.y;
    */

    public native int getMaxRectBoundsX(); /*
        return THIS->MaxRectBounds.x;
    */

    public native int getMaxRectBoundsY(); /*
        return THIS->MaxRectBounds.y;
    */

    public ImVectorView<ImTextureRect> getRects() {
        return new ImVectorView<>(this::getRectSize, this::getRect);
    }

    public ImVectorView<ImFontAtlasRectEntry> getRectsIndex() {
        return new ImVectorView<>(this::getRectsIndexSize, this::getRectsIndex);
    }

    public ImVectorView<ImFontBaked> getBakedPool() {
        return new ImVectorView<>(this::getBakedPoolSize, this::getBakedPool);
    }

    public ImVectorView<Integer> getTempBuffer() {
        return new ImVectorView<>(this::getTempBufferSize, this::getTempBuffer);
    }

    /*JNI
        #undef THIS
    */
}

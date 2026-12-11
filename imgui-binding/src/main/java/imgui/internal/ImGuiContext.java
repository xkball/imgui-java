package imgui.internal;

import imgui.ImFont;
import imgui.ImFontAtlas;
import imgui.ImFontBaked;
import imgui.ImTextureData;
import imgui.ImVec2;
import imgui.binding.ImGuiStruct;
import imgui.binding.ImVectorView;
import imgui.binding.annotation.BindingField;
import imgui.binding.annotation.BindingSource;

@BindingSource
public class ImGuiContext extends ImGuiStruct {
    public ImGuiContext(final long ptr) {
        super(ptr);
        ImGui.init();
    }
    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
        #define THIS ((ImGuiContext*)STRUCT_PTR)
    */

    public native int getFontAtlasesSize(); /*
        return THIS->FontAtlases.Size;
    */

    public ImFontAtlas getFontAtlases(int index) {
        return new ImFontAtlas(nGetFontAtlases(index));
    }

    private native long nGetFontAtlases(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->FontAtlases.Size)) return 0;
        return (uintptr_t)(THIS->FontAtlases[index]);
    */

    public native int getFontStackSize(); /*
        return THIS->FontStack.Size;
    */

    public ImFontStackData getFontStack(int index) {
        return new ImFontStackData(nGetFontStack(index));
    }

    private native long nGetFontStack(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->FontStack.Size)) return 0;
        return (uintptr_t)(&THIS->FontStack[index]);
    */

    public native int getUserTexturesSize(); /*
        return THIS->UserTextures.Size;
    */

    public ImTextureData getUserTextures(int index) {
        return new ImTextureData(nGetUserTextures(index));
    }

    private native long nGetUserTextures(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->UserTextures.Size)) return 0;
        return (uintptr_t)(THIS->UserTextures[index]);
    */

    public ImFont getFont() {
        return new ImFont(nGetFont());
    }

    private native long nGetFont(); /*
        return (uintptr_t)(THIS->Font);
    */

    public ImFontBaked getFontBaked() {
        return new ImFontBaked(nGetFontBaked());
    }

    private native long nGetFontBaked(); /*
        return (uintptr_t)(THIS->FontBaked);
    */

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public float FontSize;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public float FontSizeBase;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public float FontBakedScale;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public float FontRasterizerDensity;

    @BindingField(callName = "PlatformImeData.WantVisible", accessors = BindingField.Accessor.GETTER)
    public boolean ImeWantVisible;

    @BindingField(callName = "PlatformImeData.ViewportId", accessors = BindingField.Accessor.GETTER)
    public int ImeViewportId;

    @BindingField(callName = "PlatformImeData.InputPos", accessors = BindingField.Accessor.GETTER)
    public ImVec2 ImeInputPos;

    @BindingField(callName = "PlatformImeData.InputLineHeight", accessors = BindingField.Accessor.GETTER)
    public float ImeInputLineHeight;

    public ImVectorView<ImFontAtlas> getFontAtlases() {
        return new ImVectorView<>(this::getFontAtlasesSize, this::getFontAtlases);
    }

    public ImVectorView<ImFontStackData> getFontStack() {
        return new ImVectorView<>(this::getFontStackSize, this::getFontStack);
    }

    public ImVectorView<ImTextureData> getUserTextures() {
        return new ImVectorView<>(this::getUserTexturesSize, this::getUserTextures);
    }

    /*JNI
        #undef THIS
    */

}

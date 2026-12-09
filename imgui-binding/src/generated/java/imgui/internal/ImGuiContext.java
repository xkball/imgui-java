package imgui.internal;

import imgui.ImFont;
import imgui.ImFontAtlas;
import imgui.ImFontBaked;
import imgui.ImTextureData;
import imgui.binding.ImGuiStruct;
import imgui.binding.ImVectorView;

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

    public float getFontSize() {
        return nGetFontSize();
    }

    private native float nGetFontSize(); /*
        return THIS->FontSize;
    */

    public float getFontSizeBase() {
        return nGetFontSizeBase();
    }

    private native float nGetFontSizeBase(); /*
        return THIS->FontSizeBase;
    */

    public float getFontBakedScale() {
        return nGetFontBakedScale();
    }

    private native float nGetFontBakedScale(); /*
        return THIS->FontBakedScale;
    */

    public float getFontRasterizerDensity() {
        return nGetFontRasterizerDensity();
    }

    private native float nGetFontRasterizerDensity(); /*
        return THIS->FontRasterizerDensity;
    */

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

package imgui.internal;

import imgui.ImFont;
import imgui.ImFontAtlas;
import imgui.ImFontBaked;
import imgui.ImTextureData;
import imgui.ImVec2;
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

    public boolean getImeWantVisible() {
        return nGetImeWantVisible();
    }

    private native boolean nGetImeWantVisible(); /*
        return THIS->PlatformImeData.WantVisible;
    */

    public int getImeViewportId() {
        return nGetImeViewportId();
    }

    private native int nGetImeViewportId(); /*
        return THIS->PlatformImeData.ViewportId;
    */

    public ImVec2 getImeInputPos() {
        final ImVec2 dst = new ImVec2();
        nGetImeInputPos(dst);
        return dst;
    }

    public float getImeInputPosX() {
        return nGetImeInputPosX();
    }

    public float getImeInputPosY() {
        return nGetImeInputPosY();
    }

    public void getImeInputPos(final ImVec2 dst) {
        nGetImeInputPos(dst);
    }

    private native void nGetImeInputPos(ImVec2 dst); /*
        Jni::ImVec2Cpy(env, THIS->PlatformImeData.InputPos, dst);
    */

    private native float nGetImeInputPosX(); /*
        return THIS->PlatformImeData.InputPos.x;
    */

    private native float nGetImeInputPosY(); /*
        return THIS->PlatformImeData.InputPos.y;
    */

    public float getImeInputLineHeight() {
        return nGetImeInputLineHeight();
    }

    private native float nGetImeInputLineHeight(); /*
        return THIS->PlatformImeData.InputLineHeight;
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

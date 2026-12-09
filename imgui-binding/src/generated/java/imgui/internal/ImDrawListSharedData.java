package imgui.internal;

import imgui.ImFont;
import imgui.ImFontAtlas;
import imgui.ImVec2;
import imgui.ImVec4;
import imgui.binding.ImGuiStruct;

public final class ImDrawListSharedData extends ImGuiStruct {
    public ImDrawListSharedData(final long ptr) {
        super(ptr);
    }

    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
        #define THIS ((ImDrawListSharedData*)STRUCT_PTR)
    */

    public ImFont getFont() {
        return new ImFont(nGetFont());
    }

    private native long nGetFont(); /*
        return (uintptr_t)(THIS->Font);
    */

    public ImFontAtlas getFontAtlas() {
        return new ImFontAtlas(nGetFontAtlas());
    }

    private native long nGetFontAtlas(); /*
        return (uintptr_t)(THIS->FontAtlas);
    */

    public float getFontScale() {
        return nGetFontScale();
    }

    private native float nGetFontScale(); /*
        return THIS->FontScale;
    */

    public float getFontSize() {
        return nGetFontSize();
    }

    private native float nGetFontSize(); /*
        return THIS->FontSize;
    */

    public ImVec2 getTexUvWhitePixel() {
        final ImVec2 dst = new ImVec2();
        nGetTexUvWhitePixel(dst);
        return dst;
    }

    public float getTexUvWhitePixelX() {
        return nGetTexUvWhitePixelX();
    }

    public float getTexUvWhitePixelY() {
        return nGetTexUvWhitePixelY();
    }

    public void getTexUvWhitePixel(final ImVec2 dst) {
        nGetTexUvWhitePixel(dst);
    }

    private native void nGetTexUvWhitePixel(ImVec2 dst); /*
        Jni::ImVec2Cpy(env, THIS->TexUvWhitePixel, dst);
    */

    private native float nGetTexUvWhitePixelX(); /*
        return THIS->TexUvWhitePixel.x;
    */

    private native float nGetTexUvWhitePixelY(); /*
        return THIS->TexUvWhitePixel.y;
    */

    public native int getTexUvLinesSize(); /*
        return THIS->TexUvLines ? IM_DRAWLIST_TEX_LINES_WIDTH_MAX + 1 : 0;
    */

    public void getTexUvLine(final int index, final ImVec4 out) {
        nGetTexUvLine(index, out);
    }

    private native void nGetTexUvLine(int index, ImVec4 out); /*
        if (!Jni::CheckIndex(env, index, THIS->TexUvLines ? IM_DRAWLIST_TEX_LINES_WIDTH_MAX + 1 : 0)) return;
        Jni::ImVec4Cpy(env, THIS->TexUvLines[index], out);
    */

    /*JNI
        #undef THIS
    */
}

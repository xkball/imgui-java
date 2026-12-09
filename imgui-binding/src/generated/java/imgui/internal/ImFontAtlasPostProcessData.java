package imgui.internal;

import imgui.ImFont;
import imgui.ImFontAtlas;
import imgui.ImFontBaked;
import imgui.ImFontConfig;
import imgui.ImFontGlyph;
import imgui.binding.ImGuiOwnedStruct;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class ImFontAtlasPostProcessData extends ImGuiOwnedStruct {
    public ImFontAtlasPostProcessData() {
    }

    public ImFontAtlasPostProcessData(final long ptr) {
        super(ptr);
    }

    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
        #define THIS ((ImFontAtlasPostProcessData*)STRUCT_PTR)
    */

    @Override
    protected native long create(); /*
        return (uintptr_t)new ImFontAtlasPostProcessData();
    */

    @Override
    protected native void delete(); /*
        delete THIS;
    */

    public ImFontAtlas getFontAtlas() {
        return new ImFontAtlas(nGetFontAtlas());
    }

    private native long nGetFontAtlas(); /*
        return (uintptr_t)(THIS->FontAtlas);
    */

    public void setFontAtlas(final ImFontAtlas value) {
        nSetFontAtlas(value == null ? 0 : value.ptr);
    }

    private native void nSetFontAtlas(long address); /*
        THIS->FontAtlas = (ImFontAtlas*)(uintptr_t)address;
    */

    public ImFont getFont() {
        return new ImFont(nGetFont());
    }

    private native long nGetFont(); /*
        return (uintptr_t)(THIS->Font);
    */

    public void setFont(final ImFont value) {
        nSetFont(value == null ? 0 : value.ptr);
    }

    private native void nSetFont(long address); /*
        THIS->Font = (ImFont*)(uintptr_t)address;
    */

    public ImFontConfig getFontSrc() {
        return new ImFontConfig(nGetFontSrc());
    }

    private native long nGetFontSrc(); /*
        return (uintptr_t)(THIS->FontSrc);
    */

    public void setFontSrc(final ImFontConfig value) {
        nSetFontSrc(value == null ? 0 : value.ptr);
    }

    private native void nSetFontSrc(long address); /*
        THIS->FontSrc = (ImFontConfig*)(uintptr_t)address;
    */

    public ImFontBaked getFontBaked() {
        return new ImFontBaked(nGetFontBaked());
    }

    private native long nGetFontBaked(); /*
        return (uintptr_t)(THIS->FontBaked);
    */

    public void setFontBaked(final ImFontBaked value) {
        nSetFontBaked(value == null ? 0 : value.ptr);
    }

    private native void nSetFontBaked(long address); /*
        THIS->FontBaked = (ImFontBaked*)(uintptr_t)address;
    */

    public ImFontGlyph getGlyph() {
        return new ImFontGlyph(nGetGlyph());
    }

    private native long nGetGlyph(); /*
        return (uintptr_t)(THIS->Glyph);
    */

    public void setGlyph(final ImFontGlyph value) {
        nSetGlyph(value == null ? 0 : value.ptr);
    }

    private native void nSetGlyph(long address); /*
        THIS->Glyph = (ImFontGlyph*)(uintptr_t)address;
    */

    public int getWidth() {
        return nGetWidth();
    }

    public void setWidth(final int value) {
        nSetWidth(value);
    }

    private native int nGetWidth(); /*
        return THIS->Width;
    */

    private native void nSetWidth(int value); /*
        THIS->Width = value;
    */

    public int getHeight() {
        return nGetHeight();
    }

    public void setHeight(final int value) {
        nSetHeight(value);
    }

    private native int nGetHeight(); /*
        return THIS->Height;
    */

    private native void nSetHeight(int value); /*
        THIS->Height = value;
    */

    public int getPitch() {
        return nGetPitch();
    }

    public void setPitch(final int value) {
        nSetPitch(value);
    }

    private native int nGetPitch(); /*
        return THIS->Pitch;
    */

    private native void nSetPitch(int value); /*
        THIS->Pitch = value;
    */

    public native int getFormat(); /*
        return THIS->Format;
    */

    public native void setFormat(int format); /*
        THIS->Format = (ImTextureFormat)format;
    */

    public native long getPixels(); /*
        return (uintptr_t)THIS->Pixels;
    */

    public native void setPixels(long address); /*
        THIS->Pixels = (void*)(uintptr_t)address;
    */

    public ByteBuffer getPixelBuffer() {
        final ByteBuffer buffer = nGetPixelBuffer();
        return buffer == null ? null : buffer.order(ByteOrder.nativeOrder());
    }

    private native ByteBuffer nGetPixelBuffer(); /*
        ImFontAtlasPostProcessData* data = THIS;
        if (!data->Pixels) return nullptr;
        jlong bytes = data->Height > 0 ? (jlong)(data->Height - 1) * data->Pitch + (jlong)data->Width * ImTextureDataGetFormatBytesPerPixel(data->Format) : 0;
        return env->NewDirectByteBuffer(data->Pixels, bytes);
    */

    /*JNI
        #undef THIS
    */
}

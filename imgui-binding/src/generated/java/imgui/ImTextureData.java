package imgui;

import imgui.binding.ImGuiOwnedStruct;
import imgui.binding.ImVectorView;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class ImTextureData extends ImGuiOwnedStruct {
    public ImTextureData() {
    }

    public ImTextureData(final long ptr) {
        super(ptr);
    }

    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
        #define THIS ((ImTextureData*)STRUCT_PTR)
    */

    @Override
    protected native long create(); /*
        return (uintptr_t)new ImTextureData();
    */

    @Override
    protected native void delete(); /*
        delete THIS;
    */

    public int getUniqueID() {
        return nGetUniqueID();
    }

    private native int nGetUniqueID(); /*
        return THIS->UniqueID;
    */

    public int getWidth() {
        return nGetWidth();
    }

    private native int nGetWidth(); /*
        return THIS->Width;
    */

    public int getHeight() {
        return nGetHeight();
    }

    private native int nGetHeight(); /*
        return THIS->Height;
    */

    public int getBytesPerPixel() {
        return nGetBytesPerPixel();
    }

    private native int nGetBytesPerPixel(); /*
        return THIS->BytesPerPixel;
    */

    public int getUnusedFrames() {
        return nGetUnusedFrames();
    }

    private native int nGetUnusedFrames(); /*
        return THIS->UnusedFrames;
    */

    public int getRefCount() {
        return nGetRefCount();
    }

    private native int nGetRefCount(); /*
        return THIS->RefCount;
    */

    public boolean getUseColors() {
        return nGetUseColors();
    }

    private native boolean nGetUseColors(); /*
        return THIS->UseColors;
    */

    public boolean getWantDestroyNextFrame() {
        return nGetWantDestroyNextFrame();
    }

    private native boolean nGetWantDestroyNextFrame(); /*
        return THIS->WantDestroyNextFrame;
    */

    public native int getFormat(); /*
        return THIS->Format;
    */

    public native int getStatus(); /*
        return THIS->Status;
    */

    public native long getBackendUserData(); /*
        return (uintptr_t)THIS->BackendUserData;
    */

    public native void setBackendUserData(long address); /*
        THIS->BackendUserData = (void*)(uintptr_t)address;
    */

    public int getPitch() {
        return nGetPitch();
    }

    private native int nGetPitch(); /*
        return THIS->GetPitch();
    */

    public int getSizeInBytes() {
        return nGetSizeInBytes();
    }

    private native int nGetSizeInBytes(); /*
        return THIS->GetSizeInBytes();
    */

    public void destroyPixels() {
        nDestroyPixels();
    }

    private native void nDestroyPixels(); /*
        THIS->DestroyPixels();
    */

    public long getTexID() {
        return nGetTexID();
    }

    private native long nGetTexID(); /*
        return THIS->GetTexID();
    */

    public void setTexID(final long texId) {
        nSetTexID(texId);
    }

    private native void nSetTexID(long texId); /*
        THIS->SetTexID(texId);
    */

    public native void setStatus(int status); /*
        THIS->SetStatus((ImTextureStatus)status);
    */

    public native void create(int format, int width, int height); /*
        THIS->Create((ImTextureFormat)format, width, height);
    */

    public ImTextureRect getUsedRect() {
        return new ImTextureRect(nGetUsedRect());
    }

    private native long nGetUsedRect(); /*
        return (uintptr_t)(&THIS->UsedRect);
    */

    public ImTextureRect getUpdateRect() {
        return new ImTextureRect(nGetUpdateRect());
    }

    private native long nGetUpdateRect(); /*
        return (uintptr_t)(&THIS->UpdateRect);
    */

    public native int getUpdatesSize(); /*
        return THIS->Updates.Size;
    */

    public ImTextureRect getUpdate(int index) {
        return new ImTextureRect(nGetUpdate(index));
    }

    private native long nGetUpdate(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->Updates.Size)) return 0;
        return (uintptr_t)(&THIS->Updates[index]);
    */

    public native ImTextureRef getTexRef(); /*
        return Jni::NewTextureRef(env, THIS->GetTexRef());
    */

    public ByteBuffer getPixels() {
        return getPixelsAt(0, 0);
    }

    public ByteBuffer getPixelsAt(final int x, final int y) {
        final ByteBuffer pixels = nGetPixelsAt(x, y);
        return pixels == null ? null : pixels.order(ByteOrder.nativeOrder());
    }

    private native ByteBuffer nGetPixelsAt(int x, int y); /*
        ImTextureData* tex = THIS;
        if (!tex->Pixels) return nullptr;
        if (x < 0 || x >= tex->Width || y < 0 || y >= tex->Height) {
            env->ThrowNew(env->FindClass("java/lang/IndexOutOfBoundsException"), "Pixel coordinates outside texture");
            return nullptr;
        }
        auto pixels = static_cast<unsigned char*>(tex->GetPixelsAt(x, y));
        return env->NewDirectByteBuffer(pixels, tex->GetSizeInBytes() - (pixels - tex->Pixels));
    */

    public ImVectorView<ImTextureRect> getUpdates() {
        return new ImVectorView<>(this::getUpdatesSize, this::getUpdate);
    }

    /*JNI
        #undef THIS
    */
}

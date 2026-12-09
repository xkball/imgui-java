package imgui;

import imgui.binding.ImGuiOwnedStruct;
import imgui.binding.ImVectorView;
import imgui.binding.annotation.BindingField;
import imgui.binding.annotation.BindingMethod;
import imgui.binding.annotation.BindingSource;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

@BindingSource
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

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int UniqueID;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int Width;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int Height;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int BytesPerPixel;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int UnusedFrames;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int RefCount;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public boolean UseColors;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public boolean WantDestroyNextFrame;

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

    @BindingMethod
    public native int GetPitch();

    @BindingMethod
    public native int GetSizeInBytes();

    @BindingMethod
    public native void DestroyPixels();

    @BindingMethod
    public native long GetTexID();

    @BindingMethod
    public native void SetTexID(long texId);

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

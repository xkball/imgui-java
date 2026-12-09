package imgui;


public final class ImTextureRef {
    private final long textureData;
    private final long textureId;

    public ImTextureRef() {
        this(0, 0);
    }

    public ImTextureRef(final long textureId) {
        this(0, textureId);
    }

    private ImTextureRef(final long textureData, final long textureId) {
        this.textureData = textureData;
        this.textureId = textureId;
    }

    public long getTexID() {
        return this.textureData == 0 ? this.textureId : resolveTextureID();
    }

    public ImTextureData getTexData() {
        return new ImTextureData(this.textureData);
    }

    @Override
    public boolean equals(final Object other) {
        if (!(other instanceof ImTextureRef)) {
            return false;
        }
        final ImTextureRef ref = (ImTextureRef) other;
        return this.textureData == ref.textureData && this.textureId == ref.textureId;
    }

    @Override
    public int hashCode() {
        return 31 * Long.hashCode(this.textureData) + Long.hashCode(this.textureId);
    }
    public long getRawTexID() {
        return this.textureId;
    }

    /*JNI
        #include "_common.h"
    */

    private native long resolveTextureID(); /*
        return (jlong)Jni::GetTextureRef(env, object).GetTexID();
    */

}

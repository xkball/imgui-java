package imgui;

import imgui.binding.ImGuiOwnedStruct;
import imgui.binding.ImVectorView;
import imgui.binding.annotation.ArgValue;
import imgui.binding.annotation.BindingField;
import imgui.binding.annotation.BindingMethod;
import imgui.binding.annotation.BindingSource;
import imgui.binding.annotation.OptArg;

import java.nio.ByteBuffer;

/**
 * Font runtime data. A single logical font that can be baked at multiple sizes (see ImFontBaked via {@code getFontBaked}).
 *
 * <p>In Dear ImGui 1.92 the font subsystem was reworked: {@code ImFont} now represents the font source set,
 * while size-specific data (glyphs, ascent/descent, character metrics) lives on {@code ImFontBaked}.
 * Many previously-exposed fields moved there and are no longer reachable through {@code ImFont}.
 */
@BindingSource
public final class ImFont extends ImGuiOwnedStruct {
    public ImFont() {
        super();
    }

    public ImFont(final long ptr) {
        super(ptr);
    }

    @Override
    protected long create() {
        return nCreate();
    }

    /*JNI
        #include "_common.h"
        #define THIS ((ImFont*)STRUCT_PTR)
     */

    private native long nCreate(); /*
        return (uintptr_t)(new ImFont());
    */

    /**
     * Font size passed to {@code AddFontXXX()}. Use for legacy code calling {@link imgui.ImGui#pushFont(ImFont, float)}
     * that expected the original size (use {@code ImGui::GetFontBaked()} in new code).
     */
    @BindingField
    public float LegacySize;

    /**
     * Character used for ellipsis rendering.
     */
    @BindingField
    public short EllipsisChar;

    /**
     * Character used if a glyph isn't found (U+FFFD, '?').
     */
    @BindingField
    public short FallbackChar;

    /**
     * Legacy base font scale (~1.0f), multiplied by the per-window font scale which you can adjust with SetWindowFontScale().
     * Obsolete since 1.92; kept behind {@code IMGUI_DISABLE_OBSOLETE_FUNCTIONS}.
     */
    @BindingField
    public float Scale;

    // Methods

    @BindingMethod
    public native boolean IsLoaded();

    @BindingMethod
    public native String GetDebugName();

    /**
     * 'max_width' stops rendering after a certain width (could be turned into a 2d size). FLT_MAX to disable.
     * 'wrap_width' enable automatic word-wrapping across multiple lines to fit into given width. 0.0f to disable.
     */
    @BindingMethod
    public native ImVec2 CalcTextSizeA(float size, float maxWidth, float wrapWidth, String textBegin, @OptArg String textEnd);

    /**
     * @deprecated since imgui 1.92; prefer {@code CalcWordWrapPosition(size, ...)}. This overload is kept as a
     * legacy redirect; internally it passes {@code LegacySize * scale} as the size.
     */
    @Deprecated
    @BindingMethod
    public native String CalcWordWrapPositionA(float scale, String text, String textEnd, float wrapWidth);

    @BindingMethod
    public native void RenderChar(ImDrawList drawList, float size, ImVec2 pos, int col, @ArgValue(callPrefix = "(ImWchar)") int c);

    /**
     * The {@code flags} parameter is {@code ImDrawTextFlags} (since imgui 1.92; previously a {@code bool cpu_fine_clip}).
     */
    @BindingMethod
    public native void RenderText(ImDrawList drawList, float size, ImVec2 pos, int col, ImVec4 clipRect, String textBegin, String textEnd, @OptArg(callValue = "0.0f") float wrapWidth, @OptArg int flags);

    public native int getSourcesSize(); /*
        return THIS->Sources.Size;
    */

    public ImFontConfig getSource(int index) {
        return new ImFontConfig(nGetSource(index));
    }

    private native long nGetSource(int index); /*
        if (!Jni::CheckIndex(env, index, THIS->Sources.Size)) return 0;
        return (uintptr_t)(THIS->Sources[index]);
    */

    public ImFontAtlas getOwnerAtlas() {
        return new ImFontAtlas(nGetOwnerAtlas());
    }

    private native long nGetOwnerAtlas(); /*
        return (uintptr_t)(THIS->OwnerAtlas);
    */

    public ImFontBaked getLastBaked() {
        return new ImFontBaked(nGetLastBaked());
    }

    private native long nGetLastBaked(); /*
        return (uintptr_t)(THIS->LastBaked);
    */

    public ImGuiStorage getRemapPairs() {
        return new ImGuiStorage(nGetRemapPairs());
    }

    private native long nGetRemapPairs(); /*
        return (uintptr_t)(&THIS->RemapPairs);
    */

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public float CurrentRasterizerDensity;

    @BindingField(isFlag = true)
    public int Flags;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public int FontId;

    @BindingField(accessors = BindingField.Accessor.GETTER)
    public boolean EllipsisAutoBake;

    public native int getUsed8kPagesMapSize(); /*
        return IM_ARRAYSIZE(THIS->Used8kPagesMap);
    */

    public native int getUsed8kPagesMap(int index); /*
        if (!Jni::CheckIndex(env, index, IM_ARRAYSIZE(THIS->Used8kPagesMap))) return 0;
        return THIS->Used8kPagesMap[index];
    */

    @BindingMethod
    public native boolean IsGlyphInFont(int codepoint);

    @BindingMethod
    public native ImFontBaked GetFontBaked(float size, @OptArg float density);

    @BindingMethod
    public native void ClearOutputData();

    @BindingMethod
    public native void AddRemapChar(int fromCodepoint, int toCodepoint);

    @BindingMethod
    public native boolean IsGlyphRangeUnused(int first, int last);

    public void renderChar(final ImDrawList drawList, final float size, final ImVec2 pos, final int color, final int codepoint, final ImVec4 clip) {
        nRenderClippedChar(drawList.ptr, size, pos.x, pos.y, color, codepoint, clip);
    }

    private native void nRenderClippedChar(long drawList, float size, float x, float y, int color, int codepoint, ImVec4 clip); /*
        ImVec4 r;
        if (clip) Jni::ImVec4Cpy(env, clip, &r);
        THIS->RenderChar((ImDrawList*)drawList, size, ImVec2(x, y), color, (ImWchar)codepoint, clip ? &r : nullptr);
    */

    public native int calcTextSizeA(float size, float maxWidth, float wrapWidth, ByteBuffer text, int begin, int end, ImVec2 outSize); /*MANUAL
        if (!Jni::CheckTextRange(env, text, begin, end)) return 0;
        const char* bytes = Jni::TextBytes(env, text);
        const char* remaining = nullptr;
        ImVec2 result = THIS->CalcTextSizeA(size, maxWidth, wrapWidth, bytes + begin, bytes + end, &remaining);
        Jni::ImVec2Cpy(env, result, outSize);
        return (jint)(remaining - bytes);
    */

    public native int calcWordWrapPosition(float size, ByteBuffer text, int begin, int end, float wrapWidth); /*MANUAL
        if (!Jni::CheckTextRange(env, text, begin, end)) return 0;
        const char* bytes = Jni::TextBytes(env, text);
        return (jint)(THIS->CalcWordWrapPosition(size, bytes + begin, bytes + end, wrapWidth) - bytes);
    */

    public native void renderText(ImDrawList drawList, float size, ImVec2 pos, int color, ImVec4 clip, ByteBuffer text, int begin, int end, float wrapWidth, int flags); /*MANUAL
        if (!Jni::CheckTextRange(env, text, begin, end)) return ;
        const char* bytes = Jni::TextBytes(env, text);
        ImVec2 p;
        ImVec4 r;
        Jni::ImVec2Cpy(env, pos, &p);
        Jni::ImVec4Cpy(env, clip, &r);
        auto* list = (ImDrawList*)(uintptr_t)env->GetLongField(drawList, Jni::GetBindingStructPtrID());
        THIS->RenderText(list, size, p, color, r, bytes + begin, bytes + end, wrapWidth, flags);
    */

    @Override
    protected native void delete(); /*
        delete THIS;
    */

    public ImVectorView<ImFontConfig> getSources() {
        return new ImVectorView<>(this::getSourcesSize, this::getSource);
    }

    /*JNI
        #undef THIS
     */
}

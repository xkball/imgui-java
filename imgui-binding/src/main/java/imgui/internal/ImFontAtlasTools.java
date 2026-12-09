package imgui.internal;

import imgui.ImFont;
import imgui.ImFontAtlas;
import imgui.ImFontBaked;
import imgui.ImFontConfig;
import imgui.ImFontGlyph;
import imgui.ImFontLoader;
import imgui.ImTextureData;
import imgui.ImTextureRect;
import imgui.ImTextureRef;
import imgui.ImVec2;
import imgui.binding.annotation.ArgValue;
import imgui.binding.annotation.BindingMethod;
import imgui.binding.annotation.BindingSource;
import imgui.binding.annotation.OptArg;
import imgui.type.ImInt;

import java.nio.ByteBuffer;

@BindingSource
public final class ImFontAtlasTools {
    static {
        imgui.ImGui.init();
    }

    private ImFontAtlasTools() {
    }

    /*JNI
        #include "_common.h"
        #include "imgui_internal.h"
    */
    @BindingMethod(callName = "::ImFontAtlasBuildInit")
    public static native void BuildInit(ImFontAtlas atlas);

    @BindingMethod(callName = "::ImFontAtlasBuildDestroy")
    public static native void BuildDestroy(ImFontAtlas atlas);

    @BindingMethod(callName = "::ImFontAtlasBuildMain")
    public static native void BuildMain(ImFontAtlas atlas);

    public static void buildSetupFontLoader(final ImFontAtlas atlas, final ImFontLoader loader) {
        atlas.setFontLoader(loader);
    }

    public static void buildNotifySetFont(final ImFontAtlas atlas, final ImFont oldFont, final ImFont newFont) {
        nBuildNotifySetFont(atlas.ptr, oldFont == null ? 0 : oldFont.ptr, newFont == null ? 0 : newFont.ptr);
    }

    private static native void nBuildNotifySetFont(long atlas, long oldFont, long newFont); /*
        ImFontAtlasBuildNotifySetFont((ImFontAtlas*)atlas, (ImFont*)oldFont, (ImFont*)newFont);
    */

    @BindingMethod(callName = "::ImFontAtlasBuildUpdatePointers")
    public static native void BuildUpdatePointers(ImFontAtlas atlas);

    @BindingMethod(callName = "::ImFontAtlasBuildRenderBitmapFromString")
    public static native void BuildRenderBitmapFromString(ImFontAtlas atlas, int x, int y, int w, int h, String inStr, char inMarkerChar);

    @BindingMethod(callName = "::ImFontAtlasBuildClear")
    public static native void BuildClear(ImFontAtlas atlas);

    @BindingMethod(callName = "::ImFontAtlasBuildSetupFontSpecialGlyphs")
    public static native void BuildSetupFontSpecialGlyphs(ImFontAtlas atlas, ImFont font, ImFontConfig src);

    @BindingMethod(callName = "::ImFontAtlasBuildLegacyPreloadAllGlyphRanges")
    public static native void BuildLegacyPreloadAllGlyphRanges(ImFontAtlas atlas);

    @BindingMethod(callName = "::ImFontAtlasBuildGetOversampleFactors")
    public static native void BuildGetOversampleFactors(ImFontConfig src, ImFontBaked baked, ImInt outOversampleH, ImInt outOversampleV);

    @BindingMethod(callName = "::ImFontAtlasBuildDiscardBakes")
    public static native void BuildDiscardBakes(ImFontAtlas atlas, int unusedFrames);

    @BindingMethod(callName = "::ImFontAtlasFontSourceInit")
    public static native boolean FontSourceInit(ImFontAtlas atlas, ImFontConfig src);

    @BindingMethod(callName = "::ImFontAtlasFontSourceAddToFont")
    public static native void FontSourceAddToFont(ImFontAtlas atlas, ImFont font, ImFontConfig src);

    @BindingMethod(callName = "::ImFontAtlasFontDestroySourceData")
    public static native void FontDestroySourceData(ImFontAtlas atlas, ImFontConfig src);

    @BindingMethod(callName = "::ImFontAtlasFontInitOutput")
    public static native boolean FontInitOutput(ImFontAtlas atlas, ImFont font);

    @BindingMethod(callName = "::ImFontAtlasFontDestroyOutput")
    public static native void FontDestroyOutput(ImFontAtlas atlas, ImFont font);

    @BindingMethod(callName = "::ImFontAtlasFontRebuildOutput")
    public static native void FontRebuildOutput(ImFontAtlas atlas, ImFont font);

    @BindingMethod(callName = "::ImFontAtlasFontDiscardBakes")
    public static native void FontDiscardBakes(ImFontAtlas atlas, ImFont font, int unusedFrames);

    @BindingMethod(callName = "::ImFontAtlasTextureAdd")
    public static native ImTextureData TextureAdd(ImFontAtlas atlas, int w, int h);

    @BindingMethod(callName = "::ImFontAtlasTextureMakeSpace")
    public static native void TextureMakeSpace(ImFontAtlas atlas);

    @BindingMethod(callName = "::ImFontAtlasTextureRepack")
    public static native void TextureRepack(ImFontAtlas atlas, int w, int h);

    @BindingMethod(callName = "::ImFontAtlasTextureGrow")
    public static native void TextureGrow(ImFontAtlas atlas, @OptArg int oldW, @OptArg int oldH);

    @BindingMethod(callName = "::ImFontAtlasTextureCompact")
    public static native void TextureCompact(ImFontAtlas atlas);

    @BindingMethod(callName = "::ImFontAtlasBakedGetId")
    public static native int BakedGetId(int fontId, float bakedSize, float rasterizerDensity);

    @BindingMethod(callName = "::ImFontAtlasBakedGetOrAdd")
    public static native ImFontBaked BakedGetOrAdd(ImFontAtlas atlas, ImFont font, float fontSize, float fontRasterizerDensity);

    @BindingMethod(callName = "::ImFontAtlasBakedGetClosestMatch")
    public static native ImFontBaked BakedGetClosestMatch(ImFontAtlas atlas, ImFont font, float fontSize, float fontRasterizerDensity);

    @BindingMethod(callName = "::ImFontAtlasBakedAdd")
    public static native ImFontBaked BakedAdd(ImFontAtlas atlas, ImFont font, float fontSize, float fontRasterizerDensity, int bakedId);

    @BindingMethod(callName = "::ImFontAtlasBakedDiscard")
    public static native void BakedDiscard(ImFontAtlas atlas, ImFont font, ImFontBaked baked);

    @BindingMethod(callName = "::ImFontAtlasBakedAddFontGlyph")
    public static native ImFontGlyph BakedAddFontGlyph(ImFontAtlas atlas, ImFontBaked baked, ImFontConfig src, ImFontGlyph inGlyph);

    @BindingMethod(callName = "::ImFontAtlasBakedAddFontGlyphAdvancedX")
    public static native void BakedAddFontGlyphAdvancedX(ImFontAtlas atlas, ImFontBaked baked, ImFontConfig src, int codepoint, float advanceX);

    @BindingMethod(callName = "::ImFontAtlasBakedDiscardFontGlyph")
    public static native void BakedDiscardFontGlyph(ImFontAtlas atlas, ImFont font, ImFontBaked baked, ImFontGlyph glyph);

    @BindingMethod(callName = "::ImFontAtlasRectId_GetIndex")
    public static native int RectIdGetIndex(int id);

    @BindingMethod(callName = "::ImFontAtlasRectId_GetGeneration")
    public static native int RectIdGetGeneration(int id);

    @BindingMethod(callName = "::ImFontAtlasRectId_Make")
    public static native int RectIdMake(int indexIdx, int genIdx);

    @BindingMethod(callName = "::ImFontAtlasPackInit")
    public static native void PackInit(ImFontAtlas atlas);

    @BindingMethod(callName = "::ImFontAtlasPackAddRect")
    public static native int PackAddRect(ImFontAtlas atlas, int w, int h, @OptArg ImFontAtlasRectEntry overwriteEntry);

    @BindingMethod(callName = "::ImFontAtlasPackGetRect")
    public static native ImTextureRect PackGetRect(ImFontAtlas atlas, int id);

    @BindingMethod(callName = "::ImFontAtlasPackGetRectSafe")
    public static native ImTextureRect PackGetRectSafe(ImFontAtlas atlas, int id);

    @BindingMethod(callName = "::ImFontAtlasPackDiscardRect")
    public static native void PackDiscardRect(ImFontAtlas atlas, int id);

    @BindingMethod(callName = "::ImFontAtlasUpdateNewFrame")
    public static native void UpdateNewFrame(ImFontAtlas atlas, int frameCount, boolean rendererHasTextures);

    @BindingMethod(callName = "::ImFontAtlasAddDrawListSharedData")
    public static native void AddDrawListSharedData(ImFontAtlas atlas, ImDrawListSharedData data);

    @BindingMethod(callName = "::ImFontAtlasRemoveDrawListSharedData")
    public static native void RemoveDrawListSharedData(ImFontAtlas atlas, ImDrawListSharedData data);

    @BindingMethod(callName = "::ImFontAtlasUpdateDrawListsTextures")
    public static native void UpdateDrawListsTextures(ImFontAtlas atlas, @ArgValue(callValue = "Jni::GetTextureRef(env, oldTex)") ImTextureRef oldTex, @ArgValue(callValue = "Jni::GetTextureRef(env, newTex)") ImTextureRef newTex);

    @BindingMethod(callName = "::ImFontAtlasUpdateDrawListsSharedData")
    public static native void UpdateDrawListsSharedData(ImFontAtlas atlas);

    @BindingMethod(callName = "::ImFontAtlasTextureBlockPostProcess")
    public static native void TextureBlockPostProcess(ImFontAtlasPostProcessData data);

    @BindingMethod(callName = "::ImFontAtlasTextureBlockPostProcessMultiply")
    public static native void TextureBlockPostProcessMultiply(ImFontAtlasPostProcessData data, float multiplyFactor);

    @BindingMethod(callName = "::ImFontAtlasTextureBlockFill")
    public static native void TextureBlockFill(ImTextureData dstTex, int dstX, int dstY, int w, int h, int col);

    @BindingMethod(callName = "::ImFontAtlasTextureBlockCopy")
    public static native void TextureBlockCopy(ImTextureData srcTex, int srcX, int srcY, ImTextureData dstTex, int dstX, int dstY, int w, int h);

    @BindingMethod(callName = "::ImFontAtlasTextureBlockQueueUpload")
    public static native void TextureBlockQueueUpload(ImFontAtlas atlas, ImTextureData tex, int x, int y, int w, int h);

    @BindingMethod(callName = "::ImTextureDataGetFormatBytesPerPixel")
    public static native int textureDataGetFormatBytesPerPixel(@ArgValue(staticCast = "ImTextureFormat") int format);

    @BindingMethod(callName = "::ImTextureDataGetStatusName")
    public static native String TextureDataGetStatusName(@ArgValue(staticCast = "ImTextureStatus") int status);

    @BindingMethod(callName = "::ImTextureDataGetFormatName")
    public static native String TextureDataGetFormatName(@ArgValue(staticCast = "ImTextureFormat") int format);

    @BindingMethod(callName = "::ImFontAtlasDebugLogTextureRequests")
    public static native void DebugLogTextureRequests(ImFontAtlas atlas);

    public static void bakedSetFontGlyphBitmap(final ImFontAtlas atlas, final ImFontBaked baked, final ImFontConfig source, final ImFontGlyph glyph, final ImTextureRect rect, final ByteBuffer pixels, final int format, final int pitch) {
        final ByteBuffer view = pixels(pixels, rect.getW(), rect.getH(), pitch, format, false);
        nBakedSetFontGlyphBitmap(atlas.ptr, baked.ptr, source.ptr, glyph.ptr, rect.ptr, view, format, pitch);
    }

    private static native void nBakedSetFontGlyphBitmap(long atlas, long baked, long source, long glyph, long rect, ByteBuffer pixels, int format, int pitch); /*
        ImFontAtlasBakedSetFontGlyphBitmap((ImFontAtlas*)atlas, (ImFontBaked*)baked, (ImFontConfig*)source, (ImFontGlyph*)glyph, (ImTextureRect*)rect, (unsigned char*)pixels, (ImTextureFormat)format, pitch);
    */

    public static void textureBlockConvert(final ByteBuffer src, final int srcFormat, final int srcPitch, final ByteBuffer dst, final int dstFormat, final int dstPitch, final int width, final int height) {
        nTextureBlockConvert(pixels(src, width, height, srcPitch, srcFormat, false), srcFormat, srcPitch,
            pixels(dst, width, height, dstPitch, dstFormat, true), dstFormat, dstPitch, width, height);
    }

    private static ByteBuffer pixels(final ByteBuffer buffer, final int width, final int height, final int pitch, final int format, final boolean writable) {
        final long rowSize = (long) width * textureDataGetFormatBytesPerPixel(format);
        if (!buffer.isDirect() || (writable && buffer.isReadOnly()) || width < 0 || height < 0 || pitch < rowSize
            || (height > 0 && (long) (height - 1) * pitch + rowSize > buffer.remaining())) {
            throw new IllegalArgumentException("Invalid pixel buffer or pitch");
        }
        return buffer.slice();
    }

    private static native void nTextureBlockConvert(ByteBuffer src, int srcFormat, int srcPitch, ByteBuffer dst, int dstFormat, int dstPitch, int width, int height); /*
        ImFontAtlasTextureBlockConvert((unsigned char*)src, (ImTextureFormat)srcFormat, srcPitch, (unsigned char*)dst, (ImTextureFormat)dstFormat, dstPitch, width, height);
    */

    public static void textureGetSizeEstimate(final ImFontAtlas atlas, final ImInt width, final ImInt height) {
        nTextureGetSizeEstimate(atlas.ptr, width.getData(), height.getData());
    }

    private static native void nTextureGetSizeEstimate(long atlas, int[] width, int[] height); /*
        ImVec2i size = ImFontAtlasTextureGetSizeEstimate((ImFontAtlas*)atlas);
        width[0] = size.x;
        height[0] = size.y;
    */

    public static boolean getMouseCursorTexData(final ImFontAtlas atlas, final int cursor, final ImVec2 offset, final ImVec2 size, final ImVec2 borderMin, final ImVec2 borderMax, final ImVec2 fillMin, final ImVec2 fillMax) {
        return nGetMouseCursorTexData(atlas.ptr, cursor, offset, size, borderMin, borderMax, fillMin, fillMax);
    }

    private static native boolean nGetMouseCursorTexData(long atlas, int cursor, ImVec2 offset, ImVec2 size, ImVec2 borderMin, ImVec2 borderMax, ImVec2 fillMin, ImVec2 fillMax); /*
        ImVec2 o, s, b[2], f[2];
        if (!ImFontAtlasGetMouseCursorTexData((ImFontAtlas*)atlas, cursor, &o, &s, b, f)) return false;
        Jni::ImVec2Cpy(env, o, offset);
        Jni::ImVec2Cpy(env, s, size);
        Jni::ImVec2Cpy(env, b[0], borderMin);
        Jni::ImVec2Cpy(env, b[1], borderMax);
        Jni::ImVec2Cpy(env, f[0], fillMin);
        Jni::ImVec2Cpy(env, f[1], fillMax);
        return true;
    */

    public static native int calcWordWrapNextLineStart(ByteBuffer text, int begin, int end, int flags); /*MANUAL
        if (!Jni::CheckTextRange(env, text, begin, end)) return 0;
        const char* bytes = Jni::TextBytes(env, text);
        return (jint)(ImTextCalcWordWrapNextLineStart(bytes + begin, bytes + end, flags) - bytes);
    */

    public static native int calcWordWrapPositionEx(ImFont font, float size, ByteBuffer text, int begin, int end, float wrapWidth, int flags); /*MANUAL
        if (!Jni::CheckTextRange(env, text, begin, end)) return 0;
        const char* bytes = Jni::TextBytes(env, text);
        auto* f = (ImFont*)(uintptr_t)env->GetLongField(font, Jni::GetBindingStructPtrID());
        return (jint)(ImFontCalcWordWrapPositionEx(f, size, bytes + begin, bytes + end, wrapWidth, flags) - bytes);
    */

    public static native int calcTextSizeEx(ImFont font, float size, float maxWidth, float wrapWidth, ByteBuffer text, int begin, int displayEnd, int end, ImVec2 outSize, ImVec2 outOffset, int flags); /*MANUAL
        if (!Jni::CheckTextRange(env, text, begin, end)) return 0;
        const char* bytes = Jni::TextBytes(env, text);
        auto* f = (ImFont*)(uintptr_t)env->GetLongField(font, Jni::GetBindingStructPtrID());
        if (displayEnd < begin || displayEnd > end) {
            env->ThrowNew(env->FindClass("java/lang/IllegalArgumentException"), "Invalid display end");
            return 0;
        }
        const char* remaining = nullptr;
        ImVec2 offset;
        ImVec2 result = ImFontCalcTextSizeEx(f, size, maxWidth, wrapWidth, bytes + begin, bytes + displayEnd, bytes + end, &remaining, &offset, flags);
        Jni::ImVec2Cpy(env, result, outSize);
        Jni::ImVec2Cpy(env, offset, outOffset);
        return (jint)(remaining - bytes);
    */

}

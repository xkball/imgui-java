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
import imgui.type.ImInt;

import java.nio.ByteBuffer;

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
    public static void buildInit(final ImFontAtlas atlas) {
        nBuildInit(atlas.ptr);
    }

    private static native void nBuildInit(long atlas); /*
        ::ImFontAtlasBuildInit(reinterpret_cast<ImFontAtlas*>(atlas));
    */

    public static void buildDestroy(final ImFontAtlas atlas) {
        nBuildDestroy(atlas.ptr);
    }

    private static native void nBuildDestroy(long atlas); /*
        ::ImFontAtlasBuildDestroy(reinterpret_cast<ImFontAtlas*>(atlas));
    */

    public static void buildMain(final ImFontAtlas atlas) {
        nBuildMain(atlas.ptr);
    }

    private static native void nBuildMain(long atlas); /*
        ::ImFontAtlasBuildMain(reinterpret_cast<ImFontAtlas*>(atlas));
    */

    public static void buildSetupFontLoader(final ImFontAtlas atlas, final ImFontLoader loader) {
        atlas.setFontLoader(loader);
    }

    public static void buildNotifySetFont(final ImFontAtlas atlas, final ImFont oldFont, final ImFont newFont) {
        nBuildNotifySetFont(atlas.ptr, oldFont == null ? 0 : oldFont.ptr, newFont == null ? 0 : newFont.ptr);
    }

    private static native void nBuildNotifySetFont(long atlas, long oldFont, long newFont); /*
        ImFontAtlasBuildNotifySetFont((ImFontAtlas*)atlas, (ImFont*)oldFont, (ImFont*)newFont);
    */

    public static void buildUpdatePointers(final ImFontAtlas atlas) {
        nBuildUpdatePointers(atlas.ptr);
    }

    private static native void nBuildUpdatePointers(long atlas); /*
        ::ImFontAtlasBuildUpdatePointers(reinterpret_cast<ImFontAtlas*>(atlas));
    */

    public static void buildRenderBitmapFromString(final ImFontAtlas atlas, final int x, final int y, final int w, final int h, final String inStr, final char inMarkerChar) {
        nBuildRenderBitmapFromString(atlas.ptr, x, y, w, h, inStr, inMarkerChar);
    }

    private static native void nBuildRenderBitmapFromString(long atlas, int x, int y, int w, int h, String inStr, char inMarkerChar); /*MANUAL
        auto inStr = obj_inStr == NULL ? NULL : (char*)env->GetStringUTFChars(obj_inStr, JNI_FALSE);
        ::ImFontAtlasBuildRenderBitmapFromString(reinterpret_cast<ImFontAtlas*>(atlas), x, y, w, h, inStr, inMarkerChar);
        if (inStr != NULL) env->ReleaseStringUTFChars(obj_inStr, inStr);
    */

    public static void buildClear(final ImFontAtlas atlas) {
        nBuildClear(atlas.ptr);
    }

    private static native void nBuildClear(long atlas); /*
        ::ImFontAtlasBuildClear(reinterpret_cast<ImFontAtlas*>(atlas));
    */

    public static void buildSetupFontSpecialGlyphs(final ImFontAtlas atlas, final ImFont font, final ImFontConfig src) {
        nBuildSetupFontSpecialGlyphs(atlas.ptr, font.ptr, src.ptr);
    }

    private static native void nBuildSetupFontSpecialGlyphs(long atlas, long font, long src); /*
        ::ImFontAtlasBuildSetupFontSpecialGlyphs(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFont*>(font), reinterpret_cast<ImFontConfig*>(src));
    */

    public static void buildLegacyPreloadAllGlyphRanges(final ImFontAtlas atlas) {
        nBuildLegacyPreloadAllGlyphRanges(atlas.ptr);
    }

    private static native void nBuildLegacyPreloadAllGlyphRanges(long atlas); /*
        ::ImFontAtlasBuildLegacyPreloadAllGlyphRanges(reinterpret_cast<ImFontAtlas*>(atlas));
    */

    public static void buildGetOversampleFactors(final ImFontConfig src, final ImFontBaked baked, final ImInt outOversampleH, final ImInt outOversampleV) {
        nBuildGetOversampleFactors(src.ptr, baked.ptr, outOversampleH != null ? outOversampleH.getData() : null, outOversampleV != null ? outOversampleV.getData() : null);
    }

    private static native void nBuildGetOversampleFactors(long src, long baked, int[] outOversampleH, int[] outOversampleV); /*MANUAL
        auto outOversampleH = obj_outOversampleH == NULL ? NULL : (int*)env->GetPrimitiveArrayCritical(obj_outOversampleH, JNI_FALSE);
        auto outOversampleV = obj_outOversampleV == NULL ? NULL : (int*)env->GetPrimitiveArrayCritical(obj_outOversampleV, JNI_FALSE);
        ::ImFontAtlasBuildGetOversampleFactors(reinterpret_cast<ImFontConfig*>(src), reinterpret_cast<ImFontBaked*>(baked), (outOversampleH != NULL ? &outOversampleH[0] : NULL), (outOversampleV != NULL ? &outOversampleV[0] : NULL));
        if (outOversampleH != NULL) env->ReleasePrimitiveArrayCritical(obj_outOversampleH, outOversampleH, JNI_FALSE);
        if (outOversampleV != NULL) env->ReleasePrimitiveArrayCritical(obj_outOversampleV, outOversampleV, JNI_FALSE);
    */

    public static void buildDiscardBakes(final ImFontAtlas atlas, final int unusedFrames) {
        nBuildDiscardBakes(atlas.ptr, unusedFrames);
    }

    private static native void nBuildDiscardBakes(long atlas, int unusedFrames); /*
        ::ImFontAtlasBuildDiscardBakes(reinterpret_cast<ImFontAtlas*>(atlas), unusedFrames);
    */

    public static boolean fontSourceInit(final ImFontAtlas atlas, final ImFontConfig src) {
        return nFontSourceInit(atlas.ptr, src.ptr);
    }

    private static native boolean nFontSourceInit(long atlas, long src); /*
        return ::ImFontAtlasFontSourceInit(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFontConfig*>(src));
    */

    public static void fontSourceAddToFont(final ImFontAtlas atlas, final ImFont font, final ImFontConfig src) {
        nFontSourceAddToFont(atlas.ptr, font.ptr, src.ptr);
    }

    private static native void nFontSourceAddToFont(long atlas, long font, long src); /*
        ::ImFontAtlasFontSourceAddToFont(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFont*>(font), reinterpret_cast<ImFontConfig*>(src));
    */

    public static void fontDestroySourceData(final ImFontAtlas atlas, final ImFontConfig src) {
        nFontDestroySourceData(atlas.ptr, src.ptr);
    }

    private static native void nFontDestroySourceData(long atlas, long src); /*
        ::ImFontAtlasFontDestroySourceData(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFontConfig*>(src));
    */

    public static boolean fontInitOutput(final ImFontAtlas atlas, final ImFont font) {
        return nFontInitOutput(atlas.ptr, font.ptr);
    }

    private static native boolean nFontInitOutput(long atlas, long font); /*
        return ::ImFontAtlasFontInitOutput(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFont*>(font));
    */

    public static void fontDestroyOutput(final ImFontAtlas atlas, final ImFont font) {
        nFontDestroyOutput(atlas.ptr, font.ptr);
    }

    private static native void nFontDestroyOutput(long atlas, long font); /*
        ::ImFontAtlasFontDestroyOutput(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFont*>(font));
    */

    public static void fontRebuildOutput(final ImFontAtlas atlas, final ImFont font) {
        nFontRebuildOutput(atlas.ptr, font.ptr);
    }

    private static native void nFontRebuildOutput(long atlas, long font); /*
        ::ImFontAtlasFontRebuildOutput(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFont*>(font));
    */

    public static void fontDiscardBakes(final ImFontAtlas atlas, final ImFont font, final int unusedFrames) {
        nFontDiscardBakes(atlas.ptr, font.ptr, unusedFrames);
    }

    private static native void nFontDiscardBakes(long atlas, long font, int unusedFrames); /*
        ::ImFontAtlasFontDiscardBakes(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFont*>(font), unusedFrames);
    */

    public static ImTextureData textureAdd(final ImFontAtlas atlas, final int w, final int h) {
        return new ImTextureData(nTextureAdd(atlas.ptr, w, h));
    }

    private static native long nTextureAdd(long atlas, int w, int h); /*
        return (uintptr_t)::ImFontAtlasTextureAdd(reinterpret_cast<ImFontAtlas*>(atlas), w, h);
    */

    public static void textureMakeSpace(final ImFontAtlas atlas) {
        nTextureMakeSpace(atlas.ptr);
    }

    private static native void nTextureMakeSpace(long atlas); /*
        ::ImFontAtlasTextureMakeSpace(reinterpret_cast<ImFontAtlas*>(atlas));
    */

    public static void textureRepack(final ImFontAtlas atlas, final int w, final int h) {
        nTextureRepack(atlas.ptr, w, h);
    }

    private static native void nTextureRepack(long atlas, int w, int h); /*
        ::ImFontAtlasTextureRepack(reinterpret_cast<ImFontAtlas*>(atlas), w, h);
    */

    public static void textureGrow(final ImFontAtlas atlas) {
        nTextureGrow(atlas.ptr);
    }

    public static void textureGrow(final ImFontAtlas atlas, final int oldW) {
        nTextureGrow(atlas.ptr, oldW);
    }

    public static void textureGrow(final ImFontAtlas atlas, final int oldW, final int oldH) {
        nTextureGrow(atlas.ptr, oldW, oldH);
    }

    private static native void nTextureGrow(long atlas); /*
        ::ImFontAtlasTextureGrow(reinterpret_cast<ImFontAtlas*>(atlas));
    */

    private static native void nTextureGrow(long atlas, int oldW); /*
        ::ImFontAtlasTextureGrow(reinterpret_cast<ImFontAtlas*>(atlas), oldW);
    */

    private static native void nTextureGrow(long atlas, int oldW, int oldH); /*
        ::ImFontAtlasTextureGrow(reinterpret_cast<ImFontAtlas*>(atlas), oldW, oldH);
    */

    public static void textureCompact(final ImFontAtlas atlas) {
        nTextureCompact(atlas.ptr);
    }

    private static native void nTextureCompact(long atlas); /*
        ::ImFontAtlasTextureCompact(reinterpret_cast<ImFontAtlas*>(atlas));
    */

    public static int bakedGetId(final int fontId, final float bakedSize, final float rasterizerDensity) {
        return nBakedGetId(fontId, bakedSize, rasterizerDensity);
    }

    private static native int nBakedGetId(int fontId, float bakedSize, float rasterizerDensity); /*
        return ::ImFontAtlasBakedGetId(fontId, bakedSize, rasterizerDensity);
    */

    public static ImFontBaked bakedGetOrAdd(final ImFontAtlas atlas, final ImFont font, final float fontSize, final float fontRasterizerDensity) {
        return new ImFontBaked(nBakedGetOrAdd(atlas.ptr, font.ptr, fontSize, fontRasterizerDensity));
    }

    private static native long nBakedGetOrAdd(long atlas, long font, float fontSize, float fontRasterizerDensity); /*
        return (uintptr_t)::ImFontAtlasBakedGetOrAdd(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFont*>(font), fontSize, fontRasterizerDensity);
    */

    public static ImFontBaked bakedGetClosestMatch(final ImFontAtlas atlas, final ImFont font, final float fontSize, final float fontRasterizerDensity) {
        return new ImFontBaked(nBakedGetClosestMatch(atlas.ptr, font.ptr, fontSize, fontRasterizerDensity));
    }

    private static native long nBakedGetClosestMatch(long atlas, long font, float fontSize, float fontRasterizerDensity); /*
        return (uintptr_t)::ImFontAtlasBakedGetClosestMatch(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFont*>(font), fontSize, fontRasterizerDensity);
    */

    public static ImFontBaked bakedAdd(final ImFontAtlas atlas, final ImFont font, final float fontSize, final float fontRasterizerDensity, final int bakedId) {
        return new ImFontBaked(nBakedAdd(atlas.ptr, font.ptr, fontSize, fontRasterizerDensity, bakedId));
    }

    private static native long nBakedAdd(long atlas, long font, float fontSize, float fontRasterizerDensity, int bakedId); /*
        return (uintptr_t)::ImFontAtlasBakedAdd(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFont*>(font), fontSize, fontRasterizerDensity, bakedId);
    */

    public static void bakedDiscard(final ImFontAtlas atlas, final ImFont font, final ImFontBaked baked) {
        nBakedDiscard(atlas.ptr, font.ptr, baked.ptr);
    }

    private static native void nBakedDiscard(long atlas, long font, long baked); /*
        ::ImFontAtlasBakedDiscard(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFont*>(font), reinterpret_cast<ImFontBaked*>(baked));
    */

    public static ImFontGlyph bakedAddFontGlyph(final ImFontAtlas atlas, final ImFontBaked baked, final ImFontConfig src, final ImFontGlyph inGlyph) {
        return new ImFontGlyph(nBakedAddFontGlyph(atlas.ptr, baked.ptr, src.ptr, inGlyph.ptr));
    }

    private static native long nBakedAddFontGlyph(long atlas, long baked, long src, long inGlyph); /*
        return (uintptr_t)::ImFontAtlasBakedAddFontGlyph(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFontBaked*>(baked), reinterpret_cast<ImFontConfig*>(src), reinterpret_cast<ImFontGlyph*>(inGlyph));
    */

    public static void bakedAddFontGlyphAdvancedX(final ImFontAtlas atlas, final ImFontBaked baked, final ImFontConfig src, final int codepoint, final float advanceX) {
        nBakedAddFontGlyphAdvancedX(atlas.ptr, baked.ptr, src.ptr, codepoint, advanceX);
    }

    private static native void nBakedAddFontGlyphAdvancedX(long atlas, long baked, long src, int codepoint, float advanceX); /*
        ::ImFontAtlasBakedAddFontGlyphAdvancedX(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFontBaked*>(baked), reinterpret_cast<ImFontConfig*>(src), codepoint, advanceX);
    */

    public static void bakedDiscardFontGlyph(final ImFontAtlas atlas, final ImFont font, final ImFontBaked baked, final ImFontGlyph glyph) {
        nBakedDiscardFontGlyph(atlas.ptr, font.ptr, baked.ptr, glyph.ptr);
    }

    private static native void nBakedDiscardFontGlyph(long atlas, long font, long baked, long glyph); /*
        ::ImFontAtlasBakedDiscardFontGlyph(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImFont*>(font), reinterpret_cast<ImFontBaked*>(baked), reinterpret_cast<ImFontGlyph*>(glyph));
    */

    public static int rectIdGetIndex(final int id) {
        return nRectIdGetIndex(id);
    }

    private static native int nRectIdGetIndex(int id); /*
        return ::ImFontAtlasRectId_GetIndex(id);
    */

    public static int rectIdGetGeneration(final int id) {
        return nRectIdGetGeneration(id);
    }

    private static native int nRectIdGetGeneration(int id); /*
        return ::ImFontAtlasRectId_GetGeneration(id);
    */

    public static int rectIdMake(final int indexIdx, final int genIdx) {
        return nRectIdMake(indexIdx, genIdx);
    }

    private static native int nRectIdMake(int indexIdx, int genIdx); /*
        return ::ImFontAtlasRectId_Make(indexIdx, genIdx);
    */

    public static void packInit(final ImFontAtlas atlas) {
        nPackInit(atlas.ptr);
    }

    private static native void nPackInit(long atlas); /*
        ::ImFontAtlasPackInit(reinterpret_cast<ImFontAtlas*>(atlas));
    */

    public static int packAddRect(final ImFontAtlas atlas, final int w, final int h) {
        return nPackAddRect(atlas.ptr, w, h);
    }

    public static int packAddRect(final ImFontAtlas atlas, final int w, final int h, final ImFontAtlasRectEntry overwriteEntry) {
        return nPackAddRect(atlas.ptr, w, h, overwriteEntry.ptr);
    }

    private static native int nPackAddRect(long atlas, int w, int h); /*
        return ::ImFontAtlasPackAddRect(reinterpret_cast<ImFontAtlas*>(atlas), w, h);
    */

    private static native int nPackAddRect(long atlas, int w, int h, long overwriteEntry); /*
        return ::ImFontAtlasPackAddRect(reinterpret_cast<ImFontAtlas*>(atlas), w, h, reinterpret_cast<ImFontAtlasRectEntry*>(overwriteEntry));
    */

    public static ImTextureRect packGetRect(final ImFontAtlas atlas, final int id) {
        return new ImTextureRect(nPackGetRect(atlas.ptr, id));
    }

    private static native long nPackGetRect(long atlas, int id); /*
        return (uintptr_t)::ImFontAtlasPackGetRect(reinterpret_cast<ImFontAtlas*>(atlas), id);
    */

    public static ImTextureRect packGetRectSafe(final ImFontAtlas atlas, final int id) {
        return new ImTextureRect(nPackGetRectSafe(atlas.ptr, id));
    }

    private static native long nPackGetRectSafe(long atlas, int id); /*
        return (uintptr_t)::ImFontAtlasPackGetRectSafe(reinterpret_cast<ImFontAtlas*>(atlas), id);
    */

    public static void packDiscardRect(final ImFontAtlas atlas, final int id) {
        nPackDiscardRect(atlas.ptr, id);
    }

    private static native void nPackDiscardRect(long atlas, int id); /*
        ::ImFontAtlasPackDiscardRect(reinterpret_cast<ImFontAtlas*>(atlas), id);
    */

    public static void updateNewFrame(final ImFontAtlas atlas, final int frameCount, final boolean rendererHasTextures) {
        nUpdateNewFrame(atlas.ptr, frameCount, rendererHasTextures);
    }

    private static native void nUpdateNewFrame(long atlas, int frameCount, boolean rendererHasTextures); /*
        ::ImFontAtlasUpdateNewFrame(reinterpret_cast<ImFontAtlas*>(atlas), frameCount, rendererHasTextures);
    */

    public static void addDrawListSharedData(final ImFontAtlas atlas, final ImDrawListSharedData data) {
        nAddDrawListSharedData(atlas.ptr, data.ptr);
    }

    private static native void nAddDrawListSharedData(long atlas, long data); /*
        ::ImFontAtlasAddDrawListSharedData(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImDrawListSharedData*>(data));
    */

    public static void removeDrawListSharedData(final ImFontAtlas atlas, final ImDrawListSharedData data) {
        nRemoveDrawListSharedData(atlas.ptr, data.ptr);
    }

    private static native void nRemoveDrawListSharedData(long atlas, long data); /*
        ::ImFontAtlasRemoveDrawListSharedData(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImDrawListSharedData*>(data));
    */

    public static void updateDrawListsTextures(final ImFontAtlas atlas, final ImTextureRef oldTex, final ImTextureRef newTex) {
        nUpdateDrawListsTextures(atlas.ptr, oldTex, newTex);
    }

    private static native void nUpdateDrawListsTextures(long atlas, ImTextureRef oldTex, ImTextureRef newTex); /*
        ::ImFontAtlasUpdateDrawListsTextures(reinterpret_cast<ImFontAtlas*>(atlas), Jni::GetTextureRef(env, oldTex), Jni::GetTextureRef(env, newTex));
    */

    public static void updateDrawListsSharedData(final ImFontAtlas atlas) {
        nUpdateDrawListsSharedData(atlas.ptr);
    }

    private static native void nUpdateDrawListsSharedData(long atlas); /*
        ::ImFontAtlasUpdateDrawListsSharedData(reinterpret_cast<ImFontAtlas*>(atlas));
    */

    public static void textureBlockPostProcess(final ImFontAtlasPostProcessData data) {
        nTextureBlockPostProcess(data.ptr);
    }

    private static native void nTextureBlockPostProcess(long data); /*
        ::ImFontAtlasTextureBlockPostProcess(reinterpret_cast<ImFontAtlasPostProcessData*>(data));
    */

    public static void textureBlockPostProcessMultiply(final ImFontAtlasPostProcessData data, final float multiplyFactor) {
        nTextureBlockPostProcessMultiply(data.ptr, multiplyFactor);
    }

    private static native void nTextureBlockPostProcessMultiply(long data, float multiplyFactor); /*
        ::ImFontAtlasTextureBlockPostProcessMultiply(reinterpret_cast<ImFontAtlasPostProcessData*>(data), multiplyFactor);
    */

    public static void textureBlockFill(final ImTextureData dstTex, final int dstX, final int dstY, final int w, final int h, final int col) {
        nTextureBlockFill(dstTex.ptr, dstX, dstY, w, h, col);
    }

    private static native void nTextureBlockFill(long dstTex, int dstX, int dstY, int w, int h, int col); /*
        ::ImFontAtlasTextureBlockFill(reinterpret_cast<ImTextureData*>(dstTex), dstX, dstY, w, h, col);
    */

    public static void textureBlockCopy(final ImTextureData srcTex, final int srcX, final int srcY, final ImTextureData dstTex, final int dstX, final int dstY, final int w, final int h) {
        nTextureBlockCopy(srcTex.ptr, srcX, srcY, dstTex.ptr, dstX, dstY, w, h);
    }

    private static native void nTextureBlockCopy(long srcTex, int srcX, int srcY, long dstTex, int dstX, int dstY, int w, int h); /*
        ::ImFontAtlasTextureBlockCopy(reinterpret_cast<ImTextureData*>(srcTex), srcX, srcY, reinterpret_cast<ImTextureData*>(dstTex), dstX, dstY, w, h);
    */

    public static void textureBlockQueueUpload(final ImFontAtlas atlas, final ImTextureData tex, final int x, final int y, final int w, final int h) {
        nTextureBlockQueueUpload(atlas.ptr, tex.ptr, x, y, w, h);
    }

    private static native void nTextureBlockQueueUpload(long atlas, long tex, int x, int y, int w, int h); /*
        ::ImFontAtlasTextureBlockQueueUpload(reinterpret_cast<ImFontAtlas*>(atlas), reinterpret_cast<ImTextureData*>(tex), x, y, w, h);
    */

    public static int textureDataGetFormatBytesPerPixel(final int format) {
        return nTextureDataGetFormatBytesPerPixel(format);
    }

    private static native int nTextureDataGetFormatBytesPerPixel(int format); /*
        return ::ImTextureDataGetFormatBytesPerPixel(static_cast<ImTextureFormat>(format));
    */

    public static String textureDataGetStatusName(final int status) {
        return nTextureDataGetStatusName(status);
    }

    private static native String nTextureDataGetStatusName(int status); /*
        return env->NewStringUTF(::ImTextureDataGetStatusName(static_cast<ImTextureStatus>(status)));
    */

    public static String textureDataGetFormatName(final int format) {
        return nTextureDataGetFormatName(format);
    }

    private static native String nTextureDataGetFormatName(int format); /*
        return env->NewStringUTF(::ImTextureDataGetFormatName(static_cast<ImTextureFormat>(format)));
    */

    public static void debugLogTextureRequests(final ImFontAtlas atlas) {
        nDebugLogTextureRequests(atlas.ptr);
    }

    private static native void nDebugLogTextureRequests(long atlas); /*
        ::ImFontAtlasDebugLogTextureRequests(reinterpret_cast<ImFontAtlas*>(atlas));
    */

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

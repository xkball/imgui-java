#pragma once

#include "_common.h"
#include "imgui_internal.h"
#include <string>
#include <atomic>
#include "jni_font_lifetime.h"
#ifdef IMGUI_ENABLE_FREETYPE
#include "misc/freetype/imgui_freetype.h"
#endif

namespace Jni {
    void SetFreeTypeAllocator(JNIEnv* env, jobject allocator, jlong userData);

    struct FontLoader : ImFontLoader {
        std::atomic<unsigned> references{1};
        std::string name;
        JavaVM* vm;
        jobject callbacks;
        jmethodID loaderInit, loaderShutdown, srcInit, srcDestroy, containsGlyph, bakedInit, bakedDestroy, loadGlyph;

        FontLoader(JNIEnv* env, const char* name, size_t size, jobject callbacks, bool atlas);
        ~FontLoader();
    };
}

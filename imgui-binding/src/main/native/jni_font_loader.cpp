#include "jni_font_loader.h"

namespace {
    Jni::FontLoader* loader(ImFontAtlas* atlas, ImFontConfig* src = nullptr) {
        return static_cast<Jni::FontLoader*>(const_cast<ImFontLoader*>(src && src->FontLoader ? src->FontLoader : atlas->FontLoader));
    }

    jobject view(JNIEnv* env, void* data, size_t size) {
        return data && size ? env->NewDirectByteBuffer(data, (jlong)size) : nullptr;
    }

    bool loadJavaGlyph(ImFontAtlas* atlas, ImFontConfig* src, ImFontBaked* baked, void* data, ImWchar codepoint, ImFontGlyph* glyph, float* advance) {
        auto* self = loader(atlas, src);
        Jni::CallbackEnv thread(self->vm);
        JNIEnv* env = thread.env;
        if (!env || env->ExceptionCheck()) return false;
        jobject buffer = view(env, data, self->FontBakedSrcLoaderDataSize);
        jobject output = view(env, advance, sizeof(float));
        bool ok = env->CallBooleanMethod(self->callbacks, self->loadGlyph, (jlong)(uintptr_t)atlas, (jlong)(uintptr_t)src, (jlong)(uintptr_t)baked, buffer, (jint)codepoint, (jlong)(uintptr_t)glyph, output) == JNI_TRUE;
        env->DeleteLocalRef(buffer);
        env->DeleteLocalRef(output);
        return ok;
    }
}

Jni::FontLoader::FontLoader(JNIEnv* env, const char* label, size_t size, jobject target, bool atlasLoader)
    : name(label), callbacks(env->NewGlobalRef(target)) {
    env->GetJavaVM(&vm);
    Name = name.c_str();
    FontBakedSrcLoaderDataSize = size;
    jclass cls = env->GetObjectClass(target);
    loaderInit = env->GetMethodID(cls, "loaderInit", "(J)Z");
    if (atlasLoader) {
        LoaderInit = [](ImFontAtlas* atlas) -> bool {
            auto* self = loader(atlas);
            Jni::CallbackEnv thread(self->vm);
            JNIEnv* env = thread.env;
            if (!env || env->ExceptionCheck()) return false;
            bool ok = env->CallBooleanMethod(self->callbacks, self->loaderInit, (jlong)(uintptr_t)atlas) == JNI_TRUE;
            return ok;
        };
    }
    loaderShutdown = env->GetMethodID(cls, "loaderShutdown", "(J)V");
    if (atlasLoader) {
        LoaderShutdown = [](ImFontAtlas* atlas) {
            auto* self = loader(atlas);
            Jni::CallbackEnv thread(self->vm);
            JNIEnv* env = thread.env;
            if (!env || env->ExceptionCheck()) return;
            env->CallVoidMethod(self->callbacks, self->loaderShutdown, (jlong)(uintptr_t)atlas);
        };
    }
    srcInit = env->GetMethodID(cls, "fontSrcInit", "(JJ)Z");
    FontSrcInit = [](ImFontAtlas* atlas, ImFontConfig* src) -> bool {
        auto* self = loader(atlas, src);
        Jni::CallbackEnv thread(self->vm);
        JNIEnv* env = thread.env;
        if (!env || env->ExceptionCheck()) return false;
        bool ok = env->CallBooleanMethod(self->callbacks, self->srcInit, (jlong)(uintptr_t)atlas, (jlong)(uintptr_t)src) == JNI_TRUE;
        return ok;
    };
    srcDestroy = env->GetMethodID(cls, "fontSrcDestroy", "(JJ)V");
    FontSrcDestroy = [](ImFontAtlas* atlas, ImFontConfig* src) {
        auto* self = loader(atlas, src);
        Jni::CallbackEnv thread(self->vm);
        JNIEnv* env = thread.env;
        if (!env || env->ExceptionCheck()) return;
        env->CallVoidMethod(self->callbacks, self->srcDestroy, (jlong)(uintptr_t)atlas, (jlong)(uintptr_t)src);
    };
    containsGlyph = env->GetMethodID(cls, "fontSrcContainsGlyph", "(JJI)Z");
    FontSrcContainsGlyph = [](ImFontAtlas* atlas, ImFontConfig* src, ImWchar codepoint) -> bool {
        auto* self = loader(atlas, src);
        Jni::CallbackEnv thread(self->vm);
        JNIEnv* env = thread.env;
        if (!env || env->ExceptionCheck()) return false;
        bool ok = env->CallBooleanMethod(self->callbacks, self->containsGlyph, (jlong)(uintptr_t)atlas, (jlong)(uintptr_t)src, (jint)codepoint) == JNI_TRUE;
        return ok;
    };
    bakedInit = env->GetMethodID(cls, "fontBakedInit", "(JJJLjava/nio/ByteBuffer;)Z");
    FontBakedInit = [](ImFontAtlas* atlas, ImFontConfig* src, ImFontBaked* baked, void* data) -> bool {
        auto* self = loader(atlas, src);
        Jni::CallbackEnv thread(self->vm);
        JNIEnv* env = thread.env;
        if (!env || env->ExceptionCheck()) return false;
        jobject buffer = view(env, data, self->FontBakedSrcLoaderDataSize);
        bool ok = env->CallBooleanMethod(self->callbacks, self->bakedInit, (jlong)(uintptr_t)atlas, (jlong)(uintptr_t)src, (jlong)(uintptr_t)baked, buffer) == JNI_TRUE;
        env->DeleteLocalRef(buffer);
        return ok;
    };
    bakedDestroy = env->GetMethodID(cls, "fontBakedDestroy", "(JJJLjava/nio/ByteBuffer;)V");
    FontBakedDestroy = [](ImFontAtlas* atlas, ImFontConfig* src, ImFontBaked* baked, void* data) {
        auto* self = loader(atlas, src);
        Jni::CallbackEnv thread(self->vm);
        JNIEnv* env = thread.env;
        if (!env || env->ExceptionCheck()) return;
        jobject buffer = view(env, data, self->FontBakedSrcLoaderDataSize);
        env->CallVoidMethod(self->callbacks, self->bakedDestroy, (jlong)(uintptr_t)atlas, (jlong)(uintptr_t)src, (jlong)(uintptr_t)baked, buffer);
        env->DeleteLocalRef(buffer);
    };
    loadGlyph = env->GetMethodID(cls, "fontBakedLoadGlyph", "(JJJLjava/nio/ByteBuffer;IJLjava/nio/ByteBuffer;)Z");
    FontBakedLoadGlyph = loadJavaGlyph;
    env->DeleteLocalRef(cls);
}

Jni::FontLoader::~FontLoader() {
    CallbackEnv thread(vm);
    if (thread.env) thread.env->DeleteGlobalRef(callbacks);
}

void Jni::RetainFontLoader(const ImFontLoader* loader) {
    if (loader && loader->FontBakedLoadGlyph == loadJavaGlyph)
        ++static_cast<FontLoader*>(const_cast<ImFontLoader*>(loader))->references;
}

void Jni::ReleaseFontLoader(const ImFontLoader* loader) {
    if (loader && loader->FontBakedLoadGlyph == loadJavaGlyph) {
        auto* owned = static_cast<FontLoader*>(const_cast<ImFontLoader*>(loader));
        if (--owned->references == 0) delete owned;
    }
}

#ifdef IMGUI_ENABLE_FREETYPE
namespace {
    jobject freeTypeAllocator;
    JavaVM* allocatorVM;
    jmethodID allocateMethod, freeMethod;

    void* allocateFreeType(size_t size, void* data) {
        if (!freeTypeAllocator) return IM_ALLOC(size);
        Jni::CallbackEnv thread(allocatorVM);
        if (!thread.env || thread.env->ExceptionCheck()) return nullptr;
        return (void*)(uintptr_t)thread.env->CallLongMethod(freeTypeAllocator, allocateMethod, (jlong)size, (jlong)(uintptr_t)data);
    }

    void freeFreeType(void* address, void* data) {
        if (!freeTypeAllocator) {
            IM_FREE(address);
        } else {
            Jni::CallbackEnv thread(allocatorVM);
            if (!thread.env || thread.env->ExceptionCheck()) return;
            thread.env->CallVoidMethod(freeTypeAllocator, freeMethod, (jlong)(uintptr_t)address, (jlong)(uintptr_t)data);
        }
    }
}

void Jni::SetFreeTypeAllocator(JNIEnv* env, jobject allocator, jlong data) {
    env->GetJavaVM(&allocatorVM);
    if (freeTypeAllocator) env->DeleteGlobalRef(freeTypeAllocator);
    freeTypeAllocator = allocator ? env->NewGlobalRef(allocator) : nullptr;
    if (allocator) {
        jclass cls = env->GetObjectClass(allocator);
        allocateMethod = env->GetMethodID(cls, "allocate", "(JJ)J");
        freeMethod = env->GetMethodID(cls, "free", "(JJ)V");
        env->DeleteLocalRef(cls);
    }
    ImGuiFreeType::SetAllocatorFunctions(allocateFreeType, freeFreeType, (void*)(uintptr_t)data);
}
#endif

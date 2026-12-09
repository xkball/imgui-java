#pragma once

struct ImFontLoader;

namespace Jni {
    void RetainFontLoader(const ImFontLoader* loader);
    void ReleaseFontLoader(const ImFontLoader* loader);
}

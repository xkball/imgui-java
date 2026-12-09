#pragma once

#include "_common.h"
#include "imgui_internal.h"
#include <vector>
#include "jni_font_lifetime.h"

namespace Jni {
    struct FontConfig : ImFontConfig {
        std::vector<jbyte> bytes;
        std::vector<ImWchar> ranges;
        std::vector<ImWchar> exclusions;

        ~FontConfig() { ReleaseFontLoader(FontLoader); }

        void setBytes() {
            FontData = bytes.empty() ? nullptr : bytes.data();
            FontDataSize = (int)bytes.size();
        }
    };

    inline bool CopyRanges(JNIEnv* env, jshortArray input, std::vector<ImWchar>& result) {
        if (!input) {
            result.clear();
            return true;
        }
        jsize length = env->GetArrayLength(input);
        std::vector<jshort> values(length);
        if (length) env->GetShortArrayRegion(input, 0, length, values.data());
        if ((length & 1) && values.back() != 0) {
            env->ThrowNew(env->FindClass("java/lang/IllegalArgumentException"), "Unpaired glyph range");
            return false;
        }
        result.clear();
        for (jsize i = 0; i + 1 < length && values[i] != 0; i += 2) {
            result.push_back((ImU16)values[i]);
            result.push_back((ImU16)values[i + 1]);
        }
        result.push_back(0);
        return true;
    }

    inline jshortArray ReadRanges(JNIEnv* env, const ImWchar* ranges) {
        if (!ranges) return nullptr;
        jsize length = 0;
        while (ranges[length]) length += 2;
        std::vector<jshort> values(ranges, ranges + length + 1);
        jshortArray array = env->NewShortArray(length + 1);
        env->SetShortArrayRegion(array, 0, length + 1, values.data());
        return array;
    }
}

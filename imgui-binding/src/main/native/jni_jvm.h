#pragma once

#include "jni.h"
#include "assert.h"

namespace Jni
{
    void InitJvm(JNIEnv* env);

    JNIEnv* GetEnv();

    class CallbackEnv {
        JavaVM* vm;
        bool attached;
    public:
        JNIEnv* env;
        explicit CallbackEnv(JavaVM* vm);
        ~CallbackEnv();
    };
}

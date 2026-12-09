#include "jni_jvm.h"

static JavaVM* jvm;

namespace Jni
{
    void InitJvm(JNIEnv* env) {
        env->GetJavaVM(&jvm);
    }

    JNIEnv* GetEnv() {
        JNIEnv* env;
        jint res = jvm->GetEnv((void**)(&env), JNI_VERSION_1_8);
        assert(res == JNI_OK);
        return env;
    }

    CallbackEnv::CallbackEnv(JavaVM* vm) : vm(vm), attached(false), env(nullptr) {
        if (vm->GetEnv((void**)&env, JNI_VERSION_1_8) == JNI_EDETACHED)
            attached = vm->AttachCurrentThreadAsDaemon((void**)&env, nullptr) == JNI_OK;
    }

    CallbackEnv::~CallbackEnv() {
        if (attached) {
            if (env->ExceptionCheck()) env->ExceptionDescribe();
            vm->DetachCurrentThread();
        }
    }
}

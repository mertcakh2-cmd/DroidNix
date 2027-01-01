#include <jni.h>
#include <sys/utsname.h>
#include <string>

extern "C" JNIEXPORT jstring JNICALL
Java_com_deos_droidnix_core_NativeInfo_cpuAbi(JNIEnv *env, jclass) {
    struct utsname info{};
    std::string value = "unknown";
    if (uname(&info) == 0) value = info.machine;
    return env->NewStringUTF(value.c_str());
}

extern "C" JNIEXPORT jint JNICALL
Java_com_deos_droidnix_core_NativeInfo_nativeApi(JNIEnv *, jclass) {
    return 1;
}

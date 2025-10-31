#include <jni.h>
#include <string>

extern "C"
JNIEXPORT jstring

JNICALL
Java_com_abdelmageed_planradartask_data_di_KtorModule_getBaseUrl(JNIEnv *env, jobject thiz) {
    std::string baseURL = "https://api.openweathermap.org/";
    return env->NewStringUTF(baseURL.c_str());
}

extern "C"
JNIEXPORT jstring

JNICALL
Java_com_abdelmageed_planradartask_data_di_KtorModule_apiKey(JNIEnv *env, jobject thiz) {
    std::string apiKey = "f5cb0b965ea1564c50c6f1b74534d823";
    return env->NewStringUTF(apiKey.c_str());
}
//
// Created by Acer on 26-03-2025.
//

#include <jni.h>
#include <string>

//FOR UAT CRED
std::string clientId = "28";
std::string channelId = "2801";
std::string appName = "NextGen mParivahan";
std::string packageName = "com.nic.mparivahan";
std::string password = "f89e2d511390414a91a28072e28010e1";
std::string channelLicenseKey = "5b5383b7-0f3f-40bd-a85e-a24072801208";

//FOR PROD CRED
std::string clientIdProd = "50";
std::string channelIdProd = "5001";
std::string appNameProd = "NextGen mParivahan";
std::string packageNameProd = "com.nic.mparivahan";
std::string passwordProd = "ca4144953e65463bb0331bd640cc2a5e";
std::string channelLicenseKeyProd = "a268fefb-9bb6-47b1-b9f1-735e32ad9f63";

//For UAT
extern "C"
jstring
Java_com_nic_mparivahan_Application_clientId(JNIEnv* env, jobject
) {
    return env->NewStringUTF(clientId.c_str());
}

extern "C"
jstring
Java_com_nic_mparivahan_Application_channelId(JNIEnv* env, jobject
) {
    return env->NewStringUTF(channelId.c_str());
}

extern "C"
jstring
Java_com_nic_mparivahan_Application_appName(JNIEnv* env, jobject
) {
    return env->NewStringUTF(appName.c_str());
}

extern "C"
jstring
Java_com_nic_mparivahan_Application_packageName(JNIEnv* env, jobject
) {
    return env->NewStringUTF(packageName.c_str());
}

extern "C"
jstring
Java_com_nic_mparivahan_Application_password(JNIEnv* env, jobject
) {
    return env->NewStringUTF(password.c_str());
}

extern "C"
jstring
Java_com_nic_mparivahan_Application_channelLicenseKey(JNIEnv* env, jobject
) {
    return env->NewStringUTF(channelLicenseKey.c_str());
}

//For PROD
/*extern "C"
jstring
Java_com_nic_mparivahan_Application_clientIdProd(JNIEnv* env, jobject *//* this *//*) {
    return env->NewStringUTF(clientIdProd.c_str());
}

extern "C"
jstring
Java_com_nic_mparivahan_Application_channelIdProd(JNIEnv* env, jobject *//* this *//*) {
    return env->NewStringUTF(channelIdProd.c_str());
}

extern "C"
jstring
Java_com_nic_mparivahan_Application_appNameProd(JNIEnv* env, jobject *//* this *//*) {
    return env->NewStringUTF(appNameProd.c_str());
}

extern "C"
jstring
Java_com_nic_mparivahan_Application_packageNameProd(JNIEnv* env, jobject *//* this *//*) {
    return env->NewStringUTF(packageNameProd.c_str());
}

extern "C"
jstring
Java_com_nic_mparivahan_Application_passwordProd(JNIEnv* env, jobject *//* this *//*) {
    return env->NewStringUTF(passwordProd.c_str());
}

extern "C"
jstring
Java_com_nic_mparivahan_Application_channelLicenseKeyProd(JNIEnv* env, jobject *//* this *//*) {
    return env->NewStringUTF(channelLicenseKeyProd.c_str());
}*/



/*
extern "C"
void
Java_com_nic_mparivahan_Welcome_SplashScreen_getLoggingStatus(JNIEnv* env, jobject obj) {
    jclass clazz = env->FindClass("com/nic/mparivahan/Welcome/SplashScreen");
    jmethodID status = env->GetMethodID(clazz, "logStatus", "()V");
    env->CallVoidMethod(obj, status);
}





extern "C"
JNIEXPORT jboolean JNICALL
Java_com_nic_mparivahan_Welcome_SplashScreen_checkAnalyticsEnabled(JNIEnv* env, jobject thiz) {
    jclass scanCoreClass = env->FindClass(
            "ai/protectt/app/security/common/helper/NativeInteractor");
    jmethodID initScanCore = env->GetMethodID(scanCoreClass, "<init>", "()V");
    jobject scanCoreObject = env->NewObject(scanCoreClass, initScanCore);
    jmethodID getMethodID = env->GetMethodID(scanCoreClass, "getIslibLoadApp", "()Z");
    jboolean result = env->CallBooleanMethod(scanCoreObject, getMethodID);
    return result;
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_Welcome_SplashScreen_initAnalytics(JNIEnv* env, jobject thiz) {
    abort();
}
*/

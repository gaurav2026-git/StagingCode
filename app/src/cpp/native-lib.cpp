#include <string>
#include <iostream>
#include <math.h>
#include <unordered_map>
#include <android/log.h>
#include <string.h>
#include "../../../../../../../androidstudio/Sdk/ndk-bundle/toolchains/llvm/prebuilt/windows-x86_64/sysroot/usr/include/jni.h"


void concat(JNIEnv *pEnv, jobject pJobject, jstring pJstring, jstring utf);


void concat(JNIEnv *pEnv, jobject pJobject, jstring pJstring, jstring utf) {

}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getSecretKey2(JNIEnv *env, jobject instance) {

    jstring input = env->NewStringUTF("#@DrT$Gh!Mnp{2017$FDx$k$#321NIC@");

    concat(env,instance,env->NewStringUTF("DrT$GhMnp{"),env->NewStringUTF("np{2017$FDx$k$#321NIC@"));

    return env->NewStringUTF("DrT$GhMnp{$FDx$k"); //JSON-KEY
}




extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getSecretKey3(JNIEnv *env, jobject instance) {
    jstring input = env->NewStringUTF("#@2017mParivahan$Gh!Mnp{$FDxNIC@");

    concat(env,instance,env->NewStringUTF("#@2017mPar"),env->NewStringUTF("ivahan$Gh!Mnp{$FDxNIC@"));

    return env->NewStringUTF("p9S$dHKjHVmasgFj"); // AES-KEY
}
extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getSalt(JNIEnv *env, jobject instance) {

    jstring input = env->NewStringUTF("#@2017NIC@VAHAN$FDx$k$#321NIC@#!");

    concat(env,instance,env->NewStringUTF("#@2017NIC@"),env->NewStringUTF("VAHAN$FDx$k$#321NIC@#!"));

    return env->NewStringUTF("T7v$rWKpu4qBMzuF"); //salt
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getBaseAPI0(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("http://mparivahan.writso.com/api/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getBaseAPI1(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("https://mparivahan.com/api/user/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getBaseAPI2(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("http://towaway.writso.com/api/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getRCDetailsPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("rc-detail");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_loginOTPPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("login-otp");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_loginSuccessPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("login-success");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_shareRCPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("share-rc");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_checkRegNoPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("check-registered-number");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_addDocPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("add-doc");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_deleteDocPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("delete-docs");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_deleteSharedDocPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("delete-shared-rc");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getUserHistoryPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("get-user-history");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_sharingDetailsPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("sharing-details");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_signUpPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("sign-up");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_updateAadhaarDetailsPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("update-user-detail");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_checkIsAaadhaarRegisteredPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("check-aadhar");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_checkApplicationStatusPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("check-application-status");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_uploadImagePath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("upload-image");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getPayTaxRCDetailsPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("get-vehicle-details");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getDLDetailsAPI(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("dl-detail");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_eKYCAaadhaarAPI(JNIEnv *env, jobject instance) {
    return env->NewStringUTF(
            "http://164.100.78.110/VahanAadhaarService/aadhaar/authekyc/generateResponse");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_NOCAPI(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("http://164.100.78.110/mobileservices/api/mParivahan");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_addressAPI(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("https://maps.googleapis.com/maps/api/geocode/json?latlng=");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_samaPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("accident");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_towSearchRCPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("tow/searchRC");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_searchChallanByRCPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("search-challan-by-rc");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_reportOffencePath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("offence");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_offenceDetailsPath(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("offence/offences");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getAPIPath(JNIEnv *env, jobject instance, jstring index) {

    const char *path;
    path = (env)->GetStringUTFChars(index, NULL);

    std::unordered_map<std::string, std::string> apiMap;
    apiMap["API_BASE_0"] = "http://mparivahan.writso.com/api/";
    apiMap["API_BASE_1"] = "http://echallanweb.gov.in/api/";
    apiMap["API_BASE_2"] = "http://towaway.writso.com/api/";
    /*API_BASE_1*/
    apiMap["API_GET_RC_DETAILS_PATH"] = "get-rc-details";
    /*API_BASE_0*/
    apiMap["API_LOGIN_OTP_PATH"] = "login-otp";
    /*API_BASE_0*/
    apiMap["API_LOGIN_SUCCESS_PATH"] = "login-success";
    /*API_BASE_0*/
    apiMap["API_SHARE_PATH"] = "share-rc";
    /*API_BASE_0*/
    apiMap["API_CHECK_REG_NO"] = "check-registered-number";
    /*API_BASE_0*/
    apiMap["API_ADD_DOC_PATH"] = "add-doc";
    /*API_BASE_0*/
    apiMap["API_DELETE_DOC_PATH"] = "delete-docs";
    /*API_BASE_0*/
    apiMap["API_DELETE_SHARED_RECEIVED_DOC_PATH"] = "delete-shared-rc";
    /*API_BASE_0*/
    apiMap["API_USER_HISTORY_PATH"] = "get-user-history";
    /*API_BASE_0*/
    apiMap["API_SHARING_DETAILS_PATH"] = "sharing-details";
    /*API_BASE_0*/
    apiMap["API_SIGN_UP"] = "sign-up";
    /*API_BASE_0*/
    apiMap["API_UPDATE_AADAHAR_DETAILS"] = "update-user-detail";
    /*API_BASE_0*/
    apiMap["API_REGISTER_CHECK"] = "check-aadhar";
    /*API_BASE_0*/
    apiMap["API_CHECK_APPLICATION_STATUS"] = "check-application-status";
    /*API_BASE_0*/
    apiMap["API_UPLOAD_IMAGE"] = "upload-image";
    /*API_BASE_0*/
    apiMap["API_PAY_TAX_RC_DETAILS"] = "get-vehicle-details";

    apiMap["API_DL_DETAILS"] = "http://164.100.78.110/rcdlstatus/vahsar/vahsarStatus/dlStatus?dl_no=";
    apiMap["API_E_KYC_AADHAAR"] = "http://164.100.78.110/VahanAadhaarService/aadhaar/authekyc/generateResponse";
    apiMap["API_NOC"] = "http://164.100.78.110/mobileservices/api/mParivahan";

    apiMap["API_ADDRESS"] = "https://maps.googleapis.com/maps/api/geocode/json?latlng=";
    /*API_BASE_0*/
    apiMap["SAMA_API"] = "accident";
    /*API_BASE_2*/
    apiMap["TOW_API"] = "tow/searchRC";
    /*API_BASE_1*/
    apiMap["CHALLAN_API"] = "search-challan-by-rc";
    /*API_BASE_0*/
    apiMap["REPORT_OFFENCE_API_PATH"] = "offence";
    /*API_BASE_0*/
    apiMap["OFFENCE_API_PATH"] = "offence/offences";

    return env->NewStringUTF(apiMap[path].c_str());
}


std::unordered_map<std::string, std::string> getFields() {
    std::unordered_map<std::string, std::string> map;
    map["API_BASE_URL"] = "http://mparivahan.writso.com/";
    map["0"] = "secure.php";
    map["1"] = "";
    map["SECRET_KEY"] = "@SwachhPetrolPump#?NIC*#2017!123";
    //map["VAL_1"] = "@SwachhPetrolPumXXXXXXXXXXXXXXXX"; // First 16 digits
    map["VAL_1"] = "@SwachhPetrolPum"; // First 16 digits
    //map["VAL_2"] = "p#?NIC*#2017XXXXXXXXXXXXXXXXXXXX"; // First 12 digits
    map["VAL_2"] = "p#?NIC*#2017"; // First 12 digits
    //map["SECRET_KEY"] = "BUycejjRgvtqnRwor%APKE,%4239#345";
    map["IV"] = "@1B2c3D4e5F6g7H8";

    map["PACKAGE"] = "com.nic.nativeapisecuritydemo";
    map["APP_NAME"] = "Native API Security Demo";
    map["BUILD_TYPE"] = "release";

    return map;
}

std::unordered_map<std::string, std::string> apiMap = getFields();

// Method Declarations
jstring getData(JNIEnv *pEnv, jstring pJstring);
jboolean equals(JNIEnv *pEnv, jstring jstring1, jstring jstring2);

jstring getBuildType(JNIEnv *env) {
    jclass cls = env->FindClass("com/nic/nativeapisecuritydemo/BuildConfig");
    if (cls != NULL) {
        jfieldID buildTypeJFieldID = env->GetStaticFieldID(cls, "BUILD_TYPE", "Ljava/lang/String;");
        return (jstring) env->GetStaticObjectField(cls, buildTypeJFieldID);
    }
}

extern "C"
jstring JNICALL
Java_com_nic_mparivahan_APIController_getValue(JNIEnv *env, jobject instance,
                                                              jstring pathName_) {
    return getData(env, pathName_);
}

jstring getData(JNIEnv *pEnv, jstring pathName) {
    const char *path;
    path = (pEnv)->GetStringUTFChars(pathName, NULL);

    if (equals(pEnv, pathName, pEnv->NewStringUTF("SYSTEM_BUILD_TYPE"))) {
        return getBuildType(pEnv);
    } else {
        return pEnv->NewStringUTF(apiMap[path].c_str());
    }
}

jboolean equals(JNIEnv *pEnv, jstring jstring1, jstring jstring2) {
    const char *nativeString1 = pEnv->GetStringUTFChars(jstring1, 0);
    const char *nativeString2 = pEnv->GetStringUTFChars(jstring2, 0);
    int res = strncmp(nativeString1, nativeString2, strlen(nativeString1));
    pEnv->ReleaseStringUTFChars(jstring1, nativeString1);
    pEnv->ReleaseStringUTFChars(jstring2, nativeString2);
    if (res == 0) {
        return JNI_TRUE;
    }
    return JNI_FALSE;
}





#include <jni.h>
#include <string>
#include <iostream>
#include <math.h>
#include <unordered_map>
#include <android/log.h>
#include <string.h>

#define  LOG_TAG    "ClientTAG"

#define  LOGE(...)  _android_log_print(ANDROID_LOG_ERROR,LOG_TAG,VA_ARGS_)
#define  LOGW(...)  _android_log_print(ANDROID_LOG_WARN,LOG_TAG,VA_ARGS_)
#define  LOGD(...)  _android_log_print(ANDROID_LOG_DEBUG,LOG_TAG,VA_ARGS_)
#define  LOGI(...)  _android_log_print(ANDROID_LOG_INFO,LOG_TAG,VA_ARGS_)

// Method Declarations
jstring getData(JNIEnv *pEnv, jstring pJstring);

jboolean equals(JNIEnv *pEnv, jstring jstring1, jstring jstring2);

std::unordered_map<std::string, std::string> getFields();

std::unordered_map<std::string, std::string> apiMap = getFields();

std::unordered_map<std::string, std::string> getFields() {
    std::unordered_map<std::string, std::string> map;
    // map["API_BASE_URL"] = "https://mparivahan.parivahan.gov.in/api/";
    //map["API_BASE_URL"] = "https://mparivahan.com/api/";

    //  map["API_BASE_URL"] = "https://echallanweb.gov.in/api/";
    map["0"] = "user/temp1";
    map["00"] = "user/temp11";
    //map["00"] = "get-secure-public-rc-details";
    map["1"] = "user/temp2";
    map["11"] = "user/temp22";
    //map["11"] = "get-secure-public-dl-details";
    map["2"] = "rc-offence";
    map["3"] = "dl-offence";
    map["SECRET_KEY"] = "@SwachhPetrolPump#?NIC*#2017!123";
    map["VAL_1"] = "@SwachhPetrolPum";
    map["VAL_2"] = "p#?NIC*#2017";
    map["IV"] = "@1B2c3D4e5F6g7H8";

    map["PACKAGE"] = "com.nic.mparivahan";
    map["APP_NAME"] = "mParivahan";
    map["BUILD_TYPE"] = "release";

    return map;
}

jstring getBuildType(JNIEnv *env)
{
    jclass cls = env->FindClass("com/nic/mparivahan/BuildConfig");
    if (cls != NULL) {
        jfieldID buildTypeJFieldID = env->GetStaticFieldID(cls, "BUILD_TYPE", "Ljava/lang/String;");
        return (jstring) env->GetStaticObjectField(cls, buildTypeJFieldID);
    }
    return env->NewStringUTF("com/nic/mparivahan/BuildConfig");

}


extern "C"
jstring JNICALL
Java_com_nic_mparivahan_wrapper_APIHelper_getValue(JNIEnv *env, jobject instance,jstring pathName_) {
    return getData(env, pathName_);
}



jstring getData(JNIEnv *pEnv, jstring pathName)
{
    const char *path;
    path = (pEnv)->GetStringUTFChars(pathName, NULL);

    if (equals(pEnv, pathName, pEnv->NewStringUTF("SYSTEM_BUILD_TYPE")))
    {
        return getBuildType(pEnv);
    }
    else {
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


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getVahanStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/wrapperapi-stg/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getVahanPro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/mparivahan/wrapperapi/");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getSarthiStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/wrapperapi-stg/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getSarthiPro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/mparivahan/wrapperapi/");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenMasterStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/masterapi-stg/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenMasterPro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/mparivahan/masterapi/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenAlertStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/alertsapi-stg/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenAlertPro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/mparivahan/alertsapi/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenCitizenStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/citizenapi-stg/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenCitizenPro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/mparivahan/citizenapi/");
}



extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenVirtualDocStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/virtualapi-stg/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenVirtualDocPro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/mparivahan/virtualapi/");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenNrapiStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/nrapi-stg/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenNrapiPro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/mparivahan/nrapi/");
}



extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenReportStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/reportaccidentapi-stg/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenReportPro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/mparivahan/reportaccidentapi/");
}




extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenTrafficStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/trafficviolationapi-stg/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenTrafficPro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/mparivahan/trafficviolationapi/");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenSosStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/sosapi-stg/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenSosPro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/mparivahan/sosapi/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenAuditStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/auditapi-stg/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenAuditPro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/mparivahan/auditapi/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getEchallanStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/wrapperapi-stg/echallan/echallanapi/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getEchallanPro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/mparivahan/wrapperapi/echallan/echallanapi/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getEchallanLogStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/auditapi-stg/service/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getPagesStg(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("https://staging.parivahan.gov.in/mstatic/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getPagesPro(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("https://mparivahan.parivahan.gov.in/mstatic/");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getVahanFormStg(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("https://staging.parivahan.gov.in/vahancapi-common/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getVahanFormPro(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/vahancapi/common/service/");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getVahanApplStatustg(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/wrapperapi-stg/vahan/knowapplservicenextgen/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getVahanApplStatuPro(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/wrapperapi/vahan/knowapplservicenextgen/");

}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getAuth(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("ub");

}

/*
extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getUsernameProd(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("8AQuuAynlYZkbgDwIB3rdQTCCdpAMYYr/dB+eKa4moyY85LNTkzygfZJWTR+ZP2w");

}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getPasswordProd(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("J7txF8RQWyvfcyQ+rMpltN6t0JnZ48Afqu4mZGJMXXyY85LNTkzygfZJWTR+ZP2w");

}
*/

/*
extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getUsernameProd(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("An70cMEBXJqx4GTKkugQnp+6ZRswlMmNTbXFKAZ3zjqY85LNTkzygfZJWTR+ZP2w");

}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getPasswordProd(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("gY0KT6X75RhtI5yiXwv7yVldfrfT0Bk8HpTDFw+zlwKY85LNTkzygfZJWTR+ZP2w");

}
*/


// changed at 22-04-2024

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getUsernameProd(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("7uWHi9aaXb3+Z2Z/S9W/WVrHt1i5++FWDh/2d2T9qteY85LNTkzygfZJWTR+ZP2w");

}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getPasswordProd(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("6rMOojI2a54O6dDTjsx1o3LkHC2W75yqQ4d5I5LdyLOY85LNTkzygfZJWTR+ZP2w");

}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getUsernameStg(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("Ox9qYW4nVOFtw/obJJCTjWnP4nDA77lUu+Ngd6FL8OeY85LNTkzygfZJWTR+ZP2w");

}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getPasswordStg(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("0gC5Xg8dw88Xms+9VEPmjz0fDW8VaEKfYFpDwGn7Lf+Y85LNTkzygfZJWTR+ZP2w");

}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getPaymentUrlStg(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("https://164.100.69.249:8443/payments/");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getImageViewStg(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("http://staging.parivahan.gov.in/");
}



extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNapixJar(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("MUBAMzU3MSYmOTMxNw==");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getPaymentUrlProd(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("https://sarathi.parivahan.gov.in/paymentscov/");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getImageViewProd(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("http://sarathi.parivahan.gov.in/");
}
extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getPayTaxStg(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("https://staging.parivahan.gov.in/vahancapi-tax/api/");

}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNapixKeyUser(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("MUBAMzU3MSYmOTMxN05LTA==");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getDPTNoticeStg(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/wrapperapi-stg/noticeapi/");

}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNapixBase1(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNapixBase2(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_echallanPaymentStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://echallan.parivahan.gov.in/mparivahan-api/payment?");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_echallanPaymentPro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://echallan.parivahan.gov.in/mparivahan-api/payment?");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_sarthiDMSUrl(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("http://sarathi.parivahan.gov.in/");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_sarthiDMSKey(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("6D6C069D681B40DBF95CAD7B3ED71BE1A46F0A7036BC711860B00BAAE50FE8A4%21TZFIMZbTiUtqXMfARJ1DGgyNicWFwYkwTA0ip%2FQ8Wns%3D");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_sarthiKey(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("dlari$#@\$G#2033@");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenLanguageStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/languageapi-stg/service/");
}
extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenLanguagePro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://delhigw.napix.gov.in/nic/parivahan/mparivahan/languageapi/service/");
}
extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenMonitorStg(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("https://staging.parivahan.gov.in/audit-stg/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenMonitorPro(JNIEnv *env, jobject instance) {
    return env->NewStringUTF("https://mparivahan.parivahan.gov.in/audit/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenBannerStg(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://staging.parivahan.gov.in/master-stg/apis/");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNexGenBannerPro(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("https://mparivahan.parivahan.gov.in/master/apis/");
}

/*
extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getNextGenAuth(JNIEnv *env, jobject instance, jstring value)
{
    jint i  = value.

    return value;
}
*/

extern "C" JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getResUrl(JNIEnv *env, jobject, jstring input)
{
    const char *inputStr = env->GetStringUTFChars(input, nullptr);
    std::string str(inputStr);
    std::reverse(str.begin(), str.end());
    std::string a = str.substr(0, 4);
    std::string b = str.substr(str.length() - 4);
    std::string result = a + b;
    env->ReleaseStringUTFChars(input, inputStr);
    return env->NewStringUTF(result.c_str());
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getPayment(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("!~)#@*&^");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getH(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("timestamp");
}



extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_VahanServices_VahanTransferOwnerView_VahanTransferOfOwnership_SellerAndBuyer_SellerView_DataOpt_DataHandler_getPayment(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("!~)#@*&^");
}

extern "C" JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_VahanServices_VahanTransferOwnerView_VahanTransferOfOwnership_SellerAndBuyer_SellerView_DataOpt_DataHandler_getResUrl(JNIEnv *env, jobject, jstring input)
{
    const char *inputStr = env->GetStringUTFChars(input, nullptr);
    std::string str(inputStr);
    std::reverse(str.begin(), str.end());
    std::string a = str.substr(0, 4);
    std::string b = str.substr(str.length() - 4);
    std::string result = a + b;
    env->ReleaseStringUTFChars(input, inputStr);
    return env->NewStringUTF(result.c_str());
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getConst(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("0012MAC");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_getSigToken(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("54208E16EE9D321F5485A4C256B4EBA2D4044CAAD28255D25578B50C190BD9AB");
}



extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_AD9903(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("aadharData");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_DLD0034(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("DLDetails");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_DL0023(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("DL");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_DOB002(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("dob");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_MN0012(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("aadhaarLastFourDigitMobileNo");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_NPU(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("napix.gov.in");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_NPK(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("sha256/992f36c10de9be0ada3818de88ccb774354160ac602c9322a4a4d8ba3d52e902");
}



extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_PermitKey(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("qKzu88J9Y1EgjA1Zsx4RqUhHhBokydd/PVNzEx5RiDY=");

}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_EcQr001(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("E@CHALLAN*#2017!");

}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_MParivahanDB(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("M_PARIVAHAN_DB");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_NChallanGrant(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("28a460ce9655446161945ddfd59ead65");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_NChallanScope(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("5b9992f611625ba1a38e0af88a809e62");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_ek1824(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("E@CHALLAN*#2017$");
}




extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_UserLogin(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("service/getUserLoginToken");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_SendSmsAlert(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("service/forwardOTPAlerts");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_VerifySMSOtp(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("service/validateOTPAlerts");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_ReSendSMSAlerts(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("service/reGenerateOTPAlerts");
}



extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_ValidateRC(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("service/vindicateRc");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_GetLicenceDetails(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("service/getLicenceDetails");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_VirtualRC(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("service/implicitRC");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIController_GetSearchDocDetails(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("service/getSearchDocDetails");
}
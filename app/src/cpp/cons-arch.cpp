#include <jni.h>
#include <string>
#include <iostream>
#include <math.h>
#include <unordered_map>
#include <android/log.h>
#include <string.h>

#define  LOG_TAG    "ClientTAG"


// Method Declarations
extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_dropDlTable(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("DROP TABLE IF EXISTS RC_DETAILS_TABLE");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_rcDropShareTable(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("DROP TABLE IF EXISTS RC_SHARING_TABLE");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_dlDetailsTable(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("DROP TABLE IF EXISTS DL_DETAILS_TABLE");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_rcRecenTable(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("DROP TABLE IF EXISTS RECENT_SEARCH_TABLE");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_rcTable(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("create table RC_DETAILS_TABLE ( ID integer primary key autoincrement, RC_ID text NOT NULL unique, RC_DOC_Id text NOT NULL unique, RC_DETAILS blob, RC_STATUS integer DEFAULT 0);");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_dlTable(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("create table DL_DETAILS_TABLE ( ID integer primary key autoincrement, DL_ID text NOT NULL unique, DL_DETAILS blob, DL_DOC_Id text, DL_DOB text);");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_rcShareTable(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("create table RC_SHARING_TABLE ( ID integer primary key autoincrement, RC_ID text NOT NULL, RC_SHARING_DETAILS blob, IS_RC_SHARED integer DEFAULT 0, SHARED_MOBILE_NO text NOT NULL, RC_STATUS integer DEFAULT 0);");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_recentSearchTable(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("create table RECENT_SEARCH_TABLE ( ID integer primary key autoincrement, RECENT_SEARCH_NUMBER text NOT NULL, RECENT_SEARCH_USER_NAME text NOT NULL, RECENT_SEARCH_TYPE text, RECENT_SEARCH_IMAGE text NOT NULL, RECENT_SEARCH_TIME_STAMP text NOT NULL);");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_rcQuery(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("select * from RC_DETAILS_TABLE WHERE ");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_rcId(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("select RC_ID from RC_DETAILS_TABLE");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_getRCList(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("select RC_ID, RC_DETAILS from RC_DETAILS_TABLE");
}



extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_getRecentList(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("Select RECENT_SEARCH_NUMBER, RECENT_SEARCH_USER_NAME, RECENT_SEARCH_IMAGE from RECENT_SEARCH_TABLE WHERE RECENT_SEARCH_TYPE");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_dlSelQuery(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("select * from DL_DETAILS_TABLE WHERE DL_ID");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_dlDetails(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("select * from DL_DETAILS_TABLE WHERE DL_ID");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_dlDetTable(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("select * from DL_DETAILS_TABLE WHERE ");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_rcDetTable(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("select RC_ID, RC_DETAILS from RC_DETAILS_TABLE WHERE ");
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_setrcDetTable(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("select RC_ID, RC_DETAILS from RC_DETAILS_TABLE");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_setrcDetTable1(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("select RC_ID, RC_DETAILS from RC_DETAILS_TABLE");
}


extern "C"
JNIEXPORT jstring JNICALL
Java_com_nic_mparivahan_APIConstant_rcDetail20(JNIEnv *env, jobject instance)
{
    return env->NewStringUTF("select * from RC_DETAILS_TABLE WHERE ");
}











































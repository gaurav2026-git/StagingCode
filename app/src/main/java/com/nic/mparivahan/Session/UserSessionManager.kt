package com.nic.mparivahan.Session

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys

class UserSessionManager {
    lateinit var pref: SharedPreferences
    lateinit var editor: SharedPreferences.Editor
    lateinit var con: Context
    var PRIVATE_MODE: Int = 0


    constructor(con: Context?)
    {
        if (con != null)
        {
            this.con = con
        }
        if (con != null)
        {
            val masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)
         //   pref = con.getSharedPreferences(PREF_NAME, PRIVATE_MODE)


            pref = EncryptedSharedPreferences.create(
                    PREF_NAME,
                    masterKeyAlias,
                    con,
                    EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                    EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            )

        }
        editor = pref.edit()
    }

    companion object {
        val PREF_NAME: String = "NexGen"
        val PREF_ID: String = "citizenId"
        val KEY_MOBILRNO: String = "ctzMobile"
        val KEY_NAME: String = "ctzDispName"
        val KEY_EMAIL: String = "ctzEmail"
        val KEY_MPIN: String = "MPIN"
        val KEY_LoginStatus: String = "LoginStaus"
        val KEY_BLOOD_GROUP: String = "blood_group"
        val STATE_CODE: String = "state_code"
        val Token: String = "Token"
        val FireBaseToken: String = "FireBaseToken"
        val CitizenToken: String = "CitizenToken"
        val CtzMpinStatus: String = "ctzMpinStatus"
        val PROFILE_IMG: String = "profile_img"
        val KEY_Height: String = "userHeight"
        val KEY_Weight: String = "userWeight"
        val KEY_Gender: String = "userGender"
        val KEY_DOB: String = "userdob"
        val AppVersion: String = "appversion"
        val CHALLANNAPIX: String = "echallanN"

    }


    fun savedob(
            dob: String
    ) {
        editor.putString(KEY_DOB, dob)
        editor.commit()
    }
    fun saveAppVersion(version: String)
    {
        editor.putString(AppVersion, version)
        editor.commit()
    }
    fun getDOB(): String
    {
        return pref.getString(KEY_DOB, "").toString();
    }
    fun getAppVersion(): String
    {
        return pref.getString(AppVersion, "0").toString();
    }

    fun saveGender(
            gender: String
    ) {
        editor.putString(KEY_Gender, gender)
        editor.commit()
    }

    fun getGender(): String
    {
        return pref.getString(KEY_Gender, "M").toString();
    }



    fun saveBloodGroup(
        blood_group: String
    ) {
        editor.putString(KEY_BLOOD_GROUP, blood_group)
        editor.commit()
    }

    fun saveToken(napToken: String)
    {
        editor.putString(Token, napToken)
        editor.commit()
    }
    fun saveChallanToken(Token: String)
    {
        editor.putString(CHALLANNAPIX, Token)
        editor.commit()
    }
    fun getTokenChallan(): String
    {
        return pref.getString(CHALLANNAPIX, "0").toString();
    }




    fun getToken(): String
    {
        return pref.getString(Token, "0").toString();
    }


    fun saveCitizenToken(citizen: String)
    {
        editor.putString(CitizenToken, citizen)
        editor.commit()
    }


    fun getCitizenToken(): String
    {
        return pref.getString(CitizenToken, "").toString();
    }


    fun saveDeviceToken(device: String)
    {
        editor.putString(FireBaseToken, device)
        editor.commit()
    }

    fun getDeviceToken():String
    {
        return pref.getString(FireBaseToken, "0").toString();
    }




    fun getBloodGroup(): String {
        return pref.getString(KEY_BLOOD_GROUP, "0").toString();
    }

    fun getCitizMpinStatus(): Boolean
    {
        return pref.getBoolean(CtzMpinStatus, false)
    }


    fun createUserSession(
            id: String,
            mobile_no: String,
            name: String?,
            email: String?,
            mpin: String,
            state_code: String?,
            status: Boolean?, mpinStatus: Boolean?
    ) {
        editor.putString(KEY_MOBILRNO, mobile_no)
        editor.putString(KEY_NAME, name)
        editor.putString(KEY_EMAIL, email)
        editor.putString(KEY_MPIN, mpin)
        editor.putString(PREF_ID, id)
        editor.putString(STATE_CODE, state_code)
        if (mpinStatus != null)
        {
            editor.putBoolean(CtzMpinStatus, mpinStatus)
        }


        if (status != null)
        {
            editor.putBoolean(KEY_LoginStatus, status)
        }
        editor.commit()
    }


    fun editTheMpin(mobile_no: String, mpin: String) {
        editor.putString(KEY_MOBILRNO, mobile_no)
        editor.putString(KEY_MPIN, mpin)
        editor.commit()
    }

    fun changedMpin(mPin: String){
        editor.putString(KEY_MPIN, mPin)
        editor.commit()
    }


    fun saveProfileImg(imagePath: String)
    {
        editor.putString(PROFILE_IMG, imagePath)
        editor.commit()
    }

    fun saveHeight(imagePath: String)
    {
        editor.putString(KEY_Height, imagePath)
        editor.commit()
    }

    fun saveWeight(imagePath: String)
    {
        editor.putString(KEY_Weight, imagePath)
        editor.commit()
    }

    fun saveState(state_code: String)
    {
        editor.putString(STATE_CODE, state_code)
        editor.commit()
    }


    fun saveName(name: String)
    {
        editor.putString(KEY_NAME, name)
        editor.commit()
    }


    fun saveEmail(imagePath: String)
    {
        editor.putString(KEY_EMAIL, imagePath)
        editor.commit()
    }



    fun getHeight(): String {
        return pref.getString(KEY_Height, "0").toString()
    }


    fun getWeight(): String {
        return pref.getString(KEY_Weight, "0").toString()
    }

    fun getProfileImg(): String {
        return pref.getString(PROFILE_IMG, "0").toString()
    }

    fun isloggin(): Boolean {
        return pref.getBoolean(KEY_LoginStatus, false);
    }

    fun getMobileNo(): String {
        return pref.getString(KEY_MOBILRNO, null).toString();
    }

    fun getMpin(): String {
        return pref.getString(KEY_MPIN, null).toString();
    }

    fun getName(): String {
        return pref.getString(KEY_NAME, "Guest User").toString();
    }

    fun getEmail(): String {
        return pref.getString(KEY_EMAIL, "NA").toString();
    }

    fun getStateCode(): String {
        return pref.getString(STATE_CODE, "DL").toString();
    }


    fun getID(): String {
        return pref.getString(PREF_ID, null).toString();
    }

    fun logoutUser() {
        // Clearing all user data from Shared Preferences

        editor.clear().apply()
        editor.commit()

    }


}








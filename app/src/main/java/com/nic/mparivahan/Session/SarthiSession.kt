package com.nic.mparivahan.Session

import android.content.Context
import android.content.SharedPreferences

class SarthiSession {
    lateinit var pref: SharedPreferences
    lateinit var editor: SharedPreferences.Editor
    lateinit var con: Context
    var PRIVATE_MODE: Int = 0

    constructor(con: Context?) {
        if (con != null) {
            this.con = con
        }
        if (con != null) {
            pref = con.getSharedPreferences(PREF_NAME, PRIVATE_MODE)
        }
        editor = pref.edit()
    }

    companion object {
        val PREF_NAME: String = "Sarthi_Pagging"
        val name: String = "Service_Name"
        val code: String = "Service_Code"
        val stateCode: String = "State_Code"
        val idpValue: String = "idpValue"
        val saveCatValue: String = "saveCatValue"
        val rtoValue: String = "rtoValue"

        val eKYCId: String = "eKYCId"
        val eKYCOpted: String = "eKYCOpted"
        val eKYCGender: String = "eKYCGender"
        val eKYCapplicantPhoto: String = "eKYCapplicantPhoto"

        val mobileNumber: String = "mobileNumber"
        val mobileNumberFlow: String = "mobileNumberFlow"


    }

    fun getMobileFLow(): String {
        return pref.getString(mobileNumberFlow, "")?.toString()!!
    }

    fun saveMobileFlow(mob_flow: String) {
        editor.putString(mobileNumberFlow, mob_flow)
        editor.commit()
    }

    fun getMobileNo(): String {
        return pref.getString(mobileNumber, "")?.toString()!!
    }

    fun saveMobileNo(mobile_number: String) {
        editor.putString(mobileNumber, mobile_number)
        editor.commit()
    }



    fun getStateCode(): String {
        return pref.getString(stateCode, "")?.toString()!!
    }

    fun saveStateCode(state_code: String) {
        editor.putString(stateCode, state_code)
        editor.commit()
    }

    fun savePage(name_service: String, code_service: String) {
        editor.putString(name, name_service)
        editor.putString(code, code_service)

        editor.commit()
    }

    fun getPaging(): String {
        return pref.getString(name, "")?.toString()!!
    }


    fun getCode(): String {
        return pref.getString(code, "0")?.toString()!!
    }


    fun getName(): String {
        return pref.getString(name, "")?.toString()!!
    }

    fun logoutUser() {

        // Clearing all user data from Shared Preferences
        editor.clear()
        editor.commit()

    }

    fun saveIdpValue(idp_Value: String) {
        editor.putString(idpValue, idp_Value)
        editor.commit()
    }

    fun getIdpValue(): String {
        return pref.getString(idpValue, "0")?.toString()!!
    }

    fun saveAppCatValue(save_cat_value: String) {
        editor.putString(saveCatValue, save_cat_value)
        editor.commit()
    }

    fun getAppCatValue(): String {
        return pref.getString(saveCatValue, "0")?.toString()!!
    }

    fun saveRtoValue(rto_value: String) {
        editor.putString(rtoValue, rto_value)
        editor.commit()
    }

    fun getRtoValue(): String {
        return pref.getString(rtoValue, "NA").toString()
    }

    fun saveKyc(id: String, opted: String, gender: String, photo: String) {
        editor.putString(eKYCId, id)
        editor.putString(eKYCOpted, opted)
        editor.putString(eKYCGender, gender)
        editor.putString(eKYCapplicantPhoto, photo)

        editor.commit()
    }

    fun getKycId(): String {
        return pref.getString(eKYCId, "NA")?.toString()!!
    }

    fun getKycOpted(): String {
        return pref.getString(eKYCOpted, "N")?.toString()!!
    }

    fun getKycGen(): String {
        return pref.getString(eKYCGender, "NA")?.toString()!!
    }

    fun getKycPh(): String {
        return pref.getString(eKYCapplicantPhoto, "0")?.toString()!!
    }

}








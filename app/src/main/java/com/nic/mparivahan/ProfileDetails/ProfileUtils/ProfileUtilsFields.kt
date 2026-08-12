package com.nic.mparivahan.ProfileDetails.ProfileUtils

import android.util.Log
import org.json.JSONObject
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class ProfileUtilsFields {
    companion object {

        fun updateRequestParams(
            cpRecordId: Long, cpCtzId: Long, cpBloodGrp: String, cpDob: String,
            cpGender: String, cpHeight: Int, cpWeight: Int): JSONObject {

            val json = JSONObject()

            json.put("cpRecordId", cpRecordId)
            json.put("cpCtzId", cpCtzId)
            json.put("cpBloodGrp", cpBloodGrp.trim())
            json.put("cpDob", cpDob.trim())
            json.put("cpGender", cpGender.trim())
            json.put("cpHeight", cpHeight)
            json.put("cpWeight", cpWeight)

            val mUpdateProfile = JSONObject()
            mUpdateProfile.put("mparCitizenProfile", json)

           // Log.d("mUpdateProfile", mUpdateProfile.toString())
            return mUpdateProfile
        }


        fun profileRequestParams(
            userDob: String, userHeight: Int, userWeight: Int, userId: Int,
            userBlood: String, userGender: String
        ): JSONObject {
            val json = JSONObject()

            json.put("cpBloodGrp", userBlood.trim())
            json.put("cpCtzId", userId)
            json.put("cpDob", userDob.trim())
            json.put("cpGender", userGender.trim())
            json.put("cpHeight", userHeight)
            json.put("cpWeight", userWeight)

            val saveProfileObject = JSONObject()
            saveProfileObject.put("mparCitizenProfile", json)

        //    Log.d("json_String", saveProfileObject.toString())
            return saveProfileObject
        }

        fun getCitizenProfile(cpCtzId: Long,did:String,mdid:String,tid:String): JSONObject {
            val json = JSONObject()
            json.put("cpCtzId", cpCtzId)
            val getProfile = JSONObject()
            getProfile.put("mparCitizenProfile", json)
            getProfile.put("did", did)
            getProfile.put("mid", mdid)
            getProfile.put("tid", tid)
            return getProfile
        }

        fun getBloodMasterRequestParam(): JSONObject
        {
            val json = JSONObject()
            return json
        }

        fun getImgRequestParams(cpCtzId: Long, imgPath: String,ctzMpinStatus:Boolean) : JSONObject {
            val json = JSONObject()
            json.put("ctzRecordId", cpCtzId)
            json.put("ctzMpinStatus", ctzMpinStatus)
            json.put("ctzImage", imgPath)
            val mainObj = JSONObject()
            mainObj.put("mparCitizenUser", json)
            return mainObj
        }

        fun getImgFetchReqParams(cpCtzId: Long,ctzMpinStatus:Boolean) : JSONObject
        {
            val json = JSONObject()
            json.put("ctzRecordId", cpCtzId)
            json.put("ctzMpinStatus", ctzMpinStatus)
            val mainObj = JSONObject()
            mainObj.put("mparCitizenUser", json)
            return mainObj
        }

        fun saveState(ctzRecordId: Long, ctzmobile: String, ctzDispName : String,
                      ctzEmail : String, ctzStateCd : String,ctzMpinStatus:Boolean,did:String,mdid:String,tid:String,mpin:String) : JSONObject
        {
            val json = JSONObject()
            json.put("ctzRecordId", ctzRecordId)
            json.put("ctzMobile", ctzmobile)
            json.put("ctzDispName", ctzDispName)
            json.put("ctzEmail", ctzEmail)
            json.put("ctzMpinStatus", ctzMpinStatus)
            json.put("ctzStateCd", ctzStateCd)
            json.put("ctzMpin", mpin)

            val mparCitizenUser = JSONObject()
            mparCitizenUser.put("mparCitizenUser", json)
            mparCitizenUser.put("did", did)
            mparCitizenUser.put("mid", mdid)
            mparCitizenUser.put("tid", tid)


            // Log.d("UpdateSateRequest", mparCitizenUser.toString())
            return mparCitizenUser
        }


        fun mPimParam(ctzRecordId: Long, ctzmobile: String, ctzDispName : String,
                      ctzEmail : String, ctzStateCd : String,ctzMpinStatus:Boolean,did:String,mdid:String,tid:String,mpin:String) : JSONObject
        {

            val currentDateTime = LocalDateTime.now()
            val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm:ss a")
            val formattedDateTime = currentDateTime.format(formatter)

            val json = JSONObject()
            json.put("ctzRecordId", ctzRecordId)
            json.put("ctzMobile", ctzmobile)
            json.put("ctzDispName", ctzDispName)
            json.put("ctzEmail", ctzEmail)
            json.put("ctzMpinStatus", ctzMpinStatus)
            json.put("ctzStateCd", ctzStateCd)
            json.put("ctzMpin", mpin)
            json.put("ctzMpinAttempts", 0)
            json.put("ctzStatus", 1)
            json.put("ctzCreatedAt", formattedDateTime)
            json.put("ctzMpinFailed", 0)

            val mparCitizenUser = JSONObject()
            mparCitizenUser.put("mparCitizenUser", json)
            mparCitizenUser.put("did", did)
            mparCitizenUser.put("mid", ctzmobile)
            mparCitizenUser.put("sid", tid)
            return mparCitizenUser
        }

        fun mPinUpdateReq(ctzRecordId: Long, ctzmobile: String, ctzDispName : String,
                      ctzEmail : String, ctzStateCd : String,ctzMpinStatus:Boolean,did:String,mdid:String,tid:String,mpin:String) : JSONObject
        {

            val currentDateTime = LocalDateTime.now()
            val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm:ss a")
            val formattedDateTime = currentDateTime.format(formatter)

            val json = JSONObject()
            json.put("ctzRecordId", ctzRecordId)
            json.put("ctzMobile", ctzmobile)
            json.put("ctzDispName", ctzDispName)
            json.put("ctzEmail", ctzEmail)
            json.put("ctzMpinStatus", ctzMpinStatus)
            json.put("ctzStateCd", ctzStateCd)
            json.put("ctzMpin", mpin)
            json.put("ctzMpinAttempts", 0)
            json.put("ctzStatus", 1)
            json.put("ctzCreatedAt", formattedDateTime)
            json.put("ctzMpinFailed", 0)

            val mparCitizenUser = JSONObject()
            mparCitizenUser.put("mparCitizenUser", json)
            mparCitizenUser.put("did", did)
            mparCitizenUser.put("mid", ctzmobile)
            mparCitizenUser.put("tid", tid)
            return mparCitizenUser
        }



    }
}
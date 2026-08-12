package com.nic.mparivahan.Citizen.Utility

import android.app.Dialog
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.util.Log
import android.view.Window
import android.widget.ImageView
import android.widget.VideoView
import com.nic.mparivahan.R
import org.json.JSONArray
import org.json.JSONObject
import java.lang.Integer.parseInt

class OffenceUtilFields {

    companion object {

        fun getRequestParam(
            userId: String,
            disticId: String,
            location: String,
            locLat: String,
            loc: String,
            locLong: String,
            offenceId: Int,
            regNo: String,
            remarks: String,
            stateCode: String,
            updatedByName: String,
            uploadedImgValue: String,
            imageFileName: String,
            uploadedVideoFilePath: String,
            videoFileName: String,
            rcVerified: Boolean,
            mid: String,
            did: String, tid: String

        ): JSONObject {
            val json = JSONObject()
            json.put("violCitizenId", userId.toLong())
            json.put("violDistId", parseInt(disticId))
            json.put("violGaddr", location)
            json.put("violLatitude", locLat)
            json.put("violLocation", loc)
            json.put("violLongitude", locLong)
            json.put("violOffenceId", offenceId)
            json.put("violRegnNo", regNo)
            json.put("violRemarks", remarks)
            json.put("violStateCd", stateCode)
            json.put("violUpdatedBy", updatedByName)
            json.put("violVhclVrfd", rcVerified)

            val mparCitizenViolation = JSONObject()

            mparCitizenViolation.put("mparCitizenViolation", json)
            mparCitizenViolation.put("did", did)
            mparCitizenViolation.put("mid", mid)
            mparCitizenViolation.put("tid", tid)


            if (uploadedImgValue.isNotEmpty() || uploadedVideoFilePath.isNotEmpty()) {
                val mediaObj = JSONObject()
                val mediaArray = JSONArray()

                if (uploadedImgValue.isNotEmpty()) {
                    mediaObj.put("evidenceType", "IMG")
                    mediaObj.put("evidenceName", imageFileName)
                    mediaObj.put("evidenceVal", uploadedImgValue)
                    mediaArray.put(mediaObj)
                }
                val mediaVideoObj = JSONObject()
                if (uploadedVideoFilePath.isNotEmpty()) {
                    mediaVideoObj.put("evidenceType", "VID")
                    mediaVideoObj.put("evidenceName", videoFileName)
                    mediaVideoObj.put("evidenceVal", uploadedVideoFilePath)
                    mediaArray.put(mediaVideoObj)
                }
                mparCitizenViolation.put("evidences", mediaArray)
            }

            Log.d("request", mparCitizenViolation.toString())

            return mparCitizenViolation
        }

        fun getOffenceDetails(userId: String, startDate: String, endDate: String): JSONObject {
            val json = JSONObject()

            json.put("violCitizenId", parseInt(userId))

            val mparCitizenViolation = JSONObject()
            mparCitizenViolation.put("mparCitizenViolation", json)
            mparCitizenViolation.put("startDate", startDate)
            mparCitizenViolation.put("endDate", endDate)

         //   Log.d("_off_list", mparCitizenViolation.toString())

            return mparCitizenViolation
        }

        fun submitOffenceFeedback(
            feedbackRemarks: String,
            feedbackViolationId: String
        ): JSONObject {
            val json = JSONObject()

            json.put("feedbackRemarks", feedbackRemarks)
            json.put("feedbackViolationId", parseInt(feedbackViolationId))

            val mparCitizenViolation = JSONObject()
            mparCitizenViolation.put("mparViolationFeedback", json)

          //  Log.d("submitOffenceFeedback", mparCitizenViolation.toString())

            return mparCitizenViolation
        }

        fun submitAccReport(
            userId: String,
            disticId: String,
            location: String,
            locLat: String,
            loc: String,
            locLong: String,
            regNo: String,
            remarks: String,
            stateCode: String,
            updatedByName: String,
            uploadedImgValue: String,
            imageFileName: String,
            uploadedVideoFilePath: String,
            videoFileName: String,
            rcVerified: Boolean,
            mid : String,
            did : String,
            tid : String
        ): JSONObject {
            val json = JSONObject()

            json.put("accdCitizenId", userId.toLong())
            json.put("accdDistId", parseInt(disticId))
            json.put("accdGaddr", location)
            json.put("accdLatitude", locLat)
            json.put("accdLocation", loc)
            json.put("accdLongitude", locLong)
            json.put("accdRegnNo", regNo)
            json.put("accdRemarks", remarks)
            json.put("accdStateCd", stateCode)
            json.put("accdUpdatedBy", updatedByName)
            json.put("accdVhclVrfd", rcVerified)
            val mparCitizenViolation = JSONObject()
            mparCitizenViolation.put("mparCitizenAccident", json)

            if (uploadedImgValue.isNotEmpty() || uploadedVideoFilePath.isNotEmpty()) {
                val mediaObj = JSONObject()
                val mediaArray = JSONArray()

                if (uploadedImgValue.isNotEmpty()) {
                    mediaObj.put("evidenceType", "IMG")
                    mediaObj.put("evidenceName", imageFileName)
                    mediaObj.put("evidenceVal", uploadedImgValue)
                    mediaArray.put(mediaObj)
                }
                val mediaVideoObj = JSONObject()
                if (uploadedVideoFilePath.isNotEmpty()) {
                    mediaVideoObj.put("evidenceType", "VID")
                    mediaVideoObj.put("evidenceName", videoFileName)
                    mediaVideoObj.put("evidenceVal", uploadedVideoFilePath)
                    mediaArray.put(mediaVideoObj)
                }
                mparCitizenViolation.put("evidences", mediaArray)

                mparCitizenViolation.put("did", did)
                mparCitizenViolation.put("mid", mid)
                mparCitizenViolation.put("tid", tid)
            }
            return mparCitizenViolation
        }

        fun getAccidentDetails(userId: String, startDate: String, endDate: String): JSONObject {
            val json = JSONObject()

            json.put("accdCitizenId", userId.toLong())

            val mAccidentReport = JSONObject()
            mAccidentReport.put("mparCitizenAccident", json)
            mAccidentReport.put("startDate", startDate)
            mAccidentReport.put("endDate", endDate)

       //     Log.d("_acc_list", mAccidentReport.toString())

            return mAccidentReport
        }

        fun saveAccidentFeedback(
            feedbackRemarks: String,
            feedbackAccidentId: String
        ): JSONObject {
            val json = JSONObject()

            json.put("feedbackRemarks", feedbackRemarks)
            json.put("feedbackAccidentId", parseInt(feedbackAccidentId))

            val mparAccidentFeedback = JSONObject()
            mparAccidentFeedback.put("mparAccidentFeedback", json)

          //  Log.d("submitOffenceFeedback", mparAccidentFeedback.toString())
            return mparAccidentFeedback
        }

        fun getAccidentFeedback(
            feedbackAccidentId: String
        ): JSONObject {
            val json = JSONObject()

            json.put("feedbackAccidentId", feedbackAccidentId)

            val mparAccidentFeedback = JSONObject()
            mparAccidentFeedback.put("mparAccidentFeedback", json)

        //    Log.d("mparAccidentFeedback", mparAccidentFeedback.toString())
            return mparAccidentFeedback
        }


        fun getTrafficFeedback(
            feedbackViolationId: String
        ): JSONObject {
            val json = JSONObject()
            json.put("violRecordId", feedbackViolationId)
      //      Log.d("mparViolationFeedback", json.toString())
            return json
        }

        fun getVoilationEvidenceRequest(
            violationId: String
        ): JSONObject {
            val json = JSONObject()
            json.put("violRecordId", violationId)
          //  Log.d("mparViolationFeedback", json.toString())
            return json
        }

        fun getAccidentVoilationEvidenceRequest(
            violationId: String
        ): JSONObject {
            val json = JSONObject()
            json.put("accId", violationId)
        //    Log.d("mparViolationFeedback", json.toString())
            return json
        }


        fun getLastViolation(
            ctzIdVal: String
        ): JSONObject {
            val ctzId = JSONObject()
            ctzId.put("ctzId", ctzIdVal.toLong())
         //   Log.d("last_vio_record", ctzId.toString())
            return ctzId
        }

        fun getItmsRequest(
            stateCode: String
        ): JSONObject {
            val ctzId = JSONObject()
            ctzId.put("state", stateCode)
            //   Log.d("last_vio_record", ctzId.toString())
            return ctzId
        }


        fun getLastAccident(
            ctzIdVal: String
        ): JSONObject {
            val ctzId = JSONObject()
            ctzId.put("ctzId", ctzIdVal.toLong())
        //    Log.d("last_acc_record", ctzId.toString())
            return ctzId
        }

        fun getDasboardRecords(
            ctzIdVal: String
        ): JSONObject {
            val ctzId = JSONObject()
            ctzId.put("ctzId", ctzIdVal.toLong())
          //  Log.d("last_record", ctzId.toString())
            return ctzId
        }

        fun getAccDasboardRecords(
            ctzIdVal: String
        ): JSONObject {
            val ctzId = JSONObject()
            ctzId.put("ctzId", ctzIdVal.toLong())
         //   Log.d("last_record", ctzId.toString())
            return ctzId
        }

        fun getStates(
            status: String
        ): JSONObject {
            val statesjson = JSONObject()
            return statesjson
        }

        fun getStatesAccident(
        ): JSONObject {
            val state = JSONObject()
            state.put("status","1")
            return state
        }

        fun getVehicleNo(vehicleNo: String, recordId: Long, mid : String, did : String, tid : String): JSONObject {
            val vehicleNoObj = JSONObject()
            vehicleNoObj.put("rcNumber", vehicleNo)
            vehicleNoObj.put("recordId", recordId)
            vehicleNoObj.put("did",did)
            vehicleNoObj.put("mid",mid)
            vehicleNoObj.put("tid",tid)
            return vehicleNoObj
        }
        fun showImageDiloge(context: Context, bitmap: Bitmap) {
            val dialog = Dialog(context)
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
            dialog.setCancelable(false)
            dialog.setContentView(R.layout.imagediloge)
            dialog.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            val image = dialog.findViewById(R.id.myImageView) as ImageView
            image.setImageBitmap(bitmap)
            val closeButton = dialog.findViewById(R.id.closeButton) as ImageView
            closeButton.setOnClickListener {
                dialog.dismiss()
            }
            dialog.show()
        }

        fun showVideoDiloge(context: Context, uri: Uri) {
            val dialog = Dialog(context)
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
            dialog.setCancelable(false)
            dialog.setContentView(R.layout.showvideo)
            dialog.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            val videoview: VideoView = dialog.findViewById(R.id.videoView)
            val closeButton: ImageView = dialog.findViewById(R.id.closeButton)
            closeButton.setOnClickListener {
                dialog.dismiss()
            }

            videoview.setVideoURI(uri)
            videoview.setOnPreparedListener { mediaPlayer ->
                mediaPlayer.start()  // Start playing the video
            }
            videoview.setOnCompletionListener {
                // Handle when video finishes playing
            }

            dialog.show()
        }

        // new API changes
        fun getAccDetails(userId: String, startDate: String, endDate: String): JSONObject {

            val json = JSONObject()
            val mAccidentReport = JSONObject()
            mAccidentReport.put("mparCitizenIrad", json)
            mAccidentReport.put("startDate", startDate)
            mAccidentReport.put("endDate", endDate)

            json.put("iradCitizenId", userId)

            return mAccidentReport
        }

        // new API changes
        fun hospitalList(
            latitude: String,
            longitude: String
        ): JSONObject {
            val json = JSONObject()

            json.put("latitude", latitude)
            json.put("longitude", longitude)

            Log.d("hospital_request", json.toString())
            return json
        }

        // new API changes
        fun submitUpdatedAccReport(
            district_id: String,
            citizen_id: String,
            state_code: String,
            vehicle_regn_no: String,
            citizen_name: String,
            photo: String,
            longitude: String,
            date_time: String,
            remarks: String,
            location_address: String,
            latitude: String,
            district_name: String
        ): JSONObject {
            val json = JSONObject()

            json.put("district_id", district_id)
            json.put("citizen_id", citizen_id)
            json.put("state_code", state_code)
            json.put("vehicle_regn_no", vehicle_regn_no)
            json.put("citizen_name", citizen_name)
            json.put("longitude", longitude)
            json.put("remarks", remarks)
            json.put("date_time", date_time)
            json.put("location_address", location_address)
            json.put("latitude", latitude)
            json.put("district_name", district_name)
            json.put("photo", photo)

            Log.d("new_request", json.toString())
            return json
        }

        // new API changes
        fun getEvidence(
            transactionId: String
        ): JSONObject {
            val json = JSONObject()

            json.put("transaction_id", transactionId)

            Log.d("getEvidence_req", json.toString())
            return json
        }

        fun nodalRequest(stateCode: String): JSONObject {
            val json = JSONObject()

            json.put("ServStateCd", stateCode)
            json.put("status", 1)

            Log.d("nodalRequest", json.toString())
            return json
        }

        fun geoRequest(stateCode : String, disCode : Int): JSONObject {
            val json = JSONObject()

            json.put("ServStateCd", stateCode)
            json.put("status", 1)
            json.put("districtCode", disCode)

            Log.d("repoRequest", json.toString())
            return json
        }

        fun geoDistrict(stateCode: String, district: Int
        ): JSONObject {
            val json = JSONObject()

            json.put("ServStateCd", stateCode)
            json.put("status", 1)
            json.put("districtCode", district)

            Log.d("district req", json.toString())
            return json
        }

        fun distList(stateCode: String): JSONObject {
            val json = JSONObject()

            json.put("ServStateCd", stateCode)
            json.put("status", 1)

            Log.d("district req", json.toString())
            return json
        }

    }
}
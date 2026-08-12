package com.nic.mparivahan.RC.RcUtils

import android.util.Log
import com.nic.mparivahan.Conts.Contstant
import org.json.JSONObject
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.StringTokenizer

class RcUtilFields {

    companion object {
        fun getRequestParam(
            mString: String,
            user_id: String,
            device_id: String,
            mobile_no: String,
            tid: String
        ): JSONObject {
            val json = JSONObject()
            json.put("rcNumber", mString)
            json.put("recordId", user_id.toLong())
            json.put("did", device_id)
            json.put("mid", mobile_no)
            json.put("tid", tid)

            //Protect AI change
//            json.put("cgid", Contstant.keySet)
//            json.put("ctzNonce", Contstant.keyAfterLogin)

            val rcObj = JSONObject()
            rcObj.put("request", json)
            Log.d("request_search", rcObj.toString())
            return json
        }


        fun getReqUpdateRC(
            recordId: String,
            docId: String,
            id: String,
            mid: String,
            tid: String
        ): JSONObject {
            val json = JSONObject()
            json.put("recordId", recordId.toLong())
            json.put("docId", docId.toLong())
            json.put("did", id)
            json.put("mid", mid)
            json.put("tid", tid)

            //Protect AI change
//            json.put("cgid", Contstant.keySet)
//            json.put("ctzNonce", Contstant.keyAfterLogin)
            Log.d("request_implicitRC", json.toString())

            return json
        }


        // new 20-09-2022 - Receive Param
        fun getReceiceRC(
            recordId: String,
            docId: String,
            id: String,
            mid: String,
            tid: String,
            user_id: String
        ): JSONObject {
            val json = JSONObject()
            json.put("recordId", user_id.toLong())
            json.put("docId", docId.toLong())
            json.put("did", id)
            json.put("mid", mid)
            json.put("tid", tid)
            json.put("sharedTo", recordId.toLong())

            return json
        }


        fun geValidateRcParam(
            mString: String,
            user_id: String,
            chasi5: String,
            engine5: String,
            id: String,
            mid: String,
            type: String,
            tid: String
        ): JSONObject {

            val json = JSONObject()
            json.put("rcNumber", mString)
            json.put("recordId", user_id.toLong())
            json.put("chasi5", chasi5)
            json.put("engine5", engine5)
            json.put("did", id)
            json.put("mid", mid)
            json.put("tid", tid)
            json.put("param", type)

            return json
        }

        fun getRequestCreateVirtualDoc(
            citizenId: String,
            docnumber: String,
            device_id: String,
            mobile_no: String,
            tid: String
        ): JSONObject {
            val json = JSONObject()
            json.put("docCtzId", citizenId.toLong())
            json.put("docNumber", docnumber)
            json.put("docType", "RC")
            val rcObj = JSONObject()
            rcObj.put("mparCitizenDoc", json)
            rcObj.put("did", device_id)
            rcObj.put("mid", mobile_no)
            rcObj.put("tid", tid)

            return rcObj
        }


        fun getRequestSharedDoc(
            citizenId: String,
            docnumber: String,
            shared_id: String,
            shared_days: String,
            did: String,
            mobile_no: String,
            tid: String
        ): JSONObject {
            val json = JSONObject()
            json.put("shrdDocType", "RC")
            json.put("shrdDocNumber", docnumber)
            json.put("shrdFromCtz", citizenId.toLong())
            json.put("shrdNdays", shared_days)
            val rcObj = JSONObject()
            rcObj.put("mparCitizenSharedDoc", json)
            rcObj.put("did", did)
            rcObj.put("mid", mobile_no)
            rcObj.put("tid", tid)
            rcObj.put("sharedToMob", shared_id)
            return rcObj
        }


        fun getSharedReciveRequect(
            citizenId: String,
            did: String,
            mdid: String,
            tid: String
        ): JSONObject {
            val rcObj = JSONObject()
            rcObj.put("ctzId", citizenId.toLong())
            rcObj.put("did", did)
            rcObj.put("mid", mdid)
            rcObj.put("tid", tid)
            return rcObj
        }

        fun getSharedDeletedRequest(
            shared_id: String,
            citizenId: String,
            did: String,
            mdid: String,
            tid: String
        ): JSONObject {
            val rcObj = JSONObject()
            rcObj.put("shrdId", shared_id.toLong())
            rcObj.put("shrdDeletedBy", citizenId.toLong())
            val deletRequest = JSONObject()
            deletRequest.put("mparCitizenSharedDoc", rcObj)
            deletRequest.put("did", did)
            deletRequest.put("mid", mdid)
            deletRequest.put("tid", tid)

            return deletRequest
        }


        fun getMyRcDeletRequestParam(
            doc_id: String,
            did: String,
            mdid: String,
            ctz_id: String,
            docType: String,
            tid: String
        ): JSONObject? {
            try {
                val rcObj = JSONObject()
                rcObj.put("docId", doc_id.toLong())
                rcObj.put("docCtzId", ctz_id)
                rcObj.put("docType", docType)
                val deletRequest = JSONObject()
                deletRequest.put("mparCitizenDoc", rcObj)
                deletRequest.put("did", did)
                deletRequest.put("mid", mdid)
                deletRequest.put("tid", tid)

                return deletRequest
            } catch (e: Exception) {
                return null

            }

        }


        // update virtual Rc doc -->
        fun getParamVirtualDoc(
            doc_id: String,
            docType: String,
            did: String,
            mdid: String,
            tid: String,
            ctz_id: String
        ): JSONObject {
            val rcObj = JSONObject()
            rcObj.put("docId", doc_id.toLong())
            rcObj.put("docType", docType)
            rcObj.put("docCtzId", ctz_id)
            val deletRequest = JSONObject()
            deletRequest.put("mparCitizenDoc", rcObj)
            deletRequest.put("did", did)
            deletRequest.put("mid", mdid)
            deletRequest.put("tid", tid)


            return deletRequest
        }


        fun parseDate(timestamp: String?, sourceFormat: String?, targetFormat: String?): String? {
            return try {
                SimpleDateFormat(targetFormat).format(SimpleDateFormat(sourceFormat).parse(timestamp))
            } catch (e: ParseException) {
                e.printStackTrace()
                timestamp
            }
        }

        fun parsedatetime(dateString1: String): String {
            var dateString: String
            try {

                val arr = dateString1.split("T").toTypedArray()
                dateString =
                    RcUtilFields.parseDate(arr[0].trim().toString(), "yyyy-MM-dd", "dd MMM,yyyy")
                        .toString()


                return dateString

            } catch (error: Exception) {
                return " "
            }
            return " "
        }


        fun getMasking(masking: String?): String? {
            var outputStr = ""
            try {
                val tocken = StringTokenizer(masking)
                while (tocken.hasMoreTokens()) {
                    val chars = tocken.nextToken().split("".toRegex()).toTypedArray()
                    for (i in chars.indices) {
                        outputStr = if (i % 2 == 0) {
                            outputStr + chars[i]
                        } else {
                            "$outputStr*"
                        }
                    }
                    outputStr = "$outputStr  "
                }
            } catch (e: java.lang.Exception) {
                return "--"
            }
            return outputStr
        }


    }
}
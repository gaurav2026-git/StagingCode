package com.nic.mparivahan.VahanServices

import android.util.Log
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import org.json.JSONObject
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class VahanUtilits {

    companion object {
        fun getRequestParam(mString: String): JSONObject {
            val json = JSONObject()
//            json.put("rcNumber", "PB11BY0935")
            json.put("rcNumber", mString)
            val rcObj = JSONObject()
            rcObj.put("request", json)
            return rcObj
        }



// for change of address-->
        fun requestParamForCOA( c_add1: String,c_add2:String,c_add3:String,c_dist:String,c_pincode:String,c_state:String,from_dt:String,p_add1:String,p_add2:String,p_add3:String,p_district:String,p_pincode:String,p_state:String,regn_no:String,state_code:String,off_code:String): JSONObject {
            val json = JSONObject()
            json.put("action_cd", "40005")
            json.put("action_code", "40005")
            json.put("appl_no", " ")
            json.put("c_add1", c_add1)
            json.put("c_add2", c_add2)
            json.put("c_add3", c_add3)
            json.put("c_district", c_dist)
            json.put("c_pincode", c_pincode)
            json.put("c_state", c_state)
            json.put("facelessmessge", " ")
            json.put("flow_slno", "3")
            json.put("from_dt", from_dt)
            json.put("messege", " ")
            json.put("off_cd", off_code)
            json.put("op_dt", Contstant.getCurrenTime())
            json.put("p_add1", p_add1)
            json.put("p_add2", p_add2)
            json.put("p_add3", p_add3)
            json.put("p_district", p_district)
            json.put("p_pincode", p_pincode)
            json.put("p_state", p_state)
            json.put("pur_cd", VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE)
            json.put("regn_no", regn_no)
            json.put("state_cd", state_code)
            json.put("state_header", " ")
            Log.d("Change Of Add Req", json.toString())
            return json
        }



        fun getRequestCreateVirtualDoc(citizenId: String, docnumber: String): JSONObject {
            val json = JSONObject()
            json.put("docCtzId", citizenId.toLong())
            json.put("docNumber", docnumber)
            json.put("docType", "RC")

            val rcObj = JSONObject()
            rcObj.put("mparCitizenDoc", json)
            return rcObj
        }


        fun getRequestSharedDoc(citizenId: String, docnumber: String, shared_id: String, shared_days: String): JSONObject {
            val json = JSONObject()
            json.put("shrdDocType", "RC")
            json.put("shrdDocNumber", docnumber)
            json.put("shrdFromCtz", citizenId)
            json.put("shrdToCtz", shared_id)
            json.put("shrdNdays", shared_days)
            val rcObj = JSONObject()
            rcObj.put("mparCitizenSharedDoc", json)
            return rcObj
        }



        fun getSharedReciveRequect(citizenId: String): JSONObject {
            val rcObj = JSONObject()
            rcObj.put("ctzId", citizenId)
            return rcObj
        }

        fun getSharedDeletedRequest(shared_id: String, citizenId: String): JSONObject {
            val rcObj = JSONObject()
            rcObj.put("shrdId", shared_id)
            rcObj.put("shrdDeletedBy", citizenId)
            val deletRequest = JSONObject()
            deletRequest.put("mparCitizenSharedDoc", rcObj)


            return deletRequest
        }


        fun getMyRcDeletRequestParam(doc_id: String): JSONObject {
            val rcObj = JSONObject()
            rcObj.put("docId", doc_id)
            val deletRequest = JSONObject()
            deletRequest.put("mparCitizenDoc", rcObj)


            return deletRequest
        }



// update virtual Rc doc -->
        fun getParamVirtualDoc(doc_id: String): JSONObject
        {
            val rcObj = JSONObject()
            rcObj.put("docId", doc_id)
            val deletRequest = JSONObject()
            deletRequest.put("mparCitizenDoc", rcObj)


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

        fun parsedatetime(dateString1: String):String
        {
            var dateString:String
            try
            {

                val arr = dateString1.split("T").toTypedArray()
                dateString = VahanUtilits.parseDate(arr[0].trim().toString(), "yyyy-MM-dd", "dd MMM,yyyy").toString()


           return  dateString

            }
            catch (error: Exception)
            {
                return " "
            }
         return " "
        }




    }
}
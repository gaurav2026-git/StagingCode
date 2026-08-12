package com.nic.mparivahan.dlservices.DupChangeAdd

import android.util.Log
import com.nic.mparivahan.Conts.Contstant
import org.json.JSONObject

class DupChangeAddUtils {

    companion object {

        fun DupChangeAddRequest(
            dlno: String,
            dob: String,
            rtoCodeDLTr: String,
            dlHolderAltMobMum: String,
            willtoDonateOrgans: String,
            dupDlReasonCode: String,
            dupDlReasonName: String,
            applcatgDLserReq: String,
            changeOfAddReq: String,
            perHouseNo: String,
            perStreet: String,
            perLocation: String,
            permVillageOrTown: String,
            perDistrict: String,
            perSubDistrict: String,
            perState: String,
            perPinCode: String,
            presHouseNo: String,
            presStreet: String,
            presLocation: String,
            presVillageOrTown: String,
            presSubDistrict: String,
            presDistrict: String,
            presState: String,
            presPincode: String,
            mobileNumber : String,
            eKYCId : String, eKYCOpted : String,
            eKYCGender : String, eKYCPhoto : String


        ): JSONObject {

            val json = JSONObject()

            json.put("dlno", dlno)
            json.put("dob", dob)
            json.put("rtoCodeDLTr", rtoCodeDLTr)
            json.put("dlHolderAltMobMum", dlHolderAltMobMum)
            json.put("willtoDonateOrgans", willtoDonateOrgans)
            json.put("dupDlReasonCode", dupDlReasonCode)
            json.put("dupDlReasonName", dupDlReasonName)
            json.put("applcatgDLserReq", applcatgDLserReq)
            json.put("changeOfAddReq", changeOfAddReq)
            json.put("perHouseNo", perHouseNo)
            json.put("perStreet", perStreet)
            json.put("perLocation", perLocation)
            json.put("permVillageOrTown", permVillageOrTown)
            json.put("perSubDistrict", perSubDistrict)
            json.put("perDistrict", perDistrict)
            json.put("perState", perState)
            json.put("perPinCode", perPinCode)
            json.put("presHouseNo", presHouseNo)
            json.put("presStreet", presStreet)
            json.put("presLocation", presLocation)
            json.put("presVillageOrTown", presVillageOrTown)
            json.put("presSubDistrict", presSubDistrict)
            json.put("presDistrict", presDistrict)
            json.put("presState", presState)
            json.put("presPincode", presPincode)
            json.put("mobileNumber", mobileNumber)

            val selectedDLSerList = JSONObject()
            selectedDLSerList.put("513", "Issue of Duplicate DL")

            json.put("selectedDLSerList", selectedDLSerList)

            if (eKYCOpted != "N") {
                json.put("eKYCId", eKYCId)
                json.put("eKYCOpted", eKYCOpted)
                json.put("eKYCGender", eKYCGender)
                json.put("eKYCapplicantPhoto", eKYCPhoto)
            }else{
                json.put("eKYCId", "NA")
                json.put("eKYCOpted", "NA")
                json.put("eKYCGender", "N")
                json.put("eKYCapplicantPhoto", "NA")
            }

            Log.d("request_dupdl_coa", json.toString())
            return json

        }

        fun DupChangeAddRequestGen(
            dlno: String,
            dob: String,
            rtoCodeDLTr: String,
            dlHolderAltMobMum: String,
            willtoDonateOrgans: String,
            dupDlReasonCode: String,
            dupDlReasonName: String,
            perHouseNo: String,
            perStreet: String,
            perLocation: String,
            permVillageOrTown: String,
            perDistrict: String,
            perSubDistrict: String,
            perState: String,
            perPinCode: String,
            presHouseNo: String,
            presStreet: String,
            presLocation: String,
            presVillageOrTown: String,
            presSubDistrict: String,
            presDistrict: String,
            presState: String,
            presPincode: String,
            mobileNumber : String,
            eKYCId : String, eKYCOpted : String,
            eKYCGender : String, eKYCPhoto : String


        ): JSONObject {

            val json = JSONObject()

            json.put("dlno", dlno)
            json.put("dob", dob)
            json.put("rtoCodeDLTr", rtoCodeDLTr)
            json.put("dlHolderAltMobMum", dlHolderAltMobMum)
            json.put("willtoDonateOrgans", willtoDonateOrgans)
            json.put("dupDlReasonCode", dupDlReasonCode)
            json.put("dupDlReasonName", dupDlReasonName)
            json.put("perHouseNo", perHouseNo)
            json.put("perStreet", perStreet)
            json.put("perLocation", perLocation)
            json.put("permVillageOrTown", permVillageOrTown)
            json.put("perSubDistrict", perSubDistrict)
            json.put("perDistrict", perDistrict)
            json.put("perState", perState)
            json.put("perPinCode", perPinCode)
            json.put("presHouseNo", presHouseNo)
            json.put("presStreet", presStreet)
            json.put("presLocation", presLocation)
            json.put("presVillageOrTown", presVillageOrTown)
            json.put("presSubDistrict", presSubDistrict)
            json.put("presDistrict", presDistrict)
            json.put("presState", presState)
            json.put("presPincode", presPincode)
            json.put("mobileNumber", mobileNumber)

            val selectedDLSerList = JSONObject()
            selectedDLSerList.put("513", "Issue of Duplicate DL")

            json.put("selectedDLSerList", selectedDLSerList)

            if (eKYCOpted != "N") {
                json.put("eKYCId", eKYCId)
                json.put("eKYCOpted", eKYCOpted)
                json.put("eKYCGender", eKYCGender)
                json.put("eKYCapplicantPhoto", eKYCPhoto)
            }else{
                json.put("eKYCId", "NA")
                json.put("eKYCOpted", "NA")
                json.put("eKYCGender", "N")
                json.put("eKYCapplicantPhoto", "NA")
            }

            Log.d("request_dupdl_coa", json.toString())

            return json

        }
    }

}
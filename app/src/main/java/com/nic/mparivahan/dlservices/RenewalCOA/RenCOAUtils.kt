package com.nic.mparivahan.dlservices.RenewalCOA

import android.util.Log
import androidx.annotation.Keep
import com.nic.mparivahan.Conts.Contstant
import org.json.JSONObject
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date

@Keep
class RenCOAUtils {

    companion object {

        fun RenCOARequest(

                dlno: String,
                dob: String,
                rtoCodeDLTr: String,
                dlHolderAltMobMum: String,
                willtoDonateOrgans: String,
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
                mobileNumber: String,
                eKYCId: String, eKYCOpted: String,
                eKYCGender: String, eKYCPhoto: String

        ): JSONObject {

            val json = JSONObject()

            json.put("dlno", dlno)
            json.put("dob", dob)
            json.put("rtoCodeDLTr", rtoCodeDLTr)
            json.put("dlHolderAltMobMum", dlHolderAltMobMum)
            json.put("willtoDonateOrgans", "N")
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
            selectedDLSerList.put("514", "Renewal of DL")
            selectedDLSerList.put("515", "Change of Address in DL")

            json.put("agentIpAddress", "0.0.0.0")
            json.put("agentServiceName", "sarathiservice")
            json.put("agentId", "DelhTrans")
            json.put("agentPwd", "d9fe1613399b0883e4ecf3f710e18317")

            json.put("selectedDLSerList", selectedDLSerList)

            if (eKYCOpted != "N") {
                json.put("eKYCId", eKYCId)
                json.put("eKYCOpted", eKYCOpted)
                json.put("eKYCGender", eKYCGender)
                json.put("eKYCapplicantPhoto", eKYCPhoto)
            } else {
                json.put("eKYCId", "NA")
                json.put("eKYCOpted", "NA")
                json.put("eKYCGender", "N")
                json.put("eKYCapplicantPhoto", "NA")
            }

            Log.d("request_ren_coa_", json.toString())
            return json

        }


        fun RenCOARequestGen(
                dlno: String,
                dob: String,
                rtoCodeDLTr: String,
                dlHolderAltMobMum: String,
                willtoDonateOrgans: String,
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
                mobileNumber: String,
                eKYCId: String, eKYCOpted: String,
                eKYCGender: String, eKYCPhoto: String

        ): JSONObject {

            val json = JSONObject()

            json.put("dlno", dlno)
            json.put("dob", formatdate(dob))
            json.put("rtoCodeDLTr", rtoCodeDLTr)
            json.put("dlHolderAltMobMum", dlHolderAltMobMum)
            json.put("willtoDonateOrgans", "N")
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
            json.put("applcatgDLserReq", "G")

            json.put("agentIpAddress", "0.0.0.0")
            json.put("agentServiceName", "sarathiservice")
            json.put("agentId", "DelhTrans")
            json.put("agentPwd", "d9fe1613399b0883e4ecf3f710e18317")

            val selectedDLSerList = JSONObject()
            selectedDLSerList.put("514", "RENEWAL OF DL")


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

//            if (Contstant.Nexgendebug) {
//                if (eKYCOpted != "N") {
//                    json.put("eKYCId", eKYCId)
//                    json.put("eKYCOpted", eKYCOpted)
//                    json.put("eKYCGender", eKYCGender)
//                    json.put("eKYCapplicantPhoto", eKYCPhoto)
//                }
//            }

            Log.d("request_ren_coa_", json.toString())
            return json

        }


        fun formatdate(fdate: String?): String? {
            var datetime: String? = null
            val inputFormat: DateFormat = SimpleDateFormat("yyyy-MM-dd")
            val d = SimpleDateFormat("dd-MM-yyyy")
            try {
                val convertedDate: Date = inputFormat.parse(fdate)
                datetime = d.format(convertedDate)
            } catch (e: ParseException) {
            }
            return datetime
        }
    }
}
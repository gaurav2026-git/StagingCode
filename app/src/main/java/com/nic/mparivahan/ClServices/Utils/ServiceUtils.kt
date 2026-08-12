package com.nic.mparivahan.ClServices.Utils

import android.util.Log
import org.json.JSONObject

class ServiceUtils {
    companion object {

        // new api changes
        fun newAadharRequest(
            aadhaarNo: String,
            randomNumber: String,
            stateCd: String,
            serviceCode: String
        ): JSONObject {

            val obj = JSONObject()

            obj.put("aadhaar_no", aadhaarNo)
            obj.put("isAuth", false)
            obj.put("isDemo", false)
            obj.put("isEkyc", false)
            obj.put("isOTP", true)
            obj.put("randomnumber", randomNumber)

            obj.put("stateCode", stateCd)
            when (serviceCode) {
                "513", "514", "515", "516", "523", "524", "525", "537", "548" -> obj.put(
                    "actionCode",
                    "203"
                ) // DL Services
                "574", "502", "504" -> obj.put(
                    "actionCode",
                    "202"
                ) // Duplicate LL, COA in LL, Change of Name in LL
                "501" -> obj.put("actionCode", "200") // New LL
                "204" -> obj.put("actionCode", "305") // Update Mobile Number
            }

            Log.d("new_request", obj.toString())
            Log.d("Log.d()", serviceCode)
            return obj
        }

        // new api changes
        fun newAadharResponse(
            aadhaarNo: String,
            otpNo: String,
            txNo: String,
            stateCd: String,
            serviceCode: String,
            ekycID: String
        ): JSONObject {

            val obj = JSONObject()

            obj.put("aadhaar_no", aadhaarNo)
            obj.put("isAuth", false)
            obj.put("isDemo", false)
            obj.put("isEkyc", true)
            obj.put("isOTP", true)
            obj.put("otpNo", otpNo)
            obj.put("txNo", txNo)

            obj.put("stateCode", stateCd)
            when (serviceCode) {
                "513", "514", "515", "516", "523", "524", "525", "537", "548" -> obj.put(
                    "actionCode",
                    "203"
                ) // DL Services
                "574", "502", "504" -> obj.put(
                    "actionCode",
                    "202"
                ) // Duplicate LL, COA in LL, Change of Name in LL
                "501" -> obj.put("actionCode", "200") // New LL
                "204" -> obj.put("actionCode", "305") // Update Mobile Number
            }
            obj.put("ekyid", ekycID)

            Log.d("new_request", obj.toString())
            return obj
        }

        // new api changes
        fun newTokenRequest(): JSONObject {

            val obj = JSONObject()

            obj.put("username", "mobSARATHI")
            obj.put("password", "657d1c758e2e95af0014e16f5109f933")

            Log.d("new_token_response token_request", obj.toString())
            return obj
        }


        fun checkAdharRequest(
            stateCd: String, serviceCode: Int, adharRtoCode: String
        ): JSONObject {

            val obj = JSONObject()

            obj.put("stateCd", stateCd)
            obj.put("serviceCd", serviceCode)
            obj.put("rtoCode", adharRtoCode)

            Log.d("checkAdharRequest", obj.toString())
            return obj
        }

        fun submitService(
            clState: String, clRto: String, serviceCode: String,
            clNumber: String, dateOfBirth: String
        ): JSONObject {

            val obj = JSONObject()

            obj.put("clState", clState)
            obj.put("clRto", clRto)
            obj.put("serviceCode", serviceCode)
            obj.put("clNumber", clNumber)
            obj.put("dateOfBirth", dateOfBirth)

            /*obj.put("fname", fname)
            obj.put("swdfName", swdfName)
            obj.put("fullNameEntry", fullNameEntry)*/

            return obj
        }

        fun changeNameUtil(
            clState: String,
            clRto: String,
            fname: String,
            mname: String,
            lname: String,
            swdfName: String,
            swdmName: String,
            swdlName: String,
            relationTypeEntry: String,
            fullName: String,
            swdFullName: String,
            serviceCode: String,
            clNumber: String,
            dateOfBirth: String
        ): JSONObject {

            val obj = JSONObject()

            obj.put("clState", clState)
            obj.put("clRto", clRto)
            obj.put("fname", fname)
            obj.put("mname", mname)
            obj.put("lname", lname)
            obj.put("swdfName", swdfName)
            obj.put("swdmName", swdmName)
            obj.put("swdlName", swdlName)
            obj.put("relationTypeEntry", relationTypeEntry)
            obj.put("fullName", fullName)
            obj.put("swdFullName", swdFullName)
            obj.put("fullName", fullName)
            obj.put("serviceCode", serviceCode)
            obj.put("clNumber", clNumber)
            obj.put("dateOfBirth", dateOfBirth)

            return obj
        }


        fun changeAddUtil(
            clState: String,
            clRto: String,
            permHouseNo: String,
            permStreet: String,
            permLocation: String,
            permPinCode: String,
            presHouseNo: String,
            presStreet: String,
            presLocation: String,
            presPinCode: String,
            permDistrict: String,
            permVillageOrTown: String,
            presDistrict: String,
            presVillageOrTown: String,
            permSubDistrict: String,
            presSubDistrict: String,
            serviceCode: String,
            clNumber: String,
            dateOfBirth: String,
        ): JSONObject {

            val obj = JSONObject()

            obj.put("clState", clState)
            obj.put("clRto", clRto)
            obj.put("permHouseNo", permHouseNo)
            obj.put("permStreet", permStreet)
            obj.put("permLocation", permLocation)
            obj.put("permPinCode", permPinCode)
            obj.put("presHouseNo", presHouseNo)
            obj.put("presStreet", presStreet)
            obj.put("presLocation", presLocation)
            obj.put("presPinCode", presPinCode)
            obj.put("permDistrict", permDistrict)

            obj.put("permVillageOrTown", permVillageOrTown)
            obj.put("presDistrict", presDistrict)
            obj.put("presVillageOrTown", presVillageOrTown)
            obj.put("permSubDistrict", permSubDistrict)
            obj.put("presSubDistrict", presSubDistrict)

            obj.put("serviceCode", serviceCode)
            obj.put("clNumber", clNumber)
            obj.put("dateOfBirth", dateOfBirth)

            return obj
        }


        fun HillValuesRequest(stateCodeDLTr: String): JSONObject {

            val obj = JSONObject()

            obj.put("agentId", "mobSARATHI")
            obj.put("agentPwd", "657d1c758e2e95af0014e16f5109f933")
            obj.put("agentIpAddress", "10.248.210.8")
            obj.put("agentServiceName", "sarathiservice")
            //obj.put("stateCodeDLTr", stateCodeDLTr)

            return obj
        }


        fun newClRequest(

            newclState: String,
            newclRto: String,
            newclPresState: String,
            newclPermState: String,
            newclPresDistrict: String,
            newclPermDistrict: String,
            newclPresSubDistrict: String,
            newclPermSubDistrict: String,
            newclPresHouseNo: String,
            newclPermHouseNo: String,
            newclPermPincode: String,
            newclPresStreet: String,
            newclPermStreet: String,
            newclPresPincode: String,
            newclPresVillageOrTownCode: String,
            newclPermVillageOrTownCode: String,
            newclPresVillageOrTown: String,
            newclPermVillageOrTown: String,

            newclFname: String,
            newclMname: String,
            newclLname: String,
            newclRelation: String,
            newclRFname: String,
            newclRMname: String,
            newclRLname: String,
            newclGender: String,
            newclDateofBirth: String,
            newclEduQ: String,
            newclBlood: String,
            newclMobile: String
        ): JSONObject {

            val obj = JSONObject()


            obj.put("newclState", newclState.trim())
            obj.put("newclRto", newclRto.trim())
            obj.put("newclPresState", newclPresState)
            obj.put("newclPermState", newclPermState)
            obj.put("newclPresDistrict", newclPresDistrict)
            obj.put("newclPermDistrict", newclPermDistrict)
            obj.put("newclPresSubDistrict", newclPresSubDistrict)
            obj.put("newclPermSubDistrict", newclPermSubDistrict)
            obj.put("newclPresHouseNo", newclPresHouseNo)
            obj.put("newclPresStreet", newclPresStreet)
            obj.put("newclPermStreet", newclPermStreet)
            obj.put("newclPresPincode", newclPresPincode)
            obj.put("newclPermHouseNo", newclPermHouseNo)
            obj.put("newclPermPincode", newclPermPincode)
            obj.put("newclPresVillageOrTownCode", newclPresVillageOrTownCode)
            obj.put("newclPermVillageOrTownCode", newclPermVillageOrTownCode)
            obj.put("newclPresVillageOrTown", newclPresVillageOrTown.trim())
            obj.put("newclPermVillageOrTown", newclPermVillageOrTown.trim())

            obj.put("newclFname", newclFname.trim())
            obj.put("newclMname", newclMname.trim())
            obj.put("newclLname", newclLname.trim())
            obj.put("newclRelation", newclRelation)
            obj.put("newclRFname", newclRFname.trim())
            obj.put("newclRMname", newclRMname.trim())
            obj.put("newclRLname", newclRLname.trim())
            obj.put("newclGender", newclGender)
            obj.put("newclDateofBirth", newclDateofBirth)
            obj.put("newclEduQ", newclEduQ)
            obj.put("newclBlood", newclBlood)
            obj.put("newclMobile", newclMobile.trim())


            return obj
        }

        fun appCancelRequest(appNumber: String, dob: String): JSONObject {

            val obj = JSONObject()

            obj.put("agentId", "mobSARATHI")
            obj.put("agentPwd", "657d1c758e2e95af0014e16f5109f933")
            obj.put("agentIpAddress", "10.246.82.159")
            obj.put("agentServiceName", "sarathiservice")
            obj.put("applNo", appNumber)
            obj.put("dob", dob)

            return obj
        }

        fun dlDetailsForCancelAppl(appNumber: String, dob: String): JSONObject {

            val obj = JSONObject()

            obj.put("agentId", "mobSARATHI")
            obj.put("agentPwd", "657d1c758e2e95af0014e16f5109f933")
            obj.put("agentIpAddress", "10.246.82.159")
            obj.put("agentServiceName", "sarathiservice")
            obj.put("dob", dob)
            obj.put("applNo", appNumber)
            obj.put("trackCd", "0")
            obj.put("campCd", "0")

            return obj
        }


        fun verifyImageUtils(sourceImage: String, targetImage: String): JSONObject {

            val obj = JSONObject()

            obj.put("src_image_b64", sourceImage)
            obj.put("target_image_b64", targetImage)

            return obj
        }

        fun getLlDetails(
            learningLicence: String, dateOfBirth: String, agentId: String,
            agentPwd: String, agentIpAddress: String, agentServiceName: String
        ): JSONObject {

            val obj = JSONObject()

            obj.put("learningLicence", learningLicence)
            obj.put("dateOfBirth", dateOfBirth)
            obj.put("agentId", agentId)
            obj.put("agentPwd", agentPwd)
            obj.put("agentIpAddress", agentIpAddress)
            obj.put("agentServiceName", agentServiceName)

            Log.d("ll_details_req", obj.toString())
            return obj
        }

        fun getClData(clNumber: String, dob: String): JSONObject {

            val obj = JSONObject()
            obj.put("cl", clNumber)
            obj.put("db", dob)

            Log.d("cl_data_req", obj.toString())

            return obj
        }


        fun validateAdhar(
            aadhaarNo: String,
            careOf: String,
            code: String,
            dist: String,
            dobAdhar: String,
            gender: String,
            house: String,
            landMark: String,
            localityIfAny: String,
            name: String,
            phone: String,
            pht: String,
            pincode: String,
            state: String,
            adharStatus: String,
            street: String,
            villageTownCity: String,
            xmlUID: String,
            dlNo: String,
            dlOwnerName: String,
            dob: String,
            dlOwnerRelationFullName: String,
            serviceCd: Int,
            status: String,
            txNo: String,
            uid: String,
            stateCd: String
        ): JSONObject {

            val json = JSONObject()


            json.put("dlNo", dlNo)
            json.put("dlOwnerName", dlOwnerName)
            json.put("dob", dob)
            json.put("dlOwnerRelationFullName", dlOwnerRelationFullName)
            json.put("serviceCd", serviceCd)
            json.put("status", status)
            json.put("txNo", txNo)
            json.put("uid", uid)
            json.put("stateCd", stateCd)

            val dOEkyc = JSONObject()

            dOEkyc.put("aadhaarNo", aadhaarNo)
            dOEkyc.put("careOf", careOf)
            dOEkyc.put("code", code)
            dOEkyc.put("dist", dist)
            dOEkyc.put("dobAdhar", dobAdhar)
            dOEkyc.put("gender", gender)
            dOEkyc.put("house", house)
            dOEkyc.put("landMark", landMark)
            dOEkyc.put("localityIfAny", localityIfAny)
            dOEkyc.put("name", name)
            dOEkyc.put("phone", phone)
            dOEkyc.put("pincode", pincode)
            dOEkyc.put("state", state)
            dOEkyc.put("adharStatus", adharStatus)
            dOEkyc.put("street", street)
            dOEkyc.put("villageTownCity", villageTownCity)
            dOEkyc.put("xmlUID", xmlUID)
            dOEkyc.put("pht", pht)

            json.put("dOEkyc", dOEkyc)

            Log.d("adhar_request_json", json.toString())

            val maxLogSize = 1000
            for (i in 0..json.toString().length / maxLogSize) {
                val start = i * maxLogSize
                var end = (i + 1) * maxLogSize
                end = if (end > json.toString().length) json.toString().length else end
                Log.v("TAG_TAG", json.toString().substring(start, end))
            }

            return json

        }


    }

}
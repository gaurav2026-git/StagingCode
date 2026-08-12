package com.nic.mparivahan.DlCombineServices

import android.util.Log
import com.nic.mparivahan.Session.SarthiSession
import org.json.JSONArray
import org.json.JSONObject

class CombineServiceUtils {


    companion object {

        fun combineServiceRequest(
            COA: Boolean,
            covsArrayList: ArrayList<String>,
            bioRecGenesis: String,
            allowAddrChangeAtDlservReqst: String,
            multiListName: ArrayList<String>,
            agentId: String,
            agentPwd: String,
            agentIpAddress: String,
            agentServiceName: String,
            applcatgDLserReq: String,
            dlHolderAltMobMum: String,
            dlno: String,
            dob: String,
            rtoCodeDLTr: String,
            willtoDonateOrgans: String,
            relationType: String,
            conDlReasonCode: String,
            conDlReasonName: String,
            dlHolderNaturalName: String,
            conEffdate: String,
            applFirstName: String,
            applLastName: String,
            relFirstName: String,
            relLastName: String,
            mobileNumber: String,
            changeOfAddReq: String,
            perHouseNo: String,
            perStreet: String,
            perLocation: String,
            permVillageOrTown: String,
            perSubDistrict: String,
            perDistrict: String,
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
            dleDlReasonCode: String,
            dleDlReasonName: String,
            dupDlReasonName: String,
            dupDlReasonCode: String,
            applDateOfBirth: String,
            codobDlReasonName: String,
            codobDlReasonCode: String,
            declaringcheck: String,
            hillcertificate: String,
            hillissueDate: String,
            hillvalidFrom: String,
            hillvalidTo: String,
            hilldrivingschool: String,
            hillissby: String,

            pofbirth: String,
            country: String,
            passno: String,
            passvaltill: String,
            visano: String,
            visavaltill: String,
            tovisit: String,
            iscountryrestricted: String,
            countryRestrictedReason: String,
            isDlSerdisqualified: String,
            dlSerdisqualifiedReason: String,
            forAdd1: String,
            forAdd2: String,
            forAdd3: String,
            forAddPinCode: String,
            forNationMobNum: String,
            emailID: String,
            appliedIdpfromIndEmb: String,
            indEmbName: String,
            embPlace: String,
            dateOfVerifEmb: String,
            embEndorseNo: String,
            idpcountryapplyfrom: String,

            eKYCId: String,
            eKYCOpted: String,
            eKYCGender: String,
            eKYCapplicantPhoto: String


        ): JSONObject {

            val json = JSONObject()

            json.put("agentId", agentId)
            json.put("agentPwd", agentPwd)
            json.put("agentIpAddress", agentIpAddress)
            json.put("agentServiceName", agentServiceName)

            json.put("dlno", dlno)
            json.put("dob", dob)
            json.put("rtoCodeDLTr", rtoCodeDLTr)
            json.put("mobileNumber", mobileNumber)
            json.put("dlHolderAltMobMum", dlHolderAltMobMum)
            json.put("willtoDonateOrgans", willtoDonateOrgans)
            json.put("applcatgDLserReq", "G")
            json.put("changeOfAddReq", "B")

            if (eKYCOpted == "Y") {
                json.put("eKYCId", eKYCId)
                json.put("eKYCOpted", eKYCOpted)
                json.put("eKYCGender", eKYCGender)
                json.put("eKYCapplicantPhoto", eKYCapplicantPhoto)
            }

            val selectedDLSerList = JSONObject()

            if (multiListName.contains(MultiServiceConstants.DL_DUPLICATE_NEW)) {
                json.put("dupDlReasonCode", dupDlReasonCode)
                json.put("dupDlReasonName", dupDlReasonName)

                selectedDLSerList.put("513", MultiServiceConstants.DL_DUPLICATE_NEW)
            }

            if (multiListName.contains(MultiServiceConstants.DL_RENEWAL_NEW)) {
                selectedDLSerList.put("514", MultiServiceConstants.DL_RENEWAL_NEW)
            }

            if (multiListName.contains(MultiServiceConstants.DL_RENEWAL_EXPIRED)) {

                val mediaArray = JSONArray()

                for (i in covsArrayList.indices) {
                    mediaArray.put(covsArrayList[i])
                }

                json.put("covsForRetest", mediaArray)

                selectedDLSerList.put("537", MultiServiceConstants.DL_RENEWAL_EXPIRED)
            }

            if (multiListName.contains(MultiServiceConstants.DL_COA_NEW)) {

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

                if (COA) {
                    selectedDLSerList.put("515", MultiServiceConstants.DL_COA_NEW)
                } else {
                    if (MultiServiceConstants.bioGenSelcectChangeAddress == true) {
                        selectedDLSerList.put("515", MultiServiceConstants.DL_COA_NEW)
                    }
                }

            }

            if (multiListName.contains(MultiServiceConstants.DL_REPLACEMENT_NEW)) {
                json.put("dupDlReasonCode", dupDlReasonCode)
                json.put("dupDlReasonName", dupDlReasonName)

                selectedDLSerList.put("516", MultiServiceConstants.DL_REPLACEMENT_NEW)
            }

            if (multiListName.contains(MultiServiceConstants.DL_EXTRACT_NEW)) {
                json.put("dleDlReasonCode", dleDlReasonCode)
                json.put("dleDlReasonName", dleDlReasonName)

                selectedDLSerList.put("523", MultiServiceConstants.DL_EXTRACT_NEW)
            }

            if (multiListName.contains(MultiServiceConstants.DL_HILL_REGION_NEW)) {
                json.put("declaringcheck", declaringcheck)
                json.put("hillcertificate", hillcertificate)
                json.put("hillissueDate", hillissueDate)
                json.put("hillvalidFrom", hillvalidFrom)
                json.put("hillvalidTo", hillvalidTo)
                json.put("hilldrivingschool", hilldrivingschool)
                json.put("hillissby", hillissby)

                selectedDLSerList.put("524", MultiServiceConstants.DL_HILL_REGION_NEW)
            }

            if (multiListName.contains(MultiServiceConstants.DL_CHANGE_NAME_NEW)) {
                json.put("relationType", relationType)
                json.put("conDlReasonCode", conDlReasonCode.toInt())
                json.put("conDlReasonName", conDlReasonName)
                json.put("dlHolderNaturalName", dlHolderNaturalName)
                json.put("conEffdate", conEffdate)
                json.put("applFirstName", applFirstName)
                json.put("applLastName", applLastName)
                json.put("relFirstName", relFirstName)
                json.put("relLastName", relLastName)

                selectedDLSerList.put("526", MultiServiceConstants.DL_CHANGE_NAME_NEW)
            }

            if (multiListName.contains(MultiServiceConstants.DL_CHANGE_DOB_NEW)) {

                json.put("codobDlReasonName", codobDlReasonName)
                json.put("codobDlReasonCode", codobDlReasonCode)
                json.put("applDateOfBirth", applDateOfBirth)

                selectedDLSerList.put("548", MultiServiceConstants.DL_CHANGE_DOB_NEW)
            }

            if (multiListName.contains(MultiServiceConstants.DL_IDP_NEW)) {

                json.put("pofbirth", pofbirth)
                json.put("country", country)
                json.put("passno", passno)
                json.put("passvaltill", passvaltill)
                json.put("visano", visano)
                json.put("visavaltill", visavaltill)
                json.put("tovisit", tovisit)
                json.put("iscountryrestricted", iscountryrestricted)
                json.put("countryRestrictedReason", countryRestrictedReason)
                json.put("isDlSerdisqualified", isDlSerdisqualified)
                json.put("dlSerdisqualifiedReason", dlSerdisqualifiedReason)
                json.put("forAdd1", forAdd1)
                json.put("forAdd2", forAdd2)
                json.put("forAdd3", forAdd3)
                json.put("forAddPinCode", forAddPinCode)
                json.put("forNationMobNum", forNationMobNum)
                json.put("emailID", emailID)
                json.put("appliedIdpfromIndEmb", appliedIdpfromIndEmb)
                json.put("indEmbName", indEmbName)
                json.put("dateOfVerifEmb", dateOfVerifEmb)
                json.put("embPlace", embPlace)
                json.put("embEndorseNo", embEndorseNo)
                json.put("idpcountryapplyfrom", idpcountryapplyfrom)

                selectedDLSerList.put("525", MultiServiceConstants.DL_IDP_NEW)
            }

            json.put("selectedDLSerList", selectedDLSerList)

            Log.d("request_data", json.toString())
            return json

        }
    }


}


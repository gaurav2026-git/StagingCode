package com.nic.mparivahan.DlCombineServices

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetAckDetForGivenDLNumberResponse
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class CombineViewModel constructor(private val repository: CombineRepo) : ViewModel() {

    var submitCombineData = MutableLiveData<GetAckDetForGivenDLNumberResponse>()
    val mString = MutableLiveData<String>()

    fun combineServiceVM(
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

        ) {

        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            CombineServiceUtils.combineServiceRequest(
                COA,
                covsArrayList,
                bioRecGenesis,
                allowAddrChangeAtDlservReqst,
                multiListName,
                agentId,
                agentPwd,
                agentIpAddress,
                agentServiceName,
                applcatgDLserReq,
                dlHolderAltMobMum,
                dlno,
                dob,
                rtoCodeDLTr,
                willtoDonateOrgans,
                relationType,
                conDlReasonCode,
                conDlReasonName,
                dlHolderNaturalName,
                conEffdate,
                applFirstName,
                applLastName,
                relFirstName,
                relLastName,
                mobileNumber,
                changeOfAddReq,
                perHouseNo,
                perStreet,
                perLocation,
                permVillageOrTown,
                perSubDistrict,
                perDistrict,
                perState,
                perPinCode,
                presHouseNo,
                presStreet,
                presLocation,
                presVillageOrTown,
                presSubDistrict,
                presDistrict,
                presState,
                presPincode,
                dleDlReasonCode,
                dleDlReasonName,
                dupDlReasonName,
                dupDlReasonCode,
                applDateOfBirth,
                codobDlReasonName,
                codobDlReasonCode,
                declaringcheck,
                hillcertificate,
                hillissueDate,
                hillvalidFrom,
                hillvalidTo,
                hilldrivingschool,
                hillissby,

                pofbirth,
                country,
                passno,
                passvaltill,
                visano,
                visavaltill,
                tovisit,
                iscountryrestricted,
                countryRestrictedReason,
                isDlSerdisqualified,
                dlSerdisqualifiedReason,
                forAdd1,
                forAdd2,
                forAdd3,
                forAddPinCode,
                forNationMobNum,
                emailID,
                appliedIdpfromIndEmb,
                indEmbName,
                embPlace,
                dateOfVerifEmb,
                embEndorseNo,
                idpcountryapplyfrom,
                eKYCId,
                eKYCOpted,
                eKYCGender,
                eKYCapplicantPhoto

            ).toString()
        )

        Log.d("RepCOA", requestBody.toString())
        var response = repository.multiServiceRepo(requestBody, currentTime)


        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

                    val res = response?.body()
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res?.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }
                    val gson = Gson()
                    val mResponse: GetAckDetForGivenDLNumberResponse =
                        gson.fromJson(
                            decryptedString.toString(),
                            GetAckDetForGivenDLNumberResponse::class.java
                        )

                    submitCombineData.postValue(mResponse)

                } catch (error: Exception) {
                    mString.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mString.postValue(t?.message)
            }
        })
    }

}
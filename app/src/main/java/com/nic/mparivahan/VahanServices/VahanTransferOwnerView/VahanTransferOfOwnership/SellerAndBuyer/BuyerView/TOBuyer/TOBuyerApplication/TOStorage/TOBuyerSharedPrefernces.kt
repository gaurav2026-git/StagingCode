package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOStorage

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer.TOBuyerApplication.TOBuyerModel.TOFetchApplicationDetails
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftModel.ToSavetoDraftModelX
import com.nic.mparivahan.databinding.*

class TOBuyerSharedPrefernces {

    lateinit var pref: SharedPreferences
    lateinit var editor: SharedPreferences.Editor
    lateinit var con: Context
    var PRIVATE_MODE: Int = 0
    constructor(con: Context?)
    {
        if (con != null)
        {
            this.con = con
        }
        if (con != null)
        {
            val masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)
            //   pref = con.getSharedPreferences(PREF_NAME, PRIVATE_MODE)


            pref = EncryptedSharedPreferences.create(
                tranferOfOwnership,
                masterKeyAlias,
                con,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            )

        }
        editor = pref.edit()
    }
    companion object {
        val tranferOfOwnership: String = "TransferOfOwnership"

        val stateCdS:String="stateCd"
        val rcChasiNoS:String="rcChasiNo"
        val rcEngNoS:String="rcEngNo"
        val office_codeS:String="officeCode"

        val enterNewOwner:String="enterNewOwner"
        val purpose:String="purpose"
        val applNoS:String="applNo"
        val ownershipType:String="ownershipType"
        val newOwnerCategory:String="newOwnerCategory"
        val newOwnerName:String="newOwnerName"
        val fatherHusbandName:String="fatherHusbandName"
        val saleAmount:String="saleAmount"
        val saleDate:String="saleDate"
        val mobileNumber:String="mobileNumber"
        val panNumber:String="panNumber"
        val emailId:String="emailId"

        val currenthouseStreetName="currenthouseStreetName"
        val currentVillageTown:String="currentVillageTown"
        val currentLandmark:String="currentLandmark"
        val currentPinCode:String="currentPinCode"
        val currentState:String="currentState"
        val currentDistrict:String="currentDistrict"
        val permanenthouseStreetName="permanenthouseStreetName"
        val permanentVillageTown:String="permanentVillageTown"
        val permanentLandmark:String="permanentLandmark"
        val permanentPinCode:String="permanentPinCode"
        val permanentState:String="permanentState"
        val permanentDistrict:String="permanentDistrict"


        val addNomineeYes:String="addNomineeYes"
        val addNomineeNo:String="addNomineeNo"
        val nomineeName:String="nomineeName"
        val relationWithNominee:String="relationWithNominee"
        val nomineeDateOfBirth:String="nomineeDateOfBirth"
        val insuranceType:String="insuranceType"
        val insuranceCompany:String="insuranceCompany"
        val policyNumber:String="policyNumber"
        val insuranceFrom:String="insuranceFrom"
        val insuranceUpto:String="insuranceUpto"
        val declaredInsurance:String="declaredInsurance"
        val AuthMode:String="auth_mode"
        val OwnerSerial:String="ownerSerial"


    }
    fun save_apply_for_transfer_of_ownership(
        binding: ActivityTobuyerMainBinding,
        applNo: String,authMode:String,toObj: TOFetchApplicationDetails?
        )
    {
        editor.putString(OwnerSerial,toObj?.data?.transferOwnershipDto?.ownerSerial.toString())
        editor.putString(applNoS,applNo)
        editor.putString(AuthMode,authMode)
        editor.putString(purpose, binding.newOwnerPurpose.text.toString())
        editor.putString(ownershipType, binding.ownershipType.text.toString())
        editor.putString(newOwnerCategory,binding.newOwnerCategory.text.toString())
        editor.putString(newOwnerName, binding.newOwnerName.text.toString())
        editor.putString(fatherHusbandName, binding.fatherHusbandName.text.toString())
        editor.putString(saleAmount, binding.saleAmount.text.toString())
        editor.putString(saleDate, binding.saleDate.text.toString())
        editor.putString(mobileNumber, binding.mobileNumber.text.toString())
        editor.putString(panNumber, binding.panNumber.text.toString())
        editor.putString(emailId, binding.emailId.text.toString())
        editor.putString(rcChasiNoS, toObj?.data?.transferOwnershipDto?.chassisNo.toString())
        editor.putString(office_codeS, toObj?.data?.officeCode.toString())
        editor.putString(stateCdS, toObj?.data?.stateCode)
        editor.commit()
    }

    fun saveOwnershipForBuyer(
        binding: ActivityTobuyerMainBinding,
        applNo: String,authMode:String,toObj: TOFetchApplicationDetails?
    )
    {
        editor.putString(OwnerSerial,toObj?.data?.transferOwnershipDto?.ownerSerial.toString())
        editor.putString(applNoS,applNo)
        editor.putString(AuthMode,authMode)
        editor.putString(purpose, binding.newOwnerPurpose.text.toString())
        editor.putString(ownershipType, binding.ownershipType.text.toString())
        editor.putString(newOwnerCategory,binding.newOwnerCategory.text.toString())
        editor.putString(newOwnerName, binding.newOwnerName.text.toString())
        editor.putString(fatherHusbandName, binding.fatherHusbandName.text.toString())
        editor.putString(saleAmount, binding.saleAmount.text.toString())
        editor.putString(saleDate, binding.saleDate.text.toString())
        editor.putString(mobileNumber, binding.mobileNumber.text.toString())
        editor.putString(panNumber, binding.panNumber.text.toString())
        editor.putString(emailId, binding.emailId.text.toString())
        editor.putString(rcChasiNoS, toObj?.data?.transferOwnershipDto?.chassisNo.toString())
        editor.putString(office_codeS, toObj?.data?.officeCode.toString())
        editor.putString(stateCdS, toObj?.data?.stateCode)
        editor.commit()
    }





    fun save_apply_for_transfer_of_ownershipMulti(
        binding: VahanTranferOwnershipMultiBinding,
        stateCd: String?,
        rcChasiNo: String?,
        rcEngNo: String?,
        officeCode: String,
        purposeGet: String,
        ownershipTypeGet: String,
        newOwnerCatagoryGet: String
    ) {
        editor.putString(enterNewOwner, binding.enterNewOwner.text.toString())
        editor.putString(purpose, purposeGet)
        editor.putString(ownershipType, ownershipTypeGet)
        editor.putString(newOwnerCategory,newOwnerCatagoryGet)
        editor.putString(newOwnerName, binding.newOwnerName.text.toString())
        editor.putString(fatherHusbandName, binding.fatherHusbandName.text.toString())
        editor.putString(saleAmount, binding.saleAmount.text.toString())
        editor.putString(saleDate, binding.saleDate.text.toString())
        editor.putString(mobileNumber, binding.mobileNumber.text.toString())
        editor.putString(panNumber, binding.panNumber.text.toString())
        editor.putString(emailId, binding.emailId.text.toString())
        editor.putString(stateCdS, stateCd)
        editor.putString(rcChasiNoS,rcChasiNo)
        editor.putString(rcEngNoS,rcEngNo)
        editor.putString(office_codeS,officeCode)

        editor.commit()
    }


    fun save_addressDetailTOO(
        binding: AadhaartolayoutBinding,currentstateCd: String,permentstateCd:String,
        currentDistrictGet: String,
        permanentDistrictGet: String) {
        editor.putString(currenthouseStreetName, binding.houseStreetEnter.text.toString())
        editor.putString(currentVillageTown, binding.currentVillageTown.text.toString())
        editor.putString(currentLandmark, binding.currentLandmark.text.toString())
        editor.putString(currentPinCode, binding.currentPinCode.text.toString())
        editor.putString(currentState, currentstateCd)
        editor.putString(currentDistrict,currentDistrictGet)
        editor.putString(permanenthouseStreetName, binding.perHouseStreetEnter.text.toString())
        editor.putString(permanentVillageTown, binding.perVillageTown.text.toString())
        editor.putString(permanentLandmark, binding.perLandmark.text.toString())
        editor.putString(permanentPinCode, binding.perEnterPincode.text.toString())
        editor.putString(permanentState,permentstateCd)
        editor.putString(permanentDistrict,permanentDistrictGet)
        editor.commit()

    }


    fun save_addressDetailTOOAadhar(
        binding: AadhaarToAddressBinding,
        currentstateCd: String, permentstateCd:String,
        currentDistrictGet: String,
        permanentDistrictGet: String
    ) {
        editor.putString(TransferOwnershipSharedPrefernces.currenthouseStreetName, binding.houseStreetEnter.text.toString())
        editor.putString(TransferOwnershipSharedPrefernces.currentVillageTown, binding.currentVillageTown.text.toString())
        editor.putString(TransferOwnershipSharedPrefernces.currentLandmark, binding.currentLandmark.text.toString())
        editor.putString(TransferOwnershipSharedPrefernces.currentPinCode, binding.currentPinCode.text.toString())
        editor.putString(TransferOwnershipSharedPrefernces.currentState, currentstateCd)
        editor.putString(TransferOwnershipSharedPrefernces.currentDistrict,currentDistrictGet)
        editor.putString(TransferOwnershipSharedPrefernces.permanenthouseStreetName, binding.perHouseStreetEnter.text.toString())
        editor.putString(TransferOwnershipSharedPrefernces.permanentVillageTown, binding.perVillageTown.text.toString())
        editor.putString(TransferOwnershipSharedPrefernces.permanentLandmark, binding.perLandmark.text.toString())
        editor.putString(TransferOwnershipSharedPrefernces.permanentPinCode, binding.perEnterPincode.text.toString())
        editor.putString(TransferOwnershipSharedPrefernces.permanentState,permentstateCd)
        editor.putString(TransferOwnershipSharedPrefernces.permanentDistrict,permanentDistrictGet)
        editor.commit()

    }


    fun save_addressDetailTOOMulti(
        binding: ActivityChangeOfAddressTooMultiBinding,
        currentstateCd: String, permentstateCd:String,
        currentDistrictGet: String,
        permanentDistrictGet: String
    ) {
        editor.putString(currenthouseStreetName, binding.houseStreetEnter.text.toString())
        editor.putString(currentVillageTown, binding.currentVillageTown.text.toString())
        editor.putString(currentLandmark, binding.currentLandmark.text.toString())
        editor.putString(currentPinCode, binding.currentPinCode.text.toString())
        editor.putString(currentState, currentstateCd)
        editor.putString(currentDistrict,currentDistrictGet)
        editor.putString(permanenthouseStreetName, binding.perHouseStreetEnter.text.toString())
        editor.putString(permanentVillageTown, binding.perVillageTown.text.toString())
        editor.putString(permanentLandmark, binding.perLandmark.text.toString())
        editor.putString(permanentPinCode, binding.perEnterPincode.text.toString())
        editor.putString(permanentState,permentstateCd)
        editor.putString(permanentDistrict,permanentDistrictGet)
        editor.commit()

    }

    fun save_addressDetailTOOMultiAadhar(
        binding: AadhaarToAddressBinding,
        currentstateCd: String, permentstateCd:String,
        currentDistrictGet: String,
        permanentDistrictGet: String
    ) {
        editor.putString(currenthouseStreetName, binding.houseStreetEnter.text.toString())
        editor.putString(currentVillageTown, binding.currentVillageTown.text.toString())
        editor.putString(currentLandmark, binding.currentLandmark.text.toString())
        editor.putString(currentPinCode, binding.currentPinCode.text.toString())
        editor.putString(currentState, currentstateCd)
        editor.putString(currentDistrict,currentDistrictGet)
        editor.putString(permanenthouseStreetName, binding.perHouseStreetEnter.text.toString())
        editor.putString(permanentVillageTown, binding.perVillageTown.text.toString())
        editor.putString(permanentLandmark, binding.perLandmark.text.toString())
        editor.putString(permanentPinCode, binding.perEnterPincode.text.toString())
        editor.putString(permanentState,permentstateCd)
        editor.putString(permanentDistrict,permanentDistrictGet)
        editor.commit()

    }



    fun save_nomineeAndInsuranceDetail(
        binding: ActivityNomineeAndInsuranceDetailBinding,
        relationWithNomineeGet: String,
        insuranceTypeGet: String,
        insuranceCompanyGet: String
    ) {
        editor.putString(addNomineeYes, binding.addNomineeYes.text.toString())
        editor.putString(addNomineeNo, binding.addNomineeNo.text.toString())
        editor.putString(nomineeName, binding.nomineeName.text.toString())
        editor.putString(relationWithNominee, relationWithNomineeGet)
        editor.putString(nomineeDateOfBirth, binding.nomineeDateOfBirth.text.toString())
        editor.putString(insuranceType,insuranceTypeGet)
        editor.putString(insuranceCompany, insuranceCompanyGet)
        editor.putString(policyNumber, binding.policyNumber.text.toString())
        editor.putString(insuranceFrom, binding.insuranceFrom.text.toString())
        editor.putString(insuranceUpto, binding.insuranceUpto.text.toString())
        editor.putString(declaredInsurance, binding.declaredInsurance.text.toString())
        editor.commit()

    }

    fun returnRcANdChasis(): String? {

        return pref.getString(office_codeS,"")
    }

    fun fetch_transfer_of_ownership(): ToSavetoDraftModelX {

        return  ToSavetoDraftModelX(
            pref.getString(applNoS,"")!!,
            pref.getString(AuthMode,"")!!,
            pref.getString(rcChasiNoS,"")!!,
            pref.getString(currenthouseStreetName,"")!!,
            pref.getString(currentVillageTown,"")!!,
            pref.getString(currentLandmark,"")!!,
            pref.getString(currentDistrict,"0")!!,
            pref.getString(currentPinCode,"0")!!.toInt(),
            pref.getString(currentState,"")!!,
            pref.getString(emailId,"")!!,
            pref.getString(fatherHusbandName,"")!!,
            "",
            true ,
            "",
            pref.getString(office_codeS,"0")!!.toInt(),
            "",
            pref.getInt(newOwnerCategory,0),
            0,
            "",
            pref.getString(newOwnerName,"")!!,
            pref.getString(OwnerSerial,"0")!!.toInt(),
            pref.getString(panNumber,"")!!,
            pref.getString(permanenthouseStreetName,"")!!,
            pref.getString(permanentVillageTown,"")!!,
            pref.getString(permanentLandmark,"")!!,
            pref.getString(permanentDistrict,"0")!!,
            pref.getString(permanentPinCode,"0")!!.toInt(),
            pref.getString(permanentState,"")!!,
            pref.getInt(office_codeS,5),
            pref.getString(purpose,"")!!,
            pref.getString(rcEngNoS,"")!!,
            pref.getString(saleAmount, "0.0")!!.toLong(),
            pref.getString(saleDate,"")!!,
            "",
            pref.getString(stateCdS,"")!!,
            "",
        pref.getString(mobileNumber,"000000000")
        )
    }




}
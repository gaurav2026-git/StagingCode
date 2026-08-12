package com.nic.mparivahan.VahanServices.VahanView

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_common_confirmation_screen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DRcModle.dulicateRcResponseModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.DupFitnessModle.DuplicateFitessDraft
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.DuplicatePermitDraft
import com.nic.mparivahan.VahanServices.DuplicateFitness.RcCancalltionModle.Data
import com.nic.mparivahan.VahanServices.FeesDetailsScreen
import com.nic.mparivahan.VahanServices.HPA.HPAResModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptTerResponse
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.NEXGEN_INTENT_CODE
import com.nic.mparivahan.VahanServices.VahanLog.SaveVahanlog.Companion.SaveVahanLogService
import com.nic.mparivahan.VahanServices.VahanModel.NocDraftResponse
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.databinding.ActivityChangeOfAddressConfirmationBinding

class VahanCommonConfirmationScreen : AppCompatActivity() {
    lateinit var binding: ActivityChangeOfAddressConfirmationBinding
    lateinit var application: String
    lateinit var Rc: String
    lateinit var state_code: String
    lateinit var rc_number: String
    lateinit var purpose_code: String
    lateinit var off_code: String
    lateinit var app_number: String
    lateinit var hptObject: HptTerResponse
    lateinit var hpaObject: HPAResModle
    lateinit var duplicate_RC: dulicateRcResponseModle
    lateinit var duplicate_FC: DuplicateFitessDraft
    lateinit var rcCancellation: Data
    lateinit var rcSurrender: com.nic.mparivahan.VahanServices.DuplicateFitness.RCSurrenderModle.Data
    lateinit var duplicate_Permit: DuplicatePermitDraft
    lateinit var rcRelease: com.nic.mparivahan.VahanServices.DuplicateFitness.RCReleaseModel.Data
    lateinit var npAuthPermit: com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfPermitSaveToDraftModel.Data
    lateinit var noc_draft: NocDraftResponse
    lateinit var temPermitDraft: com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.Data
    lateinit var transferOfOwnerDraft: com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftModel.Data
    lateinit var permitRenewalDraft: com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftModel.Data
    lateinit var alterDraft: com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVSaveToDraftModel.Data
    lateinit var mobileNoUpdateDraft: com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel.Data
    var isFaceless: Boolean = false
    lateinit var specialPermitDraft: com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.Data
    lateinit var transferOfPermitDraft: com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal.DraftPermitDataModal


    override fun onBackPressed() {
        exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            if (keyCode == KeyEvent.KEYCODE_BACK) {

                VUtility.exitAppPopUp(
                    this,
                    languageKeySession.getPrefsData(
                        LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                        this.getString(R.string.are_you_sure_you_want_to_leave)
                    )
                )
                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }

    lateinit var aadhar_name: String
    override fun onResume() {
        super.onResume()
        try {
            SaveVahanLogService(
                this,
                rcdetails,
                isFaceless,
                application,
                purpose_code,
                rc_number.substring(0, 4)
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    lateinit var aadhar_address: String
    lateinit var rcdetails: NrvDetails
    lateinit var languageKeySession: LanguageKeySession

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_change_of_address_confirmation)
        binding = ActivityChangeOfAddressConfirmationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_common_confirmation_screen(this, binding)
        languageKeySession = LanguageKeySession(this)

        state_code = intent.getStringExtra("state_code").toString()
        rc_number = intent.getStringExtra("rc_number").toString()
        application = intent.getStringExtra(VContant.APP_NO).toString()
        purpose_code = intent.getStringExtra(VContant.PURPOSE_CODE).toString()
        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        binding.topHolder.vahanServiceLable.text = VContant.service_name(this, purpose_code)

        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.HYPOTHICATION_TERMINATION_CODE.toString(), true)
        ) {
            hptObject =
                intent.getSerializableExtra(VContant.HYPOTHICATION_TERMINATION_CODE) as HptTerResponse
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.HPT_Confirm,
                "Application for Hypothecation Termination saved successfully in draft with application no."
            ) + " " + application

        }
        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.HYPOTHECATION_ADDITION_CODE.toString(), true)
        ) {
            hpaObject =
                intent.getSerializableExtra(VContant.HYPOTHECATION_ADDITION_CODE) as HPAResModle
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.HPA_Confirm,
                "Application for Hypothecation Addition saved successfully in draft with application no."
            ) + " " + application

        }
        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.DUPLICATE_RC_CODE.toString(), true)
        ) {
            duplicate_RC =
                intent.getSerializableExtra(VContant.DUPLICATE_RC_CODE) as dulicateRcResponseModle
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.duplicate_Confirm,
                "Application for Issue of Duplicate RC saved successfully in draft with application no."
            ) + " " + application
        }
        if (intent.getStringExtra(NEXGEN_INTENT_CODE).equals(VContant.NOC_CODE.toString(), true)) {
            noc_draft = intent.getSerializableExtra(VContant.NOC_CODE) as NocDraftResponse
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.noc_Confirm,
                "Application for No Objection Certificate (NOC) saved successfully in draft with application no."
            ) + " " + application
        }
        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.DUPLICATE_FITNESS_CODE.toString(), true)
        ) {
            duplicate_FC =
                intent.getSerializableExtra(VContant.DUPLICATE_FITNESS_CODE) as DuplicateFitessDraft
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.duplicate_FitnessCert_Confirm,
                "Application for Duplicate Fitness Certificate saved successfully in draft with application no."
            ) + " " + application


        }
        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.RC_CANCELLATION_CODE.toString(), true)
        ) {
            rcCancellation = intent.getSerializableExtra(VContant.RC_CANCELLATION_CODE) as Data
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.rc_cancellation_Confirm,
                "Application for RC Cancellation saved successfully in draft with application no."
            ) + " " + application

        }

        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.RC_SURRENDER_RC_CODE.toString(), true)
        ) {
            rcSurrender =
                intent.getSerializableExtra(VContant.RC_SURRENDER_RC_CODE) as com.nic.mparivahan.VahanServices.DuplicateFitness.RCSurrenderModle.Data
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.rc_Surrender_Confirm,
                "Application for RC Surrender saved successfully in draft with application no."
            ) + " " + application
        }

        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.DUPLICATE_PERMIT_CODE.toString(), true)
        ) {
            duplicate_Permit =
                intent.getSerializableExtra(VContant.DUPLICATE_PERMIT_CODE) as DuplicatePermitDraft
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.duplicate_Permit_Confirm,
                "Application for Duplicate Permit saved successfully in draft with application no."
            ) + " " + application
        }

        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.RC_RELEASE_CODE.toString(), true)
        ) {
            rcRelease =
                intent.getSerializableExtra(VContant.RC_RELEASE_CODE) as com.nic.mparivahan.VahanServices.DuplicateFitness.RCReleaseModel.Data
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.rc_release_Confirm,
                "Application for RC Release saved successfully in draft with application no."
            ) + " " + application
        }

        if (intent.getStringExtra(NEXGEN_INTENT_CODE).equals(VContant.NP_CODE.toString(), true)) {
            npAuthPermit =
                intent.getSerializableExtra(VContant.NP_CODE) as com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfPermitSaveToDraftModel.Data
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.renewalNpAuthorization_Permit_Confirm,
                "Application for Renewal of NP Authorization Permit saved successfully in draft with application no."
            ) + " " + application
        }
        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.TEMPERMIT_CODE.toString(), true)
        ) {
            temPermitDraft =
                intent.getSerializableExtra(VContant.TEMPERMIT_CODE) as com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.Data
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.temporary_permit_Confirm,
                "Application for Temporary Permit saved successfully in draft with application no."
            ) + " " + application
        }
        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.TRANFER_OF_OWNERSHIP_CODE.toString(), true)
        ) {
            transferOfOwnerDraft =
                intent.getSerializableExtra(VContant.TRANFER_OF_OWNERSHIP_CODE) as com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftModel.Data
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.to_Confirm,
                "Application for Transfer of Ownership saved successfully in draft with application no."
            ) + " " + application
        }
        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.PERMIT_RENEWAL_CODE.toString(), true)
        ) {
            permitRenewalDraft =
                intent.getSerializableExtra(VContant.PERMIT_RENEWAL_CODE) as com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftModel.Data
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.renewPermit_Confirm,
                "Application for Permit Renewal saved successfully in draft with application no."
            ) + " " + application
        }

        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.ALTERATION_CODE.toString(), true)
        ) {
            alterDraft =
                intent.getSerializableExtra(VContant.ALTERATION_CODE) as com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVSaveToDraftModel.Data
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.altVh_Confirm,
                "Application for Alteration of Vehicle saved successfully in draft with application no."
            ) + " " + application
        }

        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.UPDATE_MOBILE_CODE.toString(), true)
        ) {
            mobileNoUpdateDraft =
                intent.getSerializableExtra(VContant.UPDATE_MOBILE_CODE) as com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel.Data
            binding.confirmTxt.text = languageKeySession.getPrefsData(
                LanguageConstants.updateMobileNumber,
                "Application for Update Mobile Number saved successfully in draft with application no."
            ) + " " + application
        }
        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.SPEICAL_PERMIT_CODE.toString(), true)
        ) {
            specialPermitDraft =
                intent.getSerializableExtra(VContant.SPEICAL_PERMIT_CODE) as com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.Data
            binding.confirmTxt.text =
                "Application for Special Permit saved successfully in draft with application no. $application"
        }

        if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                .equals(VContant.TRANSFER_PERMIT_CODE.toString(), true)
        ) {
            transferOfPermitDraft =
                intent.getSerializableExtra(VContant.TRANSFER_PERMIT_CODE) as com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal.DraftPermitDataModal
            binding.confirmTxt.text =
                "Application for Transfer of Permit saved successfully in draft with application no. $application"
        }

        binding.topHolder.mvvmBack.setOnClickListener {
            exitAppPopUp(this, "Are you sure you want to leave?")
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.okButton.setOnClickListener {
            try {
                val intent_redirect = Intent(this, FeesDetailsScreen::class.java)
                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.HYPOTHICATION_TERMINATION_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(
                        NEXGEN_INTENT_CODE,
                        VContant.HYPOTHICATION_TERMINATION_CODE
                    )
                    intent_redirect.putExtra(VContant.HYPOTHICATION_TERMINATION_CODE, hptObject)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "Hypothecation Termination")

                }
                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.HYPOTHECATION_ADDITION_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(
                        NEXGEN_INTENT_CODE,
                        VContant.HYPOTHECATION_ADDITION_CODE
                    )
                    intent_redirect.putExtra(VContant.HYPOTHECATION_ADDITION_CODE, hpaObject)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "Hypothecation Addition")
                }

                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.DUPLICATE_RC_CODE.toString(), true)
                ) {
                    //  Log.e("StateCode-------->", VContant.DUPLICATE_RC_CODE)
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.DUPLICATE_RC_CODE)
                    intent_redirect.putExtra(VContant.DUPLICATE_RC_CODE, duplicate_RC)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "Issue of Duplicate RC")
                }

                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.NOC_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.NOC_CODE)
                    intent_redirect.putExtra(VContant.NOC_CODE, noc_draft)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(
                        VContant.SERVICE_NAME,
                        "No Objection Certificate (NOC)"
                    )
                }

                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.DUPLICATE_FITNESS_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.DUPLICATE_FITNESS_CODE)
                    intent_redirect.putExtra(VContant.DUPLICATE_FITNESS_CODE, duplicate_FC)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "Duplicate Fitness Certificate")
                }

                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.RC_CANCELLATION_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.RC_CANCELLATION_CODE)
                    intent_redirect.putExtra(VContant.RC_CANCELLATION_CODE, rcCancellation)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "RC Cancellation")
                }

                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.RC_SURRENDER_RC_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.RC_SURRENDER_RC_CODE)
                    intent_redirect.putExtra(VContant.RC_SURRENDER_RC_CODE, rcSurrender)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "RC Surrender")
                }

                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.DUPLICATE_PERMIT_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.DUPLICATE_PERMIT_CODE)
                    intent_redirect.putExtra(VContant.DUPLICATE_PERMIT_CODE, duplicate_Permit)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "Duplicate Permit Certificate")
                }
                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.RC_RELEASE_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.RC_RELEASE_CODE)
                    intent_redirect.putExtra(VContant.RC_RELEASE_CODE, rcRelease)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "RC Release")
                }

                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.NP_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.NP_CODE)
                    intent_redirect.putExtra(VContant.NP_CODE, npAuthPermit)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(
                        VContant.SERVICE_NAME,
                        "Renewal of NP Authorization Permit"
                    )
                }

                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.TEMPERMIT_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.TEMPERMIT_CODE)
                    intent_redirect.putExtra(VContant.TEMPERMIT_CODE, temPermitDraft)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "Temporary Permit")
                }

                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.TRANFER_OF_OWNERSHIP_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.TRANFER_OF_OWNERSHIP_CODE)
                    intent_redirect.putExtra(
                        VContant.TRANFER_OF_OWNERSHIP_CODE,
                        transferOfOwnerDraft
                    )
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "Transfer of Ownership")
                }


                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.PERMIT_RENEWAL_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.PERMIT_RENEWAL_CODE)
                    intent_redirect.putExtra(VContant.PERMIT_RENEWAL_CODE, permitRenewalDraft)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "Permit Renewal")
                }

                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.ALTERATION_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.ALTERATION_CODE)
                    intent_redirect.putExtra(VContant.ALTERATION_CODE, alterDraft)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "Alteration of Vehicle")
                }
                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.UPDATE_MOBILE_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.UPDATE_MOBILE_CODE)
                    intent_redirect.putExtra(VContant.UPDATE_MOBILE_CODE, mobileNoUpdateDraft)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "Update Mobile Number")
                }

                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.SPEICAL_PERMIT_CODE.toString(), true)
                ) {
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.SPEICAL_PERMIT_CODE)
                    intent_redirect.putExtra(VContant.SPEICAL_PERMIT_CODE, specialPermitDraft)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "Special Permit")
                }

                if (intent.getStringExtra(NEXGEN_INTENT_CODE)
                        .equals(VContant.TRANSFER_PERMIT_CODE.toString(), true)
                ) {
                    Log.e("TransperPermitDraft", transferOfPermitDraft.toString())
                    intent_redirect.putExtra(NEXGEN_INTENT_CODE, VContant.TRANSFER_PERMIT_CODE)
                    intent_redirect.putExtra(VContant.TRANSFER_PERMIT_CODE, transferOfPermitDraft)
                    intent_redirect.putExtra(VContant.APP_NO, application)
                    intent_redirect.putExtra("state_code", state_code)
                    intent_redirect.putExtra("rc_number", rc_number)
                    intent_redirect.putExtra(VContant.PURPOSE_CODE, purpose_code)
                    intent_redirect.putExtra(VContant.SERVICE_NAME, "Transfer of Permit")
                }
                intent_redirect.putExtra("off_code", off_code)
                intent_redirect.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent_redirect.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent_redirect.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                intent_redirect.putExtra("RC", rc_number)
                intent_redirect.putExtra("RcDetails", rcdetails)
                startActivity(intent_redirect)
                finish()
            } catch (e: Exception) {
                e.printStackTrace()
            }


        }

    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    fun exitAppPopUp(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


}
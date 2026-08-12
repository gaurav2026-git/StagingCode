package com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit

import android.annotation.SuppressLint
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Paint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_renewal_of_NP_authpermit_ativity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitRepository.RenewalOfNPAPermitRepository
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitRepository.RenewalOfNPARepositorySaveToDraftRepository
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitRepository.RenewalOfNPApermitFactoryService
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitService.RenewalOfNPAPermitService
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitService.RenewalOfNPARepositorySaveToDraftFactoryService
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitService.RenewalOfNPARepositorySaveToDraftService
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitViewModel.RenewalOfNPAPermitViewModel
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitViewModel.RenewalOfPermitSaveToDraftViewModel
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfPermitSaveToDraftModel.RenewalOfPermitSavetoDraftRequest
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.ActivityRenewalOfNpauthorizationPermitBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class RenewalOfNPAuthorizationPermit : AppCompatActivity() {
    lateinit var binding: ActivityRenewalOfNpauthorizationPermitBinding
    lateinit var viewModel: RenewalOfNPAPermitViewModel
    lateinit var retrofitService: RenewalOfNPAPermitService
    lateinit var pDialog: ProgressDialog
    lateinit var renewalDraftViewModle: RenewalOfPermitSaveToDraftViewModel
    lateinit var renewalService: RenewalOfNPARepositorySaveToDraftService
    lateinit var rc_number: String

    //lateinit var off_code: String
    lateinit var statCd: String
    lateinit var officeCode: String
    lateinit var languageKeySession: LanguageKeySession
    var serviceSelection_HashMap: HashMap<String, String> = HashMap()
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String


    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // setContentView(R.layout.activity_renewal_of_npauthorization_permit)
        binding = ActivityRenewalOfNpauthorizationPermitBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_renewal_of_NP_authpermit_ativity(this, binding)
        languageKeySession = LanguageKeySession(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            languageKeySession.getPrefsData(
                LanguageConstants.label_challan_please_wait, this.getString(
                    R.string.loading_msg
                )
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        serviceSelection_HashMap =
            (intent.getSerializableExtra("map") as HashMap<String, String>?)!!

        binding.vehicleNumberTv.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        ) + " " + rc_number


        statCd = rcdetails.state_cd.toString()
        binding.topHolder.vahanServiceLable.text = conditionForLable(serviceSelection_HashMap)
        retrofitService = RenewalOfNPAPermitService.getInstance(this)
        renewalService = RenewalOfNPARepositorySaveToDraftService.getInstance(this)

        viewModel = ViewModelProvider(
            this, RenewalOfNPApermitFactoryService(
                RenewalOfNPAPermitRepository(retrofitService)
            )
        )[RenewalOfNPAPermitViewModel::class.java]

        renewalDraftViewModle = ViewModelProvider(
            this, RenewalOfNPARepositorySaveToDraftFactoryService(
                RenewalOfNPARepositorySaveToDraftRepository(renewalService)
            )
        )[RenewalOfPermitSaveToDraftViewModel::class.java]

        binding.vehicleView.paintFlags = binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        binding.vehicleView.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            // intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        }

        try {
            pDialog.show()
            viewModel.getpermitCOntrollerData(
                rc_number,
                rcdetails.state_cd.toString(),
                rcdetails.rc_off_cd.toString()
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
        viewModel.permitControllerSuccess.observe(this) {
            pDialog.dismiss()
            try {
                if (it.apiMessage.statusCode == 200) {
                    binding.previousPermitNo.text = it.data.previousPermitNo
                    binding.previousRegistrationNo.text = it.data.previousPermitNo
                    binding.previousAuthorizationNo.text = it.data.perviousAuthNo
                    binding.previousAuthorizationForm.text = it.data.previousAuthFrom
                    binding.previousAuthorizationUpto.text = it.data.previousAuthUpto
                    binding.previousIssuingDate.text = it.data.previousIssueDate
                    binding.authUpto.text = it.data.authorizationUpto
                    binding.allotOffice.text = it.data.allotmentOffice
                } else {
                    VContant.validate(this, it.apiMessage.developerMessage)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        binding.btnSubmit.setOnClickListener {
            pDialog.show()
            val saveDraft = RenewalOfPermitSavetoDraftRequest(
                binding.allotOffice.text.toString(),
                "",
                binding.authUpto.text.toString(),
                "N",
                0,
                "10.02.82.192",
                rcdetails.rc_off_cd!!.toInt(),
                binding.previousAuthorizationForm.text.toString(),
                binding.previousAuthorizationNo.text.toString(),
                binding.previousAuthorizationUpto.text.toString(),
                binding.previousIssuingDate.text.toString(),
                binding.previousPermitNo.text.toString(),
                VContant.RenewalNpAuthorization_CODE.toInt(),
                rc_number,
                statCd,
            )
            renewalDraftViewModle.permitSaveToDraft(saveDraft)
        }
        renewalDraftViewModle.permitSavetoDraftSuccess.observe(this) {

            pDialog.dismiss()
            //   Log.e("ResultNp",it.toString())
            if (!Utility.isNotNullEmpty(it.data?.applNo)) {
                VContant.validate(this, it.apiMessage?.developerMessage.toString())
            } else {
                val intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.NP_CODE)
                intent.putExtra(VContant.NP_CODE, it.data)
                intent.putExtra(VContant.APP_NO, it.data?.applNo)
                intent.putExtra("state_code", rcdetails.state_cd)
                intent.putExtra("rc_number", rc_number)
                intent.putExtra(VContant.PURPOSE_CODE, VContant.DUPLICATE_FITNESS_PURPOSE_CODE)
                intent.putExtra("off_code", off_code)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finish()
            }
        }


        renewalDraftViewModle.permitSavetoDraftError.observe(this) {
            pDialog.dismiss()

        }

        binding.topHolder.mvvmBack.setOnClickListener {

            VUtility.exitAppPopUp(
                this, languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE, this.getString(
                        R.string.are_you_sure_you_want_to_leave
                    )
                )
            )
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }


    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    @SuppressLint("SetTextI18n")
    fun conditionForLable(serviceSelection_HashMap: java.util.HashMap<String, String>): String {
        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_RC)) {
            return LanguageChange.changeMultiLang(this, "Issue of Duplicate RC")
        }
        if (serviceSelection_HashMap.containsKey(VContant.TRANFER_OF_OWNERSHIP)) {
            return "Transfer of Ownership"
        }
        if (serviceSelection_HashMap.containsKey(VContant.CHANGE_OF_ADDRESS)) {
            //selectedServiceTv.text = "Change of Address In RC"
            return LanguageChange.changeMultiLang(this, "Change of Address in RC")
        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHICATION_TERMINATION)) {
            return LanguageChange.changeMultiLang(this, "Hypothecation Termination")

        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_CONTINUATION)) {
            return LanguageChange.changeMultiLang(this, "Hypothecation Continuation")
        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_ADDITION)) {
            return LanguageChange.changeMultiLang(this, "Hypothecation Addition")
        }
        if (serviceSelection_HashMap.containsKey(VContant.RCPARTICULAR)) {
            return LanguageChange.changeMultiLang(this, "RC Particulars against Fee")
        }
        if (serviceSelection_HashMap.containsKey(VContant.NOC)) {
            return LanguageChange.changeMultiLang(this, "No Objection Certificate (NOC)")
        }
        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_FITNESS)) {
            return LanguageChange.changeMultiLang(this, "Duplicate Fitness Certificate")
        }
        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_PERMIT)) {
            return LanguageChange.changeMultiLang(this, "Duplicate Permit Certificate")
        }
        if (serviceSelection_HashMap.containsKey(VContant.RC_SURRENDER)) {
            return LanguageChange.changeMultiLang(this, "RC Surrender")
        }
        if (serviceSelection_HashMap.containsKey(VContant.RC_CANCALATION)) {
            return LanguageChange.changeMultiLang(this, "RC Cancellation")
        }
        if (serviceSelection_HashMap.containsKey(VContant.PAY_TAX)) {
            return LanguageChange.changeMultiLang(this, "Pay Tax")
        }
        if (serviceSelection_HashMap.containsKey(VContant.PAY_TAXASS)) {
            return LanguageChange.changeMultiLang(this, "Tax Assessment")
        }
        if (serviceSelection_HashMap.containsKey(VContant.RC_RELEASE)) {
            return LanguageChange.changeMultiLang(this, "RC Release")
        }
        if (serviceSelection_HashMap.containsKey(VContant.Temp_Permit)) {
            return LanguageChange.changeMultiLang(this, "Temporary Permit")
        }
        if (serviceSelection_HashMap.containsKey(VContant.NP_Permit)) {
            return LanguageChange.changeMultiLang(this, "Renewal of NP Authorization Permit")
        }

        return ""
    }


}

package com.nic.mparivahan.VahanServices

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.Window
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.getCurrenTime
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageChange.Companion.fees_details_screen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Language.Adapter.FeeAdapter
import com.nic.mparivahan.Language.Adapter.FeePermitAdapter
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.DRcModle.dulicateRcResponseModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.DupFitnessModle.DuplicateFitessDraft
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicateFitnessService
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.DuplicatePermitDraft
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessReprositry.VahanDupFitnessRespository
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFactoryFitnessCertificate
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFitessViewModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.RcCancalltionModle.Data
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.FeeModel.FeeDobj
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.PurCdsForFee
import com.nic.mparivahan.VahanServices.HPA.HPAResModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptTerResponse
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.ChaangeOfAddressStatus
import com.nic.mparivahan.VahanServices.VahanModel.DistictModleItem
import com.nic.mparivahan.VahanServices.VahanModel.FeesModleItem
import com.nic.mparivahan.VahanServices.VahanModel.NocDraftResponse
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanPayment.VahanPayment
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanPaymentModel.NocDto
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility.Companion.getFeesPermitJson
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityFeesDetailsScreenBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class FeesDetailsScreen : AppCompatActivity() {
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var pDialog: ProgressDialog
    var confirm_details: ChaangeOfAddressStatus? = null
    lateinit var binding: ActivityFeesDetailsScreenBinding
    var hptObject: HptTerResponse? = null
    var hpaObject: HPAResModle? = null
    var duplicate_RC: dulicateRcResponseModle? = null
    var duplicate_FC: DuplicateFitessDraft? = null
    var rcCancellationdto: Data? = null
    var rcSurrenderdto: com.nic.mparivahan.VahanServices.DuplicateFitness.RCSurrenderModle.Data? =
        null
    var duplicate_Permit: DuplicatePermitDraft? = null
    var rcReleaseDto: com.nic.mparivahan.VahanServices.DuplicateFitness.RCReleaseModel.Data? = null
    var npAuthPermit: com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfPermitSaveToDraftModel.Data? =
        null
    var temPermitDraft: com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.Data? =
        null
    var transferOfOwnerDraft: com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftModel.Data? =
        null
    var noc: NocDto? = null
    lateinit var state_code: String
    var appl_no: String = " "
    lateinit var rc_no: String
    lateinit var purpose_code: String
    lateinit var service_name: String
    lateinit var off_code: String
    var noc_draft: NocDraftResponse? = null
    lateinit var paymentRequest: BeforePaymentRequest
    var isFaceless: Boolean = false
    var total_amount: String = "0.0"
    var miscellaneousDto: com.nic.mparivahan.VahanServices.CompoundingFee.CompoundModel.Data? = null
    var permitRenewalDraft: com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftModel.Data? =
        null
    var chasi_no: String? = null
    var nofees: Boolean? = null
    var alterDraft: com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVSaveToDraftModel.Data? =
        null
    var mobileNoUpdateDraft: com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel.Data? =
        null
    var specialPermitDraft: com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.Data? =
        null
    var transferOfPermitDraft: com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal.DraftPermitDataModal? =
        null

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
                exitAppPopUp(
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
    lateinit var aadhar_address: String
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var languageKeySession: LanguageKeySession
    lateinit var permitService: DuplicateFitnessService
    lateinit var permitViewModle: VahanFitessViewModle

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fees_details_screen)
        binding = ActivityFeesDetailsScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        fees_details_screen(this, binding)
        languageKeySession = LanguageKeySession(this)
        retrofitService = VahanProService.getInstance(this)
        permitService = DuplicateFitnessService.getInstance(this)

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitService))
        )[VahanProViewModle::class.java]
        permitViewModle = ViewModelProvider(
            this, VahanFactoryFitnessCertificate(
                VahanDupFitnessRespository(permitService)
            )
        )[VahanFitessViewModle::class.java]
        state_code = intent.getStringExtra("state_code")!!
        rc_no = intent.getStringExtra("rc_number")!!
        purpose_code = intent.getStringExtra("purpose_code")!!
        service_name = intent.getStringExtra(VContant.SERVICE_NAME)!!
        off_code = intent.getStringExtra("off_code")!!
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        val layoutManager = GridLayoutManager(this, 2)
        binding.feeRecycle.setLayoutManager(layoutManager)
        binding.feeRecycle.setHasFixedSize(true)

        if (isFaceless) {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        VContant.setVisbility(isFaceless, binding.rcInd.appMent)
        if (Utility.isNotNullEmpty(purpose_code) && purpose_code.equals(VContant.UPDATE_MOBILE_PURPOSE_CODE)) {
            VContant.setVisbility(isFaceless, binding.rcInd.dmsLL)
        }
        try {
            binding.vehicleNumber.text = languageKeySession.getPrefsData(
                LanguageConstants.VEHICLE_NO2,
                "Vehicle No.:"
            ) + " " + rc_no
            binding.topHolder.vahanServiceLable.text =
                LanguageChange.changeMultiLang(this, service_name.toString())
            binding.vehicleView.text = languageKeySession.getPrefsData(
                LanguageConstants.VIEW_VEHICLE_DETAILS,
                "View Vehicle Details"
            )
            binding.vehicleView.paintFlags =
                binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG
            binding.vehicleView.setOnClickListener {
                val intent = Intent(this, VahanVehicleDetailsService::class.java)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
            }
        } catch (e: Exception) {

            e.printStackTrace()
        }

        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.HYPOTHICATION_TERMINATION_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            hptObject =
                intent.getSerializableExtra(VContant.HYPOTHICATION_TERMINATION_CODE) as HptTerResponse
            //   viewModel.getfeesdetails(confirm_details.regn_no.trim(),confirm_details.state_cd.trim(),confirm_details.pur_cd.toString().trim())
        }
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.HYPOTHECATION_ADDITION_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            hpaObject =
                intent.getSerializableExtra(VContant.HYPOTHECATION_ADDITION_CODE) as HPAResModle
            //     viewModel.getfeesdetails(confirm_details.regn_no.trim(),confirm_details.state_cd.trim(),confirm_details.pur_cd.toString().trim())

        }
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.DUPLICATE_RC_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            duplicate_RC =
                intent.getSerializableExtra(VContant.DUPLICATE_RC_CODE) as dulicateRcResponseModle
            //    viewModel.getfeesdetails(confirm_details.regn_no.trim(),confirm_details.state_cd.trim(),confirm_details.pur_cd.toString().trim())
        }
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.NOC_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            noc_draft = intent.getSerializableExtra(VContant.NOC_CODE) as NocDraftResponse
        }


        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.CHANGE_OF_ADDRESS_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            confirm_details = intent.getSerializableExtra("COV") as ChaangeOfAddressStatus
            try {
                binding.addressLayout.visibility = View.VISIBLE
                pDialog.show()
                viewModel.getdist_perm(this, state_code)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.DUPLICATE_FITNESS_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            duplicate_FC =
                intent.getSerializableExtra(VContant.DUPLICATE_FITNESS_CODE) as DuplicateFitessDraft
        }

        //RC CANCELLATION -- >
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.RC_CANCELLATION_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            rcCancellationdto = intent.getSerializableExtra(VContant.RC_CANCELLATION_CODE) as Data
        }

        //RC surrender-->
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.RC_SURRENDER_RC_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            rcSurrenderdto =
                intent.getSerializableExtra(VContant.RC_SURRENDER_RC_CODE) as com.nic.mparivahan.VahanServices.DuplicateFitness.RCSurrenderModle.Data
        }

        //Duplicate Permit code --->
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.DUPLICATE_PERMIT_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            duplicate_Permit =
                intent.getSerializableExtra(VContant.DUPLICATE_PERMIT_CODE) as DuplicatePermitDraft
        }

        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.RC_RELEASE_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            rcReleaseDto =
                intent.getSerializableExtra(VContant.RC_RELEASE_CODE) as com.nic.mparivahan.VahanServices.DuplicateFitness.RCReleaseModel.Data
        }
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.NP_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            npAuthPermit =
                intent.getSerializableExtra(VContant.NP_CODE) as com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfPermitSaveToDraftModel.Data?
        }
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.TEMPERMIT_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            temPermitDraft =
                intent.getSerializableExtra(VContant.TEMPERMIT_CODE) as com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.Data
        }
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.TRANFER_OF_OWNERSHIP_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            transferOfOwnerDraft =
                intent.getSerializableExtra(VContant.TRANFER_OF_OWNERSHIP_CODE) as com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftModel.Data
        }
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.PERMIT_RENEWAL_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            permitRenewalDraft =
                intent.getSerializableExtra(VContant.PERMIT_RENEWAL_CODE) as com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftModel.Data
        }
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.ALTERATION_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            alterDraft =
                intent.getSerializableExtra(VContant.ALTERATION_CODE) as com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVSaveToDraftModel.Data
        }
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.UPDATE_MOBILE_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            mobileNoUpdateDraft =
                intent.getSerializableExtra(VContant.UPDATE_MOBILE_CODE) as com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel.Data
        }
        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.SPEICAL_PERMIT_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            specialPermitDraft =
                intent.getSerializableExtra(VContant.SPEICAL_PERMIT_CODE) as com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.Data
        }

        if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                .equals(VContant.TRANSFER_PERMIT_CODE.toString(), true)
        ) {
            appl_no = intent.getStringExtra("App_no")!!
            transferOfPermitDraft =
                intent.getSerializableExtra(VContant.TRANSFER_PERMIT_CODE) as com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal.DraftPermitDataModal
        }

        binding.topHolder.mvvmBack.setOnClickListener {
            exitAppPopUp(
                this,
                languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }
        pDialog.show()
        if (Contstant.Nexgendebug) {
            if (VContant.checkPermit(purpose_code)) {
                chasi_no = rcdetails.rc_chasi_no?.takeLast(5).toString()
                nofees = false
                val purCodeList = arrayListOf<PurCdsForFee>()
                purCodeList.add(
                    PurCdsForFee(
                        purposeCode = purpose_code.toInt(),
                        upToDate = getCurrenTime()
                    )
                )
                permitViewModle.getPermitFees(
                    this,
                    getFeesPermitJson(
                        appl_no,
                        rcdetails.rc_chasi_no?.takeLast(5).toString(),
                        rc_no,
                        purCodeList
                    )
                )
            } else {
                viewModel.getfeesdetails(
                    this,
                    rc_no,
                    state_code.trim(),
                    purpose_code.toString().trim()
                )
            }
        } else {
            //Production  will be check once -
            if (VContant.checkPermit(purpose_code)) {
                chasi_no = rcdetails.rc_chasi_no?.substring(
                    rcdetails.rc_chasi_no?.length!!.minus(5)
                )
                nofees = false
                val purCodeList = arrayListOf<PurCdsForFee>()
                purCodeList.add(
                    PurCdsForFee(
                        purposeCode = purpose_code.toInt(),
                        upToDate = getCurrenTime()
                    )
                )
                permitViewModle.getPermitFees(
                    this,
                    getFeesPermitJson(
                        appl_no,
                        rcdetails.rc_chasi_no?.takeLast(5).toString(),
                        rc_no,
                        purCodeList
                    )
                )
            } else {
                viewModel.getfeesdetails(
                    this,
                    rc_no,
                    state_code.trim(),
                    purpose_code.toString().trim()
                )
            }

        }
        viewModel.feesModleLiveData.observe(this) {
            pDialog.dismiss()
            try {
                binding.linearParent.visibility = View.VISIBLE
                if (it.size > 1) {
                    var feeList = ArrayList<FeesModleItem>()
                    feeList.clear()
                    feeList = it
                    binding.recycleUnderLayout.visibility = View.VISIBLE
                    binding.feeRecycleLayout.visibility = View.VISIBLE
                    binding.serviceName.text = it[0].feeHeadDescr

                    for (item in it.indices) {
                        if (it[item].purCd.toString().equals(purpose_code, true)) {
                            val model1 = FeesModleItem(
                                it[item].fineAmount.toInt(),
                                "Fine Amount",
                                "0.0",
                                0.0,
                                0,
                                0.0
                            )
                            feeList.add(model1)
                            if (!DashUtils.is_Null(it[item].servicecharge)) {
                                val model2 = FeesModleItem(
                                    it[item].servicecharge?.toInt()!!,
                                    "Service Charge",
                                    "0.0",
                                    0.0,
                                    0,
                                    0.0
                                )
                                feeList.add(model2)
                            } else {
                                val model2 = FeesModleItem(0, "Service Charge", "0.0", 0.0, 0, 0.0)
                                feeList.add(model2)

//                                if(it[item].totalAmount.equals("0") || it[item].totalAmount.equals("0.0"))
//                                {
//                                    binding.submitCod.text = "Proceed"
//                                }
                            }
                            val model: FeesModleItem =
                                it.get(item).copy(feeHeadDescr = "Fee Amount")
                            feeList.removeAt(0)
                            feeList.add(0, model)
                        }
                    }

                    binding.totalAmountRec.text = it[0].totalAmount.toString()
                    val adapter = FeeAdapter(feeList, this)
                    binding.feeRecycle.adapter = adapter

                } else {
                    binding.recycleUnderLayout.visibility = View.GONE
                    binding.feeRecycleLayout.visibility = View.GONE
                    binding.linearParent.visibility = View.VISIBLE
                    binding.feeLayout.visibility = View.VISIBLE

                    binding.serviceName.text = it[0].feeHeadDescr
                    binding.feeAmount.text = it[0].feeAmount.toString()
                    binding.fineAmount.text = it[0].fineAmount.toString()
                    binding.totalAmount.text = it[0].totalAmount.toString()
                    total_amount = it[0].totalAmount.toString()
                    if (total_amount.equals("0") || total_amount.equals("0.0")) {
                        binding.submitCod.text = "Proceed"
                    }

                }

                try {
                    val amout = it[0].servicecharge.toString()
                    if (!DashUtils.is_Null(amout)) {
                        binding.serviceCharges.text = it[0].servicecharge.toString()
                    } else {
                        binding.serviceCharges.text = "0.0"
                    }
                } catch (e: Exception) {
                    binding.serviceCharges.text = "0.0"
                }

            } catch (e: Exception) {
                e.printStackTrace()
                binding.linearParent.visibility = View.GONE
                validation_pop_up(
                    this,
                    "Unable to get the fee details, Please try after some time!"
                )
            }

        }


        viewModel.feesModleLiveData_Error.observe(this) {
            pDialog.dismiss()
            validation_pop_up(this, "Unable to get the fee details, Please try after some time!")
        }


        // Fees for Permit case -->
        permitViewModle.permitLiveData.observe(this) {

            pDialog.dismiss()
            try {
                binding.linearParent.visibility = View.VISIBLE
                binding.recycleUnderLayout.visibility = View.GONE
                binding.feeRecycleLayout.visibility = View.VISIBLE
                total_amount = it.data?.sumOfFee.toString()
                val list = it.data?.feeDobj
                for (item in list?.indices!!) {
                    if (VContant.checkPermit(list[item].purCd.toString())) {
                        binding.serviceName.text = it.data.feeDobj.get(item)?.feeHeadDescr
                        val serviceChange = FeeDobj(
                            list.get(item).servicecharge,
                            "Service Charge",
                            "0",
                            0,
                            "0",
                            "0"
                        )
                        val model = list.get(item).copy(feeHeadDescr = "Fee Amount")
                        list.removeAt(item)
                        list.add(item, model)
                        list.add(serviceChange)

                    }
                }
                val sumOfFine = FeeDobj(it.data.sumOfFine, "Fine Amount", "0", 0, "0", "0")
                val totalamount = FeeDobj(it.data.sumOfTotal, "Total Amount", "0", 0, "0", "0")
                list.add(sumOfFine)
                list.add(totalamount)
                val adapter = FeePermitAdapter(list, this)
                binding.feeRecycle.adapter = adapter

                if (total_amount.equals("0") || total_amount.equals("0.0")) {
                    binding.submitCod.text = "Proceed"
                }
                try {
                    binding.serviceCharges.text = "0.0"
                } catch (e: Exception) {
                    binding.serviceCharges.text = "0.0"
                }

            } catch (e: Exception) {
                e.printStackTrace()
                binding.linearParent.visibility = View.GONE
                validation_pop_up(
                    this,
                    "Unable to get the fee details, Please try after some time!"
                )
            }

        }

        permitViewModle.permitLiveDataError.observe(this) {

            pDialog.dismiss()
            validation_pop_up(this, "Unable to get the fee details, Please try after some time!")
        }

        binding.submitCod.setOnClickListener {
            try {
                val vahanSession = VahanSession(this)
                if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                        .equals(VContant.RCPARTICULAR_CODE.toString(), true)
                ) {
                    if (isFaceless) {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "A",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    } else {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "M",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    }

                } else if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                        .equals(VContant.HYPOTHECATION_CONTINUATION_CODE.toString(), true)
                ) {
                    pDialog.show()
                    if (isFaceless) {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "A",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)

                    } else {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "M",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)

                    }

                } else if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                        .equals(VContant.DUPLICATE_FITNESS_CODE.toString(), true)
                ) {
                    //FOR DUPLICATE FITNESS-->
                    pDialog.show()
                    if (isFaceless) {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "A",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    } else {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "M",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    }

                } else if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                        .equals(VContant.RC_CANCELLATION_CODE.toString(), true)
                ) {
                    //FOR RC CANCELLATION-->
                    pDialog.show()
                    if (isFaceless) {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "A",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    } else {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "M",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    }

                } else if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                        .equals(VContant.RC_SURRENDER_RC_CODE.toString(), true)
                ) {
                    pDialog.show()
                    if (isFaceless) {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "A",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    } else {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "M",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    }

                } else if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                        .equals(VContant.DUPLICATE_PERMIT_CODE.toString(), true)
                ) {
                    pDialog.show()
                    if (isFaceless) {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "A",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            duplicate_Permit?.data,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    } else {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "M",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            duplicate_Permit?.data,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    }

                } else if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                        .equals(VContant.RC_RELEASE_CODE.toString(), true)
                ) {
                    pDialog.show()
                    if (isFaceless) {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "A",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    } else {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "M",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    }
                } else if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                        .equals(VContant.ALTERATION_CODE.toString(), true)
                ) {
                    pDialog.show()
                    var gson = Gson()
                    if (isFaceless) {
                        //  var request = AlertReqBeforePayment(vahanSession.getAadharTran(),"A",appl_no,true,off_code,purpose_code,rc_no,state_code," ")
                        //  viewModel.getBeforePaymentString(gson.toJson(request))
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "A",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    } else {
                        pDialog.show()
                        //   var request = AlertReqBeforePayment(vahanSession.getAadharTran(),"M",appl_no,true,off_code,purpose_code,rc_no,state_code," ")
                        //   viewModel.getBeforePaymentString(gson.toJson(request))

                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "M",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)

                    }
                } else {
                    pDialog.show()
                    if (isFaceless) {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "A",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    } else {
                        paymentRequest = BeforePaymentRequest(
                            chasi_no,
                            nofees,
                            "M",
                            appl_no,
                            confirm_details,
                            22,
                            duplicate_RC,
                            "",
                            "",
                            hpaObject,
                            hptObject,
                            0,
                            "",
                            0,
                            "",
                            "",
                            noc_draft,
                            off_code,
                            getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0.0,
                            0,
                            rc_no,
                            state_code,
                            "",
                            "",
                            "",
                            rcdetails.rc_vh_class_cd?.toInt(),
                            duplicate_FC,
                            rcCancellationdto,
                            rcSurrenderdto,
                            null,
                            rcReleaseDto,
                            npAuthPermit,
                            vahanSession.getAadharTran(),
                            temPermitDraft,
                            miscellaneousDto,
                            permitRenewalDraft,
                            specialPermitDraft, transferOfPermitDraft
                        )
                        //viewModel.getBeforePaymentUrl(this, paymentRequest)
                        viewModel.getNewBeforePaymentUrl(this, paymentRequest)
                    }
                }
            } catch (e: Exception) {
                pDialog.dismiss()
                e.printStackTrace()
            }

        }


        viewModel.PaymentBeforeLiveData.observe(this) {
            pDialog.dismiss()
            if (!it.returnUrl.isNullOrEmpty()) {
                try {
                    Log.e("IsFaceless Feedetails-- > ", isFaceless.toString())

                    val int_payment = Intent(this, VahanPayment::class.java)
                    int_payment.putExtra(
                        VContant.NEXGEN_INTENT_CODE,
                        intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                    )
                    int_payment.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE).equals(
                            VContant.RCPARTICULAR_CODE.toString(),
                            true
                        ) || intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                            .equals(VContant.HYPOTHECATION_CONTINUATION_CODE.toString(), true)
                    ) {

                    } else {
                        int_payment.putExtra("App_no", appl_no)
                    }
                    int_payment.putExtra("state_code", state_code)
                    int_payment.putExtra("rc_number", rc_no)
                    int_payment.putExtra("purpose_code", purpose_code)
                    int_payment.putExtra("URL", it.returnUrl)
                    int_payment.putExtra(VContant.FINAL_SUBMIT, paymentRequest)
                    int_payment.putExtra("RC", rc_number)
                    int_payment.putExtra("RcDetails", rcdetails)
                    int_payment.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                    int_payment.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                    startActivity(int_payment)
                    finish()
                } catch (e: Exception) {
                    e.printStackTrace()
                }

            }

        }

        //New Payment Response Data
        viewModel.NewPaymentBeforeLiveData.observe(this) {
            pDialog.dismiss()
            if (it.apiMessage.statusCode == 200) {
                try {
                    val int_payment = Intent(this, VahanPayment::class.java)
                    int_payment.putExtra(
                        VContant.NEXGEN_INTENT_CODE,
                        intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                    )
                    int_payment.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    if (intent.getStringExtra(VContant.NEXGEN_INTENT_CODE).equals(
                            VContant.RCPARTICULAR_CODE.toString(),
                            true
                        ) || intent.getStringExtra(VContant.NEXGEN_INTENT_CODE)
                            .equals(VContant.HYPOTHECATION_CONTINUATION_CODE.toString(), true)
                    ) {

                    } else {
                        int_payment.putExtra("App_no", appl_no)
                    }
                    int_payment.putExtra("state_code", state_code)
                    int_payment.putExtra("rc_number", rc_no)
                    int_payment.putExtra("purpose_code", purpose_code)
                    int_payment.putExtra("URL", it.data.pgiUrl)
                    int_payment.putExtra(VContant.FINAL_SUBMIT, paymentRequest)
                    int_payment.putExtra("RC", rc_number)
                    int_payment.putExtra("RcDetails", rcdetails)
                    int_payment.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                    int_payment.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                    int_payment.putExtra("PaymentType", it.data.transType)
                    val finalEncData = when {
                        !it.data.encData.isNullOrEmpty() -> it.data.encData
                        !it.data.encryptedData.isNullOrEmpty() -> it.data.encryptedData
                        else -> ""
                    }
                    int_payment.putExtra("EncData", finalEncData)
                    startActivity(int_payment)
                    finish()
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }

        viewModel.PaymentBeforeLiveDataError.observe(this) {

            pDialog.dismiss()
            if (it.equals("Error")) {
                validate(
                    this,
                    getString(R.string.service_unavable_please_try)
                )

            } else {
                validate(this, it.toString())
            }

        }

    }

    override fun onResume() {
        super.onResume()


        viewModel.disLiveData_per.observe(this) {

            pDialog.dismiss()

            try {
                val dis_list: ArrayList<DistictModleItem> = it
                for (item in dis_list.indices) {

                    if (dis_list[item].dist_cd.toString()
                            .equals(confirm_details!!.c_district.toString(), true)
                    ) {

                        val new_address =
                            confirm_details!!.c_add1 + ", " + confirm_details!!.c_add2 + ", " + confirm_details!!.c_add3 + ", " + dis_list[item].descr + ", " +
                                    VContant.createStateList(rcdetails.rc_c_state.toString()) + ", " + confirm_details!!.c_pincode

                        val new_per_address =
                            confirm_details!!.p_add1 + ", " + confirm_details!!.p_add2 + ", " + confirm_details!!.p_add3 + ", " + dis_list[item].descr + ", " +
                                    VContant.createStateList(rcdetails.rc_c_state.toString()) + ", " + confirm_details!!.p_pincode

                        binding.currentAddress.text = new_address.toString()
                        binding.permenentAddress.text = new_per_address.toString()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                val new_address =
                    confirm_details!!.c_add1 + ", " + confirm_details!!.c_add2 + ", " + confirm_details!!.c_add3 + ", " + confirm_details!!.c_district + ", " +
                            confirm_details!!.c_state + ", " + confirm_details!!.c_pincode

                val new_per_address =
                    confirm_details!!.p_add1 + ", " + confirm_details!!.p_add2 + ", " + confirm_details!!.p_add3 + ", " + confirm_details!!.p_district + ", " +
                            confirm_details!!.p_state + ", " + confirm_details!!.p_pincode

                binding.currentAddress.text = new_address.toString()
                binding.permenentAddress.text = new_per_address.toString()
            }

        }

    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }


    fun validation_pop_up(context: Context, title: String) {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.mvvm_number_dialog)
        val body: TextView = dialog.findViewById(R.id.txt_dialog)
        body.text = title
        val yesBtn: TextView = dialog.findViewById(R.id.ok)
        yesBtn.setOnClickListener {
            dialog.dismiss()
            finish()
        }
        dialog.show()
    }

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()


        }
        d.show()
    }

    // exit the app alert pop -- >
    fun exitAppPopUp(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)

        val tv_title: TextView = d.findViewById(R.id.tv_title)

        val langSession = LanguageKeySession(context)
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))
        cancle.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_BTN_CANCEL,
            context.getString(R.string.cancel)
        )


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

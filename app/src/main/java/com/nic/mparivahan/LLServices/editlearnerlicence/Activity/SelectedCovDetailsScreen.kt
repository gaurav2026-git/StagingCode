package com.nic.mparivahan.LLServices.editlearnerlicence.Activity

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.LLServices.editlearnerlicence.ModalData.CovDetailsModal
import com.nic.mparivahan.LLServices.editlearnerlicence.ModalData.LLRefDetailsModal
import com.nic.mparivahan.LLServices.editlearnerlicence.ModalData.SelectedCovListModal
import com.nic.mparivahan.LLServices.editlearnerlicence.Repository.EditLLRepository
import com.nic.mparivahan.LLServices.editlearnerlicence.Repository.EditLearnerViewModal
import com.nic.mparivahan.LLServices.editlearnerlicence.Service.EditLearnerServices
import com.nic.mparivahan.LLServices.editlearnerlicence.Service.EditLlServiceFactory
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.EditApplSelectedCovDetailsBinding

class SelectedCovDetailsScreen: AppCompatActivity(), CompoundButton.OnCheckedChangeListener {

    private lateinit var binding: EditApplSelectedCovDetailsBinding
    private lateinit var pDialog: ProgressDialog
    private lateinit var session: LanguageKeySession
    private lateinit var editLearnerVM: EditLearnerViewModal
    private lateinit var service: EditLearnerServices
    private var covDetails: ArrayList<CovDetailsModal> = ArrayList()
    private var selectedCovList : ArrayList<SelectedCovListModal> = ArrayList()
    private var willingToDonate: Boolean = false
    private var licenseFromState: String = ""
    private var licenceFromRTO: String = ""
    private var jurisdiction: String = ""
    private var licenceFromRTOCode: String = ""
    private var applicationNo: String = ""
    private var reference: String = ""
    private var applDate: String = ""
    private var allowNewAddr: Boolean = false
    private var applCatg: String = ""
    private var bioId: String = ""
    private var allClassOfVehicles: String = ""
    private var llRefDetails: java.util.ArrayList<LLRefDetailsModal> = java.util.ArrayList()
    private var applicantFName : String = ""
    private var applicantMName : String = ""
    private var applicantLName : String = ""
    private var fullName: String = ""
    private var relationship : String = ""
    private var relationFName: String = ""
    private var relationMName: String = ""
    private var relationLName: String = ""
    private var gender : String = ""
    private var dob: String = ""
    private var placeOfBirth : String = ""
    private var countryCd: String = ""
    private var eduQualificationCd : String = ""
    private var bloodGroupCd: String = ""
    private var phoneNo : String = ""
    private var emailId: String = ""
    private var applicantMobileNo: String = ""
    private var emergencyContactNo: String = ""
    private var idMark1: String = ""
    private var idMark2: String = ""
    private var presHouseNo: String = ""
    private var presStreet: String = ""
    private var presLocation: String = ""
    private var presVillageOrTown: String = ""
    private var presSubDistrict : String = ""
    private var presDistrict : String = ""
    private var presState : String = ""
    private var presPincode : String = ""
    private var perHouseNo : String = ""
    private var perStreet : String = ""
    private var perLocation : String = ""
    private var permVillageOrTown : String = ""
    private var perSubDistrict : String = ""
    private var perDistrict : String = ""
    private var perState : String = ""
    private var perPinCode : String = ""
    private var permanentAdd : String = ""
    private var stayMonths : String = ""
    private var stayYears : String = ""
    private var presVillTown : Int = 0
    private var premVillTown : Int = 0

    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession: SarthiSession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = EditApplSelectedCovDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        service = EditLearnerServices.getInstance(this@SelectedCovDetailsScreen)
        LanguageChange.elCov(this, binding)

        langSession = LanguageKeySession(this@SelectedCovDetailsScreen)
        sarthiSession = SarthiSession(this@SelectedCovDetailsScreen)
        editLearnerVM = ViewModelProvider(
            this,
            EditLlServiceFactory(EditLLRepository(service))
        )[EditLearnerViewModal::class.java]
        getIntentData()
        initUI()

        editLearnerVM.finalSubmit.observe(this){

            pDialog.dismiss()
            try {

                if(it.status_code == "00"){
                    pop_up_msg(session.getPrefsData(LanguageConstants.EDIT_LL_SUBMITTED_MSG, "Edit Application request is submitted successfully"))
                }else{
                    pop_up_msg(
                        session.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            "Something went wrong, Try after some time"
                        )
                    )
                }

            }catch (err: java.lang.Exception){
                err.printStackTrace()
                if (pDialog.isShowing)
                    pDialog.dismiss()
            }
        }
    }

    private fun getIntentData() {
        willingToDonate = intent.getBooleanExtra("willingToDonate", false)
        covDetails = intent.getParcelableArrayListExtra("covDetails")!!
        selectedCovList = intent.getParcelableArrayListExtra("selectedCovDetails")!!
        licenseFromState = intent.getStringExtra("licenseFromState")!!
        licenceFromRTO = intent.getStringExtra("licenceFromRTO")!!
        jurisdiction = intent.getStringExtra("jurisdiction")!!
        licenceFromRTOCode = intent.getStringExtra("licenceFromRTOCode")!!
        applicationNo = intent.getStringExtra("applicationNo")!!
        reference = intent.getStringExtra("reference")!!
        applDate = intent.getStringExtra("applDate")!!
        allowNewAddr = intent.getBooleanExtra("allowNewAddr", false)
        applCatg = intent.getStringExtra("applCatg")!!
        bioId = intent.getStringExtra("bioId")!!
        allClassOfVehicles = intent.getStringExtra("allClassOfVehicles")!!
        llRefDetails = intent.getParcelableArrayListExtra("llRefDetails")!!
        applicantFName = intent.getStringExtra("applicantFName")!!
        applicantMName = intent.getStringExtra("applicantMName")!!
        applicantLName = intent.getStringExtra("applicantLName")!!
        fullName = intent.getStringExtra("fullName")!!
        relationship = intent.getStringExtra("relationship")!!
        relationFName = intent.getStringExtra("relationFName")!!
        relationMName = intent.getStringExtra("relationMName")!!
        relationLName = intent.getStringExtra("relationLName")!!
        gender = intent.getStringExtra("gender")!!
        dob = intent.getStringExtra("dob")!!
        placeOfBirth = intent.getStringExtra("placeOfBirth")!!
        countryCd = intent.getStringExtra("country")!!
        eduQualificationCd = intent.getStringExtra("educationQualification")!!
        bloodGroupCd = intent.getStringExtra("bloodGroup")!!
        phoneNo = intent.getStringExtra("mobileNo")!!
        emailId = intent.getStringExtra("emailId")!!
        applicantMobileNo = intent.getStringExtra("applicantMobileNo")!!
        emergencyContactNo = intent.getStringExtra("emergencyContactNo")!!
        idMark1 = intent.getStringExtra("identificationMark1")!!
        idMark2 = intent.getStringExtra("identificationMark2")!!
        presHouseNo = intent.getStringExtra("presHouseNo")!!
        presStreet = intent.getStringExtra("presStreet")!!
        presLocation = intent.getStringExtra("presLocation")!!
        presVillageOrTown = intent.getStringExtra("presVillageOrTown")!!
        presSubDistrict = intent.getStringExtra("presSubDistrict")!!
        Log.e("Pre Sub Dist", presSubDistrict)
        presDistrict = intent.getStringExtra("presDistrict")!!
        presVillTown = intent.getIntExtra("presVillTown", 0)
        presState = intent.getStringExtra("presState")!!
        presPincode = intent.getStringExtra("presPincode")!!
        perHouseNo = intent.getStringExtra("perHouseNo")!!
        perStreet = intent.getStringExtra("perStreet")!!
        perLocation = intent.getStringExtra("perLocation")!!
        permVillageOrTown = intent.getStringExtra("permVillageOrTown")!!
        perSubDistrict = intent.getStringExtra("perSubDistrict")!!
        perDistrict = intent.getStringExtra("perDistrict")!!
        perState = intent.getStringExtra("perState")!!
        perPinCode = intent.getStringExtra("perPinCode")!!
        //permanentAdd = intent.getStringExtra("permanentAdd")!!
        stayMonths = intent.getStringExtra("stayMonths")!!
        stayYears = intent.getStringExtra("stayYears")!!
        premVillTown = intent.getIntExtra("premVillTown", 0)
        setData()

        if (!willingToDonate){
            binding.notWillingToDonate.isChecked = true
            binding.willingToDonate.isChecked = false
        }else {
            binding.notWillingToDonate.isChecked = false
            binding.willingToDonate.isChecked = true
        }
    }

    private fun setData() {
        for (i in covDetails.indices) {
            val linearLayout = LinearLayout(this@SelectedCovDetailsScreen)
            linearLayout.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            linearLayout.orientation = LinearLayout.VERTICAL
            val textView = TextView(this)
            textView.setPadding(16, 5, 16, 5)
            textView.setTextColor(getColor(R.color.black))
            textView.textSize = 16F
            textView.id = covDetails[i].covCode
            textView.text = covDetails[i].cov
            linearLayout.addView(textView)
            binding.covListLl.addView(linearLayout)
        }

        for (j in selectedCovList.indices) {
            val linearLayout = LinearLayout(this@SelectedCovDetailsScreen)
            linearLayout.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            linearLayout.orientation = LinearLayout.VERTICAL
            val checkBox = CheckBox(this)
            checkBox.id = selectedCovList[j].selectedCovCode
            checkBox.text = selectedCovList[j].selectedcov
            checkBox.isChecked = true
            checkBox.isEnabled = selectedCovList.size != 1
            if (selectedCovList.size == 1){
                checkBox.setOnCheckedChangeListener(null)
            }else {
                checkBox.setOnCheckedChangeListener(this)
            }
            linearLayout.addView(checkBox)
            binding.selectedVehicleClassLl.addView(linearLayout)
        }
    }

    private fun initUI() {
        session = LanguageKeySession(this@SelectedCovDetailsScreen)
        pDialog = ProgressDialog(this@SelectedCovDetailsScreen)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        binding.mHeader.backIcon.setOnClickListener {
            finish()
        }
        binding.mHeader.serviceLabel.text = sarthiSession.getName()

        binding.infoIv.setOnClickListener {
            showVehicleInfo()
        }

        binding.nextTv.setOnClickListener {
            if (binding.selfDeclartionCb.isChecked) {
                callSubmitApi()
            }else {
                Toast.makeText(this@SelectedCovDetailsScreen, "Please select term & Condition", Toast.LENGTH_SHORT).show()
            }
        }

        binding.willToDonateRg.setOnCheckedChangeListener { _, checkedId ->
            val willToDonateRb: RadioButton = findViewById(checkedId)
            if (willToDonateRb.text == "Yes") {
                willingToDonate = true
            } else if (willToDonateRb.text == "No") {
                willingToDonate = false
            }
        }

        binding.cancelTv.setOnClickListener {
            val intent = Intent(this@SelectedCovDetailsScreen, EditLearnerAppScreen::class.java)
            startActivity(intent)
            finish()
        }

    }

    private fun callSubmitApi() {
        try {
            pDialog.show()
            if (llRefDetails.size > 0) {
                editLearnerVM.finalSubmit(
                    licenseFromState,
                    licenceFromRTOCode,
                    jurisdiction,
                    applicantFName,
                    applicantMName,
                    applicantLName,
                    fullName,
                    relationship,
                    relationFName,
                    relationMName,
                    relationLName,
                    "",
                    gender,
                    dob,
                    placeOfBirth,
                    countryCd,
                    eduQualificationCd,
                    bloodGroupCd,
                    phoneNo,
                    applicantMobileNo,
                    emailId,
                    emergencyContactNo,
                    idMark1,
                    idMark2,
                    applicationNo,
                    presState,
                    presDistrict,
                    presSubDistrict,
                    presVillTown.toString(),
                    presVillageOrTown,
                    presHouseNo,
                    presStreet,
                    presLocation,
                    presPincode,
                    perState,
                    perDistrict,
                    perSubDistrict,
                    premVillTown.toString(),
                    permVillageOrTown,
                    perHouseNo,
                    perStreet,
                    perLocation,
                    perPinCode,
                    stayYears,
                    stayMonths,
                    reference,
                    "",
                    llRefDetails[0].llValidUpto,
                    llRefDetails[0].llRefRTOCode,
                    bioId,
                    allClassOfVehicles,
                    "",
                    selectedCovList,
                    willingToDonate.toString(),
                    allowNewAddr.toString(),
                    applCatg,
                    applDate,
                    llRefDetails[0].llLicenceNo
                )
            }else {
                editLearnerVM.finalSubmit(
                    licenseFromState,
                    licenceFromRTOCode,
                    jurisdiction,
                    applicantFName,
                    applicantMName,
                    applicantLName,
                    fullName,
                    relationship,
                    relationFName,
                    relationMName,
                    relationLName,
                    "",
                    gender,
                    dob,
                    placeOfBirth,
                    countryCd,
                    eduQualificationCd,
                    bloodGroupCd,
                    phoneNo,
                    applicantMobileNo,
                    emailId,
                    emergencyContactNo,
                    idMark1,
                    idMark2,
                    applicationNo,
                    presState,
                    presDistrict,
                    presSubDistrict,
                    presVillTown.toString(),
                    presVillageOrTown,
                    presHouseNo,
                    presStreet,
                    presLocation,
                    presPincode,
                    perState,
                    perDistrict,
                    perSubDistrict,
                    premVillTown.toString(),
                    permVillageOrTown,
                    perHouseNo,
                    perStreet,
                    perLocation,
                    perPinCode,
                    stayYears,
                    stayMonths,
                    reference,
                    "",
                    "",
                    "",
                    bioId,
                    allClassOfVehicles,
                    "",
                    selectedCovList,
                    willingToDonate.toString(),
                    allowNewAddr.toString(),
                    applCatg,
                    applDate,
                    ""
                )
            }
        }catch (err: Exception){
            err.printStackTrace()
        }
    }

    private fun showVehicleInfo() {
        try {
            val dialog = Dialog(this@SelectedCovDetailsScreen)
            dialog.setContentView(R.layout.dialog_show_vehicle_info)
            dialog.setCancelable(true)
            dialog.setCanceledOnTouchOutside(true)
            val txtVehicleExplanation : TextView = dialog.findViewById(R.id.txtVehicleExplanation)
            txtVehicleExplanation.text = langSession.getPrefsData(LanguageConstants.ll_info_explanation, getString(R.string.vehicle_explaination))
            val txtVehicleExplanation1 : TextView = dialog.findViewById(R.id.txtVehicleExplanation1)
            txtVehicleExplanation1.text = langSession.getPrefsData(LanguageConstants.ll_info_non_transport, getString(R.string.non_transport_explaination))
            val txtVehicleExplanation2 : TextView = dialog.findViewById(R.id.txtVehicleExplanation2)
            txtVehicleExplanation2.text = langSession.getPrefsData(LanguageConstants.ll_info_transport, getString(R.string.transport_explaination))
            val txtVehicleExplanation3 : TextView = dialog.findViewById(R.id.txtVehicleExplanation3)
            txtVehicleExplanation3.text = langSession.getPrefsData(LanguageConstants.ll_info_light_motor, getString(R.string.light_vehicle_explaination))
            val txtVehicleExplanation4 : TextView = dialog.findViewById(R.id.txtVehicleExplanation4)
            txtVehicleExplanation4.text = langSession.getPrefsData(LanguageConstants.ll_info_medium_motor, getString(R.string.medium_vehicle_explaination))
            val txtVehicleExplanation5 : TextView = dialog.findViewById(R.id.txtVehicleExplanation5)
            txtVehicleExplanation5.text = langSession.getPrefsData(LanguageConstants.ll_info_heavy_motor, getString(R.string.heavy_vehicle_explaination))

            val closeIv: ImageView = dialog.findViewById(R.id.closeIv)
            closeIv.setOnClickListener {
                dialog.dismiss()
            }
            dialog.show()
            dialog.window!!.setLayout(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
        }catch (e: Exception){
            e.printStackTrace()
        }
    }

    override fun onCheckedChanged(buttonView: CompoundButton?, isChecked: Boolean) {
        if (!isChecked && selectedCovList.size > 1){
            showDiSelectAlertPopup(buttonView!!.id, buttonView.text.toString(), buttonView)
        }
    }

    @SuppressLint("SetTextI18n")
    private fun showDiSelectAlertPopup(id: Int, text: String, buttonView: CompoundButton) {
        try {
            val dialog = Dialog(this@SelectedCovDetailsScreen)
            dialog.setContentView(R.layout.dialog_alert_unselect_vehicle_class)
            dialog.setCancelable(true)
            dialog.setCanceledOnTouchOutside(true)
            val tv_title = dialog.findViewById(R.id.tv_title) as MyTextView
            val confirmTv = dialog.findViewById(R.id.confirmTv) as MyTextView
            confirmTv.text = langSession.getPrefsData(LanguageConstants.BUTTON_PROCEED, getString(R.string.proceed))
            val cancelTv = dialog.findViewById(R.id.cancelTv) as MyTextView
            cancelTv.text = langSession.getPrefsData(LanguageConstants.BUTTON_CANCEL, getString(R.string.cancel))
            val msgTv = dialog.findViewById(R.id.msgTv) as MyTextView
            if (selectedCovList.size >1) {
                msgTv.text = langSession.getPrefsData(LanguageConstants.sure_to_deselect, "Are you sure you want to deselect the vehicle class?")
                confirmTv.visibility = View.VISIBLE
            }else {
                msgTv.text = langSession.getPrefsData(LanguageConstants.cant_deselect_all_vehicle, "You can't deselect all vehicle class.")
                confirmTv.visibility = View.GONE
            }
            cancelTv.setOnClickListener {
                dialog.dismiss()
            }
            confirmTv.setOnClickListener {
                dialog.dismiss()
                handleConfirmClick(id, text, buttonView)
            }
            tv_title.text =
                session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")

            dialog.show()
            dialog.window!!.setLayout(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
        }catch (e: Exception){
            e.printStackTrace()
        }
    }

    private fun handleConfirmClick(id: Int, text: String, buttonView: CompoundButton) {
        for (i in covDetails.indices){
            if (covDetails[i].covCode == id){
                covDetails.removeAt(i)
            }
        }

        if (selectedCovList.size > 1) {
            for (j in selectedCovList.indices) {
                if (selectedCovList[j].selectedCovCode == id) {
                    selectedCovList.removeAt(j)
                    val addedModal = CovDetailsModal(id, text)
                    covDetails.add(addedModal)
                    break
                }
            }
        }
        binding.selectedVehicleClassLl.removeAllViews()
        binding.covListLl.removeAllViews()
        setData()
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.setCanceledOnTouchOutside(false)
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )

        ok_button.setOnClickListener {
            d.dismiss()
            val intent = Intent(this, DashBoard::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()

        }

        d.show()
    }

}
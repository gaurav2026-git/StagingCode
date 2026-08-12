package com.nic.mparivahan.NewDlScreen.Activity

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.NewDlScreen.DlAcknow.DlApplicationScreen
import com.nic.mparivahan.NewDlScreen.Modal.*
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityDlCovBinding
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.NewDlRepository
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.NewDlViewModal
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service.NewDLService
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service.NewDlFactory
import com.nic.mparivahan.dlservices.utilities.Utility
import java.lang.reflect.Type
import java.util.*
import kotlin.collections.ArrayList

class NewCovActivity : AppCompatActivity(), CompoundButton.OnCheckedChangeListener {

    private lateinit var binding: ActivityDlCovBinding
    private var llDetails: ArrayList<LLDetailsResultModal> = ArrayList()
    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession: SarthiSession
    private var selectedServiceClass: ArrayList<CheckCovs> = ArrayList()
    private var selectedServiceId: ArrayList<Int> = ArrayList()
    lateinit var pDialog: ProgressDialog
    private lateinit var viewModal: NewDlViewModal
    private lateinit var service: NewDLService
    private var addedDSchoolData: ArrayList<DrivingSchoolDetRequestModal> = ArrayList()
    private var selectedOrganValue = "Y"
    private var llNo: String = ""
    private var dob: String = ""
    private var selectedCovClassName: java.util.ArrayList<String> = ArrayList()
    private lateinit var pref: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDlCovBinding.inflate(layoutInflater)
        setContentView(binding.root)
        LanguageChange.dlNewCov(this, binding)
        pref = getSharedPreferences(MultiServiceConstants.AddVehicleClass, MODE_PRIVATE)
        getIntentData()
        initUI()

        viewModal.submitDlResponse.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()
                if (it.statusDesc == "success") {
                    Toast.makeText(this@NewCovActivity, it.msg, Toast.LENGTH_SHORT).show()
                    val intent = Intent(this@NewCovActivity, DlApplicationScreen::class.java)
                    intent.putExtra(MultiServiceConstants.appNumber, it.submittedDlDetails!![0].applNo)
                    intent.putExtra(MultiServiceConstants.dobValue, it.submittedDlDetails[0].dob)
                    intent.putExtra(MultiServiceConstants.dlValue, llNo)
                    intent.putParcelableArrayListExtra(MultiServiceConstants.LLDetails, llDetails)
                    startActivity(intent)
                    finish()
                } else if (it.statusDesc.equals(MultiServiceConstants.failure, true)) {
                    if (Utility.isNotNullEmpty(it.submittedDlDetails!![0].idMarkError)) {
                        Toast.makeText(
                            this@NewCovActivity,
                            it.submittedDlDetails[0].idMarkError,
                            Toast.LENGTH_SHORT
                        ).show()
                    } else if (Utility.isNotNullEmpty(it.submittedDlDetails[0].bloodGroupError)) {
                        Toast.makeText(
                            this@NewCovActivity,
                            it.submittedDlDetails[0].bloodGroupError,
                            Toast.LENGTH_SHORT
                        ).show()
                    }else if (Utility.isNotNullEmpty(it.submittedDlDetails[0].fullNameError)) {
                        Toast.makeText(
                            this@NewCovActivity,
                            it.submittedDlDetails[0].fullNameError,
                            Toast.LENGTH_SHORT
                        ).show()
                    }else if (Utility.isNotNullEmpty(it.submittedDlDetails[0].mobileNumberError)) {
                        Toast.makeText(
                            this@NewCovActivity,
                            it.submittedDlDetails[0].mobileNumberError,
                            Toast.LENGTH_SHORT
                        ).show()
                    }else{
                        Toast.makeText(
                            this@NewCovActivity,
                            it.statusDesc.toString(),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            } catch (e: java.lang.Exception) {
                e.printStackTrace()
                if (pDialog.isShowing){
                    pDialog.dismiss()
                    Toast.makeText(
                        this@NewCovActivity,
                        langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            MultiServiceConstants.went_wrong
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        viewModal.errorM.observe(this) {
            if (pDialog.isShowing){
                pDialog.dismiss()
                Toast.makeText(
                    this@NewCovActivity,
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        MultiServiceConstants.went_wrong
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }


    private fun getIntentData() {
        if (intent.hasExtra(MultiServiceConstants.LLDetails))
            llDetails = intent.getParcelableArrayListExtra(MultiServiceConstants.LLDetails)!!

        if (intent.hasExtra(MultiServiceConstants.llNo))
            llNo = intent.getStringExtra(MultiServiceConstants.llNo)!!

        if (intent.hasExtra(MultiServiceConstants.dob))
            dob = intent.getStringExtra(MultiServiceConstants.dob)!!
        if (llDetails.size > 0) {
            setData(llDetails)
        }
    }

    @SuppressLint("SetTextI18n")
    private fun setData(llDetails: java.util.ArrayList<LLDetailsResultModal>) {
        if (Utility.isNotNullEmpty(llDetails[0].llFromRTO1[0].rtoName))
            binding.rtoEt.setText(llDetails[0].llFromRTO1[0].rtoName)
        else
            binding.rtoEt.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].llFromState1[0].llFromState1Name))
            binding.stateEt.setText(llDetails[0].llFromState1[0].llFromState1Name)
        else
            binding.stateEt.setText(MultiServiceConstants.NA)

        if (llDetails[0].checkCovs.size > 0) {
            for (i in llDetails[0].checkCovs.indices) {
                val linearLayout = LinearLayout(this@NewCovActivity)
                linearLayout.layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                linearLayout.orientation = LinearLayout.VERTICAL
                val checkBox = CheckBox(this)
                checkBox.setOnCheckedChangeListener(this)
                checkBox.id = llDetails[0].checkCovs[i].covCode!!.toInt()
                checkBox.text = llDetails[0].checkCovs[i].covAbbrDesc
                linearLayout.addView(checkBox)
                binding.selectLearnerClassLl.addView(linearLayout)
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        sarthiSession = SarthiSession(this@NewCovActivity)
        langSession = LanguageKeySession(this@NewCovActivity)
        pDialog = ProgressDialog(this@NewCovActivity)
        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )

        pDialog.setCancelable(true)
        pDialog.setCanceledOnTouchOutside(true)
        binding.mHeader.serviceLabel.text = sarthiSession.getName()
        service = NewDLService.getOtpInstance(this@NewCovActivity)

        viewModal = ViewModelProvider(
            this,
            NewDlFactory(NewDlRepository(service))
        )[NewDlViewModal::class.java]


        binding.applicantTrainedFromDSchoolRl.setOnClickListener {
            val intent = Intent(this@NewCovActivity, AddDrivingSchoolActivity::class.java)
            intent.putParcelableArrayListExtra(MultiServiceConstants.LLDetails, llDetails)
            intent.putParcelableArrayListExtra(MultiServiceConstants.addedCov, addedDSchoolData)
            startActivity(intent)
        }

        binding.willToDonateRg.setOnCheckedChangeListener { _, checkedId ->
            val willToDonateRb: RadioButton = findViewById(checkedId)
            if (willToDonateRb.id == R.id.willingToDonate) {
                selectedOrganValue = MultiServiceConstants.Y
            } else if (willToDonateRb.id == R.id.not_willing_to_donate) {
                selectedOrganValue = MultiServiceConstants.N
            }
        }

        binding.infoIv.setOnClickListener {
            showVehicleInfo()
        }

        binding.mHeader.backIcon.setOnClickListener {
            onBackPressed()
        }

        binding.cancelTv.setOnClickListener {
            val intent = Intent(this@NewCovActivity, LLNoCheckActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.nextTv.setOnClickListener {
            if (selectedServiceClass.size == 0) {
                Toast.makeText(
                    this@NewCovActivity,
                    langSession.getPrefsData(
                        LanguageConstants.select_one_vehicle_class,
                        getString(R.string.please_select_vehicle_class)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (!binding.selfDeclartionCb.isChecked) {
                Toast.makeText(
                    this@NewCovActivity,
                    langSession.getPrefsData(LanguageConstants.PLZ_ACCEPT_TERM_CONDITIONS,
                    getString(R.string.pls_enter_term_conditions)),
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                callSubmitApi()
            }
        }

    }

    private fun callSubmitApi() {
        try {
            pDialog.show()
            val connectionsJSONString =
                pref.getString(MultiServiceConstants.addedDSchoolDetails, null)
            if (Utility.isNotNullEmpty(connectionsJSONString)) {
                val type: Type = object : TypeToken<List<DrivingSchoolDetRequestModal?>?>() {}.type
                addedDSchoolData = Gson().fromJson(connectionsJSONString, type)
            }
            val covStringValue = selectedCovClassName.joinToString(",")
            //Log.e("Cov String", covStringValue)
            val drivingSchoolReqModal: java.util.ArrayList<DrivingClassRequestModal> = ArrayList()
            for (i in addedDSchoolData.indices) {
                val data = DrivingClassRequestModal(
                    addedDSchoolData[i].enrollDate,
                    addedDSchoolData[i].covcd,
                    addedDSchoolData[i].trainTo,
                    addedDSchoolData[i].certDate,
                    addedDSchoolData[i].certNo,
                    addedDSchoolData[i].enrollNo,
                    addedDSchoolData[i].dschoolCode,
                    addedDSchoolData[i].trainFrom
                )
                drivingSchoolReqModal.add(data)
            }

            //Log.e("Added Data", drivingSchoolReqModal.toString())

            viewModal.submitDlRequest(
                llNo,
                dob,
                llDetails[0].llFromRTO1[0].rtoCode,
                llDetails[0].llFromState1[0].llFromState1Code,
                "",
                "",
                "0",
                llDetails[0].fname,
                llDetails[0].mname,
                llDetails[0].lname,
                llDetails[0].relationType[0].relationCode,
                llDetails[0].swdfName,
                llDetails[0].swdmName,
                llDetails[0].swdlName,
                llDetails[0].aadhaarNumber,
                llDetails[0].newFullName,
                llDetails[0].gender[0].genderCode.toString(),
                llDetails[0].dateOfBirth,
                "",
                llDetails[0].placeOfBirth,
                llDetails[0].countryOfBirth[0].countryOfBirthCode,
                llDetails[0].eduQual[0].qualCode,
                llDetails[0].bloodGroup[0].bloodGroupCode,
                llDetails[0].email,
                llDetails[0].mobileNumber,
                llDetails[0].alternatemobileNumber,
                llDetails[0].idMarks1,
                llDetails[0].idMarks2,
                llDetails[0].llFromState1[0].llFromState1Code,
                llDetails[0].llFromRTO1[0].rtoCode,
                llDetails[0].presState[0].presStateCode,
                llDetails[0].presDistrict[0].presDistCode,
                llDetails[0].presSubDistrict[0].presSubDistCode,
                llDetails[0].presPinCode,
                llDetails[0].presHouseNo,
                llDetails[0].PresVillageOrTown,
                llDetails[0].presStreet,
                llDetails[0].presCity[0].presVillCode,
                llDetails[0].presLocation,
                llDetails[0].presSameAsPerm,
                llDetails[0].permState[0].permStateCode,
                llDetails[0].permDistrict[0].permDistCode,
                llDetails[0].permSubDistrict[0].permSubDistCode,
                llDetails[0].permPinCode,
                llDetails[0].permHouseNo,
                llDetails[0].permVillageOrTown,
                llDetails[0].permStreet,
                llDetails[0].permCity[0].permVillCode,
                llDetails[0].permLocation,
                llDetails[0].presStayMonths,
                llDetails[0].presStayYears,
                llDetails[0].age,
                llDetails[0].onlyEditAddressLL!!,
                llDetails[0].editAddressLL!!,
                covStringValue,
                drivingSchoolReqModal
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun showVehicleInfo() {
        try {
            val dialog = Dialog(this@NewCovActivity)
            dialog.setContentView(R.layout.dialog_show_vehicle_info)
            dialog.setCancelable(true)
            dialog.setCanceledOnTouchOutside(true)
            val closeIv: ImageView = dialog.findViewById(R.id.closeIv)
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

            closeIv.setOnClickListener {
                dialog.dismiss()
            }
            dialog.show()
            dialog.window!!.setLayout(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onCheckedChanged(buttonView: CompoundButton?, isChecked: Boolean) {
        if (selectedServiceId.contains(buttonView!!.id)) {
            selectedServiceId.remove(buttonView.id)
            val dataObject =
                CheckCovs(buttonView.id.toString(), buttonView.text.toString())
            selectedServiceClass.remove(dataObject)
        } else {
            selectedServiceId.add(buttonView.id)
            val dataObject =
                CheckCovs(buttonView.id.toString(), buttonView.text.toString())
            selectedServiceClass.add(dataObject)
        }

        if (selectedServiceClass.size > 0) {
            binding.selectedVehicleClassTv.visibility = View.VISIBLE
            binding.selectedVehicleClassLl.visibility = View.VISIBLE
            setSelectedData()
        } else {
            binding.selectedVehicleClassLl.visibility = View.GONE
            binding.selectedVehicleClassTv.visibility = View.GONE
        }
    }


    private fun setSelectedData() {
        binding.selectedVehicleClassLl.removeAllViews()
        selectedCovClassName = ArrayList()
        for (i in selectedServiceClass.indices) {
            selectedCovClassName.add(selectedServiceClass[i].covAbbrDesc!!)
            val linearLayout = LinearLayout(this@NewCovActivity)
            linearLayout.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            linearLayout.orientation = LinearLayout.VERTICAL
            val textView = TextView(this)
            textView.setPadding(16, 5, 16, 5)
            textView.setTextColor(getColor(R.color.black))
            textView.textSize = 16F
            textView.id = selectedServiceClass[i].covCode!!.toInt()
            textView.text = selectedServiceClass[i].covAbbrDesc
            linearLayout.addView(textView)
            binding.selectedVehicleClassLl.addView(linearLayout)
        }
    }
}
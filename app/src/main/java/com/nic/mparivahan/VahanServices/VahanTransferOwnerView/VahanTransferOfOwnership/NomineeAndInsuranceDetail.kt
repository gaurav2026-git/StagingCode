package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership

import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.format.DateFormat
import android.util.Log
import android.view.View
import android.view.View.GONE
import android.view.View.VISIBLE
import android.widget.AdapterView
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.to_nominee_and_insurance_detail
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.TransferOwnershipDto
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOAdapter.RelationWithNomineeAdapter
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonRepository.TOCommonRepository
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonRepository.TOCommonViewFactory
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonService.TOCommonService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonViewModel.TOCommonViewModel
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftModel.ToSavetoDraftModelX
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftRepository.FactoryTOService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftRepository.TOSaveToDraftRepository
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftRepository.TOSaveToDraftService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftViewModel.TOSaveToDraftViewModel
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOStorage.TransferOwnershipSharedPrefernces
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.ToCommonModel2.Relation
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.ActivityNomineeAndInsuranceDetailBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import java.text.SimpleDateFormat
import java.util.*

class NomineeAndInsuranceDetail : AppCompatActivity() {
    lateinit var binding:ActivityNomineeAndInsuranceDetailBinding
    lateinit var toSaveToDraftViewModel: TOSaveToDraftViewModel
    lateinit var tosavetodraftService: TOSaveToDraftService
    var cal = Calendar.getInstance()
    public lateinit var formated_date:String
    lateinit var viewModel: TOCommonViewModel
    lateinit var retrofitService : TOCommonService
    lateinit var pDialog: ProgressDialog
    lateinit var relationWithNomineeGet:String
    lateinit var languageSession: LanguageKeySession
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    lateinit var rcdetails: NrvDetails
    var isFaceless: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityNomineeAndInsuranceDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        languageSession = LanguageKeySession(this)
        to_nominee_and_insurance_detail(this,binding)

        retrofitService = TOCommonService.getInstance(this)
        tosavetodraftService = TOSaveToDraftService.getInstance(this)
        off_code = intent.getStringExtra("off_code").toString()
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS,false)

        binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
            LanguageConstants.LABEL_TRANSFER_OWNERSHIP,
            "Transfer of Ownership"
        )
        binding.vehicleNumberTv.text = languageSession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        )+" "+rcdetails.rc_regn_no

        binding.vehicleView.text = languageSession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        binding.vehicleView.setPaintFlags(binding.vehicleView.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)
        binding.vehicleView.setOnClickListener(View.OnClickListener {
            var intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rcdetails.rc_regn_no)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        })

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel = ViewModelProvider(this, TOCommonViewFactory(TOCommonRepository(retrofitService))).get(TOCommonViewModel::class.java)
        toSaveToDraftViewModel = ViewModelProvider(this, FactoryTOService(TOSaveToDraftRepository(tosavetodraftService))).get(TOSaveToDraftViewModel::class.java)
        try
        {
            pDialog.show()
            viewModel.getCommonData()
            showInsuranceDetails(binding,rcdetails)
        }
        catch (e: Exception)
        {

        }

        binding.topHolder.mvvmBack.setOnClickListener(View.OnClickListener {

            finish()
        })
        viewModel.commonLiveDataSuccess.observe(this) {
            pDialog.dismiss()
            try {
                var relationNomineeList: ArrayList<Relation> = it.data.relation
                relationNomineeList.add(0, Relation(0,"Select Relation With Nominee"))
                val adapter = RelationWithNomineeAdapter(this, relationNomineeList)
                binding.relationWithNominee.adapter = adapter

            }
            catch (e:Exception)
            {
                e.printStackTrace()
            }


        }

        viewModel.commonLiveDataFailure.observe(this) {
            pDialog.dismiss()
        }

        binding.addNomineeYes.setOnCheckedChangeListener { buttonView, isChecked ->
            if(isChecked)
            {
                binding.addNomineeNo.isChecked=false
                binding.addNomineeYes.isChecked=true
                binding.nominneLinear.visibility= VISIBLE
            }
        }
        binding.addNomineeNo.setOnCheckedChangeListener { buttonView, isChecked ->
            if(isChecked)
            {
                binding.addNomineeNo.isChecked=true
                binding.addNomineeYes.isChecked=false
                binding.nominneLinear.visibility= GONE
            }
        }

        binding.relationWithNominee.onItemSelectedListener=object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                relationWithNomineeGet= parent?.getItemAtPosition(position).toString()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }

        }
        binding.submitForm.setOnClickListener {

            if (binding.nomineeName.text.length<2 && binding.addNomineeYes.isChecked){

                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.TO_VALIDATION_NOMINEENAME, this.getString(
                        R.string.to_validation_nomineeName
                    )
                ), Toast.LENGTH_SHORT).show()
            }
            else if(binding.relationWithNominee.selectedItemPosition==0 && binding.addNomineeYes.isChecked){

                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.TO_VALIDATION_NOMINEERELATION, this.getString(
                        R.string.to_validation_nomineeRelation
                    )
                ), Toast.LENGTH_SHORT).show()
            }
            else if(binding.nomineeDateOfBirth.text.length<2 && binding.addNomineeYes.isChecked){

                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.TO_VALIDATION_NOMINEEDOB, this.getString(
                        R.string.to_validation_nomineeDOB
                    )
                ), Toast.LENGTH_SHORT).show()
            }

            else
            {
                pDialog.show()
                var sharedData=TransferOwnershipSharedPrefernces(this).fetch_transfer_of_ownership()
                var officeCode=TransferOwnershipSharedPrefernces(this).returnRcANdChasis()
                var toSavetoDraftModel: ToSavetoDraftModelX? = null

                if(isNumeric(sharedData.permanentDistrict))
                {
                    toSavetoDraftModel=
                        ToSavetoDraftModelX(
                        "",
                        sharedData.authMode,
                        sharedData.chassisNo,
                        sharedData.currentAddress1,
                        sharedData.currentAddress2,
                        sharedData.currentAddress3,
                        sharedData.currentDistrict,
                        sharedData.currentPinCode,
                        sharedData.currentState,
                        sharedData.emailId,
                        sharedData.fatherName,
                        "",
                        true,
                        "",

                        officeCode!!.toInt(),
                        "",
                        sharedData.ownerCategory,
                        0,
                        "",
                        sharedData.ownerName,
                        sharedData.ownerSerial,
                        sharedData.panNo,
                        sharedData.permanentAddress1,
                        sharedData.permanentAddress2,
                        sharedData.permanentAddress3,
                        sharedData.permanentDistrict,
                        sharedData.permanentPinCode,
                        sharedData.permanentState,
                        sharedData.purposeCode,
                        sharedData.reason,
                        sharedData.regnNo,
                        sharedData.saleAmmount,
                        sharedData.saleDate,
                        "",
                        sharedData.stateCode,
                        "", sharedData.Mobile_no
                    )
                }
                else
                {

                    toSavetoDraftModel=ToSavetoDraftModelX(
                        "",
                        sharedData.authMode,
                        sharedData.chassisNo,
                        sharedData.currentAddress1,
                        sharedData.currentAddress2,
                        sharedData.currentAddress3,
                        sharedData.currentDistrict,
                        sharedData.currentPinCode,
                        sharedData.currentState,
                        sharedData.emailId,
                        sharedData.fatherName,
                        "",
                        true,
                        "",

                        officeCode!!.toInt(),
                        "",
                        sharedData.ownerCategory,
                        0,
                        "",
                        sharedData.ownerName,
                        sharedData.ownerSerial,
                        sharedData.panNo,
                        sharedData.permanentAddress1,
                        sharedData.permanentAddress2,
                        sharedData.permanentAddress3,
                        null,
                        sharedData.permanentPinCode,
                        sharedData.permanentState,
                        sharedData.purposeCode,
                        sharedData.reason,
                        sharedData.regnNo,
                        sharedData.saleAmmount,
                        sharedData.saleDate,
                        "",
                        sharedData.stateCode,
                        "",
                        sharedData.Mobile_no
                    )


                }

                toSaveToDraftViewModel.toSaveToDraft(toSavetoDraftModel)

            }

        }

        toSaveToDraftViewModel.toSavetoDraftSuccess.observe(this){
            pDialog.dismiss()
            if (it.apiMessage.statusCode==201)
            {
                var intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.TRANFER_OF_OWNERSHIP_CODE)
                intent.putExtra(VContant.TRANFER_OF_OWNERSHIP_CODE, it.data)
                intent.putExtra(VContant.APP_NO, it.data.applNo)
                intent.putExtra("state_code", rcdetails?.state_cd)
                intent.putExtra("rc_number", rcdetails?.rc_regn_no)
                intent.putExtra(VContant.PURPOSE_CODE, VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE)
                intent.putExtra("off_code", off_code)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra("RC", rcdetails?.rc_regn_no)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finishAffinity()
            }
            else
            {
                validate(this,it.apiMessage.developerMessage)
            }
        }

        binding.previousPage.setOnClickListener {
            onBackPressed()
        }
        val dateSetListenerNominee =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                val myFormat = "dd-MM-yyyy"
                val sdf = SimpleDateFormat(myFormat, Locale.US)

                val day = DateFormat.format("dd", cal.getTime()) as String
                val month = DateFormat.format("MM", cal.getTime()) as String
                val year = DateFormat.format("yyyy", cal.getTime()) as String
                //   Log.e("Date-", day.toString())
                formated_date = year+"-"+month+"-"+day

                //   Log.e("Date-", formated_date.toString())
                binding.nomineeDateOfBirth.text =formated_date

            }
        binding.nomineeDateOfBirth.setOnClickListener {
            val datePickerDialog  = DatePickerDialog(
                this@NomineeAndInsuranceDetail,
                dateSetListenerNominee,
                // set DatePickerDialog to point to today's date when it loads up
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            )

            // datePickerDialog.datePicker.minDate = System.currentTimeMillis()
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()

            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)
        }
        val dateSetListenerinsuranceFrom =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                val myFormat = "dd-MM-yyyy"
                val sdf = SimpleDateFormat(myFormat, Locale.US)

                val day = DateFormat.format("dd", cal.getTime()) as String
                val month = DateFormat.format("MM", cal.getTime()) as String
                val year = DateFormat.format("yyyy", cal.getTime()) as String
                //   Log.e("Date-", day.toString())
                formated_date = year+"-"+month+"-"+day

                //   Log.e("Date-", formated_date.toString())
                binding.insuranceFrom.text = formated_date

            }

        binding.insuranceFrom.setOnClickListener {
            val datePickerDialog  = DatePickerDialog(
                this@NomineeAndInsuranceDetail,
                dateSetListenerinsuranceFrom,
                // set DatePickerDialog to point to today's date when it loads up
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            )

            // datePickerDialog.datePicker.minDate = System.currentTimeMillis()
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()

            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)
        }
        val dateSetListenerinsuranceUpto =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                val myFormat = "dd-MM-yyyy"
                val sdf = SimpleDateFormat(myFormat, Locale.US)

                val day = DateFormat.format("dd", cal.getTime()) as String
                val month = DateFormat.format("MM", cal.getTime()) as String
                val year = DateFormat.format("yyyy", cal.getTime()) as String
                //   Log.e("Date-", day.toString())
                formated_date = year+"-"+month+"-"+day

                //   Log.e("Date-", formated_date.toString())
                binding.insuranceUpto.text = formated_date

            }
        binding.insuranceUpto.setOnClickListener {
            val datePickerDialog  = DatePickerDialog(
                this@NomineeAndInsuranceDetail,
                dateSetListenerinsuranceUpto,
                // set DatePickerDialog to point to today's date when it loads up
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            )

            // datePickerDialog.datePicker.minDate = System.currentTimeMillis()
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()

            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)
        }


    }


    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }


    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView
        txt_dialog.text = message

        var langSession = LanguageKeySession(context)
        tv_title.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))


        ok_button.setOnClickListener {
            d.dismiss()
            // finish()


        }
        d.show()
    }

    fun showInsuranceDetails(binding:ActivityNomineeAndInsuranceDetailBinding,rcdetails:NrvDetails)
    {
      if(Utility.isNotNullEmpty(rcdetails.rc_insurance_upto) && Utility.isNotNullEmpty(rcdetails.rc_insurance_from))
      {
          binding.insuranceDetail.visibility = View.VISIBLE
          binding.insurancetype.text = ""
          binding.insuranceFrom.text = rcdetails.rc_insurance_from
          binding.insuranceUpto.text = rcdetails.rc_insurance_upto
          binding.insuranceconpany.text = rcdetails.rc_insurance_comp
          binding.policyNumber.text = rcdetails.rc_insurance_policy_no

      }

    }
    fun isNumeric(strNum: String?): Boolean {
        if (strNum == null) {
            return false
        }
        try {
            val d = strNum.toDouble()
        } catch (nfe: NumberFormatException) {
            return false
        }
        return true
    }


}
package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer

import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.SpannableString
import android.text.format.DateFormat
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.View
import android.view.View.GONE
import android.view.View.VISIBLE
import android.widget.AdapterView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Conts.LanguageChange.Companion.to_nominee_and_insurance_detail
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.convertIntListToString
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.convertStringListToInteger
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.Confirmation.VahanMultiServiceConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.MultiServiceDraft
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.MultiServiceDraftTO
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOAdapter.RelationWithNomineeAdapter
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerSaveToDraftAAdhar.TOSavetoDraftViewModelBuyerAAdahar.ToVModelBuyerAadhar
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerSaveToDraftAAdhar.ToSaveToDraftBuyerRepo.FactoryTOServiceBuyerAadhar
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerSaveToDraftAAdhar.ToSaveToDraftBuyerRepo.TOSaveToDraftServiceBuyerAadhar
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerSaveToDraftAAdhar.ToSaveToDraftBuyerRepo.ToDraftRepoBuyer
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonRepository.TOCommonRepository
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonRepository.TOCommonViewFactory
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonService.TOCommonService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonViewModel.TOCommonViewModel
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOStorage.TOBuyerSharedPrefernces
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.ToCommonModel2.Relation
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.ActivityNomineeAndInsuranceDetailBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class NomineeAndInsuranceDetailTOBuyer : AppCompatActivity() {
    lateinit var binding: ActivityNomineeAndInsuranceDetailBinding
    lateinit var toSaveToDraftViewModel: ToVModelBuyerAadhar
    lateinit var tosavetodraftService: TOSaveToDraftServiceBuyerAadhar
    var cal = Calendar.getInstance()
    lateinit var formated_date: String
    lateinit var viewModel: TOCommonViewModel
    lateinit var retrofitService: TOCommonService
    lateinit var pDialog: ProgressDialog
    lateinit var relationWithNomineeGet: String
    lateinit var languageSession: LanguageKeySession
    lateinit var off_code: String
    var aadhar_name: String = "NA"
    var aadhar_address: String = "NA"
    lateinit var rcdetails: NrvDetails
    var isFaceless: Boolean = false
    var multiServiceList: java.util.ArrayList<String>? = java.util.ArrayList<String>()
    var multiServiceobj: MultiServiceDraftTO? = null
    var multiobj: MultiServiceDraft? = null
    var selectPurCode: ArrayList<Int>? = ArrayList<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNomineeAndInsuranceDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        languageSession = LanguageKeySession(this)
        to_nominee_and_insurance_detail(this, binding)
        languageSession = LanguageKeySession(this)
        val vahanSession = VahanSession(this)
        if (vahanSession.getAppoinmentStatus()) {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        VContant.setVisbility(isFaceless, binding.rcInd.appMent)

        retrofitService = TOCommonService.getInstance(this)
        tosavetodraftService = TOSaveToDraftServiceBuyerAadhar.getInstance(this)
        off_code = intent.getStringExtra("off_code").toString()
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        multiServiceobj =
            intent.getSerializableExtra(VContant.MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraftTO
        multiServiceList =
            intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?

        binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
            LanguageConstants.toBuyerHeader,
            "Transfer of Ownership" + "(Buyer)"
        ).toString()
        binding.topHolder.multiServiceLabel.visibility = VISIBLE
        binding.topHolder.multiServiceLabel.text = rcdetails.rc_regn_no
        val strUnderLine = SpannableString(rcdetails.rc_regn_no)
        strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)
        binding.topHolder.multiServiceLabel.text = strUnderLine
        binding.topHolder.multiServiceLabel.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rcdetails.rc_regn_no)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
            startActivity(intent)
        }

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel =
            ViewModelProvider(this, TOCommonViewFactory(TOCommonRepository(retrofitService)))[TOCommonViewModel::class.java]
        toSaveToDraftViewModel = ViewModelProvider(
            this, FactoryTOServiceBuyerAadhar(
                ToDraftRepoBuyer(tosavetodraftService)
            )
        )[ToVModelBuyerAadhar::class.java]
        try {
            pDialog.show()
            viewModel.getCommonData()
            // showInsuranceDetails(binding,rcdetails)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        binding.topHolder.mvvmBack.setOnClickListener {
            finish()
        }
        viewModel.commonLiveDataSuccess.observe(this) {
            pDialog.dismiss()
            try {
                val relationNomineeList: ArrayList<Relation> = it.data.relation
                relationNomineeList.add(0, Relation(0, "Select Relation With Nominee"))
                val adapter = RelationWithNomineeAdapter(this, relationNomineeList)
                binding.relationWithNominee.adapter = adapter
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModel.commonLiveDataFailure.observe(this) {
            pDialog.dismiss()
        }

        binding.addNomineeYes.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                binding.addNomineeNo.isChecked = false
                binding.addNomineeYes.isChecked = true
                binding.nominneLinear.visibility = VISIBLE
            }
        }
        binding.addNomineeNo.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                binding.addNomineeNo.isChecked = true
                binding.addNomineeYes.isChecked = false
                binding.nominneLinear.visibility = GONE
            }
        }

        binding.relationWithNominee.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    relationWithNomineeGet = parent?.getItemAtPosition(position).toString()
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                }

            }
        binding.submitForm.setOnClickListener {
            if (binding.nomineeName.text.length < 2 && binding.addNomineeYes.isChecked) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.TO_VALIDATION_NOMINEENAME, this.getString(
                            R.string.to_validation_nomineeName
                        )
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (binding.relationWithNominee.selectedItemPosition == 0 && binding.addNomineeYes.isChecked) {

                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.TO_VALIDATION_NOMINEERELATION, this.getString(
                            R.string.to_validation_nomineeRelation
                        )
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (binding.nomineeDateOfBirth.text.length < 2 && binding.addNomineeYes.isChecked) {

                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.TO_VALIDATION_NOMINEEDOB, this.getString(
                            R.string.to_validation_nomineeDOB
                        )
                    ), Toast.LENGTH_SHORT
                ).show()
            } else {
                pDialog.show()
                val sharedData = TOBuyerSharedPrefernces(this).fetch_transfer_of_ownership()
                val transferObject: com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.TransferOwnershipDto?
                val copyMultiObjTo = multiServiceobj?.transferOwnershipDto
                val copyDurcdto = multiServiceobj?.durcdto
                Log.e("DTO_CHECK", Gson().toJson(copyDurcdto))
                val updateDurcdTo = copyDurcdto?.copy(off_cd = off_code.toInt())
                val copyHpaDto = multiServiceobj?.hpaDto
                val updatedHpaDto = copyHpaDto?.copy(off_cd = off_code.toInt())
                val copyHptDto = multiServiceobj?.hptDto
                val updatedHptDto = copyHptDto?.copy(off_cd = off_code.toInt())
                val copyChangeOfAddressTo = multiServiceobj?.channgeOfAdressDto
                val updatedCoATO = copyChangeOfAddressTo?.copy(off_cd = off_code.toInt())
                if (isNumeric(sharedData.permanentDistrict)) {
                    transferObject = copyMultiObjTo?.copy(
                        currentAddress1 = sharedData.currentAddress1,
                        currentAddress2 = sharedData.currentAddress2,
                        currentAddress3 = sharedData.currentAddress3,
                        currentDistrict = sharedData.currentDistrict.toInt(),
                        currentPinCode = sharedData.currentPinCode,
                        currentState = sharedData.currentState,
                        permanentAddress1 = sharedData.permanentAddress1,
                        permanentAddress2 = sharedData.permanentAddress2,
                        permanentAddress3 = sharedData.permanentAddress3,
                        permanentDistrict = sharedData.permanentDistrict!!.toInt(),
                        permanentState = sharedData.permanentState,
                        permanentPinCode = sharedData.permanentPinCode,
                        chassisNo = " ",
                        officeCode = off_code.toInt()

                    )
                } else {
                    transferObject = copyMultiObjTo?.copy(
                        currentAddress1 = sharedData.currentAddress1,
                        currentAddress2 = sharedData.currentAddress2,
                        currentAddress3 = sharedData.currentAddress3,
                        currentDistrict = sharedData.currentDistrict.toInt(),
                        currentPinCode = sharedData.currentPinCode,
                        currentState = sharedData.currentState,
                        chassisNo = " ",
                        permanentAddress1 = sharedData.permanentAddress1,
                        permanentAddress2 = sharedData.permanentAddress2,
                        permanentAddress3 = sharedData.permanentAddress3,
                        permanentDistrict = 0,
                        permanentState = sharedData.permanentState,
                        permanentPinCode = sharedData.permanentPinCode,
                        officeCode = off_code.toInt()
                    )
                }
                Log.e("TransferDtoObj", transferObject.toString())
                val purList = multiServiceobj?.purposeCode
                val secList = multiServiceList
                val intSelection = convertStringListToInteger(secList)
                purList?.addAll(intSelection)
                val set = HashSet(purList)
                selectPurCode?.clear()
                selectPurCode?.addAll(set)
                val reqobj = multiServiceobj?.copy(
                    purposeCode = selectPurCode!!,
                    authMode = transferObject?.authMode,
                    regnNo = rcdetails.rc_regn_no,
                    mobileNo = transferObject?.mobileNo.toString(),
                    transferOwnershipDto = transferObject,
                    channgeOfAdressDto = updatedCoATO,
                    durcdto = updateDurcdTo,
                    hpaDto = updatedHpaDto,
                    hptDto = updatedHptDto,
                    officeCode = off_code.toInt()
                )
                val gson = Gson()
                val request = gson.toJson(reqobj)
                Log.e("Save Buyer", request.toString())
                toSaveToDraftViewModel.toSaveToDraft(request)
            }
        }
        toSaveToDraftViewModel.toSavetoDraftSuccess.observe(this) {
            pDialog.dismiss()
            if (it.apiMessage?.statusCode == 200) {
                try {
                    multiobj = MultiServiceDraft(
                        multiServiceobj?.applNo,
                        multiServiceobj?.channgeOfAdressDto,
                        multiServiceobj?.durcdto,
                        multiServiceobj?.hpaDto,
                        multiServiceobj?.hptDto,
                        off_code.toInt(),
                        multiServiceobj?.openDate,
                        selectPurCode!!,
                        multiServiceobj?.regnNo,
                        multiServiceobj?.stateCode,
                        multiServiceobj?.transferOwnershipDto
                    )
                    val intent = Intent(this, VahanMultiServiceConfirmationScreen::class.java)
                    intent.putExtra(
                        VContant.MULTI_SELECT_SERVICE_ARRAY,
                        convertIntListToString(selectPurCode)
                    )
                    intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiobj)
                    intent.putExtra("RcDetails", rcdetails)
                    if (multiServiceobj?.transferOwnershipDto?.authMode.equals("A", true)) {
                        intent.putExtra(VContant.NEXGEN_isFACELESS, true)
                    } else {
                        intent.putExtra(VContant.NEXGEN_isFACELESS, false)
                    }
                    intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                    intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                    startActivity(intent)
                    finishAffinity()
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else {
                validate(this, it.apiMessage?.developerMessage)
            }
        }

        toSaveToDraftViewModel.toSavetoDraftFail.observe(this)
        {
            pDialog.dismiss()
            if (it.equals("Error")) {

            } else {
                validate(this, it)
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

                val day = DateFormat.format("dd", cal.time) as String
                val month = DateFormat.format("MM", cal.time) as String
                val year = DateFormat.format("yyyy", cal.time) as String
                //   Log.e("Date-", day.toString())
                formated_date = "$year-$month-$day"

                //   Log.e("Date-", formated_date.toString())
                binding.nomineeDateOfBirth.text = formated_date

            }
        binding.nomineeDateOfBirth.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                this@NomineeAndInsuranceDetailTOBuyer,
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

                val day = DateFormat.format("dd", cal.time) as String
                val month = DateFormat.format("MM", cal.time) as String
                val year = DateFormat.format("yyyy", cal.time) as String
                //   Log.e("Date-", day.toString())
                formated_date = "$year-$month-$day"

                //   Log.e("Date-", formated_date.toString())
                binding.insuranceFrom.text = formated_date

            }

        binding.insuranceFrom.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                this@NomineeAndInsuranceDetailTOBuyer,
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

                val day = DateFormat.format("dd", cal.time) as String
                val month = DateFormat.format("MM", cal.time) as String
                val year = DateFormat.format("yyyy", cal.time) as String
                //   Log.e("Date-", day.toString())
                formated_date = "$year-$month-$day"

                //   Log.e("Date-", formated_date.toString())
                binding.insuranceUpto.text = formated_date

            }
        binding.insuranceUpto.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                this@NomineeAndInsuranceDetailTOBuyer,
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

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val tv_title: TextView = d.findViewById(R.id.tv_title)
        txt_dialog.text = message

        val langSession = LanguageKeySession(context)
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))


        ok_button.setOnClickListener {
            d.dismiss()
            // finish()


        }
        d.show()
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
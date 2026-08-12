package com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.text.SpannableString
import android.text.format.DateFormat
import android.text.style.UnderlineSpan
import android.view.View
import android.widget.AdapterView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_duplicate_rc_multiselection
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DRcModle.DReasonResponseItem
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanResonAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.MULTI_SERVICE_DRAFT_OBJ
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.getCurrentClass
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.getNexttoTO
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox.MyCustomAlertDiaolg
import com.nic.mparivahan.VahanServices.VahanMultiService.Confirmation.VahanMultiServiceConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.Durcdto
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.MultiServiceDraft
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiSelectionViewModel
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServicRepository
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiService
import com.nic.mparivahan.VahanServices.VahanMultiService.VahanModelFactory
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.IssueofduplicateRcMultiBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale


class IsueOfDuplicateMultiService : AppCompatActivity() {
    lateinit var binding: IssueofduplicateRcMultiBinding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var pDialog: ProgressDialog
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var cal = Calendar.getInstance()
    lateinit var formated_date: String
    var isFaceless: Boolean = false
    lateinit var languageKeySession: LanguageKeySession
    var multiServiceList: ArrayList<String>? = ArrayList<String>()
    var multiServiceobj: MultiServiceDraft? = null
    lateinit var viewModelMulti: MultiSelectionViewModel
    lateinit var multiService: MultiService
    var draftObj: MultiServiceDraft? = null

    override fun onBackPressed() {
        VUtility.exitAppPopUp(
            this, languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE, this.getString(
                    R.string.are_you_sure_you_want_to_leave
                )
            )
        )
    }

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.issueofduplicate_rc_multi)
        binding = IssueofduplicateRcMultiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_duplicate_rc_multiselection(this, binding)
        retrofitService = VahanProService.getInstance(this)
        languageKeySession = LanguageKeySession(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel =
            ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService)))[VahanProViewModle::class.java]
        multiService = MultiService.getInstance(this)
        viewModelMulti =
            ViewModelProvider(this, VahanModelFactory(MultiServicRepository(multiService)))[MultiSelectionViewModel::class.java]
        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        multiServiceobj = intent.getSerializableExtra(MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraft
        multiServiceList =
            intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?
        //binding.topHolder.vahanServiceLable.text = "RC Services"

        if (multiServiceList!!.size <= 1) {
            languageKeySession = LanguageKeySession(this)
            binding.topHolder.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.ISSUE_OF_DUPLICATE_RC,
                getString(R.string.vahan_duplicate_rc)
            )
        } else {
            val ServicetitleUnderLine = SpannableString(
                languageKeySession.getPrefsData(
                    LanguageConstants.rcServices,
                    getString(R.string.rc_service)
                )
            )
            ServicetitleUnderLine.setSpan(UnderlineSpan(), 0, ServicetitleUnderLine.length, 0)
            binding.topHolder.vahanServiceLable.text = ServicetitleUnderLine
        }
        if (isFaceless) {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        VContant.setVisbility(isFaceless, binding.rcInd.appMent)
        languageKeySession = LanguageKeySession(this)
        binding.topHolder.multiServiceLabel.visibility = View.VISIBLE
        binding.topHolder.multiServiceLabel.text = rc_number
        val strUnderLine = SpannableString(rc_number)
        strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)
        binding.topHolder.multiServiceLabel.text = strUnderLine
        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        setUpToolBar(VContant.DUPLICATE_RC_PURPOSE_CODE, multiServiceList)
        binding.vehicleView.paintFlags = binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        binding.topHolder.multiServiceLabel.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        }

        binding.topHolder.vahanServiceLable.setOnClickListener {
            try {
                MyCustomAlertDiaolg.myCustomAlert(this, multiServiceList)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        try {
            pDialog.show()
            viewModel.getResonForDuplicate(this, VContant.DUPLICATE_RC_PURPOSE_CODE)
        } catch (e: Exception) {
            e.printStackTrace()
        }

        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val myFormat = "dd-MM-yyyy"
                val sdf = SimpleDateFormat(myFormat, Locale.US)

                val day = DateFormat.format("dd", cal.time) as String
                val month = DateFormat.format("MM", cal.time) as String
                val year = DateFormat.format("yyyy", cal.time) as String
                formated_date = "$year-$month-$day"
                binding.firDateTv.text = sdf.format(cal.time)
            }

        binding.firDateTv.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                this,
                dateSetListener,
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


        viewModel.duplicateRcLiveData.observe(this) {

            pDialog.dismiss()
            try {
                if (it.size > 0) {
                    val list = it
                    val reson_item = DReasonResponseItem("Select Reason", null);
                    list.add(0, reson_item)

                    val reasonAdapter = VahanResonAdapter(this, list)
                    binding.reasonSpinner.adapter = reasonAdapter
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModel.duplicateRcLiveDataError.observe(this) {

            pDialog.dismiss()
        }

// reason spinner -- >
        binding.reasonSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    val value = binding.reasonSpinner.selectedItem as DReasonResponseItem
                    if (value.reason_desc.equals("OTHER", true) || value.reason_desc.equals(
                            "TORN",
                            true
                        )
                    ) {
                        binding.policeFirLayout.visibility = View.GONE
                    } else {
                        binding.policeFirLayout.visibility = View.VISIBLE
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }

// submit request for duplicate Rc -- >
        binding.btnSubmit.setOnClickListener {
            val languageSession = LanguageKeySession(this)
            try {
                val remark_txt = binding.remarkTv.text.toString()
                val firnumber = binding.firNoTv.text.toString()
                val fir_date = binding.firDateTv.text.toString()
                val police_station = binding.policeStationTv.text.toString()
                val reson_code = binding.reasonSpinner.selectedItem as DReasonResponseItem

                if (binding.reasonSpinner.selectedItemPosition == 0) {
                    Toast.makeText(
                        this,
                        languageSession.getPrefsData(
                            LanguageConstants.PLEASE_SELECT_THE_REASON,
                            this.getString(R.string.please_Select_the_reason)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (remark_txt.length < 3) {
                    Toast.makeText(
                        this,
                        languageSession.getPrefsData(
                            LanguageConstants.PLEASE_ENTER_THE_REMARK,
                            this.getString(R.string.please_enter_the_remark)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (firnumber.length < 3 && (reson_code.reason_desc.toString()
                        .equals("Lost", true) || reson_code.reason_desc.toString()
                        .equals("THEFT", true))
                ) {
                    Toast.makeText(
                        this,
                        languageSession.getPrefsData(
                            LanguageConstants.PLEASE_ENTER_THE_VALID_FIR_NO,
                            this.getString(R.string.please_enter_the_valid_fir_no)
                        ),
                        Toast.LENGTH_SHORT
                    )
                        .show()

                } else if (fir_date.length < 3 && (reson_code.reason_desc.toString()
                        .equals("Lost", true) || reson_code.reason_desc.toString()
                        .equals("THEFT", true))
                ) {
                    Toast.makeText(
                        this,
                        languageSession.getPrefsData(
                            LanguageConstants.PLEASE_ENTER_FIR_DATE,
                            this.getString(R.string.please_enter_fir_date)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()

                } else if (police_station.length < 3 && (reson_code.reason_desc.toString()
                        .equals("Lost", true) || reson_code.reason_desc.toString()
                        .equals("THEFT", true))
                ) {
                    Toast.makeText(
                        this,
                        languageSession.getPrefsData(
                            LanguageConstants.PLEASE_ENTER_POLICE_STATION,
                            this.getString(R.string.please_enter_police_station)
                        ),
                        Toast.LENGTH_SHORT
                    )
                        .show()
                } else {
                    val duprcDto = Durcdto(
                        "",
                        0,
                        sutils.dateformatrequest(fir_date.toString()),
                        firnumber,
                        0,
                        " ",
                        0,
                        " ",
                        "",
                        off_code.toInt(),
                        Contstant.getCurrenTime(),
                        police_station,
                        firnumber,
                        VContant.DUPLICATE_RC_PURPOSE_CODE.toInt(),
                        sutils.dateformatrequest(fir_date.toString()),
                        " ",
                        0,
                        reson_code.reason_desc.toString(),
                        rc_number,
                        rcdetails.state_cd.toString(),
                        "",
                        "",
                        "", rcdetails.rc_vh_class_cd!!.toInt()
                    )
                    draftObj = multiServiceobj!!.copy(durcdto = duprcDto)
                    if (getCurrentClass(
                            VContant.DUPLICATE_RC_PURPOSE_CODE,
                            multiServiceList
                        ).equals(VContant.REDIRECT, true)
                    ) {
                        pDialog.show()
                        viewModelMulti.saveToDraft(draftObj!!)
                    } else {
                        val intent = Intent()
                        if (getNexttoTO(VContant.DUPLICATE_RC_PURPOSE_CODE, multiServiceList)) {
                            val redirectClassname = Class.forName(
                                "com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity.TranferofOwnerShip." + getCurrentClass(
                                    VContant.DUPLICATE_RC_PURPOSE_CODE,
                                    multiServiceList
                                )
                            )
                            intent.setClass(this, redirectClassname)
                        } else {
                            val redirectClassname = Class.forName(
                                "com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity." + getCurrentClass(
                                    VContant.DUPLICATE_RC_PURPOSE_CODE,
                                    multiServiceList
                                )
                            )
                            intent.setClass(this, redirectClassname)
                        }
                        intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, multiServiceList)
                        intent.putExtra(MULTI_SERVICE_DRAFT_OBJ, draftObj)
                        intent.putExtra("RC", rc_number)
                        intent.putExtra("RcDetails", rcdetails)
                        intent.putExtra("off_code", off_code)
                        intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                        intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                        intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                        startActivity(intent)
                        finish()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        binding.topHolder.mvvmBack.setOnClickListener {

            VUtility.exitAppPopUp(
                this,
                languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )
        }
        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }


        viewModelMulti.getDraftRespose.observe(this) {
            pDialog.dismiss()
            if (it.apiMessage?.statusCode == 200) {
                val applicationNumer: String? = it.data?.applNo.toString()
                var to = it.data?.transferOwnershipDto
                val changeofAddress = it.data?.channgeOfAdressDto
                val hpaDto = it.data?.hpaDto
                val hpt = it.data?.hptDto
                val durcdto = it.data?.durcdto
                val copydraft = multiServiceobj?.copy(
                    applNo = applicationNumer,
                    durcdto = durcdto,
                    hptDto = hpt,
                    hpaDto = hpaDto,
                    channgeOfAdressDto = changeofAddress
                )


                val intent = Intent(this, VahanMultiServiceConfirmationScreen::class.java)
                intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, multiServiceList)
                intent.putExtra(MULTI_SERVICE_DRAFT_OBJ, copydraft)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finish()
            } else {
                VContant.validate(this, it.apiMessage?.developerMessage)
            }
        }

        viewModelMulti.getDraftResposeError.observe(this) {
            pDialog.dismiss()
            VContant.validate(this, it)
        }


    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }


    // setUpStepBar --
    fun setUpToolBar(purCode: String, purSel: java.util.ArrayList<String>?) {
        try {
            val getIndexPos: Int = purSel!!.indexOf(purCode)
            if (purSel.size == 4) {
                binding.stepperLayout.fourLayout.visibility = View.VISIBLE
                /* binding.stepperLayout.s4.text = VContant.getServiceNameMultiService(this,purSel[3])
                 binding.stepperLayout.s3.text = VContant.getServiceNameMultiService(this,purSel[2])
                 binding.stepperLayout.s2.text = VContant.getServiceNameMultiService(this,purSel[1])
                 binding.stepperLayout.s1.text = VContant.getServiceNameMultiService(this,purSel[0])
 */
                binding.stepperLayout.s1t1.text =
                    VContant.getServiceNameMultiService(this, purSel[0])
                binding.stepperLayout.s2t2.text =
                    VContant.getServiceNameMultiService(this, purSel[1])
                binding.stepperLayout.s3t3.text =
                    VContant.getServiceNameMultiService(this, purSel[2])
                binding.stepperLayout.s4t4.text =
                    VContant.getServiceNameMultiService(this, purSel[3])

                if (getIndexPos == 3) {
                    binding.stepperLayout.s1.isChecked = true
                    binding.stepperLayout.s2.isChecked = true
                    binding.stepperLayout.s3.isChecked = true
                    binding.stepperLayout.s4.isChecked = false
                }
                if (getIndexPos == 2) {
                    binding.stepperLayout.s1.isChecked = true
                    binding.stepperLayout.s2.isChecked = true
                    binding.stepperLayout.s3.isChecked = false
                    val top = ResourcesCompat.getDrawable(
                        this.resources,
                        R.drawable.checkbox_multiservice,
                        this.theme
                    )
                    binding.stepperLayout.s4.setCheckMarkDrawable(top)

                }
                if (getIndexPos == 1) {
                    binding.stepperLayout.s1.isChecked = true
                    binding.stepperLayout.s2.isChecked = false
                    val top = ResourcesCompat.getDrawable(
                        this.resources,
                        R.drawable.checkbox_multiservice,
                        this.theme
                    )
                    binding.stepperLayout.s3.setCheckMarkDrawable(top)
                    binding.stepperLayout.s4.setCheckMarkDrawable(top)
                }
                if (getIndexPos == 0) {
                    binding.stepperLayout.s1.isChecked = false
                    val top = ResourcesCompat.getDrawable(
                        this.resources,
                        R.drawable.checkbox_multiservice,
                        this.theme
                    )
                    binding.stepperLayout.s2.setCheckMarkDrawable(top)
                    binding.stepperLayout.s3.setCheckMarkDrawable(top)
                    binding.stepperLayout.s4.setCheckMarkDrawable(top)


                }
            }
            if (purSel.size == 3) {
                binding.stepperLayout.threeLayout.visibility = View.VISIBLE
                binding.stepperLayout.threeS3t2.text =
                    VContant.getServiceNameMultiService(this, purSel[2])
                binding.stepperLayout.threeS2t1.text =
                    VContant.getServiceNameMultiService(this, purSel[1])
                binding.stepperLayout.s31t1.text =
                    VContant.getServiceNameMultiService(this, purSel[0])

                if (getIndexPos == 2) {
                    binding.stepperLayout.s31.isChecked = true
                    binding.stepperLayout.threeS2.isChecked = true
                    binding.stepperLayout.threeS3.isChecked = false
                }
                if (getIndexPos == 1) {
                    binding.stepperLayout.s31.isChecked = true
                    binding.stepperLayout.threeS2.isChecked = false
                    val top = ResourcesCompat.getDrawable(
                        this.resources,
                        R.drawable.checkbox_multiservice,
                        this.theme
                    )
                    binding.stepperLayout.threeS3.setCheckMarkDrawable(top)
                }
                if (getIndexPos == 0) {
                    binding.stepperLayout.s31.isChecked = false
                    val top = ResourcesCompat.getDrawable(
                        this.resources,
                        R.drawable.checkbox_multiservice,
                        this.theme
                    )
                    binding.stepperLayout.threeS2.setCheckMarkDrawable(top)
                    binding.stepperLayout.threeS3.setCheckMarkDrawable(top)

                }

            }
            if (purSel.size == 2) {
                binding.stepperLayout.twoLayout.visibility = View.VISIBLE
                binding.stepperLayout.threeC2t1.text =
                    VContant.getServiceNameMultiService(this, purSel[1])
                binding.stepperLayout.threeC1t1.text =
                    VContant.getServiceNameMultiService(this, purSel[0])

                if (getIndexPos == 1) {
                    binding.stepperLayout.threeC1.isChecked = true
                    binding.stepperLayout.threeC2.isChecked = false
                }
                if (getIndexPos == 0) {
                    binding.stepperLayout.threeC1.isChecked = false
                    val top = ResourcesCompat.getDrawable(
                        this.resources,
                        R.drawable.checkbox_multiservice,
                        this.theme
                    )
                    binding.stepperLayout.threeC2.setCheckMarkDrawable(top)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


}
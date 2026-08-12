package com.nic.mparivahan.VahanServices.VahanTransferOwnerView

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.text.format.DateFormat
import android.view.View
import android.widget.AdapterView
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_noc_activity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HPTRequestParamModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptDetailsModle
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanMandalAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanNocReasonAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanNocRtoNameAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanStateAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.f1
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.validate_close
import com.nic.mparivahan.VahanServices.VahanModel.NocDraftRequestParam
import com.nic.mparivahan.VahanServices.VahanModel.NocDraftResponse
import com.nic.mparivahan.VahanServices.VahanModel.NocReasonModle
import com.nic.mparivahan.VahanServices.VahanModel.NocReasonModleItem
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.RtoNameModle
import com.nic.mparivahan.VahanServices.VahanModel.RtoNameModleItem
import com.nic.mparivahan.VahanServices.VahanModel.TalukaDtoResponseModal
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModle
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModleSubList
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.VahanNocBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.function.Predicate

class VahanNocActivity : AppCompatActivity() {
    lateinit var binding: VahanNocBinding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var pDialog: ProgressDialog
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var back_image: ImageView
    var cal = Calendar.getInstance()
    lateinit var formated_date: String
    lateinit var htpmodle: HptDetailsModle
    var off_code: String? = "0"
    var is_hpt: Boolean = false
    var isFaceless: Boolean = false
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var fnr_date: String = " "
    lateinit var finalOffCodeValue: String

    lateinit var languageSession: LanguageKeySession

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vahan_noc)
        binding = VahanNocBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_noc_activity(this, binding)

        retrofitService = VahanProService.getInstance(this)
        back_image = findViewById(R.id.mvvm_back)
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()

        languageSession = LanguageKeySession(this)
        binding.vehicleNumberTv.text = languageSession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        ) + " " + rc_number
        binding.vehicleView.text = languageSession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        binding.vehicleView.paintFlags = binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        binding.vehicleView.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        }

        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        VContant.setVisbility(isFaceless, binding.rcInd.appMent)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(retrofitService))
            )[VahanProViewModle::class.java]

        back_image.setOnClickListener {
            finish()
        }
        try {
            pDialog.show()
            viewModel.getTalukaForAp(
                this,
                VContant.NOC_PURPOSE_CODE,
                rc_number,
                rcdetails.state_cd!!
            )
            viewModel.getNocResonForSpinner()
        } catch (e: Exception) {
            e.printStackTrace()
        }

        binding.nocReasonTv.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                adapterView: AdapterView<*>?,
                view: View,
                i: Int,
                l: Long
            ) {

                val selected_item = binding.nocReasonTv.selectedItem as NocReasonModleItem
                if (selected_item.code == 4) {
                    binding.transfreeTitle.visibility = View.GONE
                    binding.transfreeName.visibility = View.GONE

                } else {
                    binding.transfreeTitle.visibility = View.VISIBLE
                    binding.transfreeName.visibility = View.VISIBLE
                }

            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }

        val dateSetListener =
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
                formated_date = "$year-$month-$day"

                //     Log.e("Date-", formated_date.toString())

                binding.financeUptoDate.text = sdf.format(cal.time)
            }

        binding.financeUptoDate.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                this,
                dateSetListener,
                // set DatePickerDialog to point to today's date when it loads up
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            )


            datePickerDialog.datePicker.minDate = f1(fnr_date)
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)
        }

        viewModel.talukaResponseSucess.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            try {
                if (it.apiMessage.statusCode == 200) {
                    if (it.data.talukaEnabel) {
                        binding.mandalLl.visibility = View.VISIBLE
                        if (it.data.tmTalukDto.size > 0) {
                            val list = it.data.tmTalukDto
                            val selectItem =
                                TalukaDtoResponseModal(0, 0, "", "Select Mandal Name", 0, 0)
                            list.add(0, selectItem)
                            val adapter = VahanMandalAdapter(this, list)
                            binding.mandalSpinner.adapter = adapter
                        }
                    } else {
                        binding.mandalLl.visibility = View.GONE
                    }
                } else {
                    binding.mandalLl.visibility = View.GONE
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModel.talukaResponseFail.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            binding.mandalLl.visibility = View.GONE
        }


        viewModel.getNocDetails.observe(this) {
            try {
                if (it.size > 0) {
                    val noc = NocReasonModleItem(0, "Select Reason")
                    val noclist: NocReasonModle = it
                    noclist.add(0, noc)
                    val adapter = VahanNocReasonAdapter(this, noclist)
                    binding.nocReasonTv.adapter = adapter
                    viewModel.getStateMaster(this)
                }
            } catch (e: Exception) {
                e.printStackTrace()
                pDialog.dismiss()

            }

        }

        viewModel.getNocDetailsError.observe(this) {
            pDialog.dismiss()

        }


        viewModel.StateMaster.observe(this) {
            pDialog.dismiss()
            try {
                val state = VahanStateModleSubList()
                state.clear()
                state.add("Select State")
                state.add("Select State")
                state.add("Select State")
                state.add("Select State")
                val state_list: VahanStateModle = it
                state_list.add(0, state)

                val index_code = filterState(state_list, rcdetails.state_cd.toString())
                if (index_code > -1) {
                    state_list.removeAt(index_code)
                }
                val adapter = VahanStateAdapter(this, state_list)
                binding.selectSpinner.adapter = adapter
                try {
                    pDialog.show()
                    viewModel.getHptDetails(this, rc_number)
                } catch (e: Exception) {
                    e.printStackTrace()
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        /*
            New HPT API ON 17-04-26
         */
        viewModel.newHtpDetailsForLiveData.observe(this) {
            pDialog.dismiss()
            try {
                if (it.apiMessage.statusCode == 200) {
                    htpmodle = it.data.hptdetails
                    is_hpt = true
                    //  Log.e("Response",it.toString())
                    val fncr_name = htpmodle.fncr_name.toString()
                    val fncr_add1 = htpmodle.fncr_add1.toString()
                    val fncr_add2 = htpmodle.fncr_add2.toString()
                    val fncr_add3 = htpmodle.fncr_add3.toString()
                    fnr_date = htpmodle.from_dt.toString()
                    val hpt_type = htpmodle.hp_type.toString()

                    if (!fncr_name.isNullOrEmpty()) {
                        binding.financerNameTv.text = fncr_name
                    } else {
                        binding.financerNameTv.text = "--"
                    }
                    if (!fncr_add1.isNullOrEmpty()) {
                        binding.financerAddTv.text = fncr_add1 + fncr_add2 + fncr_add3
                    }
                    if (!fnr_date.isNullOrEmpty()) {
                        binding.financeFromDateTv.text = sutils.dateformatSarthi(fnr_date)
                    }
                    if (!hpt_type.isNullOrEmpty()) {
                        binding.typeTv.text = hpt_type.toString()
                    }
                } else {
                    binding.layoutHypoDetails.visibility = View.GONE
                    binding.hptOption.visibility = View.GONE
                    binding.hypoDetailsCv.visibility = View.GONE
                    is_hpt = false
                }

            } catch (e: Exception) {
                is_hpt = false
                e.printStackTrace()
                binding.layoutHypoDetails.visibility = View.GONE
                binding.hptOption.visibility = View.GONE
                binding.hypoDetailsCv.visibility = View.GONE

            }
        }

        // Terminate data -- >
        viewModel.htpDetailsForLiveData.observe(this) {
            pDialog.dismiss()
            try {
                htpmodle = it
                is_hpt = true
                //  Log.e("Response",it.toString())
                val fncr_name = it.fncr_name.toString()
                val fncr_add1 = it.fncr_add1.toString()
                val fncr_add2 = it.fncr_add2.toString()
                val fncr_add3 = it.fncr_add3.toString()
                fnr_date = it.from_dt.toString()
                val hpt_type = it.hp_type.toString()

                if (!fncr_name.isNullOrEmpty()) {
                    binding.financerNameTv.text = fncr_name
                } else {
                    binding.financerNameTv.text = "--"
                }
                if (!fncr_add1.isNullOrEmpty()) {
                    binding.financerAddTv.text = fncr_add1 + fncr_add2 + fncr_add3
                }
                if (!fnr_date.isNullOrEmpty()) {
                    binding.financeFromDateTv.text = sutils.dateformatSarthi(fnr_date)
                }
                if (!hpt_type.isNullOrEmpty()) {
                    binding.typeTv.text = hpt_type.toString()
                }

            } catch (e: Exception) {
                is_hpt = false
                e.printStackTrace()
                binding.layoutHypoDetails.visibility = View.GONE
                binding.hptOption.visibility = View.GONE
                binding.hypoDetailsCv.visibility = View.GONE

            }
        }


        viewModel.htpDetailsForLiveDataError.observe(this) {
            pDialog.dismiss()
            binding.layoutHypoDetails.visibility = View.GONE
            binding.hptOption.visibility = View.GONE
            binding.hypoDetailsCv.visibility = View.GONE
            is_hpt = false

        }


        // on click  select spinner -- >
        binding.selectSpinner?.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onNothingSelected(parent: AdapterView<*>?) {

                }

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    if (binding.selectSpinner.selectedItemPosition == 0) {

                    } else {
                        pDialog.show()
                        val value = binding.selectSpinner.selectedItem as VahanStateModleSubList
                        viewModel.getRtoName(value[0].toString())
                    }

                }

            }

        // for getting the rto list -->
        viewModel.getRtoNameLiveData.observe(this) {
            pDialog.dismiss()
            try {
                val String = rcdetails.rc_off_cd.toString()
                val rto_name = RtoNameModleItem(
                    "0",
                    "0",
                    "0",
                    "0",
                    "0",
                    "0",
                    "Select Authority",
                    "0",
                    "0",
                    "0",
                    "0",
                    "0",
                    "0"
                )
                val rto_name_list: RtoNameModle = it
                rto_name_list.add(0, rto_name)
                try {
                    val index =
                        getObjectIndexFromList(rto_name_list) { a -> a.state_cd.equals(rcdetails.state_cd?.trim()) }
                    if (index > -1) {
                        val index =
                            getObjectIndexFromList(rto_name_list) { a -> a.off_cd.equals(String) }
                        rto_name_list.removeAt(index)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                val adapter = VahanNocRtoNameAdapter(this, rto_name_list)
                binding.authorityToTv.adapter = adapter
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }


        binding.continuationOfHypoRb.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                binding.terminateUptoLayout.visibility = View.GONE
            }

        }
        binding.terminationOfHypoRb.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                binding.terminateUptoLayout.visibility = View.VISIBLE
            }
        }
        binding.btnSubmit.setOnClickListener {

            val reson_ada = binding.nocReasonTv.selectedItem as NocReasonModleItem

            if (is_hpt == true && binding.continuationOfHypoRb.isChecked == false && binding.terminationOfHypoRb.isChecked == false) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_SELECT_HYPOTHENTICATION_OPTION,
                        this.getString(R.string.please_Select_hypothentication_option)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.nocReasonTv.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_SELECT_NOC_REASON,
                        this.getString(R.string.please_select_noc_reason)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.selectSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_SELECT_THE_STATE,
                        this.getString(R.string.please_select_the_state)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.authorityToTv.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_SELECT_AUTHORITY,
                        this.getString(R.string.please_select_authority)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.ncrbNo.text.length < 3) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_SELECT_NCRB_NO,
                        this.getString(R.string.please_select_ncrb_no)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.transfreeName.text.length == 0 && reson_ada.code != 4) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_NAME,
                        this.getString(R.string.please_enter_name)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.transfreeName.text.length < 3 && reson_ada.code != 4) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_VALID_NAME,
                        this.getString(R.string.please_enter_valid_name)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.mandalLl.visibility == View.VISIBLE && binding.mandalSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    "Please select the mandal name",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                finalOffCodeValue = off_code as String
                if (binding.mandalLl.visibility == View.VISIBLE && binding.mandalSpinner.selectedItemPosition > 0) {
                    val mandalOffCd = binding.mandalSpinner.selectedItem as TalukaDtoResponseModal
                    finalOffCodeValue = mandalOffCd.offCd.toString()
                }
                if (is_hpt && binding.terminationOfHypoRb.isChecked == true) {
                    try {

                        if (binding.financeUptoDate.text.length < 2) {
                            Toast.makeText(
                                this,
                                languageSession.getPrefsData(
                                    LanguageConstants.PLEASE_SELECT_DATE,
                                    this.getString(R.string.please_select_date)
                                ),
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            pDialog.show()

                            val hpt_request = HPTRequestParamModle(
                                " ",
                                htpmodle.fncr_add1,
                                htpmodle.fncr_add2,
                                htpmodle.fncr_add3,
                                htpmodle.fncr_district,
                                htpmodle.fncr_district,
                                htpmodle.fncr_name,
                                htpmodle.fncr_pincode,
                                htpmodle.fncr_state,
                                rcdetails.rc_c_state,
                                "0",
                                "0",
                                "0",
                                "0",
                                htpmodle.from_dt,
                                " ",
                                htpmodle.hp_type,
                                " ",
                                finalOffCodeValue,
                                Contstant.getCurrenTime(),
                                "7",
                                rc_number,
                                "1",
                                rcdetails.state_cd,
                                sutils.dateformatrequest(binding.financeUptoDate.text.toString()),
                                "NA",
                                sutils.dateformatrequest(binding.financeUptoDate.text.toString()),
                                "NA"
                            )
                            viewModel.sendRequestForhtp(this, hpt_request)
                        }


                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                } else {
                    try {
                        val reason_code = binding.nocReasonTv.selectedItem as NocReasonModleItem
                        val ncrb_no = binding.ncrbNo.text.toString()
                        val rto = binding.authorityToTv.selectedItem as RtoNameModleItem
                        var transferee_name: String = " "

                        if (reason_code.code == 4) {
                            transferee_name = " "

                        } else {
                            transferee_name = binding.transfreeName.text.toString()
                        }

                        pDialog.show()
                        val noc_request = NocDraftRequestParam(
                            " ",
                            " ",
                            Contstant.getCurrenTime(),
                            ncrb_no,
                            transferee_name,
                            true,
                            " ",
                            finalOffCodeValue,
                            rto.off_cd.toInt(),
                            reason_code.code,
                            rc_number,
                            rto.off_name,
                            rcdetails.state_cd.toString(),
                            rto.state_cd
                        )
                        viewModel.sendRequestForNocDraft(noc_request)
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }


                }
            }

        }


        viewModel.htpResLiveData.observe(this) {

            try {
                if (it.appl_no.isNullOrEmpty()) {
                    pDialog.dismiss()

                } else {
                    try {
                        val reason_code = binding.nocReasonTv.selectedItem as NocReasonModleItem
                        val ncrb_no = binding.ncrbNo.text.toString()
                        val rto = binding.authorityToTv.selectedItem as RtoNameModleItem
                        var transferee_name: String = " "
                        if (reason_code.code == 4) {
                            transferee_name = " "

                        } else {
                            transferee_name = binding.transfreeName.text.toString()

                        }
                        val noc_request = NocDraftRequestParam(
                            " ",
                            " ",
                            "",
                            ncrb_no,
                            transferee_name,
                            true,
                            "",
                            finalOffCodeValue,
                            rto.off_cd.toInt(),
                            reason_code.code,
                            rc_number,
                            rto.off_name,
                            rcdetails.state_cd.toString(),
                            rto.state_cd
                        )
                        viewModel.sendRequestForNocDraft(noc_request)
                    } catch (e: Exception) {
                        pDialog.dismiss()

                        e.printStackTrace()
                    }

                }
            } catch (e: Exception) {
                pDialog.dismiss()

                e.printStackTrace()
            }
        }

        viewModel.htpResLiveDataError.observe(this) {
            pDialog.dismiss()
            try {

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        viewModel.nocdraftResponseLiveData.observe(this) {
            pDialog.dismiss()
            try {
                if (it.appl_no.isNullOrEmpty()) {

                } else {
                    val vahanSession = VahanSession(this)
                    val nocDto: NocDraftResponse = it
                    var dto: NocDraftResponse? = null
                    if (isFaceless) {
                        dto = nocDto.copy(aadhaartxno = vahanSession.getAadharTran())
                    } else {
                        dto = nocDto.copy(aadhaartxno = " ")
                    }
                    val redirect = Intent(this, VahanCommonConfirmationScreen::class.java)
                    redirect.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.NOC_CODE)
                    redirect.putExtra(VContant.NOC_CODE, dto)
                    redirect.putExtra(VContant.APP_NO, it.appl_no)
                    redirect.putExtra("state_code", rcdetails.state_cd)
                    redirect.putExtra("rc_number", rc_number)
                    redirect.putExtra(VContant.PURPOSE_CODE, VContant.NOC_PURPOSE_CODE)
                    redirect.putExtra("off_code", finalOffCodeValue)
                    redirect.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    redirect.putExtra("RC", rc_number)
                    redirect.putExtra("RcDetails", rcdetails)
                    redirect.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
                    redirect?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
                    redirect?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
                    startActivity(redirect)
                    finish()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        viewModel.nocdraftResponseLiveDataError.observe(this) {
            pDialog.dismiss()
            try {

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


    }


    private fun <T> getObjectIndexFromList(list: List<T>, predicate: Predicate<T>): Int {
        val it = list.listIterator()
        while (it.hasNext()) {
            val index = it.nextIndex()
            val item = it.next()
            if (predicate.test(item)) {
                return index
            }
        }
        return -1
    }

    fun filterState(state_list: VahanStateModle, statecode: String): Int {
        for (item in state_list.indices) {
            try {
                val subList = state_list[item]
                val index =
                    getObjectIndexFromList(subList) { a -> subList[0].toString().equals(statecode) }
                //Log.e("Test-State -",index.toString())
                if (index > -1) {
                    return item
                    break
                }


            } catch (e: Exception) {
                return -1
            }
        }

        return -1

    }
}


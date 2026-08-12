package com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.text.SpannableString
import android.text.format.DateFormat
import android.text.style.UnderlineSpan
import android.view.View
import android.view.Window
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.Contstant.Companion.getCurrenTime
import com.nic.mparivahan.Conts.LanguageChange.Companion.hypothentication_termination_activity_multiService
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils.Companion.dateformatrequest
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptDetailsModle
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox.MyCustomAlertDiaolg
import com.nic.mparivahan.VahanServices.VahanMultiService.Confirmation.VahanMultiServiceConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.HptDto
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
import com.nic.mparivahan.databinding.HptterminationMultiServiceBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class HypothecationTerminationActivityMultiService : AppCompatActivity() {
    lateinit var pDialog: ProgressDialog
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var binding: HptterminationMultiServiceBinding
    lateinit var rc_number: String
    lateinit var off_code: String
    lateinit var rcdetails: NrvDetails
    var cal = Calendar.getInstance()
    lateinit var formated_date: String
    lateinit var htpmodle: HptDetailsModle
    var isFaceless: Boolean = false
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    lateinit var languageSession: LanguageKeySession
    var multiServiceList: ArrayList<String>? = ArrayList<String>()
    var multiServiceobj: MultiServiceDraft? = null
    var draftObj: MultiServiceDraft? = null
    lateinit var viewModelMulti: MultiSelectionViewModel
    lateinit var multiService: MultiService

    override fun onBackPressed() {
        val languageSession = LanguageKeySession(this)
        VUtility.exitAppPopUp(
            this,
            languageSession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.hpttermination_multi_service)
        binding = HptterminationMultiServiceBinding.inflate(layoutInflater)
        setContentView(binding.root)
        hypothentication_termination_activity_multiService(this, binding)
        languageSession = LanguageKeySession(this)
        retrofitService = VahanProService.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(retrofitService))
            )[VahanProViewModle::class.java]
        multiService = MultiService.getInstance(this)
        viewModelMulti =
            ViewModelProvider(
                this,
                VahanModelFactory(MultiServicRepository(multiService))
            )[MultiSelectionViewModel::class.java]

        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        multiServiceobj =
            intent.getSerializableExtra(VContant.MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraft
        multiServiceList =
            intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?
        setUpToolBar(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE, multiServiceList)


        binding.topHolder.multiServiceLabel.visibility = View.VISIBLE
        binding.topHolder.multiServiceLabel.text = rc_number
        val strUnderLine = SpannableString(rc_number)
        strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)
        binding.topHolder.multiServiceLabel.text = strUnderLine

        if (multiServiceList!!.size <= 1) {
            languageSession = LanguageKeySession(this)
            binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.HYPOTHECATION_TERMINATION,
                getString(R.string.vahan_hypothecation_termination)
            )
        } else {
            val ServicetitleUnderLine = SpannableString(
                languageSession.getPrefsData(
                    LanguageConstants.rcServices,
                    getString(R.string.rc_service)
                )
            )
            ServicetitleUnderLine.setSpan(UnderlineSpan(), 0, ServicetitleUnderLine.length, 0)
            binding.topHolder.vahanServiceLable.text = ServicetitleUnderLine
        }
        binding.topHolder.vahanServiceLable.setOnClickListener {
            try {
                MyCustomAlertDiaolg.myCustomAlert(this, multiServiceList)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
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

        binding.topHolder.multiServiceLabel.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
            startActivity(intent)
        }

        off_code = rcdetails.rc_off_cd.toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)

        if (isFaceless) {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        VContant.setVisbility(isFaceless, binding.rcInd.appMent)
        try {
            pDialog.show()
            viewModel.getHptDetails(this, rc_number)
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
                //    Log.e("Date-", day.toString())
                formated_date = "$year-$month-$day"

                //   Log.e("Date-", formated_date.toString())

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

            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)
        }

        /*
        New HPT API ON 17-04-26
         */
        viewModel.newHtpDetailsForLiveData.observe(this) {
            pDialog.dismiss()
            try {
                if (it.apiMessage.statusCode == 200) {
                    htpmodle = it.data.hptdetails

                    // Log.e("Response",it.toString())
                    val fncr_name = htpmodle.fncr_name.toString()
                    val fncr_add1 = htpmodle.fncr_add1.toString()
                    val fncr_add2 = htpmodle.fncr_add2.toString()
                    val fncr_add3 = htpmodle.fncr_add3.toString()
                    val fnr_date = htpmodle.from_dt.toString()
                    val hpt_type = htpmodle.hp_type.toString()

                    if (DashUtils.is_Null(hpt_type) || DashUtils.is_Null(fncr_name)) {
                        validation_pop_up(
                            this,
                            languageSession.getPrefsData(
                                LanguageConstants.UNABLE_TO_PROCESS_YOUR_REQUEST,
                                this.getString(R.string.unable_to_process_your_request)
                            )!!
                        )
                    } else {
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
                    }
                } else {
                    if (it.apiMessage.statusCode == 400) {
                        validation_pop_up(
                            this@HypothecationTerminationActivityMultiService,
                            it.apiMessage.developerMessage!!
                        )
                    } else {
                        validation_pop_up(
                            this,
                            languageSession.getPrefsData(
                                LanguageConstants.UNABLE_TO_PROCESS_YOUR_REQUEST,
                                this.getString(R.string.unable_to_process_your_request)
                            )!!
                        )
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


        viewModel.htpDetailsForLiveData.observe(this) {
            pDialog.dismiss()
            try {
                htpmodle = it

                // Log.e("Response",it.toString())
                val fncr_name = it.fncr_name.toString()
                val fncr_add1 = it.fncr_add1.toString()
                val fncr_add2 = it.fncr_add2.toString()
                val fncr_add3 = it.fncr_add3.toString()
                val fnr_date = it.from_dt.toString()
                val hpt_type = it.hp_type.toString()

                if (DashUtils.is_Null(hpt_type) || DashUtils.is_Null(fncr_name)) {
                    validation_pop_up(
                        this,
                        languageSession.getPrefsData(
                            LanguageConstants.UNABLE_TO_PROCESS_YOUR_REQUEST,
                            this.getString(R.string.unable_to_process_your_request)
                        )!!
                    )
                } else {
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
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


        viewModel.htpDetailsForLiveDataError.observe(this) {
            pDialog.dismiss()
            try {
                validation_pop_up(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.UNABLE_TO_PROCESS_YOUR_REQUEST,
                        this.getString(R.string.unable_to_process_your_request)
                    )!!
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        binding.btnSubmit.setOnClickListener {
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
                try {
                    try {
                        val hptdraftObj = HptDto(
                            " ",
                            htpmodle.fncr_add1.toString(),
                            htpmodle.fncr_add2.toString(),
                            htpmodle.fncr_add3.toString(),
                            htpmodle.fncr_district!!.toInt(),
                            htpmodle.fncr_district.toString(),
                            htpmodle.fncr_name.toString(),
                            htpmodle.fncr_pincode.toInt(),
                            htpmodle.fncr_state,
                            htpmodle.fncr_state,
                            0,
                            "0",
                            0,
                            "0",
                            htpmodle.from_dt.toString(),
                            " ",
                            htpmodle.hp_type,
                            " ",
                            off_code.toInt(),
                            getCurrenTime(),
                            VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE.toInt(),
                            rc_number,
                            rcdetails.rc_owner_srNo?.toInt() ?: 1,
                            rcdetails.state_cd.toString(),
                            dateformatrequest(binding.financeUptoDate.text.toString()),
                            " ",
                            dateformatrequest(binding.financeUptoDate.text.toString()),
                            " "
                        )
                        draftObj = multiServiceobj!!.copy(hptDto = hptdraftObj)

                    } catch (e: Exception) {
                        e.printStackTrace()
                    }

                    if (VContant.getCurrentClass(
                            VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE,
                            multiServiceList
                        )
                            .equals(VContant.REDIRECT, true)
                    ) {
                        pDialog.show()
                        viewModelMulti.saveToDraft(draftObj!!)
                    } else {
                        val intent = Intent()
                        if (VContant.getNexttoTO(
                                VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE,
                                multiServiceList
                            )
                        ) {
                            val redirectClassname = Class.forName(
                                "com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity.TranferofOwnerShip." + VContant.getCurrentClass(
                                    VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE,
                                    multiServiceList
                                )
                            )
                            intent.setClass(this, redirectClassname)
                        } else {

                            val redirectClassname = Class.forName(
                                "com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity." + VContant.getCurrentClass(
                                    VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE,
                                    multiServiceList
                                )
                            )
                            intent.setClass(this, redirectClassname)
                        }
                        intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, multiServiceList)
                        intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, draftObj)
                        intent.putExtra("RC", rc_number)
                        intent.putExtra("RcDetails", rcdetails)
                        intent.putExtra("off_code", off_code)
                        intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                        intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                        intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                        startActivity(intent)
                        finish()
                    }

                } catch (e: Exception) {
                    e.printStackTrace()
                }

            }
        }

        binding.topHolder.mvvmBack.setOnClickListener {
            VUtility.exitAppPopUp(
                this,
                languageSession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )

        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }


        viewModelMulti.getDraftRespose.observe(this) {
            pDialog.dismiss()
            if (it.apiMessage?.statusCode == 200) {
                val applicationNumer: String = it.data?.applNo.toString()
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
                intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, copydraft)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finish()

            }
        }


        viewModelMulti.getDraftResposeError.observe(this) {
            pDialog.dismiss()
            VContant.validate(this, it)
        }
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

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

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
                    binding.stepperLayout.s4.checkMarkDrawable = top

                }
                if (getIndexPos == 1) {
                    binding.stepperLayout.s1.isChecked = true
                    binding.stepperLayout.s2.isChecked = false
                    val top = ResourcesCompat.getDrawable(
                        this.resources,
                        R.drawable.checkbox_multiservice,
                        this.theme
                    )
                    binding.stepperLayout.s3.checkMarkDrawable = top
                    binding.stepperLayout.s4.checkMarkDrawable = top
                }
                if (getIndexPos == 0) {
                    binding.stepperLayout.s1.isChecked = false
                    val top = ResourcesCompat.getDrawable(
                        this.resources,
                        R.drawable.checkbox_multiservice,
                        this.theme
                    )
                    binding.stepperLayout.s2.checkMarkDrawable = top
                    binding.stepperLayout.s3.checkMarkDrawable = top
                    binding.stepperLayout.s4.checkMarkDrawable = top


                }
            }
            if (purSel.size == 3) {
                binding.stepperLayout.threeLayout.visibility = View.VISIBLE
                /*binding.stepperLayout.threeS3.text = VContant.getServiceNameMultiService(this,purSel[2])
                binding.stepperLayout.threeS2.text = VContant.getServiceNameMultiService(this,purSel[1])
                binding.stepperLayout.s31.text = VContant.getServiceNameMultiService(this,purSel[0])
*/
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
                    binding.stepperLayout.threeS3.checkMarkDrawable = top
                }
                if (getIndexPos == 0) {
                    binding.stepperLayout.s31.isChecked = false

                    val top = ResourcesCompat.getDrawable(
                        this.resources,
                        R.drawable.checkbox_multiservice,
                        this.theme
                    )
                    binding.stepperLayout.threeS2.checkMarkDrawable = top
                    binding.stepperLayout.threeS3.checkMarkDrawable = top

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
                    binding.stepperLayout.threeC2.checkMarkDrawable = top
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


}
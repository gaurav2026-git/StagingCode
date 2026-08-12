package com.nic.mparivahan.VahanServices.VahanApplicationStatus

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.text.InputType
import android.text.method.DigitsKeyListener
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanApplicationStatus
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.ApplStatusTransListModel
import com.nic.mparivahan.VahanServices.VahanModel.RequireDataForBePaymet
import com.nic.mparivahan.VahanServices.VahanMultiService.ApplicationStatus.VahanMultiServiceApplicationTransactionStatus
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequestfinal
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationOtpRepository
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationRepository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.ApplicationService
import com.nic.mparivahan.VahanServices.VahanService.ApplicationServiceOtp
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplOtpViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplOtpViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ApplicationStatusNewBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import java.util.regex.Pattern

class VahanApplication : AppCompatActivity() {
    private lateinit var binding: ApplicationStatusNewBinding
    private lateinit var viewModel: ApplViewModel
    private lateinit var otpViewModel: ApplOtpViewModel
    private lateinit var retrofitService: ApplicationService
    private lateinit var otpRetrofitService: ApplicationServiceOtp
    lateinit var pDialog: ProgressDialog
    private val digit = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890"
    private var ownerName: String = ""
    private var stateCdFromApplNo: String = ""
    private var tabSelected = "ApplicationNo"
    lateinit var languageSession: LanguageKeySession
    var purposeCode = ""
    lateinit var slotViewModel: VahanProViewModle
    lateinit var slotService: VahanProService
    var reqBeforPayment: RequireDataForBePaymet? = null

    var transList: ArrayList<ApplStatusTransListModel>? = null

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.application_status_new)
        binding = ApplicationStatusNewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        vahanApplicationStatus(this, binding)
        languageSession = LanguageKeySession(this)
        retrofitService = ApplicationService.getInstance(this)
        otpRetrofitService = ApplicationServiceOtp.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            languageSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        initUI()

        otpViewModel.applStatusResponseSuccess.observe(this) {
            try {
                if (it.transList.size > 0) {
                    transList = it.transList
                    if (getFinalSubmitStatus(it.transList)) {
                        slotViewModel.getBeforePaymentAppStatus(
                            this,
                            binding.txtApplicationNo.text.toString()
                        )
                    } else {
                        if (pDialog.isShowing) {
                            pDialog.dismiss()
                        }
                        val purcode = ArrayList<String>()
                        val currentl = it.transList[0].currentlist
                        for (item in currentl.indices) {
                            if (VContant.isAvaliable(currentl[item].purCd.toString())) {
                                purcode.add(currentl[item].purCd.toString())
                            }
                        }
                        if (purcode.size > 1) {
                            val intent = Intent(
                                this,
                                VahanMultiServiceApplicationTransactionStatus::class.java
                            )
                            intent.putExtra("transList", Gson().toJson(it.transList))
                            intent.putExtra(
                                "applicationNo",
                                binding.txtApplicationNo.text.toString()
                            )
                            intent.putExtra("ownerName", ownerName)
                            intent.putExtra("stateCd", stateCdFromApplNo)
                            intent.putExtra("regNo", binding.txtRegNo.text.toString())
                            startActivity(intent)
                            //finish()
                        } else {
                            //1006
                            val intent = Intent(this, VahanApplicationTransactionStatus::class.java)
                            intent.putExtra("transList", Gson().toJson(it.transList))
                            intent.putExtra(
                                "applicationNo",
                                binding.txtApplicationNo.text.toString()
                            )
                            intent.putExtra("ownerName", ownerName)
                            intent.putExtra("stateCd", stateCdFromApplNo)
                            intent.putExtra("regNo", binding.txtRegNo.text.toString())
                            startActivity(intent)
                            //  finish()
                        }
                    }
                } else {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }
                    showErrorMsg(
                        this,
                        languageSession.getPrefsData(
                            LanguageConstants.no_application_status,
                            "No application status found for this application no."
                        )
                    )
                }
            } catch (e: Exception) {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                e.printStackTrace()
                showErrorMsg(this, getString(R.string.service_unavable_please_try))
            }

        }

        otpViewModel.applStatusError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            showErrorMsg(
                this,
                languageSession.getPrefsData(
                    LanguageConstants.no_application_status,
                    "No application status found for this application no."
                )
            )
        }

        otpViewModel.applStatusRcResponseSuccess.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            try {
                if (it.`1`.currentlist.size > 0) {
                    val intent = Intent(this, ApplStatusApplicationList::class.java)
                    intent.putExtra("current", it)
                    startActivity(intent)
                    finish()
                } else {
                    showErrorMsg(
                        this,
                        languageSession.getPrefsData(
                            LanguageConstants.no_application_with_rc,
                            "No application status found for this vehicle no."
                        )
                    )

                }
            } catch (e: Exception) {
                e.printStackTrace()
                showErrorMsg(this, getString(R.string.service_unavable_please_try))
            }

        }

        otpViewModel.applStatusRcError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            showErrorMsg(
                this,
                languageSession.getPrefsData(
                    LanguageConstants.no_application_with_rc,
                    "No application status found for this vehicle no."
                )
            )
        }

        slotViewModel.getBeforeLiveData1.observe(this, Observer {
            if (it != null) {
                try {
                    reqBeforPayment = it
                    requestForFinalSubmit(reqBeforPayment!!)
                } catch (e: Exception) {
                    pDialog.dismiss()
                }
            }

        })

        slotViewModel.getBeforeLiveData1Error.observe(this, Observer {
            pDialog.dismiss()

        })


        slotViewModel.FinalRequestSubmitResponseLivedata.observe(this) {

            /* val intent = Intent(this, VahanApplicationTransactionStatus::class.java)
             intent.putExtra("transList", Gson().toJson(transList))
             intent.putExtra("applicationNo", binding.txtApplicationNo.text.toString())
             intent.putExtra("ownerName", ownerName)
             intent.putExtra("stateCd", stateCdFromApplNo)
             intent.putExtra("regNo", binding.txtRegNo.text.toString())
             startActivity(intent)
             finish()
 */
            try{
                pDialog.dismiss()

                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                callApplStatusApi(binding.txtApplicationNo.text.toString(), stateCdFromApplNo)
            }catch (e : Exception){

            }


        }

        slotViewModel.FinalRequestSubmitResponseLivedataError.observe(this, Observer {
            pDialog.dismiss()
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            val intent = Intent(this, VahanApplicationTransactionStatus::class.java)
            intent.putExtra("transList", Gson().toJson(transList))
            intent.putExtra("applicationNo", binding.txtApplicationNo.text.toString())
            intent.putExtra("ownerName", ownerName)
            intent.putExtra("stateCd", stateCdFromApplNo)
            intent.putExtra("regNo", binding.txtRegNo.text.toString())
            startActivity(intent)
            finish()

        })


    }

    private fun initUI() {
        viewModel = ViewModelProvider(
            this,
            VahanApplViewFactory(ApplicationRepository(retrofitService))
        ).get(ApplViewModel::class.java)

        otpViewModel = ViewModelProvider(
            this,
            VahanApplOtpViewFactory(ApplicationOtpRepository(otpRetrofitService))
        ).get(ApplOtpViewModel::class.java)

        slotService = VahanProService.getInstance(this)
        slotViewModel =
            ViewModelProvider(this, VahanProViewFactory(VahanProRespository(slotService))).get(
                VahanProViewModle::class.java
            )


        binding.applicationStatusHeader.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.applicationStatusHeader.mvvmBack.setOnClickListener {
            finish()
        }

        binding.idSubmit.setOnClickListener {
            if (validateData()) {
                if (tabSelected == "ApplicationNo") {
                    callApplStatusApi(binding.txtApplicationNo.text.toString(), stateCdFromApplNo)
                } else {
                    callApplStatusUsingRcApi(
                        binding.txtRegNo.text.toString(),
                        binding.txtChassisNo.text.toString()
                    )
                }
            }

        }
        binding.idCancel.setOnClickListener { finish() }

        binding.txtRegNo.keyListener = DigitsKeyListener.getInstance(digit)
        binding.txtRegNo.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)

        binding.txtChassisNo.keyListener = DigitsKeyListener.getInstance(digit)
        binding.txtChassisNo.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)

        binding.txtApplicationNo.keyListener = DigitsKeyListener.getInstance(digit)
        binding.txtApplicationNo.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)

        binding.applicationNoRb.setOnClickListener {
            if (!binding.applicationNoRb.isSelected) {
                binding.applicationNoRb.isChecked = true
                binding.applicationNoRb.isSelected = true
                binding.applicationNoLl.setBackgroundResource(R.drawable.corner_circle_14_selected)
                binding.vehicleNoRb.isChecked = false
                binding.vehicleNoRb.isSelected = false
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)

                binding.txtApplicationNo.visibility = View.VISIBLE
                binding.applNoTv.visibility = View.VISIBLE
                binding.rcNoTv.visibility = View.GONE
                binding.txtRegNo.visibility = View.GONE
                binding.chassisTv.visibility = View.GONE
                binding.txtChassisNo.visibility = View.GONE
                tabSelected = "ApplicationNo"

            } else {
                binding.applicationNoRb.isChecked = false
                binding.applicationNoRb.isSelected = false
                binding.applicationNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)

            }
        }

        binding.vehicleNoRb.setOnClickListener {
            if (!binding.vehicleNoRb.isSelected) {
                binding.applicationNoRb.isChecked = false
                binding.applicationNoRb.isSelected = false
                binding.applicationNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.vehicleNoRb.isChecked = true
                binding.vehicleNoRb.isSelected = true
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_14_selected)
                binding.txtApplicationNo.visibility = View.GONE
                binding.applNoTv.visibility = View.GONE
                binding.rcNoTv.visibility = View.VISIBLE
                binding.txtRegNo.visibility = View.VISIBLE
                binding.chassisTv.visibility = View.VISIBLE
                binding.txtChassisNo.visibility = View.VISIBLE

                tabSelected = "Vehicle"
            } else {
                binding.vehicleNoRb.isChecked = false
                binding.vehicleNoRb.isSelected = false
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)

            }
        }
    }

    private fun callApplStatusUsingRcApi(rcNo: String, chassisNo: String) {
        pDialog.show()
        otpViewModel.getApplicationStatusUsingRc(this, rcNo, chassisNo)
    }

    @SuppressLint("ObsoleteSdkInt")
    private fun validateData(): Boolean {

        var enterApplNo: String = binding.txtApplicationNo.text.toString()
        if (Utility.isNotNullEmpty(enterApplNo)) {
            enterApplNo = enterApplNo.substring(0, 2)
        }
        stateCdFromApplNo = enterApplNo

        return when {
            binding.txtApplicationNo.isVisible && binding.txtApplicationNo.text!!.isEmpty() -> {
                binding.txtApplicationNo.error = languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_APPLICATION,
                    this.getString(R.string.please_enter_valid_app_no)
                )
                binding.txtApplicationNo.requestFocus()
                false
            }

            binding.txtApplicationNo.isVisible && binding.txtApplicationNo.text!!.isNotEmpty() -> {
                val checkChar: Boolean = when {
                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.N -> {
                        enterApplNo.chars().allMatch(Character::isLetter)
                    }

                    Pattern.matches("[a-zA-Z]+", enterApplNo) -> {
                        true
                    }

                    else -> {
                        false
                    }
                }

                if (!checkChar) {
                    binding.txtApplicationNo.error = "Invalid Application No."
                    binding.txtApplicationNo.requestFocus()
                    false
                } else {
                    true
                }

            }

            binding.txtRegNo.isVisible && binding.txtRegNo.text!!.isEmpty() -> {
                binding.txtRegNo.error = languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_REG,
                    this.getString(R.string.please_enter_reg_no)
                )
                binding.txtRegNo.requestFocus()
                false
            }

            binding.txtRegNo.text.toString().length < 4 -> {
                binding.txtRegNo.error = languageSession.getPrefsData(
                    LanguageConstants.label_challan_invalid_vehicle_no,
                    this.getString(R.string.invalid_rc_no)
                )
                binding.txtRegNo.requestFocus()
                false
            }


            binding.txtChassisNo.isVisible && binding.txtChassisNo.text!!.isEmpty() -> {
                binding.txtChassisNo.error = languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_CHASSI,
                    this.getString(R.string.please_enter_chassis_no)
                )
                binding.txtChassisNo.requestFocus()
                false
            }

            binding.txtChassisNo.text.toString().length < 5 -> {
                binding.txtChassisNo.error = languageSession.getPrefsData(
                    LanguageConstants.INVALID_CHASSI,
                    this.getString(R.string.invalid_chassis_no)
                )
                binding.txtChassisNo.requestFocus()
                false
            }

            /* binding.txtRegNo.text!!.isEmpty() -> {
                 binding.txtRegNo.error = getString(R.string.please_enter_reg_no)
                 binding.txtRegNo.requestFocus()
                 false
             }
             binding.txtChassisNo.text!!.isEmpty() -> {
                 binding.txtChassisNo.error = getString(R.string.please_enter_chassis_no)
                 binding.txtChassisNo.requestFocus()
                 false
             }
             binding.txtChassisNo.text.toString().length<5 -> {
                 binding.txtChassisNo.error = getString(R.string.invalid_chassis_no)
                 binding.txtChassisNo.requestFocus()
                 false
             }*/

            else -> true
        }
    }

    /* private fun sendMobileOtp(mobileNo: String) {
         try {
             if (pDialog.isShowing) {
                 pDialog.dismiss()
             }

             pDialog.show()
             val session = UserSessionManager(this)
             otpViewModel.getSendOtpResult(mobileNo, session.getID())

         } catch (e: Exception) {
             e.printStackTrace()
         }
     }

     private fun callApplicationStatusAPI() {
         try {
             if (pDialog.isShowing) {
                 pDialog.dismiss()
             }
             pDialog.show()
             viewModel.getAppDetails(
                 binding.txtRegNo.text.toString(),
                 binding.txtApplicationNo.text.toString(),
                 binding.txtChassisNo.text.toString()

             )
         } catch (e: Exception) {
             e.printStackTrace()
         }

     }*/

    private fun openHomeActivity() {

        finish()
    }

    @SuppressLint("SetTextI18n")
    private fun showErrorMsg(context: Context, it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        var languageSession = LanguageKeySession(context)
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        cancle.visibility = View.GONE
        ok_button.text =
            languageSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_text))
        tv_title.text =
            languageSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")

        ok_button.background = ContextCompat.getDrawable(this, R.drawable.shape_red)
        ok_button.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = it

        ok_button.setOnClickListener {
            d.dismiss()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun callApplStatusApi(applNo: String, stateCd: String) {
        pDialog.show()
        otpViewModel.getApplicationStatus(this, applNo, stateCd)
    }


    fun getFinalSubmitStatus(transList: ArrayList<ApplStatusTransListModel>): Boolean {
        if (transList.size > 0) {
            for (value in transList.indices) {
                if (transList[value].currentlist.size > 0) {
                    val currentl = transList[0].currentlist
                    for (item in currentl.indices) {
                        Log.e("Pending2", "119")
                        ////   Log.e("Pending2",currentl[item].purCd.toString())

                        if (VContant.isAvaliable(currentl[item].purCd.toString())) {
                            val current_status: String = currentl[item].statusDesc.toString()
                            //  Log.e("Pending2",current_status)
                            purposeCode = currentl[item].purCd.toString()
                            return if (current_status.contains(
                                    "Please do final submit",
                                    true
                                ) || current_status.contains("final submit", true)
                            ) {
                                //    Log.e("Pending2tRUE",current_status)

                                true
                            } else {
                                false
                            }
                        }

                    }

                }
                return false
            }
        }
        return false
    }


    fun requestForFinalSubmit(payment_response: RequireDataForBePaymet) {
        var final_sub: BeforePaymentRequestfinal = BeforePaymentRequestfinal(
            "",
            binding.txtApplicationNo.text.toString(),
            null,
            0,
            null,
            " ",
            " ",
            null,
            null,
            0,
            " ",
            0,
            " ",
            " ",
            null,
            "",
            "",
            "",
            "",
            purposeCode,
            payment_response.rcpt_dt.toString(),
            payment_response.return_rcpt_no,
            payment_response.rcpt_amt.toString(),
            0,
            payment_response.regn_no.toString(),
            payment_response.state_cd,
            "",
            "",
            "",
            0
        )
        slotViewModel.submitFinalRequest(final_sub)
    }

}



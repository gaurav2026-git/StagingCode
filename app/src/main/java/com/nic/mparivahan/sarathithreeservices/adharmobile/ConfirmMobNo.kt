package com.nic.mparivahan.sarathithreeservices.adharmobile

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.LanguageChange.Companion.mobUpdateAdharConfirmScreen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.DOEkycX
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.databinding.ActivityConfirmMobNoBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.ui.mobileupdate.DlMobileUpdateVM
import java.text.SimpleDateFormat
import java.util.Date

class ConfirmMobNo : BaseActivity() {
    lateinit var binding: ActivityConfirmMobNoBinding
    lateinit var sarthiSession: SarthiSession
    lateinit var sessionManager: UserSessionManager
    lateinit var langSession: LanguageKeySession
    lateinit var mContext: Context

    var dlNo: String? = null
    var dob: String? = null
    private lateinit var aadharData: Aadarkyc.DOEkyc
    lateinit var dlDetails: DldetobjX
    private lateinit var updateMobVm: DlMobileUpdateVM
    lateinit var retrofitService: DlServiceInt
    var aadhaarLastFourDigitMobileNo = ""

    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var pDialog: ProgressDialog
    private lateinit var adharData: DOEkycX

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_confirm_mob_no)

        binding = ActivityConfirmMobNoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@ConfirmMobNo
        langSession = LanguageKeySession(mContext)
        sarthiSession = SarthiSession(mContext)

        mobUpdateAdharConfirmScreen(mContext, binding)

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        retrofitService = DlServiceInt.getDlInstance(this@ConfirmMobNo)
        dlServicesViewModel = ViewModelProvider(
            this, DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        )[DlServicesViewModel::class.java]

        observer()


        binding.txtservicename.serviceLabel.text = langSession.getPrefsData(
            LanguageConstants.LABEL_DL_SERV_UPDATE_MOB,
            "Update Mobile Number"
        )
        binding.txtservicename.mvvmBack.setOnClickListener {
            finish()
        }

        try {
            //new API changes
            adharData = intent.getSerializableExtra("aadharData") as DOEkycX
//          aadharData = intent.getParcelableExtra("aadharData")!!
            dlDetails = intent.getSerializableExtra("DLDetails") as DldetobjX
            dob = intent.getStringExtra("dob").toString()
            dlNo = intent.getStringExtra("DL").toString()
            aadhaarLastFourDigitMobileNo =
                intent.getStringExtra("aadhaarLastFourDigitMobileNo").toString()

        } catch (e: Exception) {
        }

        updateMobVm = ViewModelProvider(this)[DlMobileUpdateVM::class.java]

        updateMobVm.mobDlUpdateStatus.observe(this) {
            try {
                binding.nextRequest.setInProgress(false)
                if (it.errno == 1) {
                    sarthiSession.saveMobileFlow("U")
                    if (dlNo.isNullOrEmpty()) {
                        pop_up_msg3(this, it.errmsg.toString())
                    } else {
                        pop_up_msg3(
                            this@ConfirmMobNo,
                            "Mobile Number is successfully updated for DL No. :\n$dlNo"
                        )
                    }

                } else {
                    it.errmsg?.let { it1 -> pop_up_msg2(it1) }
                }
            } catch (e: Exception) {
            }
        }


        binding.nextRequest.setOnClickListener {

            var lastFourEnterNo = ""
            if (binding.editNewMobile.text.toString().length > 8) {
                lastFourEnterNo = binding.editNewMobile.text.toString().substring(
                    binding.editNewMobile.text.toString().length - 4,
                    binding.editNewMobile.text.toString().length
                )
            }

            try {
                if (binding.editNewMobile.text!!.isEmpty()) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_MB,
                            "Please enter the mobile number"
                        )
                    )
                } else if (binding.editNewMobile.text!!.length < 10) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_,
                            getString(R.string.enter_mobile_no)
                        )
                    )
                } else if (!UtilityUserAccout.isMobileValid(binding.editNewMobile.text.toString())) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_,
                            getString(R.string.enter_mobile_no)
                        )
                    )
                } else if (binding.confirmMob.text!!.isEmpty()) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_MB,
                            "Please enter the mobile number"
                        )
                    )
                } else if (binding.confirmMob.text!!.length < 10) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_,
                            getString(R.string.enter_mobile_no)
                        )
                    )
                } else if (!UtilityUserAccout.isMobileValid(binding.confirmMob.text.toString())) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_,
                            getString(R.string.enter_mobile_no)
                        )
                    )
                } else if (binding.editNewMobile.text.toString()
                        .trim() != binding.confirmMob.text.toString().trim()
                ) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.same_mobile_number,
                            getString(R.string.same_mobile_number)
                        )
                    )
                }
                // new API changes
                else if (adharData.phone == 0 && (lastFourEnterNo != aadhaarLastFourDigitMobileNo)) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.adhar_same_mobile_number,
                            getString(R.string.same_mobile_no)
                        )
                    )
                }
                /*
                                else if (aadharData.phone == 0 && (lastFourEnterNo != aadhaarLastFourDigitMobileNo)) {
                                    pop_up_msg(
                                        mContext,
                                        langSession.getPrefsData(
                                            LanguageConstants.adhar_same_mobile_number,
                                            getString(R.string.same_mobile_no)
                                        )
                                    )
                                }
                */
                else if (binding.mobReasonEdit.text!!.isEmpty()) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_DL_SERV_ENTER_REAS_MANUL,
                            getString(R.string.enter_Reason)
                        )
                    )
                } else {
                    binding.nextRequest.setInProgress(true)
                    var newMobileNumber = binding.editNewMobile.text.toString().trim()
                    updateMobVm.updateMobile(
                        formatdate(dlDetails.bioObj.bioDob!!),
                        "DL",
                        "0",
                        true,
                        dlNo!!,
                        newMobileNumber
                    )

                    Log.d(
                        "updateMobile",
                        dlDetails.bioObj.bioDob!! + "\n" + dlNo!! + "\n" + newMobileNumber
                    )
                    //popupConfirm(langSession.getPrefsData(LanguageConstants.LABEL_WANT_TO_PROCEED, "Are you sure, You want to proceed ?")!!)
                }

            } catch (e: Exception) {

            }
        }

        binding.closeRequest.setOnClickListener {
            finish()
        }
    }


    private fun observer() {
        dlServicesViewModel.dlService_Livedata.observe(this) {
            Log.d("dlService_Livedata", it.toString())
            pDialog.dismiss()
            try {
                dlDetails = it.dldetobj[0]
                sarthiSession.saveMobileNo(dlDetails.bioObj.bioMobileNo.trim())
                finish()
            } catch (e: Exception) {
                finish()
            }
        }

        dlServicesViewModel.dlService_LivedataError.observe(this) {
            pDialog.dismiss()
            Log.e("dlService_LivedataError", it.toString())
            finish()
        }

    }


    fun pop_up_msg2(message: String) {
        sarathiCustomDailog(
            langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN,
                getString(R.string.app_name)
            )!!,
            message,
            1,
            langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
        ) {
            finish()
        }
    }


    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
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
        }
        d.show()
    }

    fun pop_up_msg3(context: Context, message: String?) {

        val dialogMsg = Dialog(context!!)
        dialogMsg.setContentView(R.layout.msg_otp_dialog)
        dialogMsg.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = dialogMsg.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = dialogMsg.findViewById(R.id.pop_up_close) as TextView
        val pb_otp = dialogMsg.findViewById(R.id.pb_otp) as ProgressBar
        pb_otp.visibility = View.GONE
        txt_dialog.text = message

        val tv_title = dialogMsg.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )


        ok_button.setOnClickListener {

            try {
                pb_otp.visibility = View.VISIBLE


                if (sarthiSession.getCode() == "204") {
                    Toast.makeText(
                        applicationContext,
                        langSession.getPrefsData(
                            LanguageConstants.APP_RED,
                            "Mobile No. is successfully updated \n App is redirecting to Dashboard"
                        ),
                        Toast.LENGTH_LONG
                    ).show()

                    val intent = Intent(this, DashBoard::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                } else {
                    dialogMsg.dismiss()
                    pDialog.show()
                    dlServicesViewModel.getDlDetailsServiceV1(
                        this@ConfirmMobNo,
                        dlNo,
                        dateFormat(dob!!)
                    )

                }

            } catch (e: Exception) {
            }

        }
        dialogMsg.show()
    }

    fun dateFormat(fdate: String): String {
        var datetime = ""
        val inputFormat: java.text.DateFormat = SimpleDateFormat("dd-MMM-yyyy")
        val d = SimpleDateFormat("yyyy-MM-dd")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: Exception) {
            return fdate

        }
        return datetime
    }

    fun formatdate(fdate: String): String {
        var datetime = ""
        val inputFormat: java.text.DateFormat = SimpleDateFormat("yyyy-MM-dd")
        val d = SimpleDateFormat("dd-MMM-yyyy")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: Exception) {
            return fdate

        }
        return datetime
    }


}
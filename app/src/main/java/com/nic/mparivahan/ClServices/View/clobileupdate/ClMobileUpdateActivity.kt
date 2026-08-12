package com.nic.mparivahan.ClServices.View.clobileupdate

import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityClMobileUpdateBinding
import com.nic.mparivahan.databinding.ActivitySarathiMobileUpdateBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.ui.mobileupdate.DlMobileUpdateVM
import com.nic.mparivahan.dlservices.ui.mobileupdate.SarathiMobileUpdateActivity
import com.nic.mparivahan.dlservices.ui.mobileupdate.SarthiOTPMobile
import com.nic.mparivahan.dlservices.utilities.Utility
import java.util.HashMap
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants

class ClMobileUpdateActivity : BaseActivity() {

        private lateinit var mBinding: ActivityClMobileUpdateBinding
    private lateinit var updateMobVm: DlMobileUpdateVM

    var clNo: String? = null
    var dob: String? = null
    var mobile_no: String? = null
    var whatServiceRequired: HashMap<String?, String?> = HashMap()

    private var rtoCode: String? = ""
    lateinit var langSession: LanguageKeySession

    fun startCl(context: Context, clNo : String, dobValue : String,  rtoCode : String, mobNumber : String) {

        val starter = Intent(context, ClMobileUpdateActivity::class.java)

        starter.putExtra(MultiServiceConstants.dlValue, clNo)
        starter.putExtra(MultiServiceConstants.dobValue, dobValue)
        starter.putExtra(MultiServiceConstants.rtoCode, rtoCode)
        starter.putExtra(MultiServiceConstants.Mobile_no, mobNumber)

        context.startActivity(starter)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        mBinding = DataBindingUtil.setContentView(this, R.layout.activity_cl_mobile_update)
        langSession = LanguageKeySession(this)


        initView()
        initViewModel()
        listener()
    }

    private fun initView() {

        if (intent != null) {

            dob = intent.getStringExtra(MultiServiceConstants.dobValue).toString()
            clNo = intent.getStringExtra(MultiServiceConstants.dlValue).toString()
            rtoCode = intent.getStringExtra(MultiServiceConstants.rtoCode).toString()
            mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()

            try {
                mBinding.oldMobNumber.setText(MultiServiceConstants.XX_XX + mobile_no!!.substring( 6, 10))
            } catch (e: Exception) {
                mBinding.oldMobNumber.setText(MultiServiceConstants.NA)
            }

            mBinding.dlNoTxt.text = langSession.getPrefsData(LanguageConstants.CL_NO,MultiServiceConstants.CL_No) +" : "+ clNo


            mBinding.mHeader.serviceLabel.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_UPDATE_MOB,
                MultiServiceConstants.Update_Mobile_Number)

        }
    }

    private fun initViewModel() {
        updateMobVm = ViewModelProvider(this).get(DlMobileUpdateVM::class.java)
        if (CheckConnection.checkForInternet(this)) {
            updateMobVm.getMobileDetails(dob!!, MultiServiceConstants.CL, true, clNo!!)

        } else {
            Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,getString(R.string.unable_to_get_details)),
                Toast.LENGTH_SHORT
            ).show()
        }


        updateMobVm.getDlMobStatus.observe(this) {
            try {
                if (it.errorMsg == null) {
                    mBinding.submitCwl.alpha = 1f
                    if (it.oldMobNum != null) {
                        try {
                            mBinding.oldMobNumber.setText(
                                MultiServiceConstants.XX_XX + it.oldMobNum.toString().substring(6, 10)
                            )
                        } catch (e: Exception) {
                            mBinding.oldMobNumber.setText(MultiServiceConstants.NA)
                        }
                    }

                } else {
                    pop_up_msg(it.errorMsg.toString())
                }

            } catch (e: Exception) {
                pop_up_msg(getString(R.string.service_unavable_please_try))
            }
        }
    }

    private fun listener() {
        mBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }


        mBinding.cancelCwl.setOnClickListener {
            finish()
        }

        mBinding.submitCwl.setOnClickListener {
            if (mBinding.submitCwl.alpha != 0.5f) {
                if (mBinding.newMobNumber.text!!.isEmpty()) {
                    showSnackBarQuick(langSession.getPrefsData(LanguageConstants.LABEL_MB,MultiServiceConstants.enter_mobile_number), mBinding.root)
                } else if (mBinding.newMobNumber.text!!.length < 10) {
                    showSnackBarQuick(langSession.getPrefsData(LanguageConstants.LABEL_,getString(R.string.enter_mobile_no)), mBinding.root)
                } else if (!UtilityUserAccout.isMobileValid(mBinding.newMobNumber.text.toString())) {
                    showSnackBarQuick(langSession.getPrefsData(LanguageConstants.LABEL_,getString(R.string.enter_mobile_no)), mBinding.root)
                } else {
                    popupConfirm(langSession.getPrefsData(LanguageConstants.LABEL_WANT_TO_PROCEED,MultiServiceConstants.sure_to_proceed)!!)
                }
            }

        }

    }

    fun pop_up_msg(message: String) {
        sarathiCustomDailog(langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, getString(R.string.app_name))!!, message, 1, langSession.getPrefsData(
            LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!) {
            mBinding.submitCwl.alpha = 0.5f
        }
    }

    private fun popupConfirm(message: String) {
        sarathiCustomDailog(langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, getString(R.string.app_name))!!, message, 0) {
            if (it.equals(MultiServiceConstants.yes, true)) {
                val dlMobileUpdate = ClOTPMobile()
                dlMobileUpdate.startClOtp(
                    this,
                    mBinding.newMobNumber.text.toString(),
                    mBinding.oldMobNumber.text.toString(),
                    clNo!!, dob!!
                )
            }
        }
    }
}
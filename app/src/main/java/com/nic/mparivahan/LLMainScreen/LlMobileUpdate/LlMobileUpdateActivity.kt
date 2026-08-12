package com.nic.mparivahan.LLMainScreen.LlMobileUpdate

import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails.FetchLlDetails
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityClMobileUpdateBinding
import com.nic.mparivahan.databinding.ActivityLlMobileUpdateBinding
import com.nic.mparivahan.databinding.ActivitySarathiMobileUpdateBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.ui.mobileupdate.DlMobileUpdateVM
import com.nic.mparivahan.dlservices.ui.mobileupdate.SarathiMobileUpdateActivity
import com.nic.mparivahan.dlservices.ui.mobileupdate.SarthiOTPMobile
import java.util.HashMap
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants

class LlMobileUpdateActivity : BaseActivity() {

    private lateinit var mBinding: ActivityLlMobileUpdateBinding
    private lateinit var updateMobVm: DlMobileUpdateVM

    var llNo: String? = null
    var dob: String? = null
    var mobile_no: String? = null
    var whatServiceRequired: HashMap<String?, String?> = HashMap()
    private var rtoCode: String? = ""
    lateinit var langSession: LanguageKeySession
    lateinit var llDetails: FetchLlDetails


    fun startLl(context: Context, mFetchLlDetails: FetchLlDetails) {
        val starter = Intent(context, LlMobileUpdateActivity::class.java)
        starter.putExtra(MultiServiceConstants.LLDetails, mFetchLlDetails)
        context.startActivity(starter)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        mBinding = DataBindingUtil.setContentView(this, R.layout.activity_ll_mobile_update)
        langSession = LanguageKeySession(this)

        initView()
        initViewModel()
        listener()
    }
    private fun initView() {
        if (intent != null) {

            llDetails = intent.getSerializableExtra(MultiServiceConstants.LLDetails) as FetchLlDetails
            llNo = llDetails.learningLicence.trim()
            dob = llDetails.DateOfBirth.trim()
            //rtoCode = llDetails.RTO.RTOCd.trim()
            try {
                mBinding.oldMobNumber.setText(
                    MultiServiceConstants.XX_XX + llDetails.MobileNumber.substring(
                        6,
                        10
                    )
                )
            } catch (e: Exception) {
                mBinding.oldMobNumber.setText("NA")
            }

            mBinding.dlNoTxt.text = " LL No. : $llNo"

            mBinding.mHeader.serviceLabel.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_UPDATE_MOB,
                MultiServiceConstants.Update_Mobile_Number)


        }
    }

    private fun initViewModel() {
        updateMobVm = ViewModelProvider(this).get(DlMobileUpdateVM::class.java)
        if (CheckConnection.checkForInternet(this)) {
            updateMobVm.getMobileDetails(dob!!, "LL", true, llNo!!)

        } else {
            Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,""),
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
                            mBinding.oldMobNumber.setText("NA")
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
                    popupConfirm(langSession.getPrefsData(LanguageConstants.LABEL_WANT_TO_PROCEED,
                            MultiServiceConstants.sure_to_proceed)!!)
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
                val dlMobileUpdate = LlOtpMobile()
                dlMobileUpdate.startLlOtp(
                    this,
                    mBinding.newMobNumber.text.toString(),
                    mBinding.oldMobNumber.text.toString(),
                    llDetails
                )
            }
        }
    }
}
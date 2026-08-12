package com.nic.mparivahan.dlservices.ui.mobileupdate

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageChange.Companion.mobileUpdate
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivitySarathiMobileUpdateBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.utilities.MPARIVHAN
import com.nic.mparivahan.dlservices.utilities.OKAY
import com.nic.mparivahan.dlservices.utilities.Utility
import java.util.*
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants

class SarathiMobileUpdateActivity : BaseActivity() {

     private lateinit var mBinding: ActivitySarathiMobileUpdateBinding
    private lateinit var updateMobVm: DlMobileUpdateVM

    var dlNo: String? = null
    var dob: String? = null
    var mobile_no: String? = null
    var whatServiceRequired: HashMap<String?, String?> = HashMap()
    lateinit var dlDetails: DldetobjX
    private var rtoCode: String? = ""
    lateinit var langSession: LanguageKeySession

    fun start(context: Context, dlDetails: DldetobjX) {
        val starter = Intent(context, SarathiMobileUpdateActivity::class.java)
        starter.putExtra(MultiServiceConstants.DLDetails, dlDetails)
        context.startActivity(starter)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = DataBindingUtil.setContentView(this, R.layout.activity_sarathi_mobile_update)
        langSession = LanguageKeySession(this)

        mobileUpdate(this, mBinding)

        initView()
        initViewModel()
        listener()
    }

    private fun initView() {
        if (intent != null) {

            dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX
            dlNo = dlDetails.dlobj.dlLicno
            dob = dlDetails.bioObj.bioDob
            rtoCode = dlDetails.dlobj.dlRtoCode
            try {
                mBinding.oldMobNumber.setText(
                    MultiServiceConstants.XX_XX + dlDetails.bioObj.bioMobileNo.substring(
                        6,
                        10
                    )
                )
            } catch (e: Exception) {
                mBinding.oldMobNumber.setText(MultiServiceConstants.NA)
            }

            mBinding.dlNoTxt.text = langSession.getPrefsData(LanguageConstants.DL_NO,MultiServiceConstants.dlno) + " : " + dlNo

            mBinding.mHeader.serviceLabel.text = langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_UPDATE_MOB,
                MultiServiceConstants.Update_Mobile_Number)


        }
    }

    private fun initViewModel() {
        updateMobVm = ViewModelProvider(this).get(DlMobileUpdateVM::class.java)
        if (CheckConnection.checkForInternet(this)) {
            updateMobVm.getMobileDetails(dob!!, MultiServiceConstants.DL, true, dlNo!!)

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
                                "XXXXXX" + it.oldMobNum.toString().substring(6, 10)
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

        mBinding.mHeader.llHome.setOnClickListener {
//            val intent = Intent(this, DashBoard::class.java)
//            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
//            startActivity(intent)
//            finish()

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
        sarathiCustomDailog(langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, getString(R.string.app_name))!!, message, 1, langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!) {
            mBinding.submitCwl.alpha = 0.5f
        }
    }

    private fun popupConfirm(message: String) {
        sarathiCustomDailog(langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, getString(R.string.app_name))!!, message, 0) {
            if (it.equals(MultiServiceConstants.yes, true)) {
                val dlMobileUpdate = SarthiOTPMobile()
                dlMobileUpdate.start(
                    this,
                    mBinding.newMobNumber.text.toString(),
                    mBinding.oldMobNumber.text.toString(),
                    dlDetails
                )
            }
        }
    }
}
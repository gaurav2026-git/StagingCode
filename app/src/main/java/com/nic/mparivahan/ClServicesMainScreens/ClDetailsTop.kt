package com.nic.mparivahan.ClServicesMainScreens

import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityClDetailsTopBinding
import java.text.SimpleDateFormat

class ClDetailsTop : AppCompatActivity() {

   lateinit var mBinding: ActivityClDetailsTopBinding
    lateinit var mContext: Context
    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession: SarthiSession

    lateinit var dlValue: String
    lateinit var dobValue: String
    lateinit var fatherName: String
    lateinit var clName: String
    lateinit var clPhoto: String

    lateinit var rtoCode: String
    lateinit var stateCode: String
    lateinit var rtoName: String
    lateinit var relationTypeEntry: String
    lateinit var Mobile_no: String
    var address: String = ""
    var issuing_authority: String = ""
    var validity: String = ""
    var cl_Status: String = ""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_cl_details_top)

        mContext = this@ClDetailsTop
        mBinding = ActivityClDetailsTopBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        sarthiSession = SarthiSession(this)
        langSession = LanguageKeySession(mContext)
        LanguageChange.clMainDetails(this, mBinding)

        try {
            dobValue = intent.getStringExtra(MultiServiceConstants.dobValue).toString()
            dlValue = intent.getStringExtra(MultiServiceConstants.dlValue).toString()
            fatherName = intent.getStringExtra(MultiServiceConstants.fatherName).toString()
            clName = intent.getStringExtra(MultiServiceConstants.clName).toString()
            clPhoto = intent.getStringExtra(MultiServiceConstants.clPhoto).toString()

            rtoCode = intent.getStringExtra(MultiServiceConstants.rtoCode).toString()
            rtoName = intent.getStringExtra(MultiServiceConstants.rtoName).toString()
            stateCode = intent.getStringExtra(MultiServiceConstants.stateCode).toString()
            Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()

            address = intent.getStringExtra(MultiServiceConstants.address).toString()
            issuing_authority = intent.getStringExtra(MultiServiceConstants.issuing_authority).toString()
            validity = intent.getStringExtra(MultiServiceConstants.validity).toString()
            cl_Status = intent.getStringExtra(MultiServiceConstants.cl_Status).toString()

            mBinding.txtDlHolderName.text = clName
            mBinding.txtDlFatherName.text = fatherName

            if (dobValue.isNullOrEmpty()) {
                mBinding.txtDlHolderDob.text = MultiServiceConstants.NA
            } else {
                mBinding.txtDlHolderDob.text = changeDate(dobValue)
            }

            mBinding.txtDlAddress.text = address

            if (validity.isNullOrEmpty()) {
                mBinding.txtValid.text = MultiServiceConstants.NA
            } else {
                mBinding.txtValid.text = changeDate(validity)
            }

            mBinding.txtAuthority.text = issuing_authority
            mBinding.txtStatus.text = cl_Status
            mBinding.txtDlNo.text = "CL No. : $dlValue"
            mBinding.multiHead.serviceLabel.text = sarthiSession.getName()
            mBinding.multiHead.serviceLabelDl.text = dlValue.trim()
        } catch (e: Exception) {

        }

        mBinding.nextRequest.setOnClickListener {
            finish()
        }

        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        mBinding.perDownArrow.setOnClickListener {
            mBinding.perDownArrow.visibility = View.GONE
            mBinding.perUpArrow.visibility = View.VISIBLE
            mBinding.llPersonalDetails.visibility = View.VISIBLE
        }

        mBinding.perUpArrow.setOnClickListener {
            mBinding.perDownArrow.visibility = View.VISIBLE
            mBinding.perUpArrow.visibility = View.GONE
            mBinding.llPersonalDetails.visibility = View.GONE
        }

        mBinding.dlDownArrow.setOnClickListener {
            mBinding.dlDownArrow.visibility = View.GONE
            mBinding.dlUpArrow.visibility = View.VISIBLE
            mBinding.llLicenceDetails.visibility = View.VISIBLE
        }

        mBinding.dlUpArrow.setOnClickListener {
            mBinding.dlUpArrow.visibility = View.GONE
            mBinding.dlDownArrow.visibility = View.VISIBLE
            mBinding.llLicenceDetails.visibility = View.GONE
        }
    }

    @SuppressLint("SimpleDateFormat")
    fun changeDate(date: String): String {
        return try {
            val inputFormat = SimpleDateFormat("yyyy-MM-dd")
            val outFormat = SimpleDateFormat("dd-MM-yyyy")
            outFormat.format(inputFormat.parse(date))
        } catch (e: Exception) {
            e.printStackTrace()
            date
        }
    }

}
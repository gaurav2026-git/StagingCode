package com.nic.mparivahan.LLMainScreen

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails.FetchLlDetails
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityLlDetailsBinding
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants

class LlDetails : AppCompatActivity() {

    lateinit var mBinding: ActivityLlDetailsBinding
    lateinit var mContext: Context
    lateinit var llDetails: FetchLlDetails
    lateinit var sarathiSession: SarthiSession
    var cov: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_ll_details)

        mBinding = ActivityLlDetailsBinding.inflate(layoutInflater)
        setContentView(mBinding.root)
        sarathiSession = SarthiSession(this@LlDetails)
        LanguageChange.llMainDetails(this, mBinding)

        try {
            llDetails = intent.getSerializableExtra(MultiServiceConstants.LLDetails) as FetchLlDetails
        } catch (e: Exception) {

        }

        try{
            mBinding.txtservicename.serviceLabel.text = sarathiSession.getName()

            mBinding.txtDlNo.text = "LL No. : " + llDetails.learningLicence.trim()
            mBinding.txtDlHolderName.text = llDetails.FullName.trim()
            mBinding.txtDlFatherName.text = llDetails.ApplicantAddress.swdFullName
            mBinding.txtDlHolderDob.text = llDetails.DateOfBirth.trim()
            mBinding.txtDlBloodGroup.text = llDetails.bloodgroup.trim()

            mBinding.txtDlIssueDate.text = llDetails.dateOfIssue.trim()
            //mBinding.txtDlNtValid.text = llDetails.llstoDisplayMap[0].expiresOn.trim()
            mBinding.txtDlLastState.text = llDetails.State.StateName
            mBinding.txtDlLastRto.text = llDetails.RTO.RTOName

            for (c in llDetails.covobj.indices) {
                cov += llDetails.covobj[c].covAbbr.trim()
                //+ "\n"
            }

            mBinding.txtCov.text = cov
        }catch ( e : Exception){

        }


        mBinding.nextRequest.setOnClickListener {
            finish()
        }
        mBinding.imageCross.setOnClickListener {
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

        mBinding.vcDownArrow.setOnClickListener {
            mBinding.vcDownArrow.visibility = View.GONE
            mBinding.vcUpArrow.visibility = View.VISIBLE
            mBinding.lmvHolder.visibility = View.VISIBLE
        }

        mBinding.vcUpArrow.setOnClickListener {
            mBinding.vcDownArrow.visibility = View.VISIBLE
            mBinding.vcUpArrow.visibility = View.GONE
            mBinding.lmvHolder.visibility = View.GONE
        }
    }
}
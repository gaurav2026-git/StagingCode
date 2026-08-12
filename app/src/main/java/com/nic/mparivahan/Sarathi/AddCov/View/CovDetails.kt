package com.nic.mparivahan.Sarathi.AddCov.View

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.nic.mparivahan.Sarathi.AddCov.PojoClass.ApplStatusDetails
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityCovDetailsBinding

class CovDetails : AppCompatActivity() {

    lateinit var mBinding: ActivityCovDetailsBinding
    lateinit var mApplStatusDetails : ApplStatusDetails
    lateinit var newdob : String
    lateinit var app : String

    lateinit var sahi_session: SarthiSession


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_cov_details)

        mBinding = ActivityCovDetailsBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        sahi_session = SarthiSession(this@CovDetails)
        LanguageChange.covDetails(this, mBinding)
        if (intent != null) {
            mApplStatusDetails = intent.getSerializableExtra("ApplStatusDetails") as ApplStatusDetails
            newdob = intent.getStringExtra("newdob").toString()
            app = intent.getStringExtra("app_number").toString()
        }

        click()
        setValues()

        mBinding.mHeader.serviceLabel.text = sahi_session.getName()
        mBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

    }

    private fun setValues() {

        try{
            mBinding.etApplicantName.text = mApplStatusDetails.applName
            mBinding.txtRelationVal.text = mApplStatusDetails.relation
            mBinding.txtrelfnameval.text = mApplStatusDetails.swdName

            when (mApplStatusDetails.gender) {
                "Male" -> {
                    mBinding.maleRb.isChecked = true
                    mBinding.femaleRb.isChecked = false
                }
                "Female" -> {
                    mBinding.maleRb.isChecked = false
                    mBinding.femaleRb.isChecked = true
                }
                else -> {
                    mBinding.maleRb.isChecked = true
                    mBinding.femaleRb.isChecked = false
                }
            }

            mBinding.dlDob.text = mApplStatusDetails.dob
            mBinding.etBirthPlace.text = mApplStatusDetails.placeOfBirth
            mBinding.eteducation.text = mApplStatusDetails.Qualcd_Desc
            mBinding.etBloodGroup.text = mApplStatusDetails.bloodGroup
            mBinding.etMobileNo.text = mApplStatusDetails.MobileNO
            mBinding.etEmailId.text = mApplStatusDetails.emailId

            if(mApplStatusDetails.altMobileNumber.isNullOrEmpty()){
                mBinding.etAltMobileNo.text = "NA"
            }else{
                mBinding.etAltMobileNo.text = mApplStatusDetails.altMobileNumber
            }

            mBinding.state.text = mApplStatusDetails.StateCd
            mBinding.rtoTxt.text = mApplStatusDetails.rtoCd

            mBinding.currentState.text = mApplStatusDetails.PRESENT_State
            mBinding.currentDis.text = mApplStatusDetails.PRESENT_DISTRICTCODE
            mBinding.currentTaluka.text = mApplStatusDetails.PRESENT_SUBDICTCODE
            mBinding.currentHouse.text = mApplStatusDetails.PRESENT_ADD1
            mBinding.currentHouse.text = mApplStatusDetails.PRESENT_ADD1
            mBinding.currentStreet.text = mApplStatusDetails.PRESENT_ADD2
            mBinding.currentLandmark.text = mApplStatusDetails.PRESENT_ADD3
            mBinding.currentPin.text = mApplStatusDetails.PRESENT_PINCODE

            mBinding.pState.text = mApplStatusDetails.PERMANENT_State
            mBinding.pDistrict.text = mApplStatusDetails.PERMANENT_DISTRICTCODE
            mBinding.permTaluka.text = mApplStatusDetails.PERMANENT_SUBDICTCODE
            mBinding.permHouse.text = mApplStatusDetails.PERMANENT_ADD1
            mBinding.permStreet.text = mApplStatusDetails.PRESENT_ADD2
            mBinding.permLandMark.text = mApplStatusDetails.PRESENT_ADD3
            mBinding.permPinCode.text = mApplStatusDetails.PRESENT_PINCODE

        }catch (e : Exception){}
    }

    private fun click() {

        mBinding.appArrowUp.setOnClickListener {
            mBinding.appArrowUp.visibility = View.GONE
            mBinding.appArrowDown.visibility = View.VISIBLE
            mBinding.llPersonal.visibility = View.GONE
        }

        mBinding.appArrowDown.setOnClickListener {
            mBinding.appArrowUp.visibility = View.VISIBLE
            mBinding.appArrowDown.visibility = View.GONE
            mBinding.llPersonal.visibility = View.VISIBLE
        }

        mBinding.paAppArrowUp.setOnClickListener {
            mBinding.paAppArrowUp.visibility = View.GONE
            mBinding.paAppArrowDown.visibility = View.VISIBLE
            mBinding.addOne.visibility = View.GONE
        }

        mBinding.paAppArrowDown.setOnClickListener {
            mBinding.paAppArrowUp.visibility = View.VISIBLE
            mBinding.paAppArrowDown.visibility = View.GONE
            mBinding.addOne.visibility = View.VISIBLE
        }

        mBinding.pmAppArrowUp.setOnClickListener {
            mBinding.pmAppArrowUp.visibility = View.GONE
            mBinding.pmAppArrowDown.visibility = View.VISIBLE
            mBinding.addTwo.visibility = View.GONE
        }

        mBinding.pmAppArrowDown.setOnClickListener {
            mBinding.pmAppArrowUp.visibility = View.VISIBLE
            mBinding.pmAppArrowDown.visibility = View.GONE
            mBinding.addTwo.visibility = View.VISIBLE
        }

        mBinding.btnNext.setOnClickListener {
            val intent = Intent(this, CovList::class.java)
            intent.putExtra("ApplStatusDetails", mApplStatusDetails)
            intent.putExtra("app_number", app)
            intent.putExtra("newdob", newdob)

            startActivity(intent)
        }
    }
}
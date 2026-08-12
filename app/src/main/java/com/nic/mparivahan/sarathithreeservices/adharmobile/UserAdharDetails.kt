package com.nic.mparivahan.sarathithreeservices.adharmobile

import android.content.Intent
import android.os.Bundle
import android.view.View
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.databinding.ActivityUserAdharDetailsBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.utilities.Utility

class UserAdharDetails : BaseActivity() {

    lateinit var binding: ActivityUserAdharDetailsBinding
    lateinit var sarthiSession: SarthiSession
    lateinit var sessionManager: UserSessionManager
    lateinit var langSession: LanguageKeySession
    private lateinit var aadharData: Aadarkyc.DOEkyc
    lateinit var dlDetails: DldetobjX
    var dlNo: String? = null
    var dob: String? = null
    var aadhaarLastFourDigitMobileNo = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityUserAdharDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sarthiSession = SarthiSession(this@UserAdharDetails)
        langSession = LanguageKeySession(this@UserAdharDetails)

        binding.txtservicename.serviceLabel.text = langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_UPDATE_MOB, "Update Mobile Number")
        binding.txtservicename.mvvmBack.setOnClickListener {
            finish()
        }

        try {
            aadharData = intent.getParcelableExtra("aadharData")!!
            dlDetails = intent.getSerializableExtra("DLDetails") as DldetobjX
            dob = intent.getStringExtra("dob").toString()
            dlNo = intent.getStringExtra("DL").toString()
            aadhaarLastFourDigitMobileNo = intent.getStringExtra("aadhaarLastFourDigitMobileNo").toString()

            binding.txtDlNo.text = langSession.getPrefsData(LanguageConstants.DL_NO, "DL No. : ") + " " + dlDetails.bioObj.bioDlno
            binding.txtDlHolderName.text = aadharData.name!!.trim()
            binding.txtDobValue.text = aadharData.dob
            binding.txtRelation.text = aadharData.careOf.trim()

            if(aadharData.gender.trim() == "M"){
                binding.txtGender.text = "Male"
            }else{
                binding.txtGender.text = "Female"
            }



            if (aadharData.house.isNullOrEmpty()) {
                binding.tvHsVal.text = "NA"
            } else {
                binding.tvHsVal.text = aadharData.house!!.trim()
            }

            if (aadharData.street.isNullOrEmpty()) {
                binding.tvStreetVal.text = "NA"
            } else {
                binding.tvStreetVal.text = aadharData.street!!.trim()
            }


            if (aadharData.localityIfAny.isNullOrEmpty()) {
                binding.tvLocVal.text = "NA"
            } else {
                binding.tvLocVal.text = aadharData.localityIfAny!!.trim()
            }

            if (aadharData.landMark.isNullOrEmpty()) {
                binding.tvLandVal.text = "NA"
            } else {
                binding.tvLandVal.text = aadharData.landMark!!.trim()
            }

            if (aadharData.villageTownCity.isNullOrEmpty()) {
                binding.tvVtcVal.text = "NA"
            } else {
                binding.tvVtcVal.text = aadharData.villageTownCity!!.trim()
            }

            if (aadharData.pincode.isNullOrEmpty()) {
                binding.tvPinVal.text = "NA"
            } else {
                binding.tvPinVal.text = aadharData.pincode!!.trim()
            }

            if (aadharData.dist.isNullOrEmpty()) {
                binding.userDisVal.text = "NA"
            } else {
                binding.userDisVal.text = aadharData.dist!!.trim()
            }

            if (aadharData.state.isNullOrEmpty()) {
                binding.userState.text = "NA"
            } else {
                binding.userState.text = aadharData.state!!.trim()
            }

            if (aadharData.pht.isNullOrEmpty() || aadharData.pht == "") {
                binding.roundCardViewIn.visibility =
                        View.GONE
            } else {
                binding.roundCardViewIn.visibility =
                        View.VISIBLE
                binding.ivReportTrafficViolationIconIn.setImageBitmap(
                        Utility.decodeBase64Bitmap(aadharData.pht)
                )
            }

            // binding.ivReportTrafficViolationIcon.setImageBitmap(Utility.decodeBase64Bitmap(aadharData.pht))


            binding.closeRequest.setOnClickListener {
                finish()
            }

        } catch (e: Exception) {

        }

        binding.nextRequest.setOnClickListener {

            try{
                val intent = Intent(this@UserAdharDetails, ConfirmMobNo::class.java)
                intent.putExtra("aadharData", aadharData)
                intent.putExtra("DLDetails", dlDetails)
                intent.putExtra("DL", dlNo)
                intent.putExtra("dob", dob)
                intent.putExtra("aadhaarLastFourDigitMobileNo", aadhaarLastFourDigitMobileNo)
                startActivity(intent)
            }catch (e : Exception){}

        }
    }
}
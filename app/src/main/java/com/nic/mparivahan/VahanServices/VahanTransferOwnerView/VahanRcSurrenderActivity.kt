package com.nic.mparivahan.VahanServices.VahanTransferOwnerView

import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Paint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.CompoundButton
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_rcSurrender_ativity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicateFitnessService
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessReprositry.VahanDupFitnessRespository
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFactoryFitnessCertificate
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFitessViewModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.RcCancalltionModle.RCSurrenderModle
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.ActivityVahanRcSurrenderBinding
import java.util.*

class VahanRcSurrenderActivity : AppCompatActivity()
{
    lateinit var binding: ActivityVahanRcSurrenderBinding
    lateinit var fitnessDraftViewModle: VahanFitessViewModle
    lateinit var fitnessService : DuplicateFitnessService
    lateinit var pDialog: ProgressDialog
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var cal = Calendar.getInstance()
    public lateinit var formated_date: String
    var isFaceless: Boolean = false
    lateinit var languageKeySession: LanguageKeySession
    var taxSelectedFlag:String = "0"

    override fun onBackPressed()
    {
        //super.onBackPressed()
        VUtility.exitAppPopUp(this, languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vahan_rc_surrender)
        binding = ActivityVahanRcSurrenderBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_rcSurrender_ativity(this,binding)
        languageKeySession = LanguageKeySession(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageKeySession.getPrefsData(
            LanguageConstants.label_challan_please_wait, this.getString(
                R.string.loading_msg
            )
        ))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        fitnessService = DuplicateFitnessService.getInstance(this)
        fitnessDraftViewModle = ViewModelProvider(this, VahanFactoryFitnessCertificate(VahanDupFitnessRespository(fitnessService))).get(VahanFitessViewModle::class.java)
        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails


        languageKeySession = LanguageKeySession(this)
        binding.vehicleNumberTv.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        )+" "+rc_number


        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        binding.vehicleView.setPaintFlags(binding.vehicleView.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)

        binding.vehicleView.setOnClickListener(View.OnClickListener {

            var intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        })

        binding.topHolder.mvvmBack.setOnClickListener(View.OnClickListener {

            VUtility.exitAppPopUp(this, languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))

        })

        //check box event --
        binding.surrenderRc.setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener { buttonView, isChecked ->

            if(isChecked)
            {
                binding.enterRcSeraialNo.visibility = View.VISIBLE
            }
            else
            {
                binding.enterRcSeraialNo.visibility = View.GONE
            }
        })

        binding.fitnessCertificate.setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener { buttonView, isChecked ->

            if(isChecked)
            {
                binding.enterFitnessCertificate.visibility = View.VISIBLE

            }
            else
            {
                binding.enterFitnessCertificate.visibility = View.GONE

            }
        })

        binding.permit.setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener { buttonView, isChecked ->

            if(isChecked)
            {
                binding.enterPermit.visibility = View.VISIBLE
            }
            else
            {
                binding.enterPermit.visibility = View.GONE
            }
        })


        binding.taxNo.setOnCheckedChangeListener { buttonView, isChecked ->

            if(isChecked)
            {
                binding.taxYes.isChecked = false
                taxSelectedFlag ="N"
            }
        }
        binding.taxYes.setOnCheckedChangeListener { buttonView, isChecked ->

            if(isChecked)
            {
                binding.taxNo.isChecked = false
                taxSelectedFlag="Y"
            }
        }



        binding.btnSubmit.setOnClickListener(View.OnClickListener {

            var remark = binding.remarkTv.text.toString()
            var rcSerialNo = binding.enterRcSeraialNo.text.toString()
            var fitnessSerialNo = binding.enterFitnessCertificate.text.toString()
            var permitSerialNo = binding.enterPermit.text.toString()

            if(remark.length<4)
            {
                Toast.makeText(this, languageKeySession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_REASON, this.getString(
                        R.string.please_enter_reason
                    )
                ), Toast.LENGTH_SHORT).show()
            }
            else if(binding.surrenderRc.isChecked==true && rcSerialNo.length<2)
            {

                Toast.makeText(this,languageKeySession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_RC_SERIAL_NO, this.getString(
                        R.string.please_enter_rc_serial_no
                    )
                ), Toast.LENGTH_SHORT).show()
            }
            else if(binding.fitnessCertificate.isChecked==true && fitnessSerialNo.length<2)
            {

                Toast.makeText(this,languageKeySession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_FITNESS_CERTIFICATE_NO, this.getString(
                        R.string.please_enter_fitness_certificate_no
                    )
                ), Toast.LENGTH_SHORT).show()
            }
            else if (binding.permit.isChecked == true && permitSerialNo.length<2)
            {

                Toast.makeText(this,languageKeySession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_PERMIT_NO, this.getString(
                        R.string.please_enter_permit_no
                    )
                ), Toast.LENGTH_SHORT).show()
            }
            else if(taxSelectedFlag.equals("0"))
            {
                Toast.makeText(this,  languageKeySession.getPrefsData(
                    LanguageConstants.PLEASE_SELECT_TAX_EXEMPTION, this.getString(
                        R.string.please_select_tax_exemption
                    )
                )
                    , Toast.LENGTH_SHORT).show()
            }
            else
            {
                pDialog.show()
                var rcSurrender = RCSurrenderModle(
                    "",
                    off_code.toInt(),
                    VContant.RC_SURRENDER_PURPOSE_CODE.toInt(),
                    rc_number,
                    rcdetails.state_cd.toString(),
                    "","","",remark,"",rcSerialNo,"",permitSerialNo,"",fitnessSerialNo,
                    "","","","","")
                fitnessDraftViewModle.sendReqForRcSurrender(this,rcSurrender)
            }
        })

        //fitnessDraftViewModle.
        fitnessDraftViewModle.rcSurrenderLiveData.observe(this) {

            pDialog.dismiss()
            if (it.apiMessage.statusCode == 200)
            {
                var intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.RC_SURRENDER_RC_CODE)
                intent.putExtra(VContant.RC_SURRENDER_RC_CODE, it.data)
                intent.putExtra(VContant.APP_NO, it.data.applNo)
                intent.putExtra("state_code", rcdetails.state_cd)
                intent.putExtra("rc_number", rc_number)
                intent.putExtra(VContant.PURPOSE_CODE, VContant.RC_SURRENDER_PURPOSE_CODE)
                intent.putExtra("off_code", off_code)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finish()
            }
            else
            {

            }
        }


        fitnessDraftViewModle.rcSurrenderLiveDataError.observe(this) {

            pDialog.dismiss()
        }

    }
}
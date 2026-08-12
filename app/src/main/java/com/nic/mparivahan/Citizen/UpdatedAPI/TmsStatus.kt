package com.nic.mparivahan.Citizen.UpdatedAPI

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityStatusfileBinding
import com.nic.mparivahan.databinding.ActivityTmsStatusBinding

class TmsStatus  : AppCompatActivity() {

    private lateinit var binding: ActivityTmsStatusBinding
    lateinit var session: LanguageKeySession
    lateinit var mContext: Context

    lateinit var mOffenceModel: OffenceModel
    lateinit var mOffenceUpdatedInterface: OffenceUpdatedInterface

    lateinit var pDialog: ProgressDialog
    lateinit var languageSession : LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        getId()

        LanguageChange.tmsStatus(this, binding)

        languageSession = LanguageKeySession(this)
        binding.headerAccHistory.serviceLabel.text = languageSession.getPrefsData(
            LanguageConstants.Police_Response_Status,
            mContext.getString(R.string.police_status)
        )
        binding.headerAccHistory.mvvmBack.setOnClickListener {
            finish()
        }

    }

    private fun getId() {
        binding = ActivityTmsStatusBinding.inflate(layoutInflater)
        setContentView(binding.root)
        mContext = this@TmsStatus

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)


        mOffenceUpdatedInterface = OffenceUpdatedInterface.getInstance(mContext)
        mOffenceModel = ViewModelProvider(
            this, OfffeneFactory(OffenceRepo(mOffenceUpdatedInterface))
        )[OffenceModel::class.java]

        binding.ivSearch.setOnClickListener {
            if(binding.evTmsId.text.isEmpty()){
                popUpMsg("Please enter TMS Id")
            }else if(binding.evTmsId.text.length < 5){
                popUpMsg("Please enter valid TMS Id")
            }else{
                pDialog.show()
                mOffenceModel.getDetails(binding.evTmsId.text.toString().trim())
            }
        }

        mOffenceModel.mDetails.observe(this){
            pDialog.dismiss()
            try{
                if(it.statusCode == "200") {
                    //binding.evTmsId.text.clear()
                    binding.llTms.visibility = View.VISIBLE
                    binding.hospNameText.text = it.hospital_name ?: "N.A"
                    binding.patientDetailsText.text = it.patient_details ?: "N.A"
                    binding.accidentLocationText.text = it.accident_location ?: "N.A"
                    binding.accidentDateText.text = it.accident_datetime ?: "N.A"
                    binding.districtText.text = it.district ?: "N.A"
                    binding.stateText.text = it.state ?: "N.A"
                    binding.policeContactText.text = it.police_contact ?: "N.A"
                    binding.statusText.text = it.approval_status ?: "N.A"

                    binding.genOn.text = it.generated_on ?: "N.A"
                    binding.caseSev.text = it.case_severity ?: "N.A"
                    binding.pendingTime.text = it.pending_time ?: "N.A"


                }else{
                    //binding.evTmsId.text.clear()
                    popUpMsg("No Record found")
                    binding.llTms.visibility = View.GONE
                }
            }catch (e : Exception){
                binding.evTmsId.text.clear()
                binding.llTms.visibility = View.GONE
                popUpMsg("No Record found")
            }
        }

        mOffenceModel.errorMessage.observe(this){
            pDialog.dismiss()
            binding.llTms.visibility = View.GONE
            popUpMsg("No Record found")
        }
    }

    private fun popUpMsg(message: String?) {
        val d = Dialog(this)

        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txtDialog: TextView = d?.findViewById(R.id.pop_up_msg)!!
        val ok: TextView = d?.findViewById(R.id.pop_up_close)!!

        txtDialog.text = message

        ok.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }
}
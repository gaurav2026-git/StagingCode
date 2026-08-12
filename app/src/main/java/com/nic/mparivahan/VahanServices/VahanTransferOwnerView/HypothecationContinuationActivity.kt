package com.nic.mparivahan.VahanServices.VahanTransferOwnerView

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.hypothentication_continuation_activity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.FeesDetailsScreen
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanMandalAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.TalukaDtoResponseModal
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.VahanHypothecationContinuationBinding

class HypothecationContinuationActivity : AppCompatActivity() {

    lateinit var binding: VahanHypothecationContinuationBinding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var rc_number: String
    lateinit var off_code: String
    lateinit var rcdetails: NrvDetails
    lateinit var pDialog: ProgressDialog
    var isFaceless: Boolean = false
    lateinit var languageKeySession: LanguageKeySession
    lateinit var finalOffCodeValue: String

    override fun onBackPressed() {
        VUtility.exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }

    lateinit var aadhar_name: String
    lateinit var aadhar_address: String

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vahan_hypothecation_continuation)
        binding = VahanHypothecationContinuationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        hypothentication_continuation_activity(this, binding)

        retrofitService = VahanProService.getInstance(this)
        rc_number = intent.getStringExtra("RC").toString()
        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()


        if (isFaceless) {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        VContant.setVisbility(isFaceless, binding.rcInd.appMent)


        languageKeySession = LanguageKeySession(this)

        binding.vehicleNumberTv.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        ) + " " + rc_number



        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        binding.vehicleView.paintFlags = binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        binding.vehicleView.setOnClickListener {

            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
            startActivity(intent)
        }

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitService))
        )[VahanProViewModle::class.java]

        try {
            pDialog.show()
            viewModel.getTalukaForAp(
                this,
                VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE,
                rc_number,
                rcdetails.state_cd!!
            )
            viewModel.getHptDetails(this, rc_number)

        } catch (e: Exception) {
            e.printStackTrace()
        }

        viewModel.talukaResponseSucess.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            try {
                if (it.apiMessage.statusCode == 200) {
                    if (it.data.talukaEnabel) {
                        binding.mandalLl.visibility = View.VISIBLE
                        if (it.data.tmTalukDto.size > 0) {
                            val list = it.data.tmTalukDto
                            val selectItem =
                                TalukaDtoResponseModal(0, 0, "", "Select Mandal Name", 0, 0)
                            list.add(0, selectItem)
                            val adapter = VahanMandalAdapter(this, list)
                            binding.mandalSpinner.adapter = adapter
                        }
                    } else {
                        binding.mandalLl.visibility = View.GONE
                    }
                } else {
                    binding.mandalLl.visibility = View.GONE
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModel.talukaResponseFail.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            binding.mandalLl.visibility = View.GONE
        }

        viewModel.newHtpDetailsForLiveData.observe(this) {
            pDialog.dismiss()
            try {
                binding.layoutHypoDetails.visibility = View.VISIBLE
                binding.btnSubmit.visibility = View.VISIBLE

                //  Log.e("Response",it.toString())
                val fncr_name = it.data.hptdetails.fncr_name.toString()
                val fncr_add1 = it.data.hptdetails.fncr_add1.toString()
                val fncr_add2 = it.data.hptdetails.fncr_add2.toString()
                val fncr_add3 = it.data.hptdetails.fncr_add3.toString()
                val fnr_date = it.data.hptdetails.from_dt.toString()
                val hpt_type = it.data.hptdetails.hp_type.toString()

                if (!fncr_name.isNullOrEmpty()) {
                    binding.financerNameTv.text = fncr_name
                } else {
                    binding.financerNameTv.text = "--"
                }
                if (!fncr_add1.isNullOrEmpty()) {
                    binding.financerAddTv.text = fncr_add1 + fncr_add2 + fncr_add3
                }
                if (!fnr_date.isNullOrEmpty()) {
                    binding.financeFromDateTv.text = sutils.dateformatSarthi(fnr_date)
                }
                if (!hpt_type.isNullOrEmpty()) {
                    binding.typeTv.text = hpt_type.toString()

                }

            } catch (e: Exception) {
                binding.layoutHypoDetails.visibility = View.GONE
                binding.btnSubmit.visibility = View.GONE

                validate(this, getString(R.string.service_unavable_please_try))

                e.printStackTrace()
            }
        }

        viewModel.htpDetailsForLiveData.observe(this) {
            pDialog.dismiss()
            try {
                binding.layoutHypoDetails.visibility = View.VISIBLE
                binding.btnSubmit.visibility = View.VISIBLE

                //  Log.e("Response",it.toString())
                val fncr_name = it.fncr_name.toString()
                val fncr_add1 = it.fncr_add1.toString()
                val fncr_add2 = it.fncr_add2.toString()
                val fncr_add3 = it.fncr_add3.toString()
                val fnr_date = it.from_dt.toString()
                val hpt_type = it.hp_type.toString()

                if (!fncr_name.isNullOrEmpty()) {
                    binding.financerNameTv.text = fncr_name
                } else {
                    binding.financerNameTv.text = "--"
                }
                if (!fncr_add1.isNullOrEmpty()) {
                    binding.financerAddTv.text = fncr_add1 + fncr_add2 + fncr_add3
                }
                if (!fnr_date.isNullOrEmpty()) {
                    binding.financeFromDateTv.text = sutils.dateformatSarthi(fnr_date)
                }
                if (!hpt_type.isNullOrEmpty()) {
                    binding.typeTv.text = hpt_type.toString()

                }

            } catch (e: Exception) {
                binding.layoutHypoDetails.visibility = View.GONE
                binding.btnSubmit.visibility = View.GONE

                validate(this, getString(R.string.service_unavable_please_try))

                e.printStackTrace()
            }
        }


        viewModel.htpDetailsForLiveDataError.observe(this) {
            pDialog.dismiss()
            binding.layoutHypoDetails.visibility = View.GONE
            binding.btnSubmit.visibility = View.GONE

            validate(this, getString(R.string.service_unavable_please_try))

        }

        binding.btnSubmit.setOnClickListener {
            if (binding.mandalLl.visibility == View.VISIBLE && binding.mandalSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    "Please select the mandal name",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                finalOffCodeValue = off_code
                if (binding.mandalLl.visibility == View.VISIBLE && binding.mandalSpinner.selectedItemPosition > 0) {
                    val mandalOffCd = binding.mandalSpinner.selectedItem as TalukaDtoResponseModal
                    finalOffCodeValue = mandalOffCd.offCd.toString()
                }
                intent = Intent(this, FeesDetailsScreen::class.java)
                intent.putExtra(
                    VContant.NEXGEN_INTENT_CODE,
                    VContant.HYPOTHECATION_CONTINUATION_CODE
                )
                intent.putExtra(
                    VContant.PURPOSE_CODE,
                    VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE
                )
                intent.putExtra("state_code", rcdetails.state_cd)
                intent?.putExtra("rc_number", rc_number)
                intent?.putExtra("RcDetails", rcdetails)
                intent?.putExtra("off_code", finalOffCodeValue)
                intent.putExtra(VContant.SERVICE_NAME, "Hypothecation Continuation")
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra("RC", rc_number)
                intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)

                startActivity(intent)
                finish()
            }


        }

        binding.topHolder.mvvmBack.setOnClickListener {

            VUtility.exitAppPopUp(
                this,
                languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )

        }
        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }


    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            //  (context as Activity).finish()
        }
        d.show()
    }


}
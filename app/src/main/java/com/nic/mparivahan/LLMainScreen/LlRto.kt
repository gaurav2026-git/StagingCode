package com.nic.mparivahan.LLMainScreen

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Model.GetCurrentRTO.RtosMaster
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.State.CurrentRTOAdapter
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.AadharInterface
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharFactory
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharRepo
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharViewModel
import com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails.FetchLlDetails
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityLlRtoBinding
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants

class LlRto : AppCompatActivity() {

   lateinit var binding: ActivityLlRtoBinding

    var otp: String? = null
    var string: String? = null
    lateinit var sarthiSession: SarthiSession
    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var ll_home: LinearLayout
    private var rtoCd = ""

    lateinit var mContext: Context
    lateinit var sahi_session: SarthiSession
    lateinit var retrofitService: DlServiceInt

    lateinit var langSession: LanguageKeySession

    lateinit var llDetails: FetchLlDetails

    lateinit var mAadharViewModel: AdharViewModel
    lateinit var mAadharInterface: AadharInterface

    lateinit var mRtosMaster: ArrayList<RtosMaster>

    var selectedRtoCd = ""
    var selectedRtoName = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_ll_rto)

        binding = ActivityLlRtoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@LlRto

        initFun()

        LanguageChange.llRtoSelect(this, binding)

        mAadharViewModel.mCheckByState.observe(this) {
            binding.txtServiceSubmit.setInProgress(false)

            // Code for Adhar
            try {
                if (it.ekycRequired.equals("N", true)) {
                    popForAdharOrMobileNo(mContext, llDetails, false)
                } else {
                    popForAdharOrMobileNo(mContext, llDetails, true)
                }
            } catch (e: Exception) {
                pop_up_msg(
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }

//            try {
//                val intent = Intent(mContext, LlMobileOtp::class.java)
//                intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
//                intent.putExtra(MultiServiceConstants.selectedRtoCd, selectedRtoCd)
//                intent.putExtra(MultiServiceConstants.selectedRtoName, selectedRtoName)
//                startActivity(intent)
//            } catch (e: Exception) {
//                e.printStackTrace()
//            }
        }

        mAadharViewModel.errorM.observe(this) {
            binding.txtServiceSubmit.setInProgress(false)
            pop_up_msg(
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )
        }


        binding.newIvDown.setOnClickListener {
            binding.newCurrentRto.performClick()
        }

        binding.txtServiceSubmit.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {

                var serviceCode = 0

                if (sarthiSession.getCode() == MultiServiceConstants.FZT) {
                    serviceCode = 502
                } else if (sarthiSession.getCode() == MultiServiceConstants.FZF) {
                    serviceCode = 504
                } else if (sarthiSession.getCode() == MultiServiceConstants.FSF) {
                    serviceCode = 574
                } else {
                    serviceCode = sarthiSession.getStateCode().toInt()
                }

                if (selectedRtoCd == MultiServiceConstants.ZERO) {
                    Toast.makeText(
                        applicationContext,
                        langSession.getPrefsData(
                            LanguageConstants.SELECT_RTO,
                            getString(R.string.please_select_rto)
                        ),
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    binding.txtServiceSubmit.setInProgress(true)

                    /*
                                        try {
                                            val intent = Intent(mContext, LlMobileOtp::class.java)
                                            intent.putExtra("LLDetails", llDetails)
                                            startActivity(intent)
                                            finish()
                                        } catch (e: Exception) {
                                            e.printStackTrace()
                                        }
                    */
                    if(Contstant.Nexgendebug){
                        popForAdharOrMobileNo(mContext, llDetails, true)
                    }else{
                        mAadharViewModel.checkAdhar(
                            sarthiSession.getStateCode(),
                            serviceCode, selectedRtoCd
                        )
                    }
                }
            } else {
                Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.msg_no_internet)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            }
        }



        binding.txtServiceCancel.setOnClickListener {
            finish()
        }

        dlServicesViewModel.mCurrentRTO.observe(this) {
            binding.progressBarAct.visibility = View.GONE

            try {
                if (it.status_code.equals(MultiServiceConstants.DZ, ignoreCase = true)) {

                    binding.ivDown.isClickable = true
                    mRtosMaster = it.RtosMaster as ArrayList<RtosMaster>
                    mRtosMaster.add(
                        0,
                        RtosMaster(
                            langSession.getPrefsData(
                                LanguageConstants.SELECT_RTO,
                                getString(R.string.please_select_rto)
                            )!!, "0"
                        )
                    )
                    val adapter =
                        CurrentRTOAdapter(this, mRtosMaster as ArrayList<RtosMaster?>?)
                    binding.newCurrentRto.adapter = adapter
                    var rtoPosition = 0
                    for (i in mRtosMaster.indices) {
                        if (rtoCd == mRtosMaster[i].rto_code) {
                            rtoPosition = i
                            break
                        }
                    }
                    if (rtoPosition > 0) {
                        binding.newCurrentRto.setSelection(rtoPosition)
                    }
                    binding.newCurrentRto.isEnabled = true
                    binding.newCurrentRto.isClickable = true

                } else {
                    mRtosMaster = it.RtosMaster as ArrayList<RtosMaster>
                    mRtosMaster.add(
                        0,
                        RtosMaster(
                            langSession.getPrefsData(
                                LanguageConstants.SELECT_RTO,
                                getString(R.string.please_select_rto)
                            )!!, "0"
                        )
                    )
                    val adapter = CurrentRTOAdapter(this, mRtosMaster as ArrayList<RtosMaster?>?)
                    binding.newCurrentRto.adapter = adapter
                    var rtoPosition = 0
                    for (i in mRtosMaster.indices) {
                        if (rtoCd == mRtosMaster[i].rto_code) {
                            rtoPosition = i
                            break
                        }
                    }
                    if (rtoPosition > 0) {
                        binding.newCurrentRto.setSelection(rtoPosition)
                    }
                }
            } catch (error: Exception) {
                binding.progressBarAct.visibility = View.GONE
                pop_up_msg(
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }

        dlServicesViewModel.mErrorCurrentRTO.observe(this) {
            binding.progressBarAct.visibility = View.GONE
            pop_up_msg(
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )
        }


    }

    @SuppressLint("SetTextI18n")
    private fun initFun() {

        sahi_session = SarthiSession(this)
        langSession = LanguageKeySession(this)

        retrofitService = DlServiceInt.getDlInstance(mContext)

        sarthiSession = SarthiSession(this)

        mAadharInterface = AadharInterface.getInstance(mContext)
        mAadharViewModel = ViewModelProvider(
            this,
            AdharFactory(AdharRepo(mAadharInterface))
        )[AdharViewModel::class.java]

        dlServicesViewModel = ViewModelProvider(
            this,
            DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        )[DlServicesViewModel::class.java]

        try {
            llDetails = intent.getSerializableExtra(MultiServiceConstants.LLDetails) as FetchLlDetails

            binding.state.text = llDetails.State.StateName

            if (llDetails.RTO!!.RTOCd != null) {
                binding.rto.text = llDetails.RTO!!.RTOName
                rtoCd = llDetails.RTO!!.RTOCd!!
                selectedRtoCd = llDetails.RTO!!.RTOCd!!
                selectedRtoName = llDetails.RTO!!.RTOName!!
            } else {
                binding.rto.text = MultiServiceConstants.NA
                rtoCd = ""
                selectedRtoCd = ""
                selectedRtoName = MultiServiceConstants.NA
            }



            if (Utility.isNotNullEmpty(llDetails.State.stCd)) {
                binding.progressBarAct.visibility = View.GONE
                dlServicesViewModel.getCurrentRTO(mContext, llDetails.State.stCd)
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }

        binding.dlServiceNew.text = sarthiSession.getName()
        binding.dlNumberNew.text = "LL No. : " + llDetails.learningLicence.trim()

        binding.newCurrentRto.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                selectedRtoName = mRtosMaster[i].rto_name
                selectedRtoCd = mRtosMaster[i].rto_code
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par)
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, MultiServiceConstants.OK)


        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    fun popForAdharOrMobileNo(context: Context, llDetails: FetchLlDetails, vis: Boolean) {
        val d = Dialog(context)
        d.setContentView(R.layout.vahan_process_diloge)
        d.setCanceledOnTouchOutside(true)
        d.setCancelable(true)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.window?.attributes?.windowAnimations = R.style.PauseDialogAnimation

        val process_with_Adhar = d.findViewById(R.id.process_with_Adhar) as TextView
        val process_with_mobile = d.findViewById(R.id.process_with_mobile) as TextView

        if (vis) {
            process_with_Adhar.visibility = View.VISIBLE
        } else {
            process_with_Adhar.visibility = View.GONE
        }


        process_with_Adhar.setOnClickListener {
            d.dismiss()
            try {
                val intent = Intent(mContext, LlAdharOtp::class.java)
                intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                intent.putExtra(MultiServiceConstants.selectedRtoCd, selectedRtoCd)
                intent.putExtra(MultiServiceConstants.selectedRtoName, selectedRtoName)
                startActivity(intent)
            } catch (e: Exception) {
                Log.d("valueListActivity", e.localizedMessage)
            }

        }

        process_with_mobile.setOnClickListener {
            d.dismiss()

            try {
                val intent = Intent(mContext, LlMobileOtp::class.java)
                intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                intent.putExtra(MultiServiceConstants.selectedRtoCd, selectedRtoCd)
                intent.putExtra(MultiServiceConstants.selectedRtoName, selectedRtoName)
                startActivity(intent)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        d.show()
    }

}
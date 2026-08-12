package com.nic.mparivahan.ClServicesMainScreens

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.TextView
import android.widget.Toast
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Model.GetCurrentRTO.RtosMaster
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.State.CurrentRTOAdapter
import com.nic.mparivahan.DLServicesAuth.State.CurrentStateAdapter
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityClRtoSelectBinding
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.sarathiStateApi.StateMaster

class ClRtoSelect : AppCompatActivity() {

    private lateinit var rtoSelectBinding: ActivityClRtoSelectBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var langSession: LanguageKeySession

    lateinit var state_list: ArrayList<StateMaster>
    lateinit var mRtosMaster: ArrayList<RtosMaster>
    lateinit var sahi_session: SarthiSession

    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var retrofitService: DlServiceInt

    lateinit var state_code: String
    lateinit var state_name: String

    lateinit var dlValue: String
    lateinit var dobValue: String
    lateinit var fatherName: String
    lateinit var clName: String
    lateinit var clPhoto: String
    lateinit var rto_code: String
    lateinit var mobileNumber: String
    var rto_name = MultiServiceConstants.NA

    var address: String = ""
    var issuing_authority: String = ""
    var validity: String = ""
    var cl_Status: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cl_rto_select)

        initView()
        LanguageChange.clRtoSelect(this, rtoSelectBinding)
        rtoSelectBinding.dlNumberNew.text = dlValue
        dlServicesViewModel.mCurrentStateSarathi.observe(this, androidx.lifecycle.Observer {

            try {
                if (it.status_code.equals(MultiServiceConstants.DZ, ignoreCase = true)) {
                    state_list = it.StateMaster as ArrayList<StateMaster>

                    val adapter = CurrentStateAdapter(this, state_list as ArrayList<StateMaster?>?)
                    rtoSelectBinding.currentState.adapter = adapter

                    for (counter in 0 until state_list.size) {

                        if (sahi_session.getStateCode().equals(MultiServiceConstants.OR, ignoreCase = true)
                            && state_list[counter].state_code.trim().equals(MultiServiceConstants.OD, ignoreCase = true)
                        ) {
                            rtoSelectBinding.currentState.setSelection(counter)
                            break
                        } else {
                            if (sahi_session.getStateCode() == state_list[counter].state_code.trim()) {
                                state_name = state_list[counter].state_name
                                rtoSelectBinding.currentState.setSelection(counter)
                                break
                            }
                        }
                    }

                    rtoSelectBinding.currentState.isEnabled = false;
                    rtoSelectBinding.currentState.isClickable = false

                } else {
                    state_list = ArrayList<StateMaster>()
                    state_list.add(0, StateMaster(MultiServiceConstants.Select_State, MultiServiceConstants.ZERO))
                    val adapter = CurrentStateAdapter(this, state_list as ArrayList<StateMaster?>?)
                    rtoSelectBinding.currentState.adapter = adapter
                }
            } catch (error: Exception) {
                Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            }
        })

        dlServicesViewModel.mErrorCurrentStateSarathi.observe(this, androidx.lifecycle.Observer {

            Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                ),
                Toast.LENGTH_LONG
            ).show()
        })

        rtoSelectBinding.currentState.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                    if (i == 0) {
                        state_code = MultiServiceConstants.ZERO
                    } else {
                        try {
                            state_code = state_list[i].state_code
                            state_name = state_list[i].state_name
                            dlServicesViewModel.getCurrentRTO(this@ClRtoSelect,state_code)

                        } catch (e: Exception) {
                            e.localizedMessage
                        }
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }

        rtoSelectBinding.currentRto.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                    if (i == 0) {
                        rto_code = MultiServiceConstants.ZERO
                    }else {
                        rto_name = mRtosMaster[i].rto_name
                        rto_code = mRtosMaster[i].rto_code
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }



        dlServicesViewModel.mCurrentRTO.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            try {
                if (it.status_code.equals(MultiServiceConstants.DZ, ignoreCase = true)) {

                    mRtosMaster = it.RtosMaster as ArrayList<RtosMaster>
                    mRtosMaster.add(
                        0,
                        RtosMaster(
                            langSession.getPrefsData(
                                LanguageConstants.SELECT_RTO,
                                getString(R.string.please_select_rto)
                            )!!, MultiServiceConstants.ZERO
                        )
                    )
                    val adapter = CurrentRTOAdapter(this, mRtosMaster as ArrayList<RtosMaster?>?)
                    rtoSelectBinding.currentRto.adapter = adapter

                    rtoSelectBinding.currentRto.isEnabled = true;
                    rtoSelectBinding.currentRto.isClickable = true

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
                    rtoSelectBinding.currentRto.adapter = adapter
                }
            } catch (error: Exception) {
                pop_up_msg(
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        })

        dlServicesViewModel.mErrorCurrentRTO.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            pop_up_msg(
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )
        })

        rtoSelectBinding.txtServiceCancel.setOnClickListener {
            finish()
        }

        rtoSelectBinding.txtServiceSubmit.setOnClickListener {
//            Log.d("stateRto", "$state_name-$state_code-$rto_name-$rto_code")
            //if (rto_code.equals("0", true) && state_code.trim() != "DL") {
            if (rto_code.equals("0", true)) {
                pop_up_msg(MultiServiceConstants.select_rto)
            } else {
                try{
                    val intent = Intent(this, MobileOtpScreen::class.java)
                    intent.putExtra(MultiServiceConstants.dlValue, dlValue)
                    intent.putExtra(MultiServiceConstants.dobValue, dobValue)
                    intent.putExtra(MultiServiceConstants.fatherName, fatherName)
                    intent.putExtra(MultiServiceConstants.clName, clName)
                    intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
                    intent.putExtra(MultiServiceConstants.stateCode, state_code)
                    intent.putExtra(MultiServiceConstants.stateName, state_name)
                    intent.putExtra(MultiServiceConstants.rtoCode, rto_code)
                    intent.putExtra(MultiServiceConstants.rtoName, rto_name)
                    intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
                    intent.putExtra(MultiServiceConstants.mobileNumber, mobileNumber)

                    intent.putExtra(MultiServiceConstants.address, address).toString()
                    intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
                    intent.putExtra(MultiServiceConstants.validity, validity).toString()
                    intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

                    startActivity(intent)
                    finish()

                }catch (e : Exception){}
            }
        }
    }

    private fun initView() {

        mContext = this@ClRtoSelect
        langSession = LanguageKeySession(mContext)
        sahi_session = SarthiSession(mContext)

        rtoSelectBinding = ActivityClRtoSelectBinding.inflate(layoutInflater)
        setContentView(rtoSelectBinding.root)

        retrofitService = DlServiceInt.getDlInstance(mContext)

        pDialog = ProgressDialog(mContext)

        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)


        dlServicesViewModel = ViewModelProvider(
            this,
            DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        ).get(DlServicesViewModel::class.java)

        pDialog.show()
        dlServicesViewModel.getCurrentState(this@ClRtoSelect)


        try {
            dobValue = intent.getStringExtra(MultiServiceConstants.dobValue).toString()
            dlValue = intent.getStringExtra(MultiServiceConstants.dlValue).toString()
            fatherName = intent.getStringExtra(MultiServiceConstants.fatherName).toString()
            clName = intent.getStringExtra(MultiServiceConstants.clName).toString()
            clPhoto = intent.getStringExtra(MultiServiceConstants.clPhoto).toString()
            mobileNumber = intent.getStringExtra(MultiServiceConstants.mobileNumber).toString()

            address = intent.getStringExtra(MultiServiceConstants.address).toString()
            issuing_authority = intent.getStringExtra(MultiServiceConstants.issuing_authority).toString()
            validity = intent.getStringExtra(MultiServiceConstants.validity).toString()
            cl_Status = intent.getStringExtra(MultiServiceConstants.cl_Status).toString()

        } catch (e: Exception) {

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
}
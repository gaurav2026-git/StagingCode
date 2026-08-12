package com.nic.mparivahan.pmRahatPack.views

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Account.Adapter.StateAdapter
import com.nic.mparivahan.Account.Model.State
import com.nic.mparivahan.R
import com.nic.mparivahan.databinding.ActivityNodalOfficerBinding
import com.nic.mparivahan.pmRahatPack.adapters.NodalAdapter
import com.nic.mparivahan.pmRahatPack.models.PmRahatFactory
import com.nic.mparivahan.pmRahatPack.models.PmRahatInterface
import com.nic.mparivahan.pmRahatPack.models.PmRahatModel
import com.nic.mparivahan.pmRahatPack.models.PmRahatRepo
import com.nic.mparivahan.pmRahatPack.pojos.MparStateNodal

class NodalOfficer : AppCompatActivity() {

    private lateinit var binding: ActivityNodalOfficerBinding

    private lateinit var mPmRahatModel: PmRahatModel
    private lateinit var mPmRahat: PmRahatInterface
    lateinit var mContext: Context
    lateinit var mMparStateNodal: ArrayList<MparStateNodal>
    lateinit var pDialog: ProgressDialog
    private lateinit var stateList: ArrayList<State>
    private var selectedStateCode: String = "0"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_nodal_officer)
        binding = ActivityNodalOfficerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        mContext = this@NodalOfficer

        intUI()

        binding.mHeader.serviceLabel.text = getString(R.string.state_nodal)
        binding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }
    }

    private fun intUI() {

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")

        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)


        mPmRahat = PmRahatInterface.getInstance(mContext)
        mPmRahatModel = ViewModelProvider(
            this,
            PmRahatFactory(PmRahatRepo(mPmRahat))
        )[PmRahatModel::class.java]

        mPmRahatModel.mNodalApi.observe(this) {
            pDialog.cancel()
            try{
                if (it.statusCode == "MSTR001") {
                    binding.recyclerNodal.layoutManager = LinearLayoutManager(this)
                    binding.recyclerNodal.adapter = null

                    mMparStateNodal = it.mparStateNodalList
                    val adapter = NodalAdapter(mList = mMparStateNodal)
                    binding.recyclerNodal.adapter = adapter
                }else{
                    popUpMsg("No Record(s) Found")
                }
            }catch (e : Exception){
                popUpMsg("No Record(s) Found")
            }
        }

        mPmRahatModel.errorM.observe(this){
            pDialog.cancel()
            popUpMsg("No Record(s) Found")
        }


        pDialog.show()
        mPmRahatModel.getStateMaster()

        mPmRahatModel.mState.observe(this) {
            pDialog.dismiss()

            try {
                if (it.statusCode.equals("MSTR001", ignoreCase = true)) {

                    pDialog.dismiss()

                    stateList = it.states
                    stateList.sort()

                    if (stateList[0].stateCode != "0") {
                        stateList.add(0, State("Select State", "0",
                            isSentinal = false,
                            isAndroid = false,
                            isNgmp = 1
                        ))
                        if (stateList.size > 1) {
                            stateList.add(stateList[1])
                        }
                    }
                    val adapter = StateAdapter(mContext, stateList as ArrayList<State?>?)
                    binding.pmStateSpinner.adapter = adapter
                } else {
                    pDialog.dismiss()
                    stateFunction()
                }
            } catch (error: Exception) {
                pDialog.dismiss()
                stateFunction()
                error.printStackTrace()
                popUpMsg("No Record(s) Found")
            }

        }

        binding.idSubmit.setOnClickListener {
            if (!selectedStateCode.isNullOrEmpty() && selectedStateCode!="0") {
                pDialog.show()
                mPmRahatModel.nodalRequestApi(selectedStateCode!!)
            } else {
                popUpMsg("Please select a valid state")
            }
        }


        binding.pmStateSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    selectedStateCode = if (stateList.isNotEmpty() && stateList[i].stateCode != "0") {
                        stateList[i].stateCode
                    } else {
                        "0"
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }

    }

    private fun stateFunction() {
        stateList.add(0, State("Select State", "0",
            isSentinal = false,
            isAndroid = false,
            isNgmp = 1
        ))
        val adapter = StateAdapter(mContext, stateList as ArrayList<State?>?)
        binding.pmStateSpinner.adapter = adapter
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
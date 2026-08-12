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
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanDisAdapter
import com.nic.mparivahan.VahanServices.VahanModel.DistictModleItem
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityListDistrictBinding
import com.nic.mparivahan.pmRahatPack.adapters.DisAdapter
import com.nic.mparivahan.pmRahatPack.models.PmRahatFactory
import com.nic.mparivahan.pmRahatPack.models.PmRahatInterface
import com.nic.mparivahan.pmRahatPack.models.PmRahatModel
import com.nic.mparivahan.pmRahatPack.models.PmRahatRepo
import com.nic.mparivahan.pmRahatPack.pojos.MparStateDistrict

class ListDistrict : AppCompatActivity() {


    private lateinit var binding: ActivityListDistrictBinding
    private lateinit var mPmRahatModel: PmRahatModel
    private lateinit var mPmRahat: PmRahatInterface
    lateinit var mContext: Context
    private lateinit var stateList: ArrayList<State>
    lateinit var mMparStateDistrict: ArrayList<MparStateDistrict>

    lateinit var pDialog: ProgressDialog

    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    private var districtCode: Int = 0
    private var selectedStateCode: String = "0"

    lateinit var districtList: ArrayList<DistictModleItem>
    lateinit var langSession: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_list_district)
        binding = ActivityListDistrictBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@ListDistrict
        binding.mHeader.serviceLabel.text = getString(R.string.collect_details)
        binding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }
        intUI()
    }

    private fun intUI() {

        langSession = LanguageKeySession(this@ListDistrict)
        retrofitService = VahanProService.getInstance(mContext)
        viewModel = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitService))
        )[VahanProViewModle::class.java]

        mPmRahat = PmRahatInterface.getInstance(mContext)
        mPmRahatModel = ViewModelProvider(
            this,
            PmRahatFactory(PmRahatRepo(mPmRahat))
        )[PmRahatModel::class.java]

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")

        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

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
                        stateList.add(
                            0, State(
                                "Select State", "0",
                                isSentinal = false,
                                isAndroid = false,
                                isNgmp = 1
                            )
                        )

                    }
                    val adapter = StateAdapter(mContext, stateList as ArrayList<State?>?)
                    binding.pmStateSpinner.adapter = adapter
                } else {
                    pDialog.dismiss()
                    stateFunction()
                }
            } catch (error: Exception) {
                pDialog.dismiss()
                error.printStackTrace()
                stateFunction()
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

                    selectedStateCode =
                        if (stateList.isNotEmpty() && stateList[i].stateCode != "0") {
                            stateList[i].stateCode
                        } else {
                            "0"
                        }

                    if (stateList[i].stateCode != "0") {
                        pDialog.show()
                        viewModel.getdist(mContext, selectedStateCode)

                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }


        mPmRahatModel.mGetDistrictList.observe(this) {

            pDialog.cancel()
            try {
                if (it.statusCode == "MSTR001") {
                    binding.recyclerDis.layoutManager = LinearLayoutManager(this)
                    binding.recyclerDis.adapter = null

                    mMparStateDistrict = it.mparStateDistrictList
                    val adapter = DisAdapter(mList = mMparStateDistrict, langSession, mContext)
                    binding.recyclerDis.adapter = adapter
                } else {
                    popUpMsg("No Record(s) Found")
                    mMparStateDistrict = it.mparStateDistrictList
                    val adapter = DisAdapter(mList = mMparStateDistrict, langSession, mContext)
                    binding.recyclerDis.adapter = adapter
                }
            } catch (e: Exception) {
                popUpMsg("No Record(s) Found")
            }
        }

        mPmRahatModel.errorM.observe(this) {
            pDialog.cancel()
            popUpMsg("No Record(s) Found")
        }

        viewModel.disLiveData.observe(this) {

            pDialog.dismiss()

            try {

                districtList = it

                if (districtList[0].dist_cd != 0) {
                    districtList.add(
                        0,
                        DistictModleItem("Select District", 0, "Select District")
                    )

                }
                val adapter = VahanDisAdapter(mContext, districtList)
                binding.pmDistrictSpinner.adapter = adapter

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        binding.pmDistrictSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {

                    districtCode = if (districtList.isNotEmpty() && districtList[i].dist_cd != 0) {
                        districtList[i].dist_cd
                    } else {
                        0
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }


        binding.idSubmit.setOnClickListener {
            if (selectedStateCode == "0") {
                popUpMsg(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_SEL_STATE, this.getString(
                            R.string.please_selecr_State
                        )
                    )
                )
            } else if (districtCode == 0) {
                popUpMsg(
                    langSession.getPrefsData(
                        LanguageConstants.district_error_msg, "Please select District"
                    )
                )
            } else {
                pDialog.show()
                mPmRahatModel.disOfficeApi(selectedStateCode, districtCode)
            }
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

    private fun stateFunction() {

        stateList.sort()
        stateList.add(
            0, State(
                "Select State", "0",
                isSentinal = false,
                isAndroid = false,
                isNgmp = 1
            )
        )
        val adapter = StateAdapter(mContext, stateList as ArrayList<State?>?)
        binding.pmStateSpinner.adapter = adapter
    }
}

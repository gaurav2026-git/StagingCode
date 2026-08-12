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
import com.nic.mparivahan.Account.CitizenLogin
import com.nic.mparivahan.Account.GenerateSecurity
import com.nic.mparivahan.Account.Model.SecurityViewModal
import com.nic.mparivahan.Account.Model.State
import com.nic.mparivahan.Account.NewUserIdRequest
import com.nic.mparivahan.Account.Repository.SecurityRepo
import com.nic.mparivahan.Account.SecurityFactory
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityGroDetailsBinding
import com.nic.mparivahan.pmRahatPack.adapters.DisAdapter
import com.nic.mparivahan.pmRahatPack.adapters.GeoAdapter
import com.nic.mparivahan.pmRahatPack.adapters.GeoDisAdapter
import com.nic.mparivahan.pmRahatPack.models.PmRahatFactory
import com.nic.mparivahan.pmRahatPack.models.PmRahatInterface
import com.nic.mparivahan.pmRahatPack.models.PmRahatModel
import com.nic.mparivahan.pmRahatPack.models.PmRahatRepo
import com.nic.mparivahan.pmRahatPack.pojos.MparDistrict
import com.nic.mparivahan.pmRahatPack.pojos.MparStateDistrict
import com.nic.mparivahan.pmRahatPack.pojos.MparStateGro

class GroDetails : AppCompatActivity() {

    private lateinit var binding: ActivityGroDetailsBinding
    private lateinit var mPmRahatModel: PmRahatModel
    private lateinit var mPmRahat: PmRahatInterface
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var mMparStateGro: ArrayList<MparStateGro>
    private lateinit var stateList: ArrayList<State>

    private var districtCode: String = "0"
    private var selectedStateCode: String = "0"
    lateinit var districtList: ArrayList<MparDistrict>
    lateinit var langSession: LanguageKeySession
    lateinit var mMparStateDistrict: ArrayList<MparStateDistrict>


    private lateinit var mSecurityViewModal: SecurityViewModal
    private lateinit var mGenerateSecurity: GenerateSecurity

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_gro_details)
        binding = ActivityGroDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@GroDetails
        intUI()

        LanguageChange.groDetails(this, binding)

        binding.mHeader.serviceLabel.text = langSession.getPrefsData(
            LanguageConstants.grievance_redressal_officer,
            mContext.getString(R.string.gro)
        )
        binding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

/*        mGenerateSecurity = GenerateSecurity.getInstance(this@GroDetails)
        mSecurityViewModal = ViewModelProvider(
            this,
            SecurityFactory(SecurityRepo(mGenerateSecurity))
        )[SecurityViewModal::class.java]

        var request = generateRequest()
        mSecurityViewModal.generateUserIdApi(request)*/


    }

    private fun intUI() {
        mPmRahat = PmRahatInterface.getInstance(mContext)

        langSession = LanguageKeySession(mContext)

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


        mPmRahatModel.mGeo.observe(this) {

            pDialog.dismiss()

            try {

                if (it.statusCode == "MSTR001") {

                    binding.groText.visibility = View.VISIBLE
                    binding.recyclerGeo.visibility = View.VISIBLE

                    binding.recyclerGeo.layoutManager = LinearLayoutManager(this)
                    binding.recyclerGeo.adapter = null

                    mMparStateGro = it.mparStateGroList
                    val adapter = GeoAdapter(mList = mMparStateGro, langSession, mContext)
                    binding.recyclerGeo.adapter = adapter

                    mPmRahatModel.disOfficeApi(selectedStateCode, districtCode.toInt())

                } else {
                    popUpMsg(it.statusDesc)
                    groFunction()
                }

            } catch (e: Exception) {

                popUpMsg(MultiServiceConstants.Service_temporary_unavailable)
                groFunction()

            }
        }

        mPmRahatModel.errorM.observe(this) {
            pDialog.cancel()
            groFunction()
            popUpMsg(MultiServiceConstants.Service_temporary_unavailable)
        }


        mPmRahatModel.mGetDistrictList.observe(this) {

            pDialog.dismiss()

            try {

                if (it.statusCode == "MSTR001") {

                    binding.recyclerDis.visibility = View.VISIBLE

                    binding.recyclerDis.layoutManager = LinearLayoutManager(this)
                    binding.recyclerDis.adapter = null

                    mMparStateDistrict = it.mparStateDistrictList
                    val adapter = DisAdapter(mList = mMparStateDistrict, langSession, mContext)
                    binding.recyclerDis.adapter = adapter

                } else {
                    binding.recyclerDis.visibility = View.GONE
                    popUpMsg(it.statusDesc)
                }

            } catch (e: Exception) {
                binding.recyclerDis.visibility = View.GONE
                popUpMsg(MultiServiceConstants.Service_temporary_unavailable)
            }
        }

        mPmRahatModel.errorM.observe(this) {
            pDialog.cancel()
            binding.recyclerDis.visibility = View.GONE
            popUpMsg(MultiServiceConstants.Service_temporary_unavailable)
        }

        mPmRahatModel.mDistictListApi.observe(this) {
            pDialog.dismiss()

            try {

                districtList = it.mparDistricts

                if (districtList[0].districtLgdCode != "0") {
                    districtList.add(
                        0,
                        MparDistrict("0", "Select District", 0, 0, "", "")
                    )

                }
                val adapter = GeoDisAdapter(mContext, districtList)
                binding.pmDistrictSpinner.adapter = adapter

            } catch (e: Exception) {
                e.printStackTrace()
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
                        mPmRahatModel.getDistMasterList(selectedStateCode)
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }

        binding.pmDistrictSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {

                    districtCode =
                        if (districtList.isNotEmpty() && districtList[i].districtLgdCode != "0") {
                            districtList[i].districtLgdCode
                        } else {
                            "0"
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
            } else if (districtCode == "0") {
                popUpMsg(
                    langSession.getPrefsData(
                        LanguageConstants.district_error_msg, "Please select District"
                    )
                )
            } else {
                pDialog.show()
                mPmRahatModel.geoRequestApi(selectedStateCode, districtCode.toInt())
            }
        }
    }

    private fun groFunction() {
        binding.groText.visibility = View.GONE
        binding.recyclerGeo.visibility = View.GONE
        binding.recyclerDis.visibility = View.GONE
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

/*    private fun generateRequest(): NewUserIdRequest {
        val mm = UserSessionManager(this@GroDetails)

        return NewUserIdRequest(
            citizenLogin = CitizenLogin(
                ctzRecordId = mm.getID().toInt(),
                ctzMobile = mm.getMobileNo()
            ),
            recordId = 48,
            mid = mm.getMobileNo(),
            cgid = "6878751987"
        )
    }*/
}
package com.nic.mparivahan.VahanServices.SpecialPermit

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
import android.widget.ArrayAdapter
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicateFitnessService
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessReprositry.VahanDupFitnessRespository
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFactoryFitnessCertificate
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFitessViewModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.PermitAdapter.TemPermitPeriodModeAdapter
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.PassangerResultActivity
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.VaSplPassengerdto
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.getPeriodMode
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.databinding.ActivitySpDetailsBinding

class SPermitDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySpDetailsBinding
    lateinit var fitnessDraftViewModle: VahanFitessViewModle
    lateinit var fitnessService: DuplicateFitnessService
    lateinit var languageKeySession: LanguageKeySession
    lateinit var pDialog: ProgressDialog

    //Intent Value
    private var natureOfGoodsArrayList: ArrayList<String> = java.util.ArrayList()
    private var validFromDate = ""
    private var validUptoDate = ""
    private var periodModeSelectedValue = ""
    private var periodCountValue = ""
    private var selectedServiceType = ""
    private var allotmentOffice = ""
    private var routeLength = ""

    private var selectedGoodsNature = ""
    private var selectedGoods = ""
    var passangeList: ArrayList<VaSplPassengerdto> = ArrayList()
    var isPassangerListAttach: Boolean = false

    lateinit var rc_number:String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySpDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails


        if (intent.hasExtra("natureOfGoods"))
            natureOfGoodsArrayList = intent.getStringArrayListExtra("natureOfGoods")!!

        if (intent.hasExtra("allotmentOffice"))
            allotmentOffice = intent.getStringExtra("allotmentOffice")!!

        if (intent.hasExtra("validFromDate"))
            validFromDate = intent.getStringExtra("validFromDate")!!

        if (intent.hasExtra("periodMode"))
            periodModeSelectedValue = intent.getStringExtra("periodMode")!!

        if (intent.hasExtra("periodCount"))
            periodCountValue = intent.getStringExtra("periodCount")!!

        if (intent.hasExtra("validUpto"))
            validUptoDate = intent.getStringExtra("validUpto")!!

        if (intent.hasExtra("serviceType"))
            selectedServiceType = intent.getStringExtra("serviceType")!!

        if (intent.hasExtra("routeLength"))
            routeLength = intent.getStringExtra("routeLength")!!

        if (intent.hasExtra("addPassangerEnable")) {
            val addPassengerEnable = intent.getBooleanExtra("addPassangerEnable", false)

            if (addPassengerEnable) {
                isPassangerListAttach = true
                binding.addPasander.visibility = View.VISIBLE
            } else {
                isPassangerListAttach = false
                binding.addPasander.visibility = View.GONE
            }
        }

        Log.e("Valid From", validFromDate)

        languageKeySession = LanguageKeySession(this)
        fitnessService = DuplicateFitnessService.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            languageKeySession.getPrefsData(
                LanguageConstants.label_challan_please_wait, this.getString(
                    R.string.loading_msg
                )
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        initUI()

        fitnessDraftViewModle.goodsTypeLiveData.observe(this)
        {
            pDialog.dismiss()
            if (it.apiMessage.statusCode == 200) {
                val Goods = it.data.goodsType as ArrayList<String>
                Goods.add(0, "Select Goods")
                val goodsAdapter = TemPermitPeriodModeAdapter(this, Goods)
                binding.goodsSpn.adapter = goodsAdapter

            }

        }

        fitnessDraftViewModle.goodsTypeLiveDataError.observe(this){
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
        }

        fitnessDraftViewModle.saveDraftAppSpPermitErrorData.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
        }

        fitnessDraftViewModle.saveDraftAppSpPermitSuccessData.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()
                if (it.apiMessage!!.statusCode == 200)
                {
                  //  msgPopUp(this@SPermitDetailsActivity, it.apiMessage.developerMessage)
                    val intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                    intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.SPEICAL_PERMIT_CODE)
                    intent.putExtra(VContant.SPEICAL_PERMIT_CODE, it.data)
                    intent.putExtra(VContant.APP_NO, it.data?.applNo)
                    intent.putExtra("state_code", rcdetails?.state_cd)
                    intent.putExtra("rc_number", rc_number)
                    intent.putExtra(VContant.PURPOSE_CODE, VContant.SPEICAL_PERMIT_PURPOSE_CODE)
                    intent.putExtra("off_code", off_code)
                    intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("RcDetails", rcdetails)
                    intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                    intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                    startActivity(intent)
                    finishAffinity()

                }
                else if (it.apiMessage.statusCode == 400 || it.apiMessage.statusCode == 404)
                {
                    if (it.apiMessage.developerMessage.isNotEmpty())
                    {
                        msgPopUp(this@SPermitDetailsActivity, it.apiMessage.developerMessage)
                    }
                }
            }catch (e: Exception){
                e.printStackTrace()
                if (pDialog.isShowing)
                    pDialog.dismiss()
            }
        }
    }

    private fun initUI() {
        val service_name = VContant.service_name(this, VContant.SPEICAL_PERMIT_PURPOSE_CODE)
        binding.topHolder.vahanServiceLable.text = service_name
        fitnessDraftViewModle = ViewModelProvider(
            this, VahanFactoryFitnessCertificate(
                VahanDupFitnessRespository(fitnessService)
            )
        )[VahanFitessViewModle::class.java]

        if (validUptoDate !== "")
            binding.validUptoValue.text = validUptoDate

        if (natureOfGoodsArrayList.size > 0) {
            natureOfGoodsArrayList.add(0, "Select Nature of  Goods")
            val adapter = ArrayAdapter<Any?>(
                this,
                android.R.layout.simple_spinner_item, natureOfGoodsArrayList as List<Any?>
            )
            adapter.setDropDownViewResource(
                android.R.layout
                    .simple_spinner_dropdown_item
            )
            binding.natureOfGoodSpn.adapter = adapter
        }

        binding.natureOfGoodSpn.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                    selectedGoodsNature = adapterView.getItemAtPosition(i) as String

                    if (binding.natureOfGoodSpn.selectedItemPosition != 0) {
                        pDialog.show()
                        fitnessDraftViewModle.forGoodsType(
                            this@SPermitDetailsActivity,
                            binding.natureOfGoodSpn.selectedItem.toString(),
                            "UP"
                        )
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }

        binding.goodsSpn.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                    selectedGoods = adapterView.getItemAtPosition(i) as String

                    if (selectedGoods.equals("OTHER", true)) {
                        binding.otherGoodsDetailsTv.visibility = View.VISIBLE
                        binding.otherGoodsDetailEt.visibility = View.VISIBLE
                    } else {
                        binding.otherGoodsDetailsTv.visibility = View.GONE
                        binding.otherGoodsDetailEt.visibility = View.GONE
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }

        binding.addPasander.setOnClickListener {
            val intent = Intent(this, PassangerResultActivity::class.java)
            intent.putExtra("PassagerList", passangeList)
            intent.putExtra("SeatingCap", "4")
            getResult.launch(intent)

        }

        binding.reset.setOnClickListener {
            onBackPressed()
        }

        binding.idNextService.setOnClickListener {
            if (binding.travelFromEt.text.toString().length <= 3) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.PLS_ENTERTEMPTRAVELFROM, this.getString(
                            R.string.please_enter_travel_from
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.travelUptoEt.text.toString().length <= 3) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.PLS_ENTERTEMPTRAVELUPTO, this.getString(
                            R.string.please_enter_travel_upto
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.natureOfGoodSpn.selectedItemPosition == 0) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.PLS_SELECTTEMPNATUREOFGOODS, this.getString(
                            R.string.please_select_nature_good
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.goodsSpn.selectedItemPosition == 0) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.PLS_SELECTTEMPGOODS, this.getString(
                            R.string.please_select_goods
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.goodsSpn.selectedItem.toString().equals(
                    "other",
                    ignoreCase = true
                ) && binding.otherGoodsDetailEt.text.toString().length < 3
            ) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.PLS_ENTERTEMPGOODSDETAILS, this.getString(
                            R.string.please_enter_goods_details
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.purposeJourEt.length() < 4) {
                Toast.makeText(
                    this, getString(
                        R.string.please_enter_purpose_of_journey
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.routeDescEt.length() < 4) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.PLS_ENTERTEMPROUTEDESC, this.getString(
                            R.string.please_enter_valid_route_desc
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (isPassangerListAttach && passangeList.size < 1) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.PLS_ADDTEMPPASSENGER, this.getString(
                            R.string.please_add_passanger
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else {
                //TODO API CALL
                try
                {
                    pDialog.show()
                    val requestSpPermit = RequestForSaveAppSpPermit(
                        allotmentOffice,
                        "",
                        binding.otherGoodsDetailEt.text.toString(),
                        binding.natureOfGoodSpn.selectedItem.toString(),
                        binding.goodsSpn.selectedItem.toString(),
                        "",
                        Contstant.getCurrenTime(),
                        rcdetails.rc_off_cd?.toInt(),
                        binding.otherGoodsDetailEt.text.toString(),
                        periodCountValue.toInt(),
                        getPeriodMode(periodModeSelectedValue),
                        VContant.SPEICAL_PERMIT_PURPOSE_CODE.toInt(),
                        binding.purposeJourEt.text.toString(),
                        rc_number,
                        binding.routeDescEt.text.toString(),
                        rcdetails.state_cd.toString(),
                        binding.travelFromEt.text.toString(),
                        binding.travelUptoEt.text.toString(),
                        passangeList,
                        VContant.formatdate(validFromDate).toString(),
                        binding.validUptoValue.text.toString())
                    val gson = Gson()
                    fitnessDraftViewModle.saveDraftAppSpPermit(
                        this@SPermitDetailsActivity,
                        gson.toJson(requestSpPermit)
                    )
                } catch (e: Exception) {
                    e.printStackTrace()
                    if (pDialog.isShowing)
                        pDialog.dismiss()
                }
            }
        }
    }

    private val getResult =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        )
        {
            Log.e("Calling result...", "Running..")
            if (it.resultCode == 78) {
                passangeList =
                    it.data?.getSerializableExtra("input") as ArrayList<VaSplPassengerdto>
                // Log.e("value",value.toString())

                if (passangeList.size > 0) {
                    binding.addPasander.text = "View & Edit Passenger List"
                }
            }
        }

    override fun onBackPressed() {
        //super.onBackPressed()
        VUtility.exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }

    fun msgPopUp(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView
        txt_dialog.text = message

        var langSession = LanguageKeySession(context)
        tv_title.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))


        ok_button.setOnClickListener {
            d.dismiss()
            // finish()
        }
        d.show()
    }
}
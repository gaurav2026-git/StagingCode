package com.nic.mparivahan.VahanServices.SpecialPermit

import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicateFitnessService
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessReprositry.VahanDupFitnessRespository
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFactoryFitnessCertificate
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFitessViewModle
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.databinding.SpPermitDetailsBinding


class SPermitRouteActivity : AppCompatActivity() {

    private lateinit var binding: SpPermitDetailsBinding
    lateinit var fitnessDraftViewModle: VahanFitessViewModle
    lateinit var fitnessService: DuplicateFitnessService
    lateinit var pDialog: ProgressDialog
    lateinit var languageKeySession: LanguageKeySession

    //Value from intent
    private var serviceTypeArrayList: ArrayList<String> = java.util.ArrayList()
    private var natureOfGoodsArrayList: ArrayList<String> = java.util.ArrayList()
    private var validFromDate = ""
    private var validUptoDate = ""
    private var periodModeSelectedValue = ""
    private var periodCountValue = ""
    private var selectedServiceType = ""
    private var allotmentOffice = ""
    private var addPassengerEnable = false

    lateinit var rc_number:String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = SpPermitDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        languageKeySession = LanguageKeySession(this)
        fitnessService = DuplicateFitnessService.getInstance(this)

        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            languageKeySession.getPrefsData(
                LanguageConstants.label_challan_please_wait, this.getString(
                    R.string.loading_msg
                )))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        if (intent.hasExtra("serviceType")) {
            serviceTypeArrayList = intent.getStringArrayListExtra("serviceType")!!
        }
        if (intent.hasExtra("natureOfGoods"))
            natureOfGoodsArrayList = intent.getStringArrayListExtra("natureOfGoods")!!

        if (intent.hasExtra("allotmentOffice"))
            allotmentOffice = intent.getStringExtra("allotmentOffice")!!

        if (intent.hasExtra("validDate"))
            validFromDate = intent.getStringExtra("validDate")!!

        if (intent.hasExtra("periodMode"))
            periodModeSelectedValue = intent.getStringExtra("periodMode")!!

        if (intent.hasExtra("periodCount"))
            periodCountValue = intent.getStringExtra("periodCount")!!

        if (intent.hasExtra("validUpto"))
            validUptoDate = intent.getStringExtra("validUpto")!!

        if (intent.hasExtra("addPassangerEnable"))
            addPassengerEnable = intent.getBooleanExtra("addPassangerEnable", false)

        initUI()
    }

    private fun initUI()
    {
        val service_name = VContant.service_name(this, VContant.SPEICAL_PERMIT_PURPOSE_CODE)
        binding.topHolder.vahanServiceLable.text = service_name
        fitnessDraftViewModle = ViewModelProvider(
            this, VahanFactoryFitnessCertificate(
                VahanDupFitnessRespository(fitnessService)
            )
        )[VahanFitessViewModle::class.java]

        binding.reset.setOnClickListener {
            onBackPressed()
        }
        binding.idNextService.setOnClickListener {
            val intent = Intent(this@SPermitRouteActivity, SPermitDetailsActivity::class.java)
            intent.putExtra("validFromDate", validFromDate)
            intent.putExtra("periodMode", periodModeSelectedValue)
            intent.putExtra("periodCount", periodCountValue)
            intent.putExtra("validUpto", validUptoDate)
            intent.putExtra("routeLength", binding.routeLengthValue.text.toString())
            intent.putExtra("serviceType", selectedServiceType)
            intent.putStringArrayListExtra("natureOfGoods", natureOfGoodsArrayList)
            intent.putExtra("allotmentOffice", allotmentOffice)
            intent.putExtra("addPassangerEnable", addPassengerEnable)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
            finish()
        }
        if (serviceTypeArrayList.size > 0) {
            serviceTypeArrayList.add(0, "Select Service Type")
            val adapter = ArrayAdapter<Any?>(
                this,
                android.R.layout.simple_spinner_item, serviceTypeArrayList as List<Any?>
            )
            adapter.setDropDownViewResource(
                android.R.layout
                    .simple_spinner_dropdown_item
            )
            binding.serviceTypeSpn.adapter = adapter
        }

        binding.serviceTypeSpn.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                    selectedServiceType = adapterView.getItemAtPosition(i) as String
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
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
}
package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer.DetailView

import android.annotation.SuppressLint
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Paint
import android.os.Bundle
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.view.View
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanEkyc.AadharModle.DoAadhaarResponse
import com.nic.mparivahan.VahanServices.DRcModle.DReasonResponseItem
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.MULTI_SERVICE_DRAFT_OBJ
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox.MyCustomAlertDiaolg
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiSelectionViewModel
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServicRepository
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiService
import com.nic.mparivahan.VahanServices.VahanMultiService.VahanModelFactory
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.MultiServiceDraftTO
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.IssueofduplicateDetailsviewBinding
import java.util.Calendar

class IssueOfDuplicateDetailView : AppCompatActivity() {
    lateinit var binding: IssueofduplicateDetailsviewBinding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService :VahanProService
    lateinit var pDialog: ProgressDialog
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var cal = Calendar.getInstance()
    lateinit var formated_date: String
    var isFaceless: Boolean = false
    lateinit var languageKeySession: LanguageKeySession
    var multiServiceList:ArrayList<String>? = ArrayList<String>()
    var multiServiceobj : MultiServiceDraftTO? = null
    lateinit var viewModelMulti: MultiSelectionViewModel
    lateinit var multiService : MultiService
    var draftObj:MultiServiceDraftTO? = null
    var getAddharrdetails:  DoAadhaarResponse? = null
    var reasonList:ArrayList<DReasonResponseItem> = ArrayList()

    override fun onBackPressed()
    {
        VUtility.exitAppPopUp(this, languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(
            R.string.are_you_sure_you_want_to_leave)))
    }
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.issueofduplicate_detailsview)
        binding = IssueofduplicateDetailsviewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        retrofitService = VahanProService.getInstance(this)
        languageKeySession = LanguageKeySession(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService))).get(VahanProViewModle::class.java)
        multiService = MultiService.getInstance(this)
        viewModelMulti = ViewModelProvider(this, VahanModelFactory(MultiServicRepository(multiService))).get(
            MultiSelectionViewModel::class.java)
        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        multiServiceobj = intent.getSerializableExtra(MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraftTO
        multiServiceList = intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?
        //binding.topHolder.vahanServiceLable.text = "RC Services"
        try
        {
            getAddharrdetails = intent.getSerializableExtra("AadhaarDetails") as DoAadhaarResponse?
        }
        catch (e:Exception)
        {
            e.printStackTrace()
        }
        setIssueOfDuplicationData(binding, multiServiceobj!!)
        if(multiServiceList!!.size<=1)
        {
            languageKeySession = LanguageKeySession(this)
/*
            binding.topHolder.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.ISSUE_OF_DUPLICATE_RC,
                getString(R.string.vahan_duplicate_rc))


*/

            binding.topHolder.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.toBuyerHeader,
                "Transfer of Ownership" + "(Buyer)"
            ).toString()
        }
        else
        {

            binding.topHolder.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.toBuyerHeader,
                "Transfer of Ownership" + "(Buyer)"
            ).toString()
        }
        if(isFaceless)
        {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        VContant.setVisbility(isFaceless, binding.rcInd.appMent)
        languageKeySession = LanguageKeySession(this)
        binding.topHolder.multiServiceLabel.visibility = View.VISIBLE
        binding.topHolder.multiServiceLabel.text = rc_number
        var strUnderLine =  SpannableString(rc_number)
        strUnderLine.setSpan(UnderlineSpan(),0,strUnderLine.length,0)
        binding.topHolder.multiServiceLabel.text = strUnderLine
        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
     //   setUpToolBar(VContant.DUPLICATE_RC_PURPOSE_CODE,multiServiceList)
        binding.btnSubmit.text ="Confirm & Proceed"
        binding.vehicleView.setPaintFlags(binding.vehicleView.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)
        binding.topHolder.multiServiceLabel.setOnClickListener(View.OnClickListener {
            var intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        })

        binding.topHolder.vahanServiceLable.setOnClickListener(View.OnClickListener {
            try {
                MyCustomAlertDiaolg.myCustomAlert(this,multiServiceList)
            }
            catch (e:Exception)
            {

            }
        })

// submit request for duplicate Rc -- >
        binding.btnSubmit.setOnClickListener {
            try
            {
                if(multiServiceobj!!.purposeCode.contains(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE.toInt()))
                {
                        val intent = Intent(this, HypothecationTerminationViewDetails::class.java)
                        intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY,multiServiceList)
                        intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiServiceobj)
                        intent.putExtra("AadhaarDetails", getAddharrdetails)
                        intent.putExtra("RC", rcdetails.rc_regn_no)
                        intent.putExtra("RcDetails", rcdetails)
                        intent.putExtra("off_code", rcdetails.rc_off_cd)
                        intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                        intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                        intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                        startActivity(intent)
                        finish()
                }
                else
                {
                    val intent = Intent()
                    val redirectClassname = Class.forName("com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer."+ VContant.getClassNameByPurCodeForTO(
                        multiServiceList!!.get(0),
                        "B"))
                    intent.setClass(this,redirectClassname)
                    intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY,multiServiceList)
                    intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiServiceobj)
                    intent.putExtra("AadhaarDetails", getAddharrdetails)
                    intent.putExtra("RC", rcdetails.rc_regn_no)
                    intent.putExtra("RcDetails", rcdetails)
                    intent.putExtra("off_code", rcdetails.rc_off_cd)
                    intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                    intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                    startActivity(intent)
                    finish()
                }

            }
            catch (e: Exception)
            {
                e.printStackTrace()
            }
        }
        binding.topHolder.mvvmBack.setOnClickListener {

            VUtility.exitAppPopUp(this, languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))        }
        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }


    // setUpStepBar --
    fun setUpToolBar(purCode:String, purSel: java.util.ArrayList<String>?)
    {
        try
        {
            var getIndexPos:Int = purSel!!.indexOf(purCode)
            if(purSel.size==4)
            {
                binding.stepperLayout.fourLayout.visibility = View.VISIBLE

                binding.stepperLayout.s1t1.text = VContant.getServiceNameMultiService(this,purSel[0])
                binding.stepperLayout.s2t2.text = VContant.getServiceNameMultiService(this,purSel[1])
                binding.stepperLayout.s3t3.text = VContant.getServiceNameMultiService(this,purSel[2])
                binding.stepperLayout.s4t4.text = VContant.getServiceNameMultiService(this,purSel[3])

                if(getIndexPos==3)
                {
                    binding.stepperLayout.s1.isChecked = true
                    binding.stepperLayout.s2.isChecked = true
                    binding.stepperLayout.s3.isChecked = true
                    binding.stepperLayout.s4.isChecked = false
                }
                if(getIndexPos==2)
                {
                    binding.stepperLayout.s1.isChecked = true
                    binding.stepperLayout.s2.isChecked = true
                    binding.stepperLayout.s3.isChecked = false
                    val top = ResourcesCompat.getDrawable(this.resources,R.drawable.checkbox_multiservice,this.theme)
                    binding.stepperLayout.s4.setCheckMarkDrawable(top)

                }
                if(getIndexPos==1)
                {
                    binding.stepperLayout.s1.isChecked = true
                    binding.stepperLayout.s2.isChecked = false
                    val top = ResourcesCompat.getDrawable(this.resources,R.drawable.checkbox_multiservice,this.theme)
                    binding.stepperLayout.s3.setCheckMarkDrawable(top)
                    binding.stepperLayout.s4.setCheckMarkDrawable(top)
                }
                if(getIndexPos==0)
                {
                    binding.stepperLayout.s1.isChecked = false
                    val top = ResourcesCompat.getDrawable(this.resources,R.drawable.checkbox_multiservice,this.theme)
                    binding.stepperLayout.s2.setCheckMarkDrawable(top)
                    binding.stepperLayout.s3.setCheckMarkDrawable(top)
                    binding.stepperLayout.s4.setCheckMarkDrawable(top)


                }
            }
            if(purSel.size==3)
            {
                binding.stepperLayout.threeLayout.visibility = View.VISIBLE
                binding.stepperLayout.threeS3t2.text = VContant.getServiceNameMultiService(this,purSel[2])
                binding.stepperLayout.threeS2t1.text = VContant.getServiceNameMultiService(this,purSel[1])
                binding.stepperLayout.s31t1.text = VContant.getServiceNameMultiService(this,purSel[0])

                if(getIndexPos==2)
                {
                    binding.stepperLayout.s31.isChecked = true
                    binding.stepperLayout.threeS2.isChecked = true
                    binding.stepperLayout.threeS3.isChecked = false
                }
                if(getIndexPos==1)
                {
                    binding.stepperLayout.s31.isChecked = true
                    binding.stepperLayout.threeS2.isChecked = false
                    val top = ResourcesCompat.getDrawable(this.resources,R.drawable.checkbox_multiservice,this.theme)
                    binding.stepperLayout.threeS3.setCheckMarkDrawable(top)
                }
                if(getIndexPos==0)
                {
                    binding.stepperLayout.s31.isChecked = false
                    val top = ResourcesCompat.getDrawable(this.resources,R.drawable.checkbox_multiservice,this.theme)
                    binding.stepperLayout.threeS2.setCheckMarkDrawable(top)
                    binding.stepperLayout.threeS3.setCheckMarkDrawable(top)

                }

            }
            if(purSel.size==2)
            {
                binding.stepperLayout.twoLayout.visibility = View.VISIBLE
                binding.stepperLayout.threeC2t1.text = VContant.getServiceNameMultiService(this,purSel[1])
                binding.stepperLayout.threeC1t1.text = VContant.getServiceNameMultiService(this,purSel[0])

                if(getIndexPos==1)
                {
                    binding.stepperLayout.threeC1.isChecked = true
                    binding.stepperLayout.threeC2.isChecked = false
                }
                if(getIndexPos==0)
                {
                    binding.stepperLayout.threeC1.isChecked = false
                    val top = ResourcesCompat.getDrawable(this.resources,R.drawable.checkbox_multiservice,this.theme)
                    binding.stepperLayout.threeC2.setCheckMarkDrawable(top)
                }
            }
        }
        catch (e:Exception)
        {
            e.printStackTrace()
        }
    }

    // issue of duplication RC -->
    fun setIssueOfDuplicationData(binding: IssueofduplicateDetailsviewBinding,multiServiceobj : MultiServiceDraftTO)
    {
        var issueofDObject = multiServiceobj?.durcdto
        if(issueofDObject!=null)
        {
            binding.reasonTV.text = issueofDObject.reason
            if(issueofDObject.reason.equals("OTHER",true) || issueofDObject.reason.equals("TORN",true))
            {
                binding.policeFirLayout.visibility = View.GONE
                binding.remarkTv.setText(issueofDObject.reason)
            }
            else
            {
                try
                {
                    binding.remarkTv.setText(issueofDObject.reason)
                    binding.policeFirLayout.visibility = View.VISIBLE
                    binding.firDateTv.text = issueofDObject.fir_dt
                    binding.firNoTv.setText(issueofDObject.fir_no.toString())
                    binding.remarkTv.setText(issueofDObject.msg)
                    binding.policeStationTv.setText(issueofDObject.police_station)
                }
                catch (e:Exception)
                {

                }
            }
        }
    }



}
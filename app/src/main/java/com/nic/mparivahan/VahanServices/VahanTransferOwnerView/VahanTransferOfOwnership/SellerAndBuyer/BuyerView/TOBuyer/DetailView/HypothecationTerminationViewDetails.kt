package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer.DetailView

import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.text.SpannableString
import android.text.format.DateFormat
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.Contstant.Companion.getCurrenTime
import com.nic.mparivahan.Conts.LanguageChange.Companion.hypothentication_termination_activity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils.Companion.dateformatrequest
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanEkyc.AadharModle.DoAadhaarResponse
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HPTRequestParamModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptDetailsModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptTerResponse
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox.MyCustomAlertDiaolg
import com.nic.mparivahan.VahanServices.VahanMultiService.Confirmation.VahanMultiServiceConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.HptDto
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.MultiServiceDraft
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiSelectionViewModel
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServicRepository
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiService
import com.nic.mparivahan.VahanServices.VahanMultiService.VahanModelFactory
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.MultiServiceDraftTO
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.HptDetailsBinding
import com.nic.mparivahan.databinding.HptterminationMultiServiceBinding
import com.nic.mparivahan.databinding.VahanHypothecationTerminationBinding
import java.text.SimpleDateFormat
import java.util.*

class HypothecationTerminationViewDetails : AppCompatActivity()
{
    lateinit var pDialog: ProgressDialog
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService : VahanProService
    lateinit var binding : HptDetailsBinding
    lateinit var rc_number: String
    lateinit var off_code: String
    lateinit var rcdetails: NrvDetails
    var cal = Calendar.getInstance()
    public lateinit var formated_date:String
    lateinit var htpmodle: HptDetailsModle
    var isFaceless: Boolean = false
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    lateinit var  languageKeySession : LanguageKeySession
    var multiServiceList:ArrayList<String>? = ArrayList<String>()
    var multiServiceobj : MultiServiceDraftTO? = null
    var draftObj:MultiServiceDraftTO? = null
    lateinit var viewModelMulti: MultiSelectionViewModel
    lateinit var multiService : MultiService
    var getAddharrdetails:  DoAadhaarResponse? = null


    override fun onBackPressed()
    {
        var languageSession = LanguageKeySession(this)
        VUtility.exitAppPopUp(this,languageSession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
    }
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.hpt_details)
        binding = HptDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        //   hypothentication_termination_activity(this,binding)
        languageKeySession = LanguageKeySession(this)
        retrofitService = VahanProService.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService))).get(VahanProViewModle::class.java)
        multiService = MultiService.getInstance(this)
        viewModelMulti = ViewModelProvider(this, VahanModelFactory(MultiServicRepository(multiService))).get(
            MultiSelectionViewModel::class.java)

        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        multiServiceobj = intent.getSerializableExtra(VContant.MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraftTO
        multiServiceList = intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?
     //   setUpToolBar(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE,multiServiceList)
        try
        {
            getAddharrdetails = intent.getSerializableExtra("AadhaarDetails") as DoAadhaarResponse?
            Log.e("getAddharrdetails-ToBuyerMain",getAddharrdetails.toString())
        }
        catch (e:Exception)
        {
            e.printStackTrace()
        }

        showTerDetails(binding)
        binding.btnSubmit.text = "Confirm & Proceed"
        binding.topHolder.multiServiceLabel.visibility = View.VISIBLE
        binding.topHolder.multiServiceLabel.text = rc_number
        var strUnderLine =  SpannableString(rc_number)
        strUnderLine.setSpan(UnderlineSpan(),0,strUnderLine.length,0)
        binding.topHolder.multiServiceLabel.text = strUnderLine

        if(multiServiceList!!.size<=1)
        {
            /* languageKeySession = LanguageKeySession(this)
            binding.topHolder.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.HYPOTHECATION_TERMINATION,
                getString(R.string.vahan_hypothecation_termination))
        }*/

           // var ServicetitleUnderLine = SpannableString("Transfer of Ownership \n" + "(Buyer)")
           // ServicetitleUnderLine.setSpan(UnderlineSpan(), 0, ServicetitleUnderLine.length, 0)
            binding.topHolder.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.toBuyerHeader,
                "Transfer of Ownership" + "(Buyer)"
            ).toString()
        }
        else
        {
            var ServicetitleUnderLine =  SpannableString("RC Services")
            ServicetitleUnderLine.setSpan(UnderlineSpan(),0,ServicetitleUnderLine.length,0)
            binding.topHolder.vahanServiceLable.text = ServicetitleUnderLine
        }


        binding.topHolder.vahanServiceLable.setOnClickListener(View.OnClickListener {
            try {
                MyCustomAlertDiaolg.myCustomAlert(this,multiServiceList)
            }
            catch (e:Exception)
            {

            }
        })
        binding.vehicleNumberTv.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        )+" "+rc_number

        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details")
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

        off_code = rcdetails.rc_off_cd.toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS,false)

        if(isFaceless)
        {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        VContant.setVisbility(isFaceless,binding.rcInd.appMent)





        //Hypothecation termination -->
        binding.btnSubmit.setOnClickListener(View.OnClickListener {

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
        })

        binding.topHolder.mvvmBack.setOnClickListener {
            VUtility.exitAppPopUp(this,languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }

    }



    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    fun setUpToolBar(purCode:String, purSel: java.util.ArrayList<String>?)
    {
        try
        {
            var getIndexPos:Int = purSel!!.indexOf(purCode)
            if(purSel.size==4)
            {
                binding.stepperLayout.fourLayout.visibility = View.VISIBLE
                /* binding.stepperLayout.s4.text = VContant.getServiceNameMultiService(this,purSel[3])
                 binding.stepperLayout.s3.text = VContant.getServiceNameMultiService(this,purSel[2])
                 binding.stepperLayout.s2.text = VContant.getServiceNameMultiService(this,purSel[1])
                 binding.stepperLayout.s1.text = VContant.getServiceNameMultiService(this,purSel[0])
 */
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
                /*binding.stepperLayout.threeS3.text = VContant.getServiceNameMultiService(this,purSel[2])
                binding.stepperLayout.threeS2.text = VContant.getServiceNameMultiService(this,purSel[1])
                binding.stepperLayout.s31.text = VContant.getServiceNameMultiService(this,purSel[0])
*/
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

    // termination details
    fun showTerDetails(binding : HptDetailsBinding)
    {
        binding.financeUptoDate.setText(multiServiceobj?.hptDto?.upto_dt)
        binding.typeTv.setText(multiServiceobj?.hptDto?.hp_type)
        binding.financerNameTv.setText(multiServiceobj?.hptDto?.fncr_name)
        var  fncr_add1 = multiServiceobj?.hptDto?.fncr_add1.toString()
        var  fncr_add2 = multiServiceobj?.hptDto?.fncr_add2.toString()
        var  fncr_add3 = multiServiceobj?.hptDto?.fncr_add3.toString()
        binding.financeFromDateTv.text = multiServiceobj?.hptDto?.from_dt.toString()
        if(!fncr_add1.isNullOrEmpty())
        {
            binding.financerAddTv .text = fncr_add1 +fncr_add2+fncr_add3
        }

    }


}
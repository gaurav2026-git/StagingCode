package com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.hypothentication_continuation_activityMulti
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox.MyCustomAlertDiaolg
import com.nic.mparivahan.VahanServices.VahanMultiService.Confirmation.VahanMultiServiceConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.MultiServiceDraft
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiSelectionViewModel
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServicRepository
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiService
import com.nic.mparivahan.VahanServices.VahanMultiService.VahanModelFactory
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.HypoContinustionMultiBinding

class HypothecationContinuationActivityMulti : AppCompatActivity() {

    lateinit var binding : HypoContinustionMultiBinding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService : VahanProService
    lateinit var rc_number: String
    lateinit var off_code: String
    lateinit var rcdetails: NrvDetails
    lateinit var pDialog: ProgressDialog
    var isFaceless: Boolean = false
    lateinit var  languageKeySession:LanguageKeySession
    var multiServiceList:ArrayList<String>? = ArrayList<String>()
    var multiServiceobj : MultiServiceDraft? = null
    lateinit var viewModelMulti: MultiSelectionViewModel
    lateinit var multiService : MultiService


    override fun onBackPressed()
    {
        VUtility.exitAppPopUp(this,languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
    }

    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.hypo_continustion_multi)
        binding = HypoContinustionMultiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        hypothentication_continuation_activityMulti(this,binding)

        retrofitService = VahanProService.getInstance(this)
        multiService = MultiService.getInstance(this)
        viewModelMulti = ViewModelProvider(this, VahanModelFactory(MultiServicRepository(multiService))).get(
            MultiSelectionViewModel::class.java)
        rc_number = intent.getStringExtra("RC").toString()
        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS,false)
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        multiServiceobj = intent.getSerializableExtra(VContant.MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraft
        multiServiceList = intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?

        binding.topHolder.multiServiceLabel.visibility = View.VISIBLE
        binding.topHolder.multiServiceLabel.text = rc_number
        val strUnderLine =  SpannableString(rc_number)
        strUnderLine.setSpan(UnderlineSpan(),0,strUnderLine.length,0)
        binding.topHolder.multiServiceLabel.text = strUnderLine

        if(multiServiceList!!.size<=1)
        {
            languageKeySession = LanguageKeySession(this)
            binding.topHolder.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.HYPOTHECATION_CONTINUATION,
                getString(R.string.vahan_hypothecation_continuation))
        }
        else
        {
            val ServicetitleUnderLine =  SpannableString(languageKeySession.getPrefsData(
                LanguageConstants.rcServices,
                getString(R.string.rc_service)))
            ServicetitleUnderLine.setSpan(UnderlineSpan(),0,ServicetitleUnderLine.length,0)
            binding.topHolder.vahanServiceLable.text = ServicetitleUnderLine
        }

        binding.topHolder.vahanServiceLable.setOnClickListener {
            try {
                MyCustomAlertDiaolg.myCustomAlert(this, multiServiceList)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


        setUpToolBar(VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE,multiServiceList)


        if(isFaceless) {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        VContant.setVisbility(isFaceless,binding.rcInd.appMent)


         languageKeySession = LanguageKeySession(this)

        binding.vehicleNumberTv.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        )+" "+rc_number

        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details")
        binding.vehicleView.paintFlags = binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        binding.topHolder.multiServiceLabel.setOnClickListener {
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
        viewModel = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService)))[VahanProViewModle::class.java]
        try
        {
            pDialog.show()
            viewModel.getHptDetails(this,rc_number)
        }
        catch (e:Exception)
        {
            e.printStackTrace()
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
            val intent = Intent()
            if (VContant.getCurrentClass(
                    VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE,
                    multiServiceList
                )
                    .equals(VContant.REDIRECT, true)
            ) {
                pDialog.show()
                viewModelMulti.saveToDraft(multiServiceobj!!)
            } else {
                if (VContant.getNexttoTO(
                        VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE,
                        multiServiceList
                    )
                ) {
                    val redirectClassname = Class.forName(
                        "com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity.TranferofOwnerShip." + VContant.getCurrentClass(
                            VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE,
                            multiServiceList
                        )
                    )
                    intent.setClass(this, redirectClassname)
                } else {
                    val redirectClassname = Class.forName(
                        "com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity." + VContant.getCurrentClass(
                            VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE,
                            multiServiceList
                        )
                    )
                    intent.setClass(this, redirectClassname)
                }
                intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, multiServiceList)
                intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiServiceobj)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra("off_code", off_code)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finish()

            }

        }

        binding.topHolder.mvvmBack.setOnClickListener {
            VUtility.exitAppPopUp(this,languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))

        }
        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }

        viewModelMulti.getDraftRespose.observe(this) {
            pDialog.dismiss()
            if (it.apiMessage?.statusCode == 200) {
                val applicationNumer: String = it.data?.applNo.toString()
                var to = it.data?.transferOwnershipDto
                val changeofAddress = it.data?.channgeOfAdressDto
                val hpaDto = it.data?.hpaDto
                val hpt = it.data?.hptDto
                val durcdto = it.data?.durcdto
                val copydraft = multiServiceobj?.copy(
                    applNo = applicationNumer,
                    durcdto = durcdto,
                    hptDto = hpt,
                    hpaDto = hpaDto,
                    channgeOfAdressDto = changeofAddress
                )

                val intent = Intent(this, VahanMultiServiceConfirmationScreen::class.java)
                intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, multiServiceList)
                intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, copydraft)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finish()

            }
        }

        viewModelMulti.getDraftResposeError.observe(this) {
            pDialog.dismiss()
        }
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

    fun setUpToolBar(purCode:String, purSel: java.util.ArrayList<String>?)
    {
        try
        {
            val getIndexPos:Int = purSel!!.indexOf(purCode)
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
                    binding.stepperLayout.s4.checkMarkDrawable = top

                }
                if(getIndexPos==1)
                {
                    binding.stepperLayout.s1.isChecked = true
                    binding.stepperLayout.s2.isChecked = false
                    val top = ResourcesCompat.getDrawable(this.resources,R.drawable.checkbox_multiservice,this.theme)
                    binding.stepperLayout.s3.checkMarkDrawable = top
                    binding.stepperLayout.s4.checkMarkDrawable = top
                }
                if(getIndexPos==0)
                {
                    binding.stepperLayout.s1.isChecked = false
                    val top = ResourcesCompat.getDrawable(this.resources,R.drawable.checkbox_multiservice,this.theme)
                    binding.stepperLayout.s2.checkMarkDrawable = top
                    binding.stepperLayout.s3.checkMarkDrawable = top
                    binding.stepperLayout.s4.checkMarkDrawable = top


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
                    binding.stepperLayout.threeS3.checkMarkDrawable = top
                }
                if(getIndexPos==0)
                {
                    binding.stepperLayout.s31.isChecked = false
                    val top = ResourcesCompat.getDrawable(this.resources,R.drawable.checkbox_multiservice,this.theme)
                    binding.stepperLayout.threeS2.checkMarkDrawable = top
                    binding.stepperLayout.threeS3.checkMarkDrawable = top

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
                    binding.stepperLayout.threeC2.checkMarkDrawable = top
                }
            }
        }
        catch (e:Exception)
        {
            e.printStackTrace()
        }
    }



}
package com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity.TranferofOwnerShip

import android.app.DatePickerDialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.SpannableString
import android.text.format.DateFormat
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.Toast
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanTransferofOwnerShip
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.VtInsuranceCommonDto
import com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox.MyCustomAlertDiaolg
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.MultiServiceDraft
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity.AadhaarMultiService.VahanMultiGenerateOTPScreen
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity.AadhaarMultiService.VahanMultiValidateToWithAdhar
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOAdapter.OwnerCategoryAdapter
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOAdapter.OwnerShipTypeAdapter
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOAdapter.ToPurposeAdapter
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonRepository.TOCommonRepository
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonRepository.TOCommonViewFactory
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonService.TOCommonService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonViewModel.TOCommonViewModel
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeAdapter.TOPurposeAdapterNew
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeRepository.TOPurposeRepository
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeResponseData.Data
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeService.TOPurposeService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeService.TOPurposeViewFactory
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeViewModel.TOPurposeViewModel
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOStorage.TransferOwnershipSharedPrefernces
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.ToCommonModel2.OwnerCatagory
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.ToCommonModel2.OwnerShipType
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.VahanTranferOwnershipMultiBinding
import com.nic.mparivahan.databinding.VahanTransferOwnershipBinding
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList


class TransferOfOwnerMultiScreen : AppCompatActivity() {
    lateinit var binding : VahanTranferOwnershipMultiBinding
    lateinit var viewModelTO: TOCommonViewModel
    lateinit var retrofitServiceTO : TOCommonService
    var cal = Calendar.getInstance()
    public lateinit var formated_date:String
    var isFaceless: Boolean = false
    lateinit var rc_number: String
    lateinit var off_code: String
    lateinit var chasis_no:String
    lateinit var chasis_no5:String
    lateinit var  reg_no:String
    lateinit var office_code:String
    lateinit var rcdetails: NrvDetails
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    lateinit var languageSession: LanguageKeySession
    lateinit var pDialog: ProgressDialog
     var purposeGet:String = " "
    lateinit var ownershipTypeGet:String
    lateinit var newOwnerCatagoryGet:String
    var multiServiceList:ArrayList<String>? = ArrayList<String>()
    var multiServiceobj : MultiServiceDraft? = null

    lateinit var viewModelPurposeTO: TOPurposeViewModel
    lateinit var retrofitServicePurposeTO: TOPurposeService
    override fun onBackPressed()
    {
        VUtility.exitAppPopUp(this, languageSession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(
            R.string.are_you_sure_you_want_to_leave)))
    }
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        binding = VahanTranferOwnershipMultiBinding.inflate(layoutInflater)
        setContentView(binding.root)
     //   vahanTransferofOwnerShip(this,binding)
        retrofitServiceTO = TOCommonService.getInstance(this)
        languageSession = LanguageKeySession(this)
        retrofitServicePurposeTO=TOPurposeService.getInstance(this)

        off_code = intent.getStringExtra("off_code").toString()
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS,false)
        multiServiceobj = intent.getSerializableExtra(VContant.MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraft
        multiServiceList = intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?


        chasis_no = rcdetails.rc_chasi_no.toString()
        office_code = rcdetails.rc_off_cd.toString()
        reg_no=rcdetails.rc_regn_no.toString()
        //binding.mvvHeader.serviceLabel.text = "Transfer of OwnerShip"
        chasis_no5 = chasis_no.substring(chasis_no.length-5)
        languageSession = LanguageKeySession(this)

        binding.topHolder.multiServiceLabel.visibility = View.VISIBLE
        binding.topHolder.multiServiceLabel.text = rc_number
        var strUnderLine =  SpannableString(rc_number)
        strUnderLine.setSpan(UnderlineSpan(),0,strUnderLine.length,0)

        if(multiServiceList!!.size<=1)
        {
            var languageKeySession:LanguageKeySession = LanguageKeySession(this)
            binding.topHolder.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.to_header,
                getString(R.string.vahan_transfer_of_ownership))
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

        setUpToolBar(VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE,multiServiceList)
        binding.topHolder.multiServiceLabel.text = strUnderLine
        binding.vehicleNumberTv.text = languageSession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        )+" "+rc_number


        binding.vehicleView.text = languageSession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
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

        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageSession.getPrefsData(
            LanguageConstants.label_challan_please_wait, this.getString(
                R.string.loading_msg
            )
        ))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModelTO = ViewModelProvider(this, TOCommonViewFactory(TOCommonRepository(retrofitServiceTO))).get(
            TOCommonViewModel::class.java)

        viewModelPurposeTO = ViewModelProvider(this, TOPurposeViewFactory(TOPurposeRepository(retrofitServicePurposeTO))).get(TOPurposeViewModel::class.java)
        try
        {
            viewModelPurposeTO.getPuroposeData(rcdetails.state_cd.toString())
        }
        catch (e:Exception){
            // Log.e("whatsWrong",e.printStackTrace().toString())
        }


        val dateSetListenerNominee =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                val myFormat = "dd-MM-yyyy"
                val sdf = SimpleDateFormat(myFormat, Locale.US)

                val day = DateFormat.format("dd", cal.getTime()) as String
                val month = DateFormat.format("MM", cal.getTime()) as String
                val year = DateFormat.format("yyyy", cal.getTime()) as String
                formated_date = year+"-"+month+"-"+day
                binding.saleDate.text = formated_date.toString()

            }
        binding.saleDate.setOnClickListener {
            val datePickerDialog  = DatePickerDialog(
                this@TransferOfOwnerMultiScreen,
                dateSetListenerNominee,
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            )
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)
        }

        try
        {
            pDialog.show()
            viewModelTO.getCommonData()
        }
        catch (e: Exception)
        {

        }

        binding.topHolder.mvvmBack.setOnClickListener {
                VUtility.exitAppPopUp(this, languageSession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
            }

        viewModelTO.commonLiveDataSuccess.observe(this) {
            pDialog.dismiss()
            try
            {
                val serialno = rcdetails.rc_owner_srNo?.plus(1)
                binding.enterNewOwner.setText(serialno.toString())
                var ownerCategoryList: ArrayList<OwnerCatagory> = it.data.ownerCatagory
                ownerCategoryList.add(0,OwnerCatagory(0,"Select Owner Category"))
                val adapter = OwnerCategoryAdapter(this, ownerCategoryList)
                binding.newOwnerCategory.adapter = adapter

                var ownerShipTypeList: ArrayList<OwnerShipType> = it.data.ownerShipType
                ownerShipTypeList.add(0, OwnerShipType("Select Ownership Type",0))
                val adapteroownerShipType = OwnerShipTypeAdapter(this, ownerShipTypeList)
                binding.ownershipType.adapter = adapteroownerShipType
            }
            catch (e:Exception)
            {
                e.printStackTrace()
            }
        }

        viewModelTO.commonLiveDataFailure.observe(this) {
            pDialog.dismiss()
        }

        viewModelPurposeTO.purposeLiveDataSuccess.observe(this){
            try
            {
                var purposeList: ArrayList<Data>? = it.data
                purposeList?.add(0, Data(0,"Select Purpose","0"))
                val adapterpurpose = TOPurposeAdapterNew(this, purposeList!!)
                binding.purpose.adapter = adapterpurpose
            }
            catch (e:Exception)
            {
                e.printStackTrace()
            }
        }


        binding.purpose.onItemSelectedListener=object :AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            )
            {
                purposeGet = parent?.getItemAtPosition(position).toString()
            }

            override fun onNothingSelected(parent: AdapterView<*>?)
            {

            }

        }
        binding.ownershipType.onItemSelectedListener=object :AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                ownershipTypeGet= parent?.getItemAtPosition(position).toString()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }

        }
        binding.newOwnerCategory.onItemSelectedListener=object :AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                newOwnerCatagoryGet= parent?.getItemAtPosition(position).toString()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }
        }

        binding.nextPage.setOnClickListener {

           var ownerType = binding.ownershipType.selectedItem as OwnerShipType
            if(binding.purpose.selectedItemPosition==0)
            {
                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.TO_VALIDATION_PURPOSE, this.getString(
                        R.string.to_validation_purpose
                    )
                ), Toast.LENGTH_SHORT).show()

            }
            else if(binding.ownershipType.selectedItemPosition==0)
            {
                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.TO_VALIDATION_OWNERSHIPTYPE, this.getString(
                        R.string.to_validation_ownershipType
                    )
                ), Toast.LENGTH_SHORT).show()

            }
            else if(binding.newOwnerCategory.selectedItemPosition==0)
            {
                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.TO_VALIDATION_NEWOWNERCAT, this.getString(
                        R.string.to_validation_newOwnerCat
                    )
                ), Toast.LENGTH_SHORT).show()
            }
            else if(binding.newOwnerName.text.length<2)
            {
                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.TO_VALIDATION_NEWOWNERNAME, this.getString(
                        R.string.to_validation_newOwnerName
                    )
                ), Toast.LENGTH_SHORT).show()
            }
            else if(binding.fatherHusbandName.text.length==0 && ownerType.codeDescription.equals("INDIVIDUAL",true))
            {
                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_FATHER_HUSBAND_NAME, this.getString(
                        R.string.please_enter_father_husband_name
                    )
                ), Toast.LENGTH_SHORT).show()
            }
             else if(binding.saleAmount.text.length<1)
            {
                 Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.TO_VALIDATION_SALEAMOUNT, this.getString(
                        R.string.to_validation_saleAmount
                    )
                ), Toast.LENGTH_SHORT).show()
             }
            else if(binding.saleAmount.text.toString().get(0).equals('0',true))
            {
                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_VALID_SALE_AMOUNT, this.getString(
                        R.string.please_enter_valid_sale_amount
                    )
                ), Toast.LENGTH_SHORT).show()
            }
            else if(binding.saleDate.text.length<2)
            {
                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.TO_VALIDATION_SALEDATE, this.getString(
                        R.string.please_enter_valid_sale_amount
                    )
                ), Toast.LENGTH_SHORT).show()
            }
            else if (!UtilityUserAccout.isMobileValid(binding.mobileNumber.text.toString()))
            {
                val toast = Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.LABEL_ENTER_VALID_MOBILE_NO, this.getString(
                            R.string.please_enter_the_valid
                        )
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()
            }
             else if ( binding.emailId.length()>0 && !UtilityUserAccout.isValidString(binding.emailId.text.toString()))
            {
                 val toast = Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.LABLE_LOG_ENTR_VALID_EMAIL, this.getString(
                        R.string.label_log_entr_valid_email
                    )
                ),Toast.LENGTH_LONG)
                toast.show()
             }
            else
            {
                TransferOwnershipSharedPrefernces(this).save_apply_for_transfer_of_ownershipMulti(binding,rcdetails.state_cd,chasis_no5,reg_no,office_code,purposeGet,ownershipTypeGet,newOwnerCatagoryGet)
                if(isFaceless)
                {
                    var intent = Intent(this, VahanMultiValidateToWithAdhar::class.java)
                    intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY,multiServiceList)
                    intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiServiceobj)
                    intent.putExtra("stateCd",rcdetails.state_cd)
                    intent.putExtra("off_code",off_code)
                    intent.putExtra(VContant.NEXGEN_isFACELESS,isFaceless)
                    intent.putExtra("RcDetails", rcdetails)
                    intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
                    intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
                    startActivity(intent)
                }
                else
                {
                    var intent = Intent(this, VahanMultiGenerateOTPScreen::class.java)
                    intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY,multiServiceList)
                    intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiServiceobj)
                    intent.putExtra("stateCd",rcdetails.state_cd)
                    intent.putExtra("off_code",off_code)
                    intent.putExtra(VContant.NEXGEN_isFACELESS,isFaceless)
                    intent.putExtra("RcDetails", rcdetails)
                    intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
                    intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
                    intent?.putExtra("MobNo", binding.mobileNumber.text.toString())

                    startActivity(intent)
                }
            }
        }

        binding.resetPage.setOnClickListener(View.OnClickListener {
            binding.newOwnerName.setText("")
            binding.fatherHusbandName.setText("")
            binding.saleAmount.setText("")
            binding.panNumber.setText("")
            binding.emailId.setText("")
            binding.mobileNumber.setText("")
        })
    }

     fun f1():kotlin.collections.ArrayList<String>
    {
        val arrayList = kotlin.collections.ArrayList<String>()
        arrayList.add("Select Purpose")
        arrayList.add("SALE")
        arrayList.add("AUCTION")
        arrayList.add("SUCCESS")
        arrayList.add("THEFT")
        return arrayList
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

}
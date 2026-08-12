package com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity

import android.app.DatePickerDialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.text.SpannableString
import android.text.format.DateFormat
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.Contstant.Companion.getCurrenTime
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_Hpa_multiservice_view
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_transfer_owner_view
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.HPA.HPAResModle
import com.nic.mparivahan.VahanServices.HPA.HpaViewModle.HPAViewFactory
import com.nic.mparivahan.VahanServices.HPA.HpaViewModle.HpaVModle
import com.nic.mparivahan.VahanServices.HPA.Network.HServices
import com.nic.mparivahan.VahanServices.HPA.Repo.HpaRespository
import com.nic.mparivahan.VahanServices.HPTModel.HTPModleItem
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HtpTypeModle
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanDisAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanHptTypeAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanStateAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.DistictModleItem
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModle
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModleSubList
import com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox.MyCustomAlertDiaolg
import com.nic.mparivahan.VahanServices.VahanMultiService.Confirmation.VahanMultiServiceConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.HpaDto
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.MultiServiceDraft
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiSelectionViewModel
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServicRepository
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiService
import com.nic.mparivahan.VahanServices.VahanMultiService.VahanModelFactory
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.HyptadditionMultiBinding
import com.nic.mparivahan.databinding.VahanHypothecationAdditionBinding
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList

class HypothecationAdditionActivityMultiService : AppCompatActivity() {

    lateinit var binding: HyptadditionMultiBinding
    lateinit var viewModel: HpaVModle
    lateinit var    retrofitService: HServices
    lateinit var pDialog:ProgressDialog
    var cal = Calendar.getInstance()
    public lateinit var formated_date:String
    lateinit var rc_number: String
    lateinit var off_code: String
    lateinit var rcdetails: NrvDetails
    lateinit var mvvm_back: ImageView
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false
    lateinit var languageSession:LanguageKeySession
    var multiServiceList:ArrayList<String>? = ArrayList<String>()
    var multiServiceobj : MultiServiceDraft? = null
    lateinit var viewModelMulti: MultiSelectionViewModel
    lateinit var multiService : MultiService
    var draftObj:MultiServiceDraft? = null



    override fun onBackPressed() {
        //super.onBackPressed()

        VUtility.exitAppPopUp(this,languageSession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))

    }

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.hyptaddition_multi)
        binding = HyptadditionMultiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_Hpa_multiservice_view(this,binding)
        languageSession = LanguageKeySession(this)

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        retrofitService = HServices.getInstance(this)
        viewModel = ViewModelProvider(this, HPAViewFactory(HpaRespository(retrofitService))).get(HpaVModle::class.java)
        multiService = MultiService.getInstance(this)
        viewModelMulti = ViewModelProvider(this, VahanModelFactory(MultiServicRepository(multiService))).get(
            MultiSelectionViewModel::class.java)

        rc_number = intent.getStringExtra("RC").toString()
        off_code = intent.getStringExtra("off_code").toString()
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        multiServiceobj = intent.getSerializableExtra(VContant.MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraft
        multiServiceList = intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?

        binding.topHolder.multiServiceLabel.visibility = View.VISIBLE
        binding.topHolder.multiServiceLabel.text = rc_number
        var strUnderLine =  SpannableString(rc_number)
        strUnderLine.setSpan(UnderlineSpan(),0,strUnderLine.length,0)
        binding.topHolder.multiServiceLabel.text = strUnderLine

        if(multiServiceList!!.size<=1)
        {
            var languageKeySession:LanguageKeySession = LanguageKeySession(this)
            binding.topHolder.vahanServiceLable.text = languageKeySession.getPrefsData(
                LanguageConstants.HYPOTHECATION_ADDITION,
                getString(R.string.vahan_hypothecation_addition))
        }
        else
        {
            var languageKeySession:LanguageKeySession = LanguageKeySession(this)
            var ServicetitleUnderLine =  SpannableString(languageKeySession.getPrefsData(
                LanguageConstants.rcServices,
                getString(R.string.rc_service)))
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


        setUpToolBar(VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE,multiServiceList)



        if(isFaceless)
{
    binding.rcInd.parentLayout.weightSum = 3f

}

        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS,false)
        VContant.setVisbility(isFaceless,binding.rcInd.appMent)
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        binding.vehicleNumberTv.text = languageSession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        )+" "+rc_number

        binding.vehicleView.text = languageSession.getPrefsData(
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


        binding.topHolder.mvvmBack.setOnClickListener(View.OnClickListener {


            VUtility.exitAppPopUp(this,languageSession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))

        })

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }

        try
        {
            pDialog.show()
            viewModel.getStateMaster()
        }
        catch (e: Exception)
        {

        }

        viewModel.StateMaster.observe(this, Observer {

            pDialog.dismiss()
            try
            {
                var state  = VahanStateModleSubList()
                state.clear()
                state.add("Select State")
                state.add("Select State")
                state.add("Select State")
                state.add("Select State")
                val state_list: VahanStateModle = it
                state_list.add(0,state)
                val adapter = VahanStateAdapter(this, state_list)
                binding.selectSpinner.adapter = adapter

                pDialog.show()
                viewModel.getHtpType()


            } catch (e: Exception) {
                e.printStackTrace()
            }

        })


        viewModel.StateMaster_Error.observe(this, Observer {

            pDialog.dismiss()


        })


        viewModel.disLiveData.observe(this, Observer {
            pDialog.dismiss()
            try
            {
                var dis_val = DistictModleItem("Select District",0,"Select District")
                var dis_list: ArrayList<DistictModleItem> = it
                dis_list.add(0,dis_val)
                val adapter = VahanDisAdapter(this, dis_list)
                binding.currentDisticSpinner.adapter = adapter

            } catch (e: Exception) {
                e.printStackTrace()

            }

        })


        viewModel.disLiveData_Error.observe(this, Observer {

            pDialog.dismiss()


        })


        viewModel.getHtpTypeLiveDatat.observe(this, Observer {

            pDialog.dismiss()
            try
            {
                val state_list: HtpTypeModle = it
                var item = HTPModleItem("0","Select Type")
                state_list.add(0,item)
                val adapter = VahanHptTypeAdapter(this, state_list)
                binding.hptTypeSpinner.adapter = adapter
            }
            catch (e: Exception)
            {
                e.printStackTrace()
            }

        })


        viewModel.getHtpTypeLiveDatat_Error.observe(this, Observer {

            pDialog.dismiss()
            val state_list = ArrayList<HTPModleItem>()

            var item = HTPModleItem("0","Select Type")
            state_list.add(0,item)
            val adapter = VahanHptTypeAdapter(this, state_list)
            binding.hptTypeSpinner.adapter = adapter
        })



        binding.selectSpinner?.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener {
                    override fun onNothingSelected(parent: AdapterView<*>?) {

                    }

                    override fun onItemSelected(
                            parent: AdapterView<*>?,
                            view: View?,
                            position: Int,
                            id: Long
                    ) {

                        if(binding.selectSpinner.selectedItemPosition==0)
                        {

                        }
                        else
                        {
                            pDialog.show()
                            var value = binding.selectSpinner.selectedItem as VahanStateModleSubList
                            viewModel.getdist(value[0].toString())
                        }

                    }

                }


        val dateSetListener =
                DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                    cal.set(Calendar.YEAR, year)
                    cal.set(Calendar.MONTH, monthOfYear)
                    cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                    val myFormat = "dd-MM-yyyy"
                    val sdf = SimpleDateFormat(myFormat, Locale.US)
                    val day = DateFormat.format("dd", cal.getTime()) as String
                    val month = DateFormat.format("MM", cal.getTime()) as String
                    val year = DateFormat.format("yyyy", cal.getTime()) as String
                 //   Log.e("Date-", day.toString())
                    formated_date = year+"-"+month+"-"+day

                  //  Log.e("Date-", formated_date.toString())

                    binding.financeFromDateTv.text = sdf.format(cal.time)
                }

        binding.financeFromDateTv.setOnClickListener {
            val datePickerDialog  = DatePickerDialog(
                    this,
                    dateSetListener,
                    // set DatePickerDialog to point to today's date when it loads up
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
            )

            // datePickerDialog.datePicker.minDate = System.currentTimeMillis()
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)
        }


        binding.btnSubmit.setOnClickListener(View.OnClickListener {

            var finance_name  = binding.financerNameTv.text.toString()
            var house_number  = binding.houseNo.text.toString()
            var village_town  = binding.villageTown.text.toString()
            var land_mark  = binding.landMark.text.toString()
            var pine_code  = binding.currentPincode.text.toString()
            var finance_date = binding.financeFromDateTv.text.toString()
            var value = binding.selectSpinner.selectedItem as VahanStateModleSubList
//            viewModel.getdist(value[0].toString())

            if(binding.hptTypeSpinner.selectedItemPosition==0)
            {
                Toast.makeText(this,languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_HYPOTHENTICATION_TYPE,this.getString(R.string.please_enter_hypothentication_type)), Toast.LENGTH_SHORT).show()
            }
            else if(finance_name.length<2)
            {
                Toast.makeText(this,languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_THE_FINANCER_NAME,this.getString(R.string.please_enter_the_financer_name)), Toast.LENGTH_SHORT).show()
            }
           else if(house_number.length<2)
            {
                Toast.makeText(this,languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_VALID_HOUSE_NO,this.getString(R.string.please_enter_valid_house_no)), Toast.LENGTH_SHORT).show()
            }

            else if (village_town.length<3)
            {
                Toast.makeText(this,languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_VILLAGE_TOWN_CITY,this.getString(R.string.please_enter_village_town_city)), Toast.LENGTH_SHORT).show()
            }
//            else if (land_mark.length<3)
//            {
//                Toast.makeText(this,"Please enter the valid landmark", Toast.LENGTH_SHORT).show()
//            }
            else if (binding.selectSpinner.selectedItemPosition==0)
            {
                Toast.makeText(this,languageSession.getPrefsData(LanguageConstants.PLEASE_SELECT_THE_STATE,this.getString(R.string.please_select_the_state)), Toast.LENGTH_SHORT).show()

            }
            else if (binding.currentDisticSpinner.selectedItemPosition==0)
            {
                Toast.makeText(this,languageSession.getPrefsData(LanguageConstants.PLEASE_SELECT_DISTRICT,this.getString(R.string.please_select_district)), Toast.LENGTH_SHORT).show()

            }
            else if (pine_code.length<6)
            {
                Toast.makeText(this,languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_VALID_PINCODE,this.getString(R.string.please_enter_valid_pincode)), Toast.LENGTH_SHORT).show()
            }

            else if (binding.financeFromDateTv.text.length<2)
            {
                Toast.makeText(this,languageSession.getPrefsData(LanguageConstants.PLEASE_SELECT_DATE,this.getString(R.string.please_select_date)), Toast.LENGTH_SHORT).show()
            }
            else
            {
                try
                {
                    getCurrenTime()
                    var htp_code = binding.hptTypeSpinner.selectedItem as HTPModleItem
                    var dis = binding.currentDisticSpinner.selectedItem as DistictModleItem
                    var hpaDraft = HpaDto("",house_number,village_town,land_mark,dis.dist_cd,finance_name,pine_code.toInt(),value[0].toString(),sutils.dateformatrequest(finance_date),htp_code.hp_type_cd.toString(),off_code.toInt(),getCurrenTime(),VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE.toInt(),rc_number,
                       rcdetails.rc_owner_srNo?.toInt() ?:0 ,rcdetails.state_cd.toString())
                   draftObj = multiServiceobj!!.copy(hpaDto = hpaDraft)

                    if(VContant.getCurrentClass(
                            VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE,
                            multiServiceList
                        ).equals(VContant.REDIRECT,true))
                    {
                        pDialog.show()
                        viewModelMulti.saveToDraft(draftObj!!)
                    }
                    else
                    {
                        val intent = Intent()
                        if(VContant.getNexttoTO(
                                VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE,
                                multiServiceList))
                        {
                            val redirectClassname = Class.forName("com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity.TranferofOwnerShip."+ VContant.getCurrentClass(
                                VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE,
                                multiServiceList
                            )
                            )
                            intent.setClass(this,redirectClassname)
                        }
                        else
                        {
                            val redirectClassname = Class.forName("com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity."+ VContant.getCurrentClass(
                                VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE,
                                multiServiceList))
                            intent.setClass(this,redirectClassname)
                        }
                        intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY,multiServiceList)
                        intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, draftObj)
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
                catch (e:Exception)
                {
                    e.printStackTrace()
                }

            }
        })

        viewModelMulti.getDraftRespose.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            if(it.apiMessage?.statusCode==200)
            {
                var applicationNumer:String? = it.data?.applNo.toString()
                var to = it.data?.transferOwnershipDto
                var changeofAddress = it.data?.channgeOfAdressDto
                var hpaDto = it.data?.hpaDto
                var hpt = it.data?.hptDto
                var durcdto = it.data?.durcdto
                var copydraft = multiServiceobj?.copy(applNo = applicationNumer,durcdto = durcdto,hptDto = hpt,hpaDto = hpaDto,channgeOfAdressDto = changeofAddress)

                var intent = Intent(this, VahanMultiServiceConfirmationScreen::class.java)
                intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY,multiServiceList)
                intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, copydraft)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finish()

            }
        })


        viewModelMulti.getDraftResposeError.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            VContant.validate(this,it)
        })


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


}
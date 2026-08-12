package com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity

import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.SpannableString
import android.text.format.DateFormat
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.widget.AdapterView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_change_of_address_multiService
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanDisAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanStateAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.setVisbility
import com.nic.mparivahan.VahanServices.VahanModel.*
import com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox.MyCustomAlertDiaolg
import com.nic.mparivahan.VahanServices.VahanMultiService.Confirmation.VahanMultiServiceConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.ChanngeOfAdressDto
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.MultiServiceDraft
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiSelectionViewModel
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiServicRepository
import com.nic.mparivahan.VahanServices.VahanMultiService.MultiService
import com.nic.mparivahan.VahanServices.VahanMultiService.VahanModelFactory
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ChangeofaddressMultiBinding
import com.shuhart.stepview.StepView
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList


class ChangeOfAddressMultiService : AppCompatActivity()
{
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var binding: ChangeofaddressMultiBinding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService : VahanProService
    lateinit var pDialog: ProgressDialog
    var cal = Calendar.getInstance()
    lateinit var change_ofAddress : ChaangeOfAddressStatus
    var state_code:String?= null
    public lateinit var formated_date:String
    public lateinit var off_code:String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false
    lateinit var languageKeySession:LanguageKeySession
    var multiServiceList:ArrayList<String>? = ArrayList<String>()
    var multiServiceobj : MultiServiceDraft? = null
    var draftObj:MultiServiceDraft? = null

    lateinit var viewModelMulti: MultiSelectionViewModel
    lateinit var multiService : MultiService


    override fun onBackPressed()
    {
        exitAppPopUp(this,languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN)
        {
            if (keyCode == KeyEvent.KEYCODE_BACK)
            {
                exitAppPopUp(this,languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))

                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }


    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.changeofaddress_multi)
        binding = ChangeofaddressMultiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_change_of_address_multiService(this,binding)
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
        off_code = intent.getStringExtra("off_code").toString()
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS,false)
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
                LanguageConstants.VAHAN_CHANGE_OF_ADDRESS,
                getString(R.string.change_of_address))
        }
        else
        {
            var ServicetitleUnderLine =  SpannableString(languageKeySession.getPrefsData(
                LanguageConstants.rcServices,
                getString(R.string.rc_service)))
            ServicetitleUnderLine.setSpan(UnderlineSpan(),0,ServicetitleUnderLine.length,0)
            binding.topHolder.vahanServiceLable.text = ServicetitleUnderLine
        }

        binding.topHolder.vahanServiceLable.setOnClickListener(View.OnClickListener {
            try
            {
                MyCustomAlertDiaolg.myCustomAlert(this,multiServiceList)
            }
            catch (e:Exception)
            {

            }
        })
        setUpToolBar(VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE,multiServiceList)
        if(isFaceless)
        {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        setVisbility(isFaceless,binding.rcInd.appMent)
         languageKeySession = LanguageKeySession(this)

        binding.vehicleNumber.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        )+" "+rc_number
        binding.currentAddress.text = rcdetails.rc_present_address
        binding.permenentAddress.text = rcdetails.rc_permanent_address
        state_code  = rcdetails.state_cd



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

        binding.topHolder.mvvmBack.setOnClickListener(View.OnClickListener {
            exitAppPopUp(this, languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
        })

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }

        try
        {
            pDialog.show()
            viewModel.getStateMaster(this)
        }
        catch (e: Exception)
        {

        }


        binding.downArrowCurrent.setOnClickListener(View.OnClickListener
        {

            if (binding.currentAddressLinear.visibility == View.VISIBLE)
            {
                binding.currentAddressLinear.visibility = View.GONE
                binding.downArrowCurrent.setImageResource(R.drawable.ic_arrow_down)
            }
            else
            {
                binding.currentAddressLinear.visibility = View.VISIBLE
                binding.downArrowCurrent.setImageResource(R.drawable.ic_arrow_up)
            }


        })
        binding.downArrowPerment.setOnClickListener(View.OnClickListener
        {
            if (binding.permAddressLinear.visibility == View.VISIBLE)
            {
                binding.permAddressLinear.visibility = View.GONE
                binding.downArrowPerment.setImageResource(R.drawable.ic_arrow_down)
            }
            else
            {
                binding.permAddressLinear.visibility = View.VISIBLE
                binding.downArrowPerment.setImageResource(R.drawable.ic_arrow_up)
            }


        })


        binding.sameAsCurrent.setOnCheckedChangeListener { buttonView, isChecked ->

            if (isChecked)
            {

                val c_house_number: String = binding.currentHouseNumber.text.toString()
                val c_landmark: String = binding.currentLandmark.text.toString()
                val c_village: String = binding.currentVillageTown.text.toString()
                val c_pincode: String = binding.currentPincode.text.toString()

                if (!c_house_number.isNullOrEmpty())
                {
                    binding.permanentHouseNo.setText(c_house_number)
                }
                if (!c_landmark.isNullOrEmpty())
                {
                    binding.permanentLandMark.setText(c_landmark)
                }
                if (!c_village.isNullOrEmpty())
                {
                    binding.permeVillageTown.setText(c_village)
                }
                if (!c_pincode.isNullOrEmpty())
                {
                    binding.permanentPincode.setText(c_pincode)
                }

                if(binding.currentDisticSpinner.selectedItemPosition>0)
                {
                    binding.permenentDisSpinner.setSelection(binding.currentDisticSpinner.selectedItemPosition)
                }
            }
            else if (isChecked == false)
            {

            }
        }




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
                        viewModel.getdist(this@ChangeOfAddressMultiService,value[0].toString())
                    }

                }

            }



        binding.permenentStateSpinner?.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onNothingSelected(parent: AdapterView<*>?) {

                }

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long)
                {

                    if(binding.permenentStateSpinner.selectedItemPosition==0)
                    {

                    }
                    else
                    {
                        pDialog.show()
                        var value = binding.permenentStateSpinner.selectedItem as VahanStateModleSubList
                        viewModel.getdist_perm(this@ChangeOfAddressMultiService,value[0].toString())

                    }

                }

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

                try
                {
                    var pos =  getSpinnerPos(rcdetails.state_cd.toString(),state_list) as Int
             //       Log.e("pos",pos.toString())
                    binding.selectSpinner.setSelection(pos)
                    binding.selectSpinner.isEnabled = false


                    val adapter1 = VahanStateAdapter(this, state_list)
                    binding.permenentStateSpinner.adapter = adapter1
                    binding.permenentStateSpinner.setSelection(pos)
                    binding.permenentStateSpinner.isEnabled = false

                }
                catch (e:Exception)
                {
                    e.printStackTrace()
                }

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

            }
            catch (e: Exception)
            {
                e.printStackTrace()
            }

        })


        viewModel.disLiveData_Error.observe(this, Observer {

            pDialog.dismiss()


        })


        viewModel.disLiveData_per.observe(this, Observer {

            pDialog.dismiss()
            try
            {
                var dis_val = DistictModleItem("Select District",0,"Select District")
                var dis_list: ArrayList<DistictModleItem> = it
                dis_list.add(0,dis_val)
                val adapter = VahanDisAdapter(this, dis_list)
                binding.permenentDisSpinner.adapter = adapter
            }
            catch (e: Exception)
            {
                e.printStackTrace()
            }

        })

        viewModel.disLiveData_per_Error.observe(this, Observer {
            pDialog.dismiss()
        })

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
                formated_date = year+"-"+month+"-"+day
                binding.validFromTv.text = sdf.format(cal.time)
            }

        binding.validFromTv.setOnClickListener {
           val datePickerDialog  = DatePickerDialog(
                this@ChangeOfAddressMultiService,
                dateSetListener,
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            )
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)
        }


        binding.submitCod.setOnClickListener(View.OnClickListener {

            val c_house_number: String = binding.currentHouseNumber.text.toString()
            val c_landmark: String = binding.currentLandmark.text.toString()
            val c_village: String = binding.currentVillageTown.text.toString()
            val c_pincode: String = binding.currentPincode.text.toString()
            val p_house_number: String = binding.permanentHouseNo.text.toString()
            val p_landmark: String = binding.permanentLandMark.text.toString()
            val p_village: String = binding.permeVillageTown.text.toString()
            val p_pincode: String = binding.permanentPincode.text.toString()

            if (binding.validFromTv.text.length<2)
            {
                Toast.makeText(this,"Please select the date",Toast.LENGTH_SHORT).show()
            }
            else if(c_house_number.length<2)
            {
            Toast.makeText(this,"Please enter the valid house no",Toast.LENGTH_SHORT).show()
            }
            else if (c_village.length<3)
            {
                Toast.makeText(this,"Please enter the Village/Town/City",Toast.LENGTH_SHORT).show()
            }
            else if (c_landmark.length<3)
            {
                Toast.makeText(this,"Please enter the valid landmark",Toast.LENGTH_SHORT).show()

            }
            else if (binding.selectSpinner.selectedItemPosition==0)
            {
                Toast.makeText(this,"Please select the new current address state",Toast.LENGTH_SHORT).show()

            }
            else if (binding.currentDisticSpinner.selectedItemPosition==0)
            {
                Toast.makeText(this,"Please select the new current address district",Toast.LENGTH_SHORT).show()

            }
            else if (c_pincode.length<6)
            {
                Toast.makeText(this,"Please enter the valid PinCode",Toast.LENGTH_SHORT).show()
            }
            else if(p_house_number.length<3)
            {
                Toast.makeText(this,"Please enter the valid house no",Toast.LENGTH_SHORT).show()
            }
            else if (p_landmark.length<3)
            {
                Toast.makeText(this,"Please enter the valid landmark",Toast.LENGTH_SHORT).show()
            }
            else if (p_village.length<3)
            {
                Toast.makeText(this,"Please enter the Village/Town/City",Toast.LENGTH_SHORT).show()
            }

            else if (binding.permenentStateSpinner.selectedItemPosition==0)
            {
                Toast.makeText(this,"Please select the new permanent address state",Toast.LENGTH_SHORT).show()
            }
            else if (binding.permenentDisSpinner.selectedItemPosition==0)
            {
                Toast.makeText(this,"Please select the new permanent address district",Toast.LENGTH_SHORT).show()
            }

            else if (p_pincode.length<6)
            {
                Toast.makeText(this,"Please enter the valid PinCode",Toast.LENGTH_SHORT).show()
            }
            else
            {
                try
                {
                    var c_state = binding.selectSpinner.selectedItem as VahanStateModleSubList
                    var p_state_ss = binding.permenentStateSpinner.selectedItem as VahanStateModleSubList
                    var dis = binding.currentDisticSpinner.selectedItem as DistictModleItem
                    var p_dis = binding.permenentDisSpinner.selectedItem as DistictModleItem

                    var codobj: ChanngeOfAdressDto = com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.ChanngeOfAdressDto(40005,40005,"",c_house_number,c_village,c_landmark,dis.dist_cd,c_pincode.toInt(),c_state[0].toString(),"",3,formated_date,"",rcdetails.rc_off_cd!!.toInt(),"",p_house_number,p_village,p_landmark,p_dis.dist_cd,c_pincode.toInt(),p_state_ss[0].toString(),VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE.toInt(),rc_number,rcdetails.state_cd.toString(),off_code)
                    draftObj =  multiServiceobj!!.copy(channgeOfAdressDto = codobj)
                    if(VContant.getCurrentClass(
                            VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE,
                            multiServiceList
                        ).equals(VContant.REDIRECT,true))
                    {
                        pDialog.show()
                        viewModelMulti.saveToDraft(draftObj!!)
                    }
                    else
                    {
                        val intent = Intent()
                        if(VContant.getNexttoTO(VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE, multiServiceList))
                        {
                            val redirectClassname = Class.forName("com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity.TranferofOwnerShip."+ VContant.getCurrentClass(
                                VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE,
                                multiServiceList
                            )
                            )
                            intent.setClass(this,redirectClassname)
                        }
                        else
                        {
                            val redirectClassname = Class.forName("com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity."+ VContant.getCurrentClass(
                                VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE,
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

    fun getSpinnerPos(State_code:String,list:VahanStateModle):Int
    {
        for(item in list)
        {

            var state_string = item[0].toString()
            if(state_string.trim().equals(State_code))
            {
                return list.indexOf(item)
            }
        }

        return 0;

    }


    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {

            d.dismiss()

        }
        d.show()
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    fun exitAppPopUp(context: Context, message: String?)
    {
        val d = Dialog(context)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    fun  getServiceNameInArray(array: ArrayList<String>?):ArrayList<String>
    {
        var serviceArray  = kotlin.collections.ArrayList<String>()
        if(array!!.size>0)
        {
            for(item in array.indices)
            {
                serviceArray.add(VContant.getServiceName(this,array[item]))
            }

        }
        return serviceArray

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
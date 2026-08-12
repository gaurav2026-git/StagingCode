package com.nic.mparivahan.VahanServices.VahanMultiService.MultiServiceActivity.TranferofOwnerShip

import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Paint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.widget.AdapterView
import android.widget.Toast
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanStateAdapter
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOStorage.TransferOwnershipSharedPrefernces
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility.Companion.exitAppPopUp
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityChangeOfAddressTooBinding
import java.util.*
import androidx.lifecycle.Observer
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanTranAddressScreen
import com.nic.mparivahan.VahanEkyc.AadharModle.DoAadhaarResponse
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanDisAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.*
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.MultiServiceDraft
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.ActivityChangeOfAddressTooMultiBinding
import kotlin.collections.ArrayList


class AddressDetailTOOMobile : AppCompatActivity() {
    lateinit var binding:ActivityChangeOfAddressTooMultiBinding
   // lateinit var languageKeySession: LanguageKeySession
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService : VahanProService
    lateinit var pDialog: ProgressDialog
    var cal = Calendar.getInstance()
    lateinit var change_ofAddress : ChaangeOfAddressStatus
    var state_code:String?= null
    lateinit var formated_date:String
    lateinit var off_code:String
    lateinit var stateCd:String
    lateinit var currentDistrictGet:String
    lateinit var permanentDistrictGet:String
    lateinit var rcdetails: NrvDetails
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false
    lateinit var languageSession: LanguageKeySession
    var multiServiceList:ArrayList<String>? = ArrayList<String>()
    var multiServiceobj : MultiServiceDraft? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChangeOfAddressTooMultiBinding.inflate(layoutInflater)
        setContentView(binding.root)
        languageSession = LanguageKeySession(this)
        retrofitService = VahanProService.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageSession.getPrefsData(
            LanguageConstants.label_challan_please_wait, this.getString(
                R.string.loading_msg
            )
        ))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        stateCd = intent.getStringExtra("stateCd").toString()
        off_code = intent.getStringExtra("off_code").toString()
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails

        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS,false)
        multiServiceobj = intent.getSerializableExtra(VContant.MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraft
        multiServiceList = intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?
        setUpToolBar(VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE,multiServiceList)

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

        viewModel = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService))).get(VahanProViewModle::class.java)
        binding.topHolder.mvvmBack.setOnClickListener(View.OnClickListener {

            finish()
        })
        binding.vehicleView.setPaintFlags(binding.vehicleView.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)
        binding.vehicleView.setOnClickListener(View.OnClickListener {
            var intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rcdetails.rc_regn_no)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        })


        binding.nextPage.setOnClickListener {

            if (binding.houseStreetEnter.text.length<2)
            {
                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_HOUSE_NO_STREET_NAME, this.getString(
                        R.string.please_enter_house_no_street_name
                    )
                )
                    , Toast.LENGTH_SHORT).show()
            }
            else if(binding.currentVillageTown.text.length<2){

                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_CURRENT_VILLAGE_TOWN_CITY, this.getString(
                        R.string.please_enter_current_village_town_city
                    )
                ), Toast.LENGTH_SHORT).show()

            }
            else if(binding.currentLandmark.text.length<2){

                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_CURRENT_LANDMARK_POLICE_STATION, this.getString(
                        R.string.please_enter_current_landmark_police_station
                    )
                ), Toast.LENGTH_SHORT).show()

            }
            else if(binding.currentPinCode.text.length<2){

                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_CURRENT_PIN_CODE, this.getString(
                        R.string.please_enter_current_pin_code
                    )
                ), Toast.LENGTH_SHORT).show()

            }
            else if(binding.currentStateSpinner.selectedItemPosition==0){
                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.Select_STATE, this.getString(
                        R.string.please_select_current_state
                    )
                ), Toast.LENGTH_SHORT).show()

            }
            else if(binding.currentDistrictSpinner.selectedItemPosition==0){

                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.Select_DISTRCIT, this.getString(
                        R.string.please_select_current_district
                    )
                ), Toast.LENGTH_SHORT).show()
            }
           else if (binding.perHouseStreetEnter.text.length<2)
            {

                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_HOUSE_NO_STREET_NAME, this.getString(
                        R.string.please_enter_house_no_street_name
                    )
                ), Toast.LENGTH_SHORT).show()

            }
            else if(binding.perVillageTown.text.length<2){

                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_PERMANENT_VILLAGE_TOWN_CITY, this.getString(
                        R.string.please_enter_permanent_village_town_city
                    )
                ), Toast.LENGTH_SHORT).show()

            }
            else if(binding.perLandmark.text.length<2){

                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_PERMANENT_LANDMARK_POLICE_STATION, this.getString(
                        R.string.please_enter_permanent_landmark_police_station
                    )
                )
                    , Toast.LENGTH_SHORT).show()

            }
            else if(binding.perEnterPincode.text.length<2){


                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_PERMANENT_PIN_CODE, this.getString(
                        R.string.please_enter_permanent_pin_code
                    )
                ), Toast.LENGTH_SHORT).show()

            }
            else if(binding.perStateSpinner.selectedItemPosition==0){

                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.Select_PSTATE, this.getString(
                        R.string.select_pstate
                    )
                ), Toast.LENGTH_SHORT).show()

            }
            else if(binding.perDistrictSpinner.selectedItemPosition==0){

                Toast.makeText(this,languageSession.getPrefsData(
                    LanguageConstants.Select_PDISTRCIT, this.getString(
                        R.string.select_pdistrict
                    )
                ), Toast.LENGTH_SHORT).show()
            }
            else
            {

                var currentDisCode = binding.currentDistrictSpinner.selectedItem as DistictModleItem
                var perDisCode = binding.perDistrictSpinner.selectedItem as DistictModleItem
                var currentStateCd = binding.currentStateSpinner.selectedItem as VahanStateModleSubList
                var perStateCD = binding.perStateSpinner.selectedItem as VahanStateModleSubList

                TransferOwnershipSharedPrefernces(this).save_addressDetailTOOMulti(binding,currentStateCd[0].toString(),perStateCD[0].toString(),currentDisCode.dist_cd.toString(),perDisCode.dist_cd.toString())
                var intent = Intent(this,NomineeAndInsuranceDetailMulti::class.java)
                intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY,multiServiceList)
                intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiServiceobj)
                intent.putExtra("off_code",off_code)
                intent.putExtra(VContant.NEXGEN_isFACELESS,isFaceless)
                intent.putExtra("RcDetails", rcdetails)
                intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
                intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
                startActivity(intent)
            }
        }
        binding.previousPage.setOnClickListener {
            onBackPressed()
        }

        try
        {
            pDialog.show()
            viewModel.getStateMaster(this)
        }
        catch (e: Exception)
        {

        }

        binding.sameAsCurrent.setOnCheckedChangeListener { buttonView, isChecked ->

            if (isChecked)
            {
                val c_house_number: String = binding.houseStreetEnter.text.toString()
                val c_landmark: String = binding.currentLandmark.text.toString()
                val c_village: String = binding.currentVillageTown.text.toString()
                val c_pincode: String = binding.currentPinCode.text.toString()

                if (!c_house_number.isNullOrEmpty())
                {
                    binding.perHouseStreetEnter.setText(c_house_number)
                }
                if (!c_landmark.isNullOrEmpty())
                {
                    binding.perLandmark.setText(c_landmark)
                }

                if (!c_village.isNullOrEmpty())
                {
                    binding.perVillageTown.setText(c_village)
                }
                if (!c_pincode.isNullOrEmpty())
                {
                    binding.perEnterPincode.setText(c_pincode)
                }
                if(binding.currentDistrictSpinner.selectedItemPosition>0)
                {
                    binding.perDistrictSpinner.setSelection(binding.currentDistrictSpinner.selectedItemPosition)
                }
            }
            else if (isChecked == false)
            {

            }
        }

        binding.currentStateSpinner?.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onNothingSelected(parent: AdapterView<*>?) {

                }
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    if(binding.currentStateSpinner.selectedItemPosition==0)
                    {

                    }
                    else
                    {
                        pDialog.show()
                        var value = binding.currentStateSpinner.selectedItem as VahanStateModleSubList
                        viewModel.getdist(this@AddressDetailTOOMobile,value[0].toString())
                    }

                }

            }

        binding.perStateSpinner?.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onNothingSelected(parent: AdapterView<*>?) {

                }

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long)
                {

                    if(binding.perStateSpinner.selectedItemPosition==0)
                    {

                    }
                    else
                    {
                        pDialog.show()
                        var value = binding.perStateSpinner.selectedItem as VahanStateModleSubList
                        viewModel.getdist_perm(this@AddressDetailTOOMobile,value[0].toString())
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
                binding.currentStateSpinner.adapter = adapter

                try
                {
                    var pos =  getSpinnerPos(rcdetails.state_cd.toString().trim(),state_list) as Int
                    binding.currentStateSpinner.setSelection(pos)
                    binding.currentStateSpinner.isEnabled = false

                    val adapter1 = VahanStateAdapter(this, state_list)
                    binding.perStateSpinner.adapter = adapter1
                    binding.perStateSpinner.setSelection(pos)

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
                binding.currentDistrictSpinner.adapter = adapter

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
                binding.perDistrictSpinner.adapter = adapter
            }
            catch (e: Exception)
            {
                e.printStackTrace()
            }

        })
        viewModel.disLiveData_per_Error.observe(this, Observer {

            pDialog.dismiss()


        })
        binding.currentDistrictSpinner.onItemSelectedListener=object :AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                currentDistrictGet= parent?.getItemAtPosition(position).toString()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }

        }
        binding.perDistrictSpinner.onItemSelectedListener=object :AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                permanentDistrictGet= parent?.getItemAtPosition(position).toString()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }
        }
    }
    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }
    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN)
        {
            if (keyCode == KeyEvent.KEYCODE_BACK)
            {
                exitAppPopUp(this,languageSession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))

                return true
            }
        }
        return super.onKeyDown(keyCode, event)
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
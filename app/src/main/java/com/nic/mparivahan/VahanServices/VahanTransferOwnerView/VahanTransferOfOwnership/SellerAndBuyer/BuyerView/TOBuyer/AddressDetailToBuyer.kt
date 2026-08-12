package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer

import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.view.KeyEvent
import android.view.View
import android.widget.AdapterView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanDisAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanStateAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.ChaangeOfAddressStatus
import com.nic.mparivahan.VahanServices.VahanModel.DistictModleItem
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModle
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModleSubList
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.MultiServiceDraftTO
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOStorage.TOBuyerSharedPrefernces
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility.Companion.exitAppPopUp
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.AadhaartolayoutBinding
import java.util.Calendar


class AddressDetailToBuyer : AppCompatActivity() {
    lateinit var binding: AadhaartolayoutBinding

    // lateinit var languageKeySession: LanguageKeySession
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var pDialog: ProgressDialog
    var cal = Calendar.getInstance()
    lateinit var change_ofAddress: ChaangeOfAddressStatus
    var state_code: String? = null

    //   lateinit var formated_date:String
    lateinit var off_code: String
    lateinit var stateCd: String
    lateinit var currentDistrictGet: String
    lateinit var permanentDistrictGet: String
    lateinit var rcdetails: NrvDetails
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false
    lateinit var languageSession: LanguageKeySession
    var multiServiceList: java.util.ArrayList<String>? = java.util.ArrayList<String>()
    var multiServiceobj: MultiServiceDraftTO? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_change_of_address_too)
        binding = AadhaartolayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        //  vahanTranAddressScreen(this,binding)
        languageSession = LanguageKeySession(this)

        val vahanSession = VahanSession(this)
        if (vahanSession.getAppoinmentStatus()) {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        VContant.setVisbility(isFaceless, binding.rcInd.appMent)
        retrofitService = VahanProService.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            languageSession.getPrefsData(
                LanguageConstants.label_challan_please_wait, this.getString(
                    R.string.loading_msg
                )
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        stateCd = intent.getStringExtra("stateCd").toString()
        off_code = intent.getStringExtra("off_code").toString()
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        multiServiceobj =
            intent.getSerializableExtra(VContant.MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraftTO
        multiServiceList =
            intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as java.util.ArrayList<String>?
        binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
            LanguageConstants.toBuyerHeader,
            "Transfer of Ownership" + "(Buyer)"
        ).toString()
        binding.topHolder.multiServiceLabel.visibility = View.VISIBLE
        binding.topHolder.multiServiceLabel.text = rcdetails.rc_regn_no
        val strUnderLine = SpannableString(rcdetails.rc_regn_no)
        strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)
        binding.topHolder.multiServiceLabel.text = strUnderLine
        binding.topHolder.multiServiceLabel.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rcdetails.rc_regn_no)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        }

        viewModel = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitService))
        )[VahanProViewModle::class.java]
        binding.topHolder.mvvmBack.setOnClickListener {
            finish()
        }

        binding.nextPage.setOnClickListener {

            if (binding.houseStreetEnter.text.length < 2) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_HOUSE_NO_STREET_NAME, this.getString(
                            R.string.please_enter_house_no_street_name
                        )
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (binding.currentVillageTown.text.length < 2) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_CURRENT_VILLAGE_TOWN_CITY, this.getString(
                            R.string.please_enter_current_village_town_city
                        )
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (binding.currentLandmark.text.length < 2) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_CURRENT_LANDMARK_POLICE_STATION,
                        this.getString(
                            R.string.please_enter_current_landmark_police_station
                        )
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (binding.currentPinCode.text.length < 2) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_CURRENT_PIN_CODE, this.getString(
                            R.string.please_enter_current_pin_code
                        )
                    ), Toast.LENGTH_SHORT
                ).show()

            } else if (binding.currentStateSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.Select_STATE, this.getString(
                            R.string.please_select_current_state
                        )
                    ), Toast.LENGTH_SHORT
                ).show()

            } else if (binding.currentDistrictSpinner.selectedItemPosition == 0) {

                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.Select_DISTRCIT, this.getString(
                            R.string.please_select_current_district
                        )
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (binding.perHouseStreetEnter.text.length < 2) {

                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_HOUSE_NO_STREET_NAME, this.getString(
                            R.string.please_enter_house_no_street_name
                        )
                    ), Toast.LENGTH_SHORT
                ).show()

            } else if (binding.perVillageTown.text.length < 2) {

                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_PERMANENT_VILLAGE_TOWN_CITY, this.getString(
                            R.string.please_enter_permanent_village_town_city
                        )
                    ), Toast.LENGTH_SHORT
                ).show()

            } else if (binding.perLandmark.text.length < 2) {

                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_PERMANENT_LANDMARK_POLICE_STATION,
                        this.getString(
                            R.string.please_enter_permanent_landmark_police_station
                        )
                    ), Toast.LENGTH_SHORT
                ).show()

            } else if (binding.perEnterPincode.text.length < 2) {
                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_PERMANENT_PIN_CODE, this.getString(
                            R.string.please_enter_permanent_pin_code
                        )
                    ), Toast.LENGTH_SHORT
                ).show()

            } else if (binding.perStateSpinner.selectedItemPosition == 0) {

                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.Select_PSTATE, this.getString(
                            R.string.select_pstate
                        )
                    ), Toast.LENGTH_SHORT
                ).show()

            } else if (binding.perDistrictSpinner.selectedItemPosition == 0) {

                Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.Select_PDISTRCIT, this.getString(
                            R.string.select_pdistrict
                        )
                    ), Toast.LENGTH_SHORT
                ).show()
            } else {
                val currentDisCode = binding.currentDistrictSpinner.selectedItem as DistictModleItem
                val perDisCode = binding.perDistrictSpinner.selectedItem as DistictModleItem
                val currentStateCd =
                    binding.currentStateSpinner.selectedItem as VahanStateModleSubList
                val perStateCD = binding.perStateSpinner.selectedItem as VahanStateModleSubList
                TOBuyerSharedPrefernces(this).save_addressDetailTOO(
                    binding,
                    currentStateCd[0].toString(),
                    perStateCD[0].toString(),
                    currentDisCode.dist_cd.toString(),
                    perDisCode.dist_cd.toString()
                )
                val intent = Intent(this, NomineeAndInsuranceDetailTOBuyer::class.java)
                intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, multiServiceList)
                intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiServiceobj)
                intent.putExtra("off_code", off_code)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra("RcDetails", rcdetails)
                intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
                intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
                startActivity(intent)
            }
        }
        binding.previousPage.setOnClickListener {
            onBackPressed()
        }

        try {
            pDialog.show()
            viewModel.getStateMaster(this)
        } catch (e: Exception) {
            e.printStackTrace()
        }

        binding.sameAsCurrent.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                val c_house_number: String = binding.houseStreetEnter.text.toString()
                val c_landmark: String = binding.currentLandmark.text.toString()
                val c_village: String = binding.currentVillageTown.text.toString()
                val c_pincode: String = binding.currentPinCode.text.toString()

                if (!c_house_number.isNullOrEmpty()) {
                    binding.perHouseStreetEnter.setText(c_house_number)
                }
                if (!c_landmark.isNullOrEmpty()) {
                    binding.perLandmark.setText(c_landmark)
                }

                if (!c_village.isNullOrEmpty()) {
                    binding.perVillageTown.setText(c_village)
                }
                if (!c_pincode.isNullOrEmpty()) {
                    binding.perEnterPincode.setText(c_pincode)
                }
                if (binding.currentDistrictSpinner.selectedItemPosition > 0) {
                    binding.perDistrictSpinner.setSelection(binding.currentDistrictSpinner.selectedItemPosition)
                }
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

                    if (binding.currentStateSpinner.selectedItemPosition == 0) {

                    } else {
                        pDialog.show()

                        val value =
                            binding.currentStateSpinner.selectedItem as VahanStateModleSubList
                        viewModel.getdist(this@AddressDetailToBuyer, value[0].toString())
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
                    id: Long
                ) {

                    if (binding.perStateSpinner.selectedItemPosition == 0) {

                    } else {
                        pDialog.show()
                        val value = binding.perStateSpinner.selectedItem as VahanStateModleSubList
                        viewModel.getdist_perm(this@AddressDetailToBuyer, value[0].toString())
                    }
                }
            }


        viewModel.StateMaster.observe(this) {

            pDialog.dismiss()
            try {
                val state = VahanStateModleSubList()
                state.clear()
                state.add("Select State")
                state.add("Select State")
                state.add("Select State")
                state.add("Select State")
                val state_list: VahanStateModle = it
                state_list.add(0, state)
                val adapter = VahanStateAdapter(this, state_list)
                binding.currentStateSpinner.adapter = adapter

                try {
                    val pos = getSpinnerPos(stateCd, state_list) as Int
                    binding.currentStateSpinner.setSelection(pos)
                    binding.currentStateSpinner.isEnabled = false

                    val adapter1 = VahanStateAdapter(this, state_list)
                    binding.perStateSpinner.adapter = adapter1
                    binding.perStateSpinner.setSelection(pos)
                    //  binding.perStateSpinner.isEnabled = false

                } catch (e: Exception) {
                    e.printStackTrace()
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
        viewModel.StateMaster_Error.observe(this) {
            pDialog.dismiss()
        }
        viewModel.disLiveData.observe(this) {

            pDialog.dismiss()
            try {
                val dis_val = DistictModleItem("Select District", 0, "Select District")
                val dis_list: ArrayList<DistictModleItem> = it
                dis_list.add(0, dis_val)
                val adapter = VahanDisAdapter(this, dis_list)
                binding.currentDistrictSpinner.adapter = adapter

            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
        viewModel.disLiveData_Error.observe(this) {
            pDialog.dismiss()
        }


        viewModel.disLiveData_per.observe(this) {
            pDialog.dismiss()

            try {
                val dis_val = DistictModleItem("Select District", 0, "Select District")
                val dis_list: ArrayList<DistictModleItem> = it
                dis_list.add(0, dis_val)
                val adapter = VahanDisAdapter(this, dis_list)
                binding.perDistrictSpinner.adapter = adapter

            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
        viewModel.disLiveData_per_Error.observe(this) {
            pDialog.dismiss()
        }
        binding.currentDistrictSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    currentDistrictGet = parent?.getItemAtPosition(position).toString()
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                }

            }
        binding.perDistrictSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    permanentDistrictGet = parent?.getItemAtPosition(position).toString()
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                }
            }
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            if (keyCode == KeyEvent.KEYCODE_BACK) {
                exitAppPopUp(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                        this.getString(R.string.are_you_sure_you_want_to_leave)
                    )
                )

                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }

    fun getSpinnerPos(State_code: String, list: VahanStateModle): Int {
        for (item in list) {
            val state_string = item[0].toString()
            if (state_string.trim() == State_code) {
                return list.indexOf(item)
            }
        }
        return 0
    }
}
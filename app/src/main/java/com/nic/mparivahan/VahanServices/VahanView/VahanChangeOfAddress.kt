package com.nic.mparivahan.VahanServices.VahanView

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.format.DateFormat
import android.view.KeyEvent
import android.view.View
import android.widget.AdapterView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_change_of_address
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.ChangeOfAddressConfirmation
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanDisAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanMandalAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanStateAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.setVisbility
import com.nic.mparivahan.VahanServices.VahanModel.ChaangeOfAddressStatus
import com.nic.mparivahan.VahanServices.VahanModel.DistictModleItem
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.TalukaDtoResponseModal
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModle
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModleSubList
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityVahanChangeOfAddressBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class VahanChangeOfAddress : AppCompatActivity() {
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var binding: ActivityVahanChangeOfAddressBinding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var pDialog: ProgressDialog
    var cal = Calendar.getInstance()
    lateinit var change_ofAddress: ChaangeOfAddressStatus
    var state_code: String? = null
    lateinit var formated_date: String
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String

    var isFaceless: Boolean = false
    lateinit var languageKeySession: LanguageKeySession
    lateinit var finalOffCodeValue: String

    override fun onBackPressed() {
        //super.onBackPressed()
        exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            if (keyCode == KeyEvent.KEYCODE_BACK) {
                exitAppPopUp(
                    this,
                    languageKeySession.getPrefsData(
                        LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                        this.getString(R.string.are_you_sure_you_want_to_leave)
                    )
                )

                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }


    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vahan_change_of_address)
        binding = ActivityVahanChangeOfAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_change_of_address(this, binding)
        languageKeySession = LanguageKeySession(this)
        retrofitService = VahanProService.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        viewModel =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(retrofitService))
            )[VahanProViewModle::class.java]
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        off_code = intent.getStringExtra("off_code").toString()
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)

        if (isFaceless) {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        setVisbility(isFaceless, binding.rcInd.appMent)
        languageKeySession = LanguageKeySession(this)

        binding.vehicleNumber.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        ) + " " + rc_number
        binding.currentAddress.text = rcdetails.rc_present_address
        binding.permenentAddress.text = rcdetails.rc_permanent_address
        state_code = rcdetails.state_cd
        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        binding.vehicleView.paintFlags =
            binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        binding.vehicleView.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
            startActivity(intent)
        }

        binding.topHolder.mvvmBack.setOnClickListener {

            exitAppPopUp(
                this,
                languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        try {
            pDialog.show()
            viewModel.getStateMaster(this)
            viewModel.getTalukaForAp(
                this,
                VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE,
                rc_number,
                rcdetails.state_cd!!
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
        binding.downArrowCurrent.setOnClickListener {

            if (binding.currentAddressLinear.visibility == View.VISIBLE) {
                binding.currentAddressLinear.visibility = View.GONE
                binding.downArrowCurrent.setImageResource(R.drawable.ic_arrow_down)
            } else {
                binding.currentAddressLinear.visibility = View.VISIBLE
                binding.downArrowCurrent.setImageResource(R.drawable.ic_arrow_up)
            }
        }
        binding.downArrowPerment.setOnClickListener {
            if (binding.permAddressLinear.visibility == View.VISIBLE) {
                binding.permAddressLinear.visibility = View.GONE
                binding.downArrowPerment.setImageResource(R.drawable.ic_arrow_down)
            } else {
                binding.permAddressLinear.visibility = View.VISIBLE
                binding.downArrowPerment.setImageResource(R.drawable.ic_arrow_up)
            }
        }


        binding.sameAsCurrent.setOnCheckedChangeListener { buttonView, isChecked ->

            if (isChecked) {
                val c_house_number: String = binding.currentHouseNumber.text.toString()
                val c_landmark: String = binding.currentLandmark.text.toString()
                val c_village: String = binding.currentVillageTown.text.toString()
                val c_pincode: String = binding.currentPincode.text.toString()

                if (!c_house_number.isNullOrEmpty()) {
                    binding.permanentHouseNo.setText(c_house_number)
                }
                if (!c_landmark.isNullOrEmpty()) {
                    binding.permanentLandMark.setText(c_landmark)
                }

                if (!c_village.isNullOrEmpty()) {
                    binding.permeVillageTown.setText(c_village)
                }
                if (!c_pincode.isNullOrEmpty()) {
                    binding.permanentPincode.setText(c_pincode)
                }

                if (binding.currentDisticSpinner.selectedItemPosition > 0) {
                    binding.permenentDisSpinner.setSelection(binding.currentDisticSpinner.selectedItemPosition)
                }
            }
        }

        binding.selectSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onNothingSelected(parent: AdapterView<*>?) {

                }

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    if (binding.selectSpinner.selectedItemPosition == 0) {

                    } else {
                        pDialog.show()

                        val value = binding.selectSpinner.selectedItem as VahanStateModleSubList
                        viewModel.getdist(this@VahanChangeOfAddress, value[0].toString())
                    }

                }

            }

        binding.permenentStateSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onNothingSelected(parent: AdapterView<*>?) {

                }

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    if (binding.permenentStateSpinner.selectedItemPosition == 0) {

                    } else {
                        pDialog.show()
                        val value =
                            binding.permenentStateSpinner.selectedItem as VahanStateModleSubList
                        viewModel.getdist_perm(this@VahanChangeOfAddress, value[0].toString())
                    }

                }

            }

        viewModel.talukaResponseSucess.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            try {
                if (it.apiMessage.statusCode == 200) {
                    if (it.data.talukaEnabel) {
                        binding.mandalLl.visibility = View.VISIBLE
                        if (it.data.tmTalukDto.size > 0) {
                            val list = it.data.tmTalukDto
                            val selectItem =
                                TalukaDtoResponseModal(0, 0, "", "Select Mandal Name", 0, 0)
                            list.add(0, selectItem)
                            val adapter = VahanMandalAdapter(this, list)
                            binding.mandalSpinner.adapter = adapter
                        }
                    } else {
                        binding.mandalLl.visibility = View.GONE
                    }
                } else {
                    binding.mandalLl.visibility = View.GONE
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModel.talukaResponseFail.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            binding.mandalLl.visibility = View.GONE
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
                binding.selectSpinner.adapter = adapter

                try {
                    val pos = getSpinnerPos(rcdetails.state_cd.toString(), state_list)
                    //       Log.e("pos",pos.toString())
                    binding.selectSpinner.setSelection(pos)
                    binding.selectSpinner.isEnabled = false


                    val adapter1 = VahanStateAdapter(this, state_list)
                    binding.permenentStateSpinner.adapter = adapter1
                    binding.permenentStateSpinner.setSelection(pos)
                    binding.permenentStateSpinner.isEnabled = false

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
                binding.currentDisticSpinner.adapter = adapter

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
                binding.permenentDisSpinner.adapter = adapter

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModel.disLiveData_per_Error.observe(this) {
            pDialog.dismiss()
        }

        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val myFormat = "dd-MM-yyyy"
                val sdf = SimpleDateFormat(myFormat, Locale.US)


                val day = DateFormat.format("dd", cal.time) as String
                val month = DateFormat.format("MM", cal.time) as String
                val year = DateFormat.format("yyyy", cal.time) as String
                formated_date = year + "-" + month + "-" + day
                binding.validFromTv.text = sdf.format(cal.time)
            }

        binding.validFromTv.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                this@VahanChangeOfAddress,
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


        binding.submitCod.setOnClickListener {

            val c_house_number: String = binding.currentHouseNumber.text.toString()
            val c_landmark: String = binding.currentLandmark.text.toString()
            val c_village: String = binding.currentVillageTown.text.toString()
            val c_pincode: String = binding.currentPincode.text.toString()
            val p_house_number: String = binding.permanentHouseNo.text.toString()
            val p_landmark: String = binding.permanentLandMark.text.toString()
            val p_village: String = binding.permeVillageTown.text.toString()
            val p_pincode: String = binding.permanentPincode.text.toString()

            if (binding.validFromTv.text.length < 2) {
                Toast.makeText(this, "Please select the date", Toast.LENGTH_SHORT).show()
            } else if (c_house_number.length < 2) {
                Toast.makeText(this, "Please enter the valid house no", Toast.LENGTH_SHORT).show()
            } else if (c_village.length < 3) {
                Toast.makeText(this, "Please enter the Village/Town/City", Toast.LENGTH_SHORT)
                    .show()
            } else if (c_landmark.length < 3) {
                Toast.makeText(this, "Please enter the valid landmark", Toast.LENGTH_SHORT).show()

            } else if (binding.selectSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    "Please select the new current address state",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (binding.currentDisticSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    "Please select the new current address district",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (c_pincode.length < 6) {
                Toast.makeText(this, "Please enter the valid PinCode", Toast.LENGTH_SHORT).show()
            } else if (p_house_number.length < 3) {
                Toast.makeText(this, "Please enter the valid house no", Toast.LENGTH_SHORT).show()
            } else if (p_landmark.length < 3) {
                Toast.makeText(this, "Please enter the valid landmark", Toast.LENGTH_SHORT).show()
            } else if (p_village.length < 3) {
                Toast.makeText(this, "Please enter the Village/Town/City", Toast.LENGTH_SHORT)
                    .show()
            } else if (binding.permenentStateSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    "Please select the new permanent address state",
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.permenentDisSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    "Please select the new permanent address district",
                    Toast.LENGTH_SHORT
                ).show()
            } else if (p_pincode.length < 6) {
                Toast.makeText(this, "Please enter the valid PinCode", Toast.LENGTH_SHORT).show()
            } else if (binding.mandalLl.visibility == View.VISIBLE && binding.mandalSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    "Please select the mandal name",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                finalOffCodeValue = off_code
                if (binding.mandalLl.visibility == View.VISIBLE && binding.mandalSpinner.selectedItemPosition > 0) {
                    val mandalOffCd = binding.mandalSpinner.selectedItem as TalukaDtoResponseModal
                    finalOffCodeValue = mandalOffCd.offCd.toString()
                }

                proceedToNextScreen(finalOffCodeValue)

            }
        }


// change of address result -- >
        viewModel.change_of_Address.observe(this) {
            pDialog.dismiss()
            try {
                change_ofAddress = it
                val vahanSession = VahanSession(this)
                var dto: ChaangeOfAddressStatus? = null

                if (isFaceless) {
                    dto = change_ofAddress.copy(aadhaartxno = vahanSession.getAadharTran())

                } else {
                    dto = change_ofAddress.copy(aadhaartxno = " ")
                }

                val app_no = it.appl_no.toString()
                val intent = Intent(this, ChangeOfAddressConfirmation::class.java)
                intent.putExtra("App_no", app_no)
                intent.putExtra("COV", dto)
                intent.putExtra("state_code", rcdetails.state_cd)
                intent.putExtra("rc_number", rc_number)
                intent.putExtra("purpose_code", VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE)
                intent.putExtra("off_code", finalOffCodeValue)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)

                startActivity(intent)
                finish()

            } catch (e: Exception) {
                e.printStackTrace()
                pop_up_msg(this, "Unable to submit your request. please try again later!")

            }

        }

        viewModel.change_of_Address_Error.observe(this) {

            pDialog.dismiss()
            pop_up_msg(this, "Unable to submit your request. please try again later!")


        }
    }

    fun proceedToNextScreen(off_code: String) {
        try {
            val c_house_number: String = binding.currentHouseNumber.text.toString()
            val c_landmark: String = binding.currentLandmark.text.toString()
            val c_village: String = binding.currentVillageTown.text.toString()
            val c_pincode: String = binding.currentPincode.text.toString()
            val p_house_number: String = binding.permanentHouseNo.text.toString()
            val p_landmark: String = binding.permanentLandMark.text.toString()
            val p_village: String = binding.permeVillageTown.text.toString()
            val c_state = binding.selectSpinner.selectedItem as VahanStateModleSubList
            val p_state_ss =
                binding.permenentStateSpinner.selectedItem as VahanStateModleSubList
            val dis = binding.currentDisticSpinner.selectedItem as DistictModleItem
            val p_dis = binding.permenentDisSpinner.selectedItem as DistictModleItem


            pDialog.show()
            viewModel.SendRequestForCoA(
                this,
                c_house_number,
                c_village,
                c_landmark,
                dis.dist_cd.toString(),
                c_pincode,
                c_state[0].toString(),
                formated_date,
                p_house_number,
                p_village,
                p_landmark,
                p_dis.dist_cd.toString(),
                c_pincode,
                p_state_ss[0].toString(),
                rc_number,
                rcdetails.state_cd.toString(),
                off_code
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun getSpinnerPos(State_code: String, list: VahanStateModle): Int {
        for (item in list) {

            val state_string = item[0].toString()
            if (state_string.trim().equals(State_code)) {
                return list.indexOf(item)
            }
        }

        return 0

    }


    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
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

    fun exitAppPopUp(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)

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

}
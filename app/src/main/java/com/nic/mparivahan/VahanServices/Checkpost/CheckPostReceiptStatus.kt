package com.nic.mparivahan.Checkpost

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.InputFilter
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.view.View.GONE
import android.view.View.VISIBLE
import android.widget.AdapterView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Checkpost.CheckPostRepository.CheckPostRepository
import com.nic.mparivahan.Checkpost.CheckPostRepository.CheckPostService
import com.nic.mparivahan.Checkpost.CheckPostRepository.CheckPostViewFactory
import com.nic.mparivahan.Checkpost.CheckPostViewModel.CheckPostViewModel
import com.nic.mparivahan.Conts.LanguageChange.Companion.checkpost_receipt_status
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanStateAdapter
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModle
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModleSubList
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityCheckPostReceiptStatusBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import java.util.ArrayList

class CheckPostReceiptStatus : AppCompatActivity() {
    private lateinit var binding: ActivityCheckPostReceiptStatusBinding
    private var inputType: String = "Receipt"
    lateinit var langSession: LanguageKeySession
    lateinit var checkpostViewModel: CheckPostViewModel
    lateinit var mRcService: CheckPostService
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    var stateCode:String=""



    lateinit var dialog: ProgressDialog
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckPostReceiptStatusBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@CheckPostReceiptStatus)
        retrofitService = VahanProService.getInstance(this)



        checkpost_receipt_status(this,binding)
        dialog = ProgressDialog(this)
        dialog.setMessage(langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_WAIT, "Please wait..."))
        dialog.setCancelable(false)
        dialog.setCanceledOnTouchOutside(false)

        viewModel =
            ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService))).get(
                VahanProViewModle::class.java
            )


        initUI()
        binding.topBack.mvvmBack.setOnClickListener {

            finish()
        }
        try {
            dialog.show()
            viewModel.getStateMaster(this)
        } catch (e: Exception) {

        }
        viewModel.StateMaster.observe(this, Observer {
            dialog.dismiss()
            Log.e("got state", it.toString())
            try {
                var state = VahanStateModleSubList()
                state.clear()
                state.add("Select State")
                state.add("Select State")
                state.add("Select State")
                state.add("Select State")
                val state_list: VahanStateModle = it
                state_list.add(0, state)
                val adapter = VahanStateAdapter(this, state_list)
                binding.stateSpinner.adapter = adapter
                try {
                    // pDialog.show()
                    //  viewModel.getHptDetails(rc_number)
                } catch (e: Exception) {
                    e.printStackTrace()
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }

        })

        binding.stateSpinner?.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onNothingSelected(parent: AdapterView<*>?) {

                }

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    if (binding.stateSpinner.selectedItemPosition == 0) {

                    } else {
                        //dialog.show()
                        Log.e("stateInfo",binding.stateSpinner.selectedItem.toString())
                        var array:ArrayList<Any?>
                        array=binding.stateSpinner.selectedItem as ArrayList<Any?>
                        Log.e("stateInfo2", array[0] as String)
                        stateCode=array[0] as String

                    }

                }

            }

        checkpostViewModel.checKPostSuccessModel.observe(this){
            if (it.size>0){
                dialog.dismiss()

                val intent = Intent(this, CheckPostSearchList::class.java)
                intent.putExtra("vehReciptNo", binding.inputEt.text.toString())
                intent.putExtra("stateCode", stateCode)

                intent.putExtra("inputType", inputType)
                startActivity(intent)
            }
            else{
                showErrorMsg(langSession.getPrefsData(
                    LanguageConstants.record_error_msg, this.getString(
                        R.string.service_unavable_please_try
                    )
                )
                )
                dialog.dismiss()
            }
        }

        checkpostViewModel.checkPostVehcileModel.observe(this){
            if (it.size>0){
                dialog.dismiss()

                val intent = Intent(this, CheckPostSearchList::class.java)
                intent.putExtra("vehReciptNo", binding.enterVehicleNumber.text.toString())
                intent.putExtra("stateCode", stateCode)
                intent.putExtra("inputType", inputType)
                startActivity(intent)
            }
            else{
                showErrorMsg(langSession.getPrefsData(
                    LanguageConstants.record_error_msg, this.getString(
                        R.string.service_unavable_please_try
                    )
                ))
                dialog.dismiss()
            }
        }
        checkpostViewModel.checkPostErrorModel.observe(this) {
            Log.e("ErrorCheck",it)

           if (dialog.isShowing){
               dialog.dismiss()
               showErrorMsg("Record Not Available")
           }

        }
        checkpostViewModel.checkPostVehicleErrorModel.observe(this) {
            Log.e("ErrorCheck",it)

            if (dialog.isShowing){
                dialog.dismiss()
                showErrorMsg(langSession.getPrefsData(
                    LanguageConstants.record_error_msg, this.getString(
                        R.string.service_unavable_please_try
                    )
                ))
            }

        }
    }

    private fun initUI() {
        mRcService = CheckPostService.getInstance(this@CheckPostReceiptStatus)
        checkpostViewModel = ViewModelProvider(
            this,
            CheckPostViewFactory(CheckPostRepository(mRcService))
        )[CheckPostViewModel::class.java]
        binding.noticeNoRb.setOnClickListener {
            if (!binding.noticeNoRb.isSelected) {
                binding.noticeNoRb.isChecked = true
                binding.noticeNoRb.isSelected = true
                binding.vehicleNoRb.isChecked = false
                binding.vehicleNoRb.isSelected = false
                binding.noticeServiceLl.setBackgroundResource(R.drawable.corner_circle_14_selected)
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.inputEt.text?.clear()
                binding.inputEt.filters = arrayOf(InputFilter.LengthFilter(15))
                binding.inputEt.visibility= VISIBLE
                inputType = "Receipt"
                binding.inputEt.hint =langSession.getPrefsData(
                    LanguageConstants.ENTER_FANCYRECPNO, this.getString(
                        R.string.enter_receipt_number
                    )
                )

                binding.inputEt.error = null
                binding.vehicleDetailsLl.visibility = View.GONE


            } else {
                inputType = ""
                binding.noticeNoRb.isChecked = false
                binding.noticeNoRb.isSelected = false
                binding.noticeServiceLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
            }
        }

        binding.vehicleNoRb.setOnClickListener {
            if (!binding.vehicleNoRb.isSelected) {
                binding.noticeNoRb.isChecked = false
                binding.noticeNoRb.isSelected = false
                binding.vehicleNoRb.isChecked = true
                binding.vehicleNoRb.isSelected = true
                binding.noticeServiceLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_14_selected)
                binding.inputEt.text?.clear()
                binding.inputEt.filters = arrayOf(InputFilter.LengthFilter(10))
                binding.inputEt.hint = getString(R.string.enter_vehicle_number)
                inputType = "Vehicle"
                binding.inputEt.error = null
                binding.vehicleDetailsLl.visibility = View.VISIBLE
                binding.inputEt.visibility=GONE
                binding.getDetailsTv.isClickable=true
                Log.e("butvehicle",inputType+"selected")



            } else {
                inputType = ""
                binding.vehicleNoRb.isChecked = false
                binding.vehicleNoRb.isSelected = false
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
            }
        }

        binding.getDetailsTv.setOnClickListener {
          //  Log.e("butvehicle",inputType+"tested")
            if (!validateData() && Utility.isNotNullEmpty(inputType))
            {

              //  Log.e("butvehicle2","working...")
                if (inputType == "Vehicle")
                {
                //    Log.e("butvehicle3","working...")
                    dialog.show()

                    checkpostViewModel.getCheckpotsUsingVehicleNo(stateCode,binding.enterVehicleNumber.text.toString().trim())

                  /*  // validateRcDetails()
                    val intent = Intent(this, CheckPostSearchList::class.java)
                    intent.putExtra("vehReciptNo", binding.enterVehicleNumber.text.toString())
                    intent.putExtra("stateCode", stateCode)
                    intent.putExtra("inputType",inputType)
                    startActivity(intent)
                */}
                else if (inputType == "Receipt") {
                    dialog.show()

                    checkpostViewModel.getCheckpotsUsingReceiptNo(binding.inputEt.text.toString().trim())

                   // validateAvail(inputType,binding.enterVehicleNumber.text.toString(),stateCode)
                   }
            } else if (inputType == "") {
                showErrorMsg(langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_SELECT_ONE_SEARCH_TYPE, "Please select one search type"))
            }

        }



        binding.inputEt.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (s?.isNotEmpty() == true) {
                    binding.inputEt.error = null
                }
            }

            override fun afterTextChanged(s: Editable?) {

            }
        })


    }

    private fun validateAvail(inputTypeV: String, inputValueV: String, stateCodeV: String): Boolean {
        if (inputTypeV=="Vehicle") {
          //  Log.e("TestAvail","working... vehicle")
            checkpostViewModel.getCheckpotsUsingVehicleNo(stateCodeV,inputValueV)
            return true
        }
        else if (inputType=="Receipt"){
           // Log.e("TestAvailRes","working... vehicle")

            checkpostViewModel.getCheckpotsUsingReceiptNo(inputValueV)
             return true
        }
       return false
    }

    private fun validateData(): Boolean {

        if (inputType == "Vehicle") {
          //  Log.e("butvehicle",inputType+"validated")

            if (binding.stateSpinner.selectedItemPosition == 0) {

                Toast.makeText(this,  langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_SEL_STATE, this.getString(
                        R.string.please_selecr_State
                    )
                )
                    , Toast.LENGTH_SHORT).show()

                return true
            }
         else  if (binding.enterVehicleNumber.length()<3) {
                binding.enterVehicleNumber.error = langSession.getPrefsData(
                    LanguageConstants.ENTER_VEHICLE_NO, this.getString(
                        R.string.enter_rc_no_for_pending_transaction
                    )
                )

                binding.enterVehicleNumber.requestFocus()
                return true
            }
            else if (!binding.enterVehicleNumber.text.matches(Regex("[a-zA-Z0-9]*"))) {
                binding.inputEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_INVALID_VEHICLE_NO, getString(R.string.invalid_rc_no))
                binding.inputEt.requestFocus()
                return true
            } else if (binding.enterVehicleNumber.text.toString().length < 5) {
                binding.enterVehicleNumber.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_VALID_CHASSIS_NO, "Please enter the valid last 5 digit of chassis no.")
                binding.enterVehicleNumber.requestFocus()
                return true
            }
        }else if (inputType == "Receipt") {
            if (binding.inputEt.text.length==0) {

                binding.inputEt.error = langSession.getPrefsData(
                    LanguageConstants.PLS_ENTER_FANCYRECPNO, this.getString(
                        R.string.please_enter_rcpt_no
                    )
                )
                binding.inputEt.requestFocus()
                return true
            }else if (binding.inputEt.text.length < 5) {

                binding.inputEt.error =langSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_RCPT_NO5_CHAR, this.getString(
                        R.string.please_enter5_char_rcpt_no
                    )
                )
                binding.inputEt.requestFocus()
                return true
            }
        }

        return false
    }

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_OK_DIALOG_TEXT, getString(R.string.ok_txt))
        txt_dialog.text = message
        val titleTv = d.findViewById(R.id.tv_title) as TextView
        titleTv.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_DIALOG_MPARIVAHAN,
            getString(R.string.app_name)
        )
        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }
    private fun showErrorMsg(it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView
        cancle.visibility = View.GONE
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK, this.getString(
                R.string.ok_txt
            )
        )

        ok_button.background = ContextCompat.getDrawable(this, R.drawable.shape_red)
        ok_button.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = it

        ok_button.setOnClickListener {
            d.dismiss()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


}

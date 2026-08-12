package com.nic.mparivahan.VahanServices.VahanView

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_Select_service_screen
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityVahanSelectServiceScreenBinding

class VahanSelectServiceScreen : AppCompatActivity() {

    lateinit var binding: ActivityVahanSelectServiceScreenBinding
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var pDialog: ProgressDialog
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var session: VahanSession
    var serviceSelection: String = "0"
    var selectedPages: String = "0"
    var serviceSelection_HashMap: HashMap<String, String> = HashMap<String, String>()
    lateinit var mobile_number: String
    var off_code: String? = "0"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vahan_select_service_screen)
        binding = ActivityVahanSelectServiceScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_Select_service_screen(this, binding)

        retrofitService = VahanProService.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel =
            ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService))).get(
                VahanProViewModle::class.java
            )
        // viewModelStag = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitServiceStag))).get(VahanProViewModle::class.java)


        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        session = VahanSession(this)
        binding.txtVehicleNumber.text = rc_number
        //binding.txtRto.text = rcdetails.rc_registered_at
        binding.vahanServiceLable.text = VContant.displayServiceName(this, session)


        //  pDialog.show()
        //  viewModel.getOwnerdetails(this,rc_number,rcdetails.state_cd.toString(),"3")

        viewModel.ownerDetails_Livedata.observe(this, Observer {
            // pDialog.dismiss()
            try {
                if (!it.isNullOrEmpty()) {
                    off_code = rcdetails.rc_off_cd
                    binding.txtStateName.text = rcdetails.rc_c_state.toString()
                    mobile_number = it.toString()
                } else {
                    binding.txtStateName.text = rcdetails.rc_c_state.toString()
                    off_code = rcdetails.rc_off_cd
                }
                viewModel.getEgblity(this, rc_number)
            } catch (e: Exception) {
                e.printStackTrace()
            }


        })
        viewModel.ownerDetails_LivedataError.observe(this, Observer {
            pDialog.dismiss()
            binding.txtServiceSubmit.isEnabled = false
            validate(this, getString(R.string.service_unavable_please_try))
        })


        // for check the avaliblity of aadhar or mobile no -->
        viewModel.vahanOnlineLiveData.observe(this, Observer {
            // pDialog.dismiss()
            try {
                pDialog.dismiss()
                split_checkstring(it.service_auth_mode.toString())
            } catch (e: Exception) {
                e.printStackTrace()
            }
        })
        viewModel.vahanOnlineLiveDataError.observe(this, Observer {

            pDialog.dismiss()
            validate(this, getString(R.string.service_unavable_please_try))
        })
        try {
            if (session.getCode().equals(VContant.DUPLICATE_RC_CODE, true)) {
                binding.duplicateRc.isChecked = true
                serviceSelection_HashMap.put(VContant.DUPLICATE_RC, VContant.DUPLICATE_RC_CODE)

            }
            if (session.getCode().equals(VContant.HYPOTHECATION_ADDITION_CODE, true)) {
                binding.hyperAdd.isChecked = true
                serviceSelection_HashMap.put(
                    VContant.HYPOTHECATION_ADDITION,
                    VContant.HYPOTHECATION_ADDITION_CODE
                )

            }
            if (session.getCode().equals(VContant.HYPOTHECATION_CONTINUATION_CODE, true)) {
                binding.hyperCon.isChecked = true
                serviceSelection_HashMap.put(
                    VContant.HYPOTHECATION_CONTINUATION,
                    VContant.HYPOTHECATION_CONTINUATION_CODE
                )

            }
            if (session.getCode().equals(VContant.HYPOTHICATION_TERMINATION_CODE, true)) {
                binding.hyperTerm.isChecked = true
                serviceSelection_HashMap.put(
                    VContant.HYPOTHICATION_TERMINATION,
                    VContant.HYPOTHICATION_TERMINATION_CODE
                )
            }
            if (session.getCode().equals(VContant.CHANGE_OF_ADDRESS_CODE, true)) {
                binding.changeOfAddress.isChecked = true
                serviceSelection_HashMap.put(
                    VContant.CHANGE_OF_ADDRESS,
                    VContant.CHANGE_OF_ADDRESS_CODE
                )

            }
            if (session.getCode().equals(VContant.TRANFER_OF_OWNERSHIP_CODE, true)) {
                binding.transOwner.isChecked = true
                serviceSelection_HashMap.put(
                    VContant.TRANFER_OF_OWNERSHIP,
                    VContant.TRANFER_OF_OWNERSHIP_CODE
                )
            }

            if (session.getCode().equals(VContant.RCPARTICULAR_CODE, true)) {
                binding.rcParticular.isChecked = true
                serviceSelection_HashMap.put(VContant.RCPARTICULAR, VContant.RCPARTICULAR_CODE)
            }


            if (session.getCode().equals(VContant.NOC_CODE, true)) {
                binding.nocService.isChecked = true
                serviceSelection_HashMap.put(VContant.NOC, VContant.NOC_CODE)
            }


        } catch (e: Exception) {
            e.printStackTrace()
        }
        if (!rcdetails.state_cd.isNullOrEmpty()) {
            if (binding.txtStateName.text.length == 0) {
                binding.txtStateName.text = rcdetails.state_cd.toString()
            }
        } else {
            binding.txtStateName.text = "--"
        }
        binding.topHolder.mvvmBack.setOnClickListener(View.OnClickListener {

            finish()
        })

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }

        binding.txtServiceSubmit.setOnClickListener(View.OnClickListener {

            pDialog.show()
            var chassino = rcdetails.rc_chasi_no?.subSequence(
                rcdetails.rc_chasi_no.toString().length - 5,
                rcdetails.rc_chasi_no.toString().length
            )
            //   viewModel.validateRcNumberChassi(this,rcdetails.rc_regn_no.toString(),chassino.toString(),rcdetails.state_cd.toString(), VContant.conForPurCode(serviceSelection_HashMap))


//            var checkedValue = false
//            if (binding.duplicateRc.visibility == View.VISIBLE && binding.duplicateRc.isChecked || binding.transOwner.visibility == View.VISIBLE && binding.transOwner.isChecked
//                || binding.hyperAdd.visibility == View.VISIBLE && binding.hyperAdd.isChecked || binding.hyperTerm.visibility == View.VISIBLE && binding.hyperTerm.isChecked
//                || binding.hyperCon.visibility == View.VISIBLE && binding.hyperCon.isChecked || binding.changeOfAddress.visibility == View.VISIBLE && binding.changeOfAddress.isChecked || binding.rcParticular.visibility == View.VISIBLE && binding.rcParticular.isChecked || binding.nocService.visibility == View.VISIBLE && binding.nocService.isChecked)
//                {
//
//                checkedValue = true
//            }
//
//            if (checkedValue)
//            {
//                ConfirmPopUp(
//                    this,
//                    "You have chosen only 1 service Click Cancel to select more. Click Proceed to move ahead with current selection.",
//                    1
//                )
//            }
//            else
//            {
//                ConfirmPopUp(
//                    this,
//                    "Unable to proceed your request, Please try after some time!", 0
//                )
//            }

        })


        viewModel.validateRcNumber.observe(this, Observer {
            pDialog.dismiss()
            if (it != null) {
                try {
                    if (it.equals("200", true)) {

                        var checkedValue = false
                        if (binding.duplicateRc.visibility == View.VISIBLE && binding.duplicateRc.isChecked || binding.transOwner.visibility == View.VISIBLE && binding.transOwner.isChecked
                            || binding.hyperAdd.visibility == View.VISIBLE && binding.hyperAdd.isChecked || binding.hyperTerm.visibility == View.VISIBLE && binding.hyperTerm.isChecked
                            || binding.hyperCon.visibility == View.VISIBLE && binding.hyperCon.isChecked || binding.changeOfAddress.visibility == View.VISIBLE && binding.changeOfAddress.isChecked || binding.rcParticular.visibility == View.VISIBLE && binding.rcParticular.isChecked || binding.nocService.visibility == View.VISIBLE && binding.nocService.isChecked
                        ) {

                            checkedValue = true
                        }

                        if (checkedValue) {
                            ConfirmPopUp(
                                this,
                                "You have chosen only 1 service Click Add to select more. Click Proceed to move ahead with current selection.",
                                1
                            )
                        } else {
                            ConfirmPopUp(
                                this,
                                "Unable to proceed your request, Please try after some time!", 0
                            )
                        }
                    } else {
                        validate(this, getString(R.string.service_unavable_please_try))
                    }


                } catch (e: Exception) {
                    e.printStackTrace()
                }

            } else {
                validate(this, getString(R.string.service_unavable_please_try))

            }

        })


        viewModel.validateRcNumberError.observe(this, Observer {
            pDialog.dismiss()

            validate(this, it.toString())

        })


        binding.txtReset.setOnClickListener {
            if (binding.duplicateRc.visibility == View.VISIBLE)
                binding.duplicateRc.isChecked = false

            if (binding.changeOfAddress.visibility == View.VISIBLE)
                binding.changeOfAddress.isChecked = false

            if (binding.transOwner.visibility == View.VISIBLE)
                binding.transOwner.isChecked = false

            if (binding.hyperAdd.visibility == View.VISIBLE)
                binding.hyperAdd.isChecked = false

            if (binding.hyperCon.visibility == View.VISIBLE)
                binding.hyperCon.isChecked = false

            if (binding.hyperTerm.visibility == View.VISIBLE)
                binding.hyperTerm.isChecked = false

            if (binding.rcParticular.visibility == View.VISIBLE)
                binding.rcParticular.isChecked = false

            if (binding.nocService.visibility == View.VISIBLE)
                binding.nocService.isChecked = false


        }


        viewModel.getEgblityLiveData.observe(this, Observer {

            pDialog.dismiss()
            //   Log.e("Result--> ", it.toString())

            try {
                if (it.isduprc == true) {
                    binding.duplicateRc.visibility = View.VISIBLE
                }
                if (it.ishpa == true) {
                    binding.hyperAdd.visibility = View.VISIBLE
                }
                if (it.ishpc == true) {
                    binding.hyperCon.visibility = View.VISIBLE
                }
                if (it.ishpt == true) {
                    binding.hyperTerm.visibility = View.VISIBLE
                }
                if (it.isca == true) {
                    binding.changeOfAddress.visibility = View.VISIBLE
                }
                if (it.isto == true) {
                    binding.transOwner.visibility = View.GONE
                }
                if (it.isrcparticular == true) {

                    binding.rcParticular.visibility = View.VISIBLE
                }
                if (it.isnoc == true) {

                    binding.nocService.visibility = View.VISIBLE
                }

            } catch (e: Exception) {
                binding.txtServiceSubmit.isEnabled = false
                binding.txtServiceSubmit.alpha = .5f

            }

        })

        viewModel.getEgblityLiveDataError.observe(this, Observer {

            pDialog.dismiss()
            Log.e("Result--> Error", it.toString())
            binding.txtServiceSubmit.isEnabled = false
            binding.txtServiceSubmit.alpha = .5f

            validate(
                this,
                getString(R.string.service_unavable_please_try)
            )


        })



        binding.duplicateRc.setOnCheckedChangeListener { buttonView, isChecked ->

            if (isChecked) {
                binding.hyperAdd.isChecked = false
                binding.hyperCon.isChecked = false
                binding.hyperTerm.isChecked = false
                binding.changeOfAddress.isChecked = false
                binding.transOwner.isChecked = false
                binding.rcParticular.isChecked = false
                binding.nocService.isChecked = false

                serviceSelection = "Issue of duplicate RC"
                selectedPages = VContant.DUPLICATE_RC_CODE
                serviceSelection_HashMap.put(VContant.DUPLICATE_RC, VContant.DUPLICATE_RC_CODE)
            } else if (isChecked == false) {
                if (serviceSelection_HashMap.contains(VContant.DUPLICATE_RC)) {
                    serviceSelection_HashMap.remove(VContant.DUPLICATE_RC)
                }

            }
        }


        binding.hyperAdd.setOnCheckedChangeListener { buttonView, isChecked ->

            if (isChecked) {

                binding.duplicateRc.isChecked = false
                binding.hyperCon.isChecked = false
                binding.hyperTerm.isChecked = false
                binding.changeOfAddress.isChecked = false
                binding.transOwner.isChecked = false
                binding.rcParticular.isChecked = false
                binding.nocService.isChecked = false

                serviceSelection = "Hypothecation addition"
                selectedPages = VContant.HYPOTHECATION_ADDITION_CODE

                serviceSelection_HashMap.put(
                    VContant.HYPOTHECATION_ADDITION,
                    VContant.HYPOTHECATION_ADDITION_CODE
                )


            } else if (isChecked == false) {

                if (serviceSelection_HashMap.contains(VContant.HYPOTHECATION_ADDITION)) {
                    serviceSelection_HashMap.remove(VContant.HYPOTHECATION_ADDITION)
                }

            }
        }


        binding.hyperCon.setOnCheckedChangeListener { buttonView, isChecked ->

            if (isChecked) {

                binding.duplicateRc.isChecked = false
                binding.hyperAdd.isChecked = false
                binding.hyperTerm.isChecked = false
                binding.changeOfAddress.isChecked = false
                binding.transOwner.isChecked = false
                binding.rcParticular.isChecked = false
                binding.nocService.isChecked = false

                serviceSelection = "Hypothecation contribution"
                selectedPages = VContant.HYPOTHECATION_CONTINUATION_CODE

                serviceSelection_HashMap.put(
                    VContant.HYPOTHECATION_CONTINUATION,
                    VContant.HYPOTHECATION_CONTINUATION_CODE
                )


            } else if (isChecked == false) {

                if (serviceSelection_HashMap.contains(VContant.HYPOTHECATION_CONTINUATION)) {
                    serviceSelection_HashMap.remove(VContant.HYPOTHECATION_CONTINUATION)
                }

            }
        }


        binding.hyperTerm.setOnCheckedChangeListener { buttonView, isChecked ->

            if (isChecked) {

                binding.duplicateRc.isChecked = false
                binding.hyperAdd.isChecked = false
                binding.hyperCon.isChecked = false
                binding.changeOfAddress.isChecked = false
                binding.transOwner.isChecked = false
                binding.rcParticular.isChecked = false
                binding.nocService.isChecked = false

                serviceSelection = "Hypothecation termination"
                selectedPages = VContant.HYPOTHICATION_TERMINATION_CODE
                serviceSelection_HashMap.put(
                    VContant.HYPOTHICATION_TERMINATION,
                    VContant.HYPOTHICATION_TERMINATION_CODE
                )

            } else if (isChecked == false) {

                if (serviceSelection_HashMap.contains(VContant.HYPOTHICATION_TERMINATION)) {
                    serviceSelection_HashMap.remove(VContant.HYPOTHICATION_TERMINATION)
                }


            }
        }


        binding.changeOfAddress.setOnCheckedChangeListener { buttonView, isChecked ->

            if (isChecked) {
                binding.duplicateRc.isChecked = false
                binding.hyperAdd.isChecked = false
                binding.hyperCon.isChecked = false
                binding.hyperTerm.isChecked = false
                binding.transOwner.isChecked = false
                binding.rcParticular.isChecked = false
                binding.nocService.isChecked = false

                serviceSelection = "Change of address in RC"
                selectedPages = VContant.CHANGE_OF_ADDRESS_CODE
                serviceSelection_HashMap.put(
                    VContant.CHANGE_OF_ADDRESS,
                    VContant.CHANGE_OF_ADDRESS_CODE
                )


            } else if (isChecked == false) {

                if (serviceSelection_HashMap.contains(VContant.CHANGE_OF_ADDRESS)) {
                    serviceSelection_HashMap.remove(VContant.CHANGE_OF_ADDRESS)
                }


            }
        }


        binding.transOwner.setOnCheckedChangeListener { buttonView, isChecked ->

            if (isChecked) {
                binding.duplicateRc.isChecked = false
                binding.hyperAdd.isChecked = false
                binding.hyperCon.isChecked = false
                binding.hyperTerm.isChecked = false
                binding.changeOfAddress.isChecked = false
                binding.rcParticular.isChecked = false
                binding.nocService.isChecked = false

                serviceSelection = "Transfer of ownership"
                selectedPages = VContant.TRANFER_OF_OWNERSHIP_CODE
                serviceSelection_HashMap.put(
                    VContant.TRANFER_OF_OWNERSHIP,
                    VContant.TRANFER_OF_OWNERSHIP_CODE
                )

            } else if (isChecked == false) {

                if (serviceSelection_HashMap.contains(VContant.TRANFER_OF_OWNERSHIP)) {
                    serviceSelection_HashMap.remove(VContant.TRANFER_OF_OWNERSHIP)
                }
            }
        }


        binding.rcParticular.setOnCheckedChangeListener { buttonView, isChecked ->

            if (isChecked) {
                binding.duplicateRc.isChecked = false
                binding.hyperAdd.isChecked = false
                binding.hyperCon.isChecked = false
                binding.hyperTerm.isChecked = false
                binding.changeOfAddress.isChecked = false
                binding.transOwner.isChecked = false
                binding.rcParticular.isChecked = true
                binding.nocService.isChecked = false
                serviceSelection = "RC Particular"
                selectedPages = VContant.RCPARTICULAR_CODE
                serviceSelection_HashMap.put(VContant.RCPARTICULAR, VContant.RCPARTICULAR_CODE)

            } else if (isChecked == false) {

                if (serviceSelection_HashMap.contains(VContant.RCPARTICULAR)) {
                    serviceSelection_HashMap.remove(VContant.RCPARTICULAR)
                }
            }
        }


        binding.nocService.setOnCheckedChangeListener { buttonView, isChecked ->

            if (isChecked) {
                binding.duplicateRc.isChecked = false
                binding.hyperAdd.isChecked = false
                binding.hyperCon.isChecked = false
                binding.hyperTerm.isChecked = false
                binding.changeOfAddress.isChecked = false
                binding.transOwner.isChecked = false
                binding.rcParticular.isChecked = false


                serviceSelection = "NOC"
                selectedPages = VContant.NOC_CODE
                serviceSelection_HashMap.put(VContant.NOC, VContant.NOC_CODE)

            } else if (isChecked == false) {

                if (serviceSelection_HashMap.contains(VContant.NOC)) {
                    serviceSelection_HashMap.remove(VContant.NOC)
                }
            }
        }

    }


    // pop up messagr
    fun ConfirmPopUp(context: Context, message: String?, checkedValue: Int) {
        val d = Dialog(context)
        d.setContentView(R.layout.confirm_msg_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val pop_up_close = d.findViewById(R.id.pop_up_close) as TextView
        val process = d.findViewById(R.id.process) as TextView
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val close = d.findViewById(R.id.close) as TextView
        val btnHolderLl = d.findViewById(R.id.btnHolderLl) as LinearLayout
        val close_button = d.findViewById(R.id.cancel) as LinearLayout



        txt_dialog.text = message
        if (checkedValue == 0) {
            process.visibility = View.GONE
            close.visibility = View.VISIBLE
            btnHolderLl.visibility = View.GONE
        } else {
            close_button.visibility = View.VISIBLE
            process.visibility = View.VISIBLE
            close.visibility = View.GONE
            btnHolderLl.visibility = View.VISIBLE
            pop_up_close.setText("Add")
            pop_up_close.background = getResources().getDrawable(R.drawable.background_shape_blue);


        }

        pop_up_close.setOnClickListener {
            d.dismiss()

        }
        close_button.setOnClickListener {
            d.dismiss()

        }



        close.setOnClickListener { d.dismiss() }

        process.setOnClickListener {
            d.dismiss()

            //need to be remove -->
            pDialog.show()
            viewModel.checkAadorMobi(this, rcdetails.state_cd.toString())
        }
        d.show()
    }

    fun chooseProcessDiloge(context: Context, rc_number: String) {
        val d = Dialog(context)
        d.setContentView(R.layout.vahan_process_diloge)
        d.setCanceledOnTouchOutside(true)
        d.setCancelable(true)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val process_with_Adhar = d.findViewById(R.id.process_with_Adhar) as TextView
        val process_with_mobile = d.findViewById(R.id.process_with_mobile) as TextView
        process_with_Adhar.setOnClickListener {
            d.dismiss()
            var intent = Intent(context, VahanProcessWithAdhar::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("map", serviceSelection_HashMap);
            intent.putExtra("RcDetails", rcdetails);
            intent?.putExtra("off_code", off_code)
            context.startActivity(intent)
            finish()
        }

        process_with_mobile.setOnClickListener {
            d.dismiss()
            var intent = Intent(context, VahanGenerateOTPScreen::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("map", serviceSelection_HashMap);
            intent.putExtra("Mobile_no", mobile_number)
            intent.putExtra("RcDetails", rcdetails);
            intent?.putExtra("off_code", off_code)
            context.startActivity(intent)
            finish()
        }
        d.show()
    }

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()


        }
        d.show()
    }


    fun f1() {
        try {
            binding.duplicateRc.visibility = View.VISIBLE

            binding.hyperAdd.visibility = View.VISIBLE

            binding.hyperCon.visibility = View.VISIBLE

            binding.hyperTerm.visibility = View.VISIBLE

            binding.changeOfAddress.visibility = View.VISIBLE
            binding.transOwner.visibility = View.VISIBLE

        } catch (e: Exception) {

        }


    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    fun split_checkstring(check_string: String) {
        try {
            val step1 = check_string.replace('<', ' ').trim()
            val step2 = step1.replace('>', ' ').trim()
            val step3 = step2.split("&").map { it.trim() }
            if (step3.size > 1) {
                val step41 = step3.get(0).trim()
                val step42 = step3.get(1).trim()
                //   Log.e("Step1",step1.toString())
                //   Log.e("Step2",step2.toString())
                Log.e("step41", step41)
                Log.e("step42", step42)

                val stepA4 = step41.replace('(', ' ').replace("\\s".toRegex(), "").trim()
                val stepA5 = stepA4.replace(')', ' ').replace("\\s".toRegex(), "").trim()

                val stepM4 = step42.replace('(', ' ').replace("\\s".toRegex(), "").trim()
                val stepM5 = stepM4.replace(')', ' ').replace("\\s".toRegex(), "").trim()

                val aadhar = stepA5.split(",").map { it.trim() }
                val mobile = stepM5.split(",").map { it.trim() }

                Log.e("step43", stepA4)
                Log.e("step5", stepA5)
                Log.e("stepM4", stepM4)
                Log.e("stepM5", stepM5)
                //  Log.e("stepM6",conForPurCode(serviceSelection_HashMap).toString())

                if (aadhar.contains("0") && mobile.contains("0")) {
                    Log.e("condition--> ", "condition-->1")
                    chooseProcessDiloge(this, rc_number)
                } else if (aadhar.contains(conForPurCode(serviceSelection_HashMap).trim()) && mobile.contains(
                        conForPurCode(serviceSelection_HashMap).trim()
                    )
                ) {
                    Log.e("condition--> ", "condition-->2")

                    chooseProcessDiloge(this, rc_number)
                } else if (aadhar.contains("0") && mobile.contains(
                        conForPurCode(
                            serviceSelection_HashMap
                        ).trim()
                    )
                ) {
                    Log.e("condition--> ", "condition-->3")

                    chooseProcessDiloge(this, rc_number)
                } else if (aadhar.contains(conForPurCode(serviceSelection_HashMap).trim()) && mobile.contains(
                        "0"
                    )
                ) {
                    Log.e("condition--> ", "condition-->4")

                    chooseProcessDiloge(this, rc_number)
                } else if (aadhar.contains("0") && !mobile.contains(
                        conForPurCode(
                            serviceSelection_HashMap
                        ).trim()
                    )
                ) {
                    Log.e("condition--> ", "condition-->5")

                    // chooseProcessDiloge(this, rc_number)

                    // only go to adhar

                    var intent = Intent(this, VahanProcessWithAdhar::class.java)
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("map", serviceSelection_HashMap);
                    intent.putExtra("RcDetails", rcdetails);
                    intent?.putExtra("off_code", off_code)
                    startActivity(intent)
                    finish()
                } else if (!aadhar.contains(conForPurCode(serviceSelection_HashMap).trim()) && mobile.contains(
                        "0"
                    )
                ) {
                    Log.e("condition--> ", "condition-->6")

                    //  only go to mobile

                    var intent = Intent(this, VahanGenerateOTPScreen::class.java)
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("map", serviceSelection_HashMap);
                    intent.putExtra("Mobile_no", mobile_number)
                    intent.putExtra("RcDetails", rcdetails);
                    intent?.putExtra("off_code", off_code)

                    startActivity(intent)
                    finish()

                } else {
                    Log.e("condition--> ", "condition-->7")


                }


            }

        } catch (e: Exception) {
            e.printStackTrace()

        }


    }


    @SuppressLint("SetTextI18n")
    fun conForPurCode(serviceSelection_HashMap: java.util.HashMap<String, String>): String {

        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_RC)) {

            return VContant.DUPLICATE_RC_PURPOSE_CODE
        }
        if (serviceSelection_HashMap.containsKey(VContant.TRANFER_OF_OWNERSHIP)) {

            return "500"
        }
        if (serviceSelection_HashMap.containsKey(VContant.CHANGE_OF_ADDRESS)) {
            return VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE
        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHICATION_TERMINATION)) {
            return VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE
        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_CONTINUATION)) {
            return VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE

        }

        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_ADDITION)) {
            return VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE

        }
        if (serviceSelection_HashMap.containsKey(VContant.RCPARTICULAR)) {
            return VContant.RCPARTICULAR_PURPOSE_CODE

        }

        return "500";
    }


}//] n
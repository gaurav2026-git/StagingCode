package com.nic.mparivahan.RC

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.LanguageChange.Companion.shared_rc_screen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.ViewModel.RcViewModel
import com.nic.mparivahan.RC.ViewModel.RcViewModelFactory
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivitySharedRcScreenBinding
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.Session.LanguageKeySession

class SharedRcScreen : AppCompatActivity()
{
    private lateinit var binding: ActivitySharedRcScreenBinding
    lateinit var viewModel: RcViewModel
    lateinit var retrofitService : RcService
    lateinit var pDialog:ProgressDialog
    private var duration: String? = null
    lateinit var sessionManager: UserSessionManager
    lateinit var hashMap:HashMap<Int,Int>
	lateinit var session: LanguageKeySession

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        binding = ActivitySharedRcScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        shared_rc_screen(this@SharedRcScreen, binding)
        session = LanguageKeySession(this@SharedRcScreen)
        retrofitService = RcService.getInstance(this@SharedRcScreen)

        SaveSpinnerData()
        pDialog = ProgressDialog(this)
        pDialog.setMessage(session.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        sessionManager = UserSessionManager(this)

        viewModel = ViewModelProvider(this, RcViewModelFactory(RcRepository(retrofitService))).get(RcViewModel::class.java)

        //Mark:- Changes by Kishan During Bug Fix
        binding.tvShareRc.text = session.getPrefsData(LanguageConstants.share_rc,"Share RC")
        binding.sharedButton.text = session.getPrefsData(LanguageConstants.share_rc,"Share RC")
        val rc_number = getIntent().getStringExtra("RcNumber")
        if (rc_number != null) {
            if(!rc_number.isBlank())
            {
                binding.rcNoTxt.text = rc_number
                val adapter1: ArrayAdapter<*> = ArrayAdapter.createFromResource(this,
                        R.array.spinnerItems1, android.R.layout.simple_spinner_item
                )
                adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                binding.durationSpinner.setAdapter(adapter1)

                binding.durationSpinner.setOnItemSelectedListener(object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(parent: AdapterView<*>?, view: View, position: Int, id: Long) {
                        if (position > 0) {
                            //duration = parent.getItemAtPosition(position).toString();
                            duration = getDurationInDays(position).toString()
                        } else if (position == 0) {
                            duration = null
                        }
                    }


                    override fun onNothingSelected(parent: AdapterView<*>?) {}
                })

            }
        }

        binding.nexgenarrow.setOnClickListener(View.OnClickListener {

            finish()
        })

        binding.downArrow.setOnClickListener(View.OnClickListener {

            binding.durationSpinner.performClick()

        })
        //click to shared the rc -- >
        binding.sharedButton.setOnClickListener(View.OnClickListener {

            val mobile_number_text = binding.mobileNumber.text.toString()
            if (mobile_number_text.isNullOrEmpty() || mobile_number_text.length < 10)
            {
                val toast = Toast.makeText(applicationContext,
                    session.getPrefsData(LanguageConstants.LABEL_,getString(R.string.enter_mobile_no)),
                    Toast.LENGTH_LONG)
                toast.show()
            }
            else if (!UtilityUserAccout.isMobileValid(mobile_number_text))
            {
                val toast = Toast.makeText(applicationContext,
                    session.getPrefsData(LanguageConstants.LABEL_,getString(R.string.enter_mobile_no)),
                    Toast.LENGTH_LONG)
                toast.show()
            }
            else if (sessionManager.getMobileNo().toString().equals(mobile_number_text,true))
            {
                shareDiloge(this,"RC cannot be shared as You are allready Logged-In using this mobile number")
            }
            else if(binding.durationSpinner.selectedItemPosition==0)
            {
                val toast = Toast.makeText(applicationContext,
                    session.getPrefsData(LanguageConstants.select_duration,
                        "Please Select the duration"), Toast.LENGTH_LONG)
                toast.show()
            }
            else
            {
                pDialog.show()
                viewModel.getCitizendetails(mobile_number_text,this)
            }

        })


        viewModel.getCitizenDetails_livedata.observe(this, Observer
        {
            try
            {
                if (it.statusCode.equals("CTZN001", ignoreCase = true))
                {
                    viewModel.sendRequestForSharedDoc(sessionManager.getID().toString(), rc_number.toString(),binding.mobileNumber.text.toString(),hashMap.get(binding.durationSpinner.selectedItemPosition).toString(),this)
                }
                else if (!DashUtils.is_Null(it.statusDesc))
                {
                    pDialog.dismiss()
                    val toast = Toast.makeText(applicationContext, it.statusDesc.toString(), Toast.LENGTH_LONG)
                    toast.show()
			     }
            }
            catch (error: Exception)
            {
                pDialog.dismiss()
                error.printStackTrace()
                val toast = Toast.makeText(applicationContext,
                    session.getPrefsData(LanguageConstants.number_mparivahan,
                    "Number is not registered with the mParivahan"),
                    Toast.LENGTH_LONG)
                toast.show()

            }


        })



        viewModel.getCitizenDetails_error.observe(this, Observer
        {
          //  Log.e("error--", it.toString())
            pDialog.dismiss()
            val toast = Toast.makeText(applicationContext,
                session.getPrefsData(LanguageConstants.number_mparivahan,
                    "Number is not registered with the mParivahan"),
                Toast.LENGTH_LONG)
            toast.show()

        })


        // get the shared recive response -->
        viewModel.getSharedDocResponse.observe(this, Observer
        {
            try
            {
                pDialog.dismiss()
                if (it.statusCode.equals("VTLD001", ignoreCase = true))
                {
                    dilogeConfirmation(this,"RC Shared Successfully")
                }
                else
                {
                    dilogeConfirmation(this,it.statusDesc.toString())
                }

            } catch (error: Exception) {
                pDialog.dismiss()
                error.printStackTrace()
                val toast = Toast.makeText(applicationContext,
                    session.getPrefsData(LanguageConstants.number_mparivahan,
                        "Number is not registered with the mParivahan"),
                    Toast.LENGTH_LONG)
                toast.show()
            }
        })



        viewModel.getSharedDocResponse_error.observe(this, Observer
        {
            //   Log.e("error--", it.toString())
            pDialog.dismiss()

        })


        viewModel.getCitizenDetails_error.observe(this, Observer
        {
         //   Log.e("error--", it.toString())
            pDialog.dismiss()

            val toast = Toast.makeText(applicationContext,
                session.getPrefsData(LanguageConstants.number_mparivahan,
                    "Number is not registered with the mParivahan"),
                Toast.LENGTH_LONG)
            toast.show()
        })

        binding.tvShareRc.text = session.getPrefsData(LanguageConstants.share_rc,"Share RC")
        binding.sharedButton.text = session.getPrefsData(LanguageConstants.share_rc,"Share RC")
        binding.mobileNumber.hint = session.getPrefsData(LanguageConstants.LABEL_MB,"Enter Mobile No.")


    }

   
    fun SaveSpinnerData()
    {
        hashMap= HashMap<Int, Int>()
        hashMap.put(0, 0)
        hashMap.put(1, 1)
        hashMap.put(2, 7)
        hashMap.put(3, 15)
        hashMap.put(4, 30)
        hashMap.put(5, 60)
        hashMap.put(6, 90)
        hashMap.put(7, 120)
        hashMap.put(8, 150)
        hashMap.put(9 , 180)
        hashMap.put(10 , 365)
    }


    private fun getDurationInDays(position: Int): Int {
        return if (position == 1)
        {
            1
        }
        else if (position == 2)
        {
            7
        }
        else if (position == 3)
        {
            15
        }
        else if (position == 4)
        {
            30
        }

        else if (position == 4)
        {
            30
        }

        else
        {
            0
        }
    }



    fun dilogeConfirmation(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.shared_rc_diloge)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
		ok_button.text = session.getPrefsData(LanguageConstants.BTN_DL_SERV_CLOSE,"Close")
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }
        d.show()
    }

    fun shareDiloge(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView
        txt_dialog.text = message
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK,"OK")
        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }
	
}
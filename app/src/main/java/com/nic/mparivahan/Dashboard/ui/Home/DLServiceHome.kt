package com.nic.mparivahan.Dashboard.ui

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant.Companion.CHANGE_OF_ADDRESS_CODE
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant.Companion.DL_EXTRACT
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant.Companion.DL_EXTRACT_CODE
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant.Companion.DL_RENEWAL_CODE
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant.Companion.DL_REPLACEMENT
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant.Companion.DL_REPLACEMENT_CODE
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant.Companion.DUPLICATE_DL_CODE
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant.Companion.SERVICE_IDP_OF_DL_CODE
import com.nic.mparivahan.DLServicesAuth.View.DlServicesMainScreen
import com.nic.mparivahan.Dashboard.UtlityFieldsDashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Welcome.Repository.VersionRepoitory
import com.nic.mparivahan.Welcome.VersionService
import com.nic.mparivahan.Welcome.ViewModel.MyViewModelFactory
import com.nic.mparivahan.Welcome.ViewModel.WelcomeViewModel
import com.nic.mparivahan.databinding.ActivityDLServiceHomeBinding
import com.nic.mparivahan.Sarathithreeservices.view.ApplicationStatusActivity

class DLServiceHome : AppCompatActivity() {
    lateinit var nexgenarrow: LinearLayout
    lateinit var viewModel: WelcomeViewModel
    private lateinit var retrofitService : VersionService
    lateinit var pDialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_d_l_service_home)

        retrofitService = VersionService.getInstance(this@DLServiceHome)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel = ViewModelProvider(this, MyViewModelFactory(VersionRepoitory(retrofitService))).get(
            WelcomeViewModel::class.java)


        var binding: ActivityDLServiceHomeBinding =
            ActivityDLServiceHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.enrolledStateSarthi.text = "Enrolled States"
        binding.enrolledStateSarthi.setPaintFlags(binding.enrolledStateSarthi.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)


        binding.enrolledStateSarthi.setOnClickListener(View.OnClickListener {
            pDialog.show()
            viewModel.getEnableState(UtlityFieldsDashBoard.getRequestParamForSarthi().toString())


        })

        viewModel.getEnableStateLiveData.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()

            if(it.statusCode.equals("MSTR001",true))
            {
                var enableStateList = it.states
                UtlityFieldsDashBoard.getVahanSarthiEnableState(this, enableStateList)
            }
            else
            {

            }

        })

        viewModel.getEnableStateLiveDataError.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()

        })


        binding.nexgenarrow.setOnClickListener {
            finish()
        }

        binding.renewalOfDl.setOnClickListener {

            var challan = Intent(this, DlServicesMainScreen::class.java)
            var sahi_session = SarthiSession(this)
            sahi_session.savePage(SContant.DL_RENEWAL, DL_RENEWAL_CODE)
            startActivity(challan)

        }

        binding.duplicateDl.setOnClickListener {
            var challan = Intent(this, DlServicesMainScreen::class.java)
            var sahi_session = SarthiSession(this)
            sahi_session.savePage(SContant.DUPLICATE_DL, DUPLICATE_DL_CODE)
            startActivity(challan)
        }

        binding.changeOfAddress.setOnClickListener {
            var challan = Intent(this, DlServicesMainScreen::class.java)
            var sahi_session = SarthiSession(this)
            sahi_session.savePage(SContant.CHANGE_OF_ADDRESS, CHANGE_OF_ADDRESS_CODE)
            startActivity(challan)
        }

        binding.internationlPermit.setOnClickListener {
            var challan = Intent(this, DlServicesMainScreen::class.java)
            var sahi_session = SarthiSession(this)
            sahi_session.savePage(SContant.SERVICE_IDP_OF_DL, SERVICE_IDP_OF_DL_CODE)
            startActivity(challan)
        }

        binding.dlAbstract.setOnClickListener {
            var challan = Intent(this, DlServicesMainScreen::class.java)
            var sahi_session = SarthiSession(this)
            sahi_session.savePage(DL_EXTRACT, DL_EXTRACT_CODE)
            startActivity(challan)


        }
        binding.dlReplacement.setOnClickListener {
            var challan = Intent(this, DlServicesMainScreen::class.java)
            var sahi_session = SarthiSession(this)
            sahi_session.savePage(DL_REPLACEMENT, DL_REPLACEMENT_CODE)
            startActivity(challan)
        }

        binding.appStatusLayout.setOnClickListener {
            val challan = Intent(this, ApplicationStatusActivity::class.java)
            val sahi_session = SarthiSession(this)
            sahi_session.savePage("Application Status", "7")
            startActivity(challan)
        }

        binding.disposeAppLayout.setOnClickListener {
//            val challan = Intent(this, ApplicationStatusActivity::class.java)
//            val sahi_session = SarthiSession(this)
//            sahi_session.savePage("Dispose Application", "8")
//            startActivity(challan)

            pop_up_msg(this)

        }

        binding.withdrawServiceLayout.setOnClickListener {
//            val challan = Intent(this, ApplicationStatusActivity::class.java)
//            val sahi_session = SarthiSession(this)
//            sahi_session.savePage("Withdraw Services", "9")
//            startActivity(challan)

            pop_up_msg(this)
        }

        binding.mobileUpdateService.setOnClickListener {
            val challan = Intent(this, DlServicesMainScreen::class.java)
            val sahi_session = SarthiSession(this)
            sahi_session.savePage("Update Mobile Number", "10")
            startActivity(challan)
        }

    }

    fun pop_up_msg(context: Context?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = "Available Soon\n" +
                "(Under Development)"

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }

}
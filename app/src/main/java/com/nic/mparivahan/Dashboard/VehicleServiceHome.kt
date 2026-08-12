package com.nic.mparivahan.Dashboard

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanApplication
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanWithdraw
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanView.VahanMainViewScreen
import com.nic.mparivahan.VahanServices.updateMobileNo.VahanUpdateMobileActivity
import com.nic.mparivahan.Welcome.Repository.VersionRepoitory
import com.nic.mparivahan.Welcome.VersionService
import com.nic.mparivahan.Welcome.ViewModel.MyViewModelFactory
import com.nic.mparivahan.Welcome.ViewModel.WelcomeViewModel


class VehicleServiceHome : AppCompatActivity()
{
    lateinit var nexgenarrow:LinearLayout
    lateinit var pay_your_tax:LinearLayout
    lateinit var d_rc:LinearLayout
    lateinit var d_ht:LinearLayout
    lateinit var d_to:LinearLayout
    lateinit var change_of_address:LinearLayout
    lateinit var d_ha:LinearLayout
    lateinit var hc:LinearLayout
    lateinit var noc:LinearLayout
    lateinit var rc_partucular:LinearLayout
    lateinit var applStatusLl : LinearLayout
    lateinit var verifyPaymentLl : LinearLayout
    lateinit var disposeAppLl : LinearLayout
    lateinit var updateMobileLl : LinearLayout
    lateinit var  enrolled_state_vahan:TextView

    lateinit var viewModel: WelcomeViewModel
    private lateinit var retrofitService : VersionService
    lateinit var pDialog: ProgressDialog


    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vehicle_service_home)
        retrofitService = VersionService.getInstance(this@VehicleServiceHome)
        nexgenarrow = findViewById(R.id.nexgenarrow)
        pay_your_tax = findViewById(R.id.pay_your_tax)
        d_rc = findViewById(R.id.d_rc)
        d_ht = findViewById(R.id.d_ht)
        d_to = findViewById(R.id.d_to)
        change_of_address = findViewById(R.id.change_of_address)
        d_ha = findViewById(R.id.d_ha)
        hc = findViewById(R.id.hc)
        noc = findViewById(R.id.noc)
        rc_partucular = findViewById(R.id.rc_partucular)
        applStatusLl = findViewById(R.id.applStatusLl)
        verifyPaymentLl = findViewById(R.id.verifyPaymentLl)
        disposeAppLl = findViewById(R.id.disposeAppLl)
        enrolled_state_vahan = findViewById(R.id.enrolled_state_vahan)
        updateMobileLl = findViewById(R.id.mobile_update_service)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        viewModel = ViewModelProvider(this, MyViewModelFactory(VersionRepoitory(retrofitService))).get(
            WelcomeViewModel::class.java)
        enrolled_state_vahan.text = "Enrolled States"
        enrolled_state_vahan.paintFlags = enrolled_state_vahan.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        enrolled_state_vahan.setOnClickListener {

            pDialog.show()
            viewModel.getEnableState(UtlityFieldsDashBoard.getRequestParamForVahan().toString())

        }


            viewModel.getEnableStateLiveData.observe(this) {
                pDialog.dismiss()

                if (it.statusCode.equals("MSTR001", true)) {
                    var enableStateList = it.states
                    UtlityFieldsDashBoard.getVahanSarthiEnableState(this, enableStateList)
                } else {

                }

            }

        viewModel.getEnableStateLiveDataError.observe(this) {
            pDialog.dismiss()

        }




        pay_your_tax.setOnClickListener {

            //   val intent= Intent(this, PayTaxActivity::class.java)
            //    startActivity(intent)
            pop_up_msg(this)


        }



        nexgenarrow.setOnClickListener {

            finish()
        }

        noc.setOnClickListener {

            var vahanSession =  VahanSession(this)
            vahanSession.savePage(VContant.NOC,VContant.NOC_CODE)
            var intent  = Intent(this, VahanMainViewScreen::class.java)
            startActivity(intent)

        }

        rc_partucular.setOnClickListener {

            var vahanSession =  VahanSession(this)
            vahanSession.savePage(VContant.RCPARTICULAR,VContant.RCPARTICULAR_CODE)
            var intent  = Intent(this, VahanMainViewScreen::class.java)
            startActivity(intent)

        }


        hc.setOnClickListener {

            var vahanSession =  VahanSession(this)
            vahanSession.savePage(VContant.HYPOTHECATION_CONTINUATION,VContant.HYPOTHECATION_CONTINUATION_CODE)
            var intent  = Intent(this, VahanMainViewScreen::class.java)
            startActivity(intent)
        }


        d_ha.setOnClickListener {

            var vahanSession =  VahanSession(this)
            vahanSession.savePage(VContant.HYPOTHECATION_ADDITION,VContant.HYPOTHECATION_ADDITION_CODE)
            var intent  = Intent(this, VahanMainViewScreen::class.java)
            startActivity(intent)

        }


        d_rc.setOnClickListener {


            var vahanSession =  VahanSession(this)
            vahanSession.savePage(VContant.DUPLICATE_RC,VContant.DUPLICATE_RC_CODE)
            var intent  = Intent(this, VahanMainViewScreen::class.java)
            startActivity(intent)

        }


        d_ht.setOnClickListener {

            var vahanSession =  VahanSession(this)
            vahanSession.savePage(VContant.HYPOTHICATION_TERMINATION,VContant.HYPOTHICATION_TERMINATION_CODE)
            var intent  = Intent(this, VahanMainViewScreen::class.java)
            startActivity(intent)

        }


        d_to.setOnClickListener {

            var vahanSession =  VahanSession(this)
            vahanSession.savePage(VContant.TRANFER_OF_OWNERSHIP,VContant.TRANFER_OF_OWNERSHIP_CODE)
            var intent  = Intent(this, VahanMainViewScreen::class.java)
            startActivity(intent)

        }



        change_of_address.setOnClickListener {

            var vahanSession =  VahanSession(this)
            vahanSession.savePage(VContant.CHANGE_OF_ADDRESS,VContant.CHANGE_OF_ADDRESS_CODE)
            var intent  = Intent(this, VahanMainViewScreen::class.java)
            startActivity(intent)

        }

        applStatusLl.setOnClickListener {
            val intent = Intent(this, VahanApplication::class.java)
            startActivity(intent)
          //  pop_up_msg(this)

        }

        verifyPaymentLl.setOnClickListener {
         //   val intent = Intent(this, VahanVerifyPendingTransaction::class.java)
          //  startActivity(intent)

            pop_up_msg(this)
        }

        disposeAppLl.setOnClickListener {
            val intent = Intent(this, VahanWithdraw::class.java)
            startActivity(intent)
        }

        updateMobileLl.setOnClickListener {
            val intent = Intent(this, VahanUpdateMobileActivity::class.java)
            startActivity(intent)
        }


    }

    @SuppressLint("SetTextI18n")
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
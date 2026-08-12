package com.nic.mparivahan.VahanServices.FancyServices

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.widget.NestedScrollView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionAdapter.RunningAuctionAdapter
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionModel.Data
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionRepository.RunningAuctionFactory
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionRepository.RunningAuctionRepository
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionRepository.RunningAuctionRetrofitServices
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionViewModel.RunningAuctionViewModel
import com.nic.mparivahan.databinding.ActivityRunningAuctionBinding
import com.nic.mparivahan.databinding.ActivityRunnningAuctionDetailBinding
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.*

class RunningAuctionDetail : AppCompatActivity() {
    lateinit var binding: ActivityRunnningAuctionDetailBinding
    var pendingsearchList: ArrayList<Data> = ArrayList()
    lateinit var adapter : RunningAuctionAdapter
    lateinit var progressDialog: ProgressDialog
    //    lateinit var session: LanguageKeySession
    private lateinit var retrofitService: RunningAuctionRetrofitServices
    private lateinit var viewModel: RunningAuctionViewModel
    lateinit var stateCode:String
    lateinit var rtoCode:String
    var runningAuctionArray = ArrayList<Data>()
    lateinit var langSession: LanguageKeySession



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRunnningAuctionDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val extras = getIntent().extras
        if (extras != null) {
            stateCode = extras.getString("stateCode","HR")
            rtoCode = extras.getString("rtoCode","0")
            //Log.e("stateInfo",stateCode.toString())
            //Log.e("stateInfo",rtoCode.toString())
        }
        //    session = LanguageKeySession(this@ViewRcChallanActivity)

        binding.topHolder.vahanServiceLable.text="Running Auctions"
        lateinit var langSession: LanguageKeySession



        progressDialog = ProgressDialog(this@RunningAuctionDetail)
        progressDialog.setCancelable(false)
        progressDialog.setCanceledOnTouchOutside(false)
        //   progressDialog.setMessage(session.getPrefsData(LanguageConstants.label_challan_please_wait, "Please wait..."))
        retrofitService = RunningAuctionRetrofitServices.getInstanceForRunningAuction(this)

        initUI()


        viewModel.runningAuctionSuccess.observe(this) {
            try {
                if (it!!.status.equals("SUCCESS", true)) {
                    pendingsearchList = it.data as ArrayList<Data>

                   // Log.e("Fancyavailres","success55")
                    if (pendingsearchList.size > 0)
                    {
                        retrieveList(pendingsearchList)
                    }
                    else
                    {

                    }

                    if (progressDialog.isShowing) {
                        progressDialog.dismiss()
                    }
                } else {
                    if (progressDialog.isShowing) {
                        progressDialog.dismiss()
                    }

                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (progressDialog.isShowing) {
                    progressDialog.dismiss()
                }

            }
        }

        viewModel.runningAuctionError.observe(this) {
            if (progressDialog.isShowing) {
                progressDialog.dismiss()
                /*  if(it.equals("Error",true))
                 {
                     showErrorMsg("Error")

                 }
                 else
                 {
                     showErrorMsg(it)

                 }
 */
                /* binding.noRecordFound.visibility=VISIBLE
                 binding.noRecordFound.text=viewModel.availableFancyNumberError.toString()
            */ }


        }
    }

    private fun initUI() {

        viewModel = ViewModelProvider(
            this,
            RunningAuctionFactory(RunningAuctionRepository(retrofitService))
        ).get(RunningAuctionViewModel::class.java)

        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }

        binding.challanListRv.layoutManager = LinearLayoutManager(this)
        adapter = RunningAuctionAdapter(this@RunningAuctionDetail, arrayListOf())

        binding.challanListRv.adapter = adapter
        getPendingList()

    }

    private fun getPendingList() {
        try {
            progressDialog.show()
            viewModel.runningAuction(stateCode, rtoCode)
        } catch (e: Exception) {
            e.printStackTrace()
            if (progressDialog.isShowing) {
                progressDialog.dismiss()
            }
        }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun retrieveList(searchList: List<Data>) {

        adapter.apply {
            addListFull(searchList)
            notifyDataSetChanged()
        }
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
            // var intent=Intent(this,AvailableFancyNumberStatus::class.java)
            //startActivity(intent)

        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

}



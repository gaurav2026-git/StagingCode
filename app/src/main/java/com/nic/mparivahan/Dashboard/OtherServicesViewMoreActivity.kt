package com.nic.mparivahan.Dashboard

import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils.Companion.getIndexServCode
import com.nic.mparivahan.Dashboard.EnabledServices.Adapters.EsChallanAdapterHome
import com.nic.mparivahan.Dashboard.EnabledServices.Adapters.OtherServicesAdapterHome
import com.nic.mparivahan.Dashboard.EnabledServices.Interfaces.ESInterface
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Dashboard.EnabledServices.Repository.ESRepository
import com.nic.mparivahan.Dashboard.EnabledServices.ViewModel.ESFactory
import com.nic.mparivahan.Dashboard.EnabledServices.ViewModel.ESViewModel
import com.nic.mparivahan.Echallan.*
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import java.util.*
import kotlin.collections.ArrayList

class OtherServicesViewMoreActivity : AppCompatActivity() {

    private lateinit var printReceiptLl : LinearLayout
    private lateinit var challanStatusLl : LinearLayout
    private lateinit var challanPayment : LinearLayout
    private lateinit var verifyChallanPayment: LinearLayout
    private lateinit var printChallan: LinearLayout
    private lateinit var backIv : AppCompatImageView
    private lateinit var topHolder: RelativeLayout
    private lateinit var challan_recyclerView: RecyclerView
    private lateinit var challan_title: TextView
    private lateinit var vahan_service_lable: TextView
    lateinit var mESViewModel: ESViewModel
    private lateinit var mESInterface : ESInterface
    lateinit var pDialog: ProgressDialog


    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_challan_view_more)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        mESInterface = ESInterface.getInstance(this)
        mESViewModel = ViewModelProvider(
                this,
                ESFactory(ESRepository(mESInterface))
        ).get(ESViewModel::class.java)
        mESViewModel.getEnableServicechall(intent.getStringExtra("state_code").toString())

        initUI()
    }

    private fun initUI()
    {
        printReceiptLl = findViewById(R.id.printReceiptLl)
        challanStatusLl = findViewById(R.id.challan_status_linear)
        challanPayment = findViewById(R.id.challan_payment)
        verifyChallanPayment = findViewById(R.id.verify_payment_linear)
        printChallan = findViewById(R.id.printChallanLl)
        backIv = findViewById(R.id.mvvm_back)
        topHolder = findViewById(R.id.nexGenHolder)
        challan_recyclerView = findViewById(R.id.challan_recyclerView)
        challan_title = findViewById(R.id.challan_title)
        vahan_service_lable = findViewById(R.id.vahan_service_lable)

        var languageSession = LanguageKeySession(this)
        vahan_service_lable.text = languageSession.getPrefsData(
            LanguageConstants.LABEL_CHALLAN_RELATED,
            getString(R.string.challan_related_service)
        )

        vahan_service_lable.text = languageSession.getPrefsData(
            LanguageConstants.OTHER_SERVICES,
            getString(R.string.other_services)
        )

        backIv.setOnClickListener { onBackPressed() }
        topHolder.setOnClickListener {
            onBackPressed()
        }
        printReceiptLl.setOnClickListener {
            startActivity(Intent(this, SearchPrintReceiptActivity::class.java))
        }

        challanStatusLl.setOnClickListener {
            startActivity(Intent(this, SearchChallanOnlineActivity::class.java))
        }

        challanPayment.setOnClickListener {
            startActivity(Intent(this, PaymentSearchChallan::class.java))
        }

        verifyChallanPayment.setOnClickListener {
            startActivity(Intent(this, VerifyPaymentChallan::class.java))
        }

        printChallan.setOnClickListener {
            startActivity(Intent(this, SearchPrintChallanActivity::class.java))
        }

        mESViewModel.mGetEnableServiceChallan.observe(this)  {
            try
            {
                if(pDialog.isShowing)
                {
                    pDialog.dismiss()
                }
                if (it.statusCode.equals("MSTR001", ignoreCase = true))
                {
                    challan_recyclerView.visibility = View.VISIBLE
                    challan_recyclerView.setLayoutManager(GridLayoutManager(this,4))
                    var mList: ArrayList<Enabledservice> = it.enabledservice
                    Collections.sort(mList)
                    if(mList.size>0)
                    {
                        if(DashUtils.containsServCode(mList,"2001"))
                        {
                            if(getIndexServCode(mList,"2001")>-1)
                            {
                               // var challanServiceList: List<Enabledservice> = mList.subList(0,getIndexServCode(mList,"2001")).toList()
                                var otherServiceList: List<Enabledservice> = mList.subList(getIndexServCode(mList,"2001"),mList.size).toList()

                                val otherServiceAdapter = OtherServicesAdapterHome(otherServiceList , this,intent.getStringExtra("state_code").toString())
                                challan_recyclerView.adapter = otherServiceAdapter
                                otherServiceAdapter.notifyDataSetChanged()
                            }
                        }
                        else
                        {
                                                  }
                    }
                    else
                    {
                        challan_recyclerView.visibility = View.GONE
                    }
                }
                else
                {
                    challan_recyclerView.visibility = View.GONE
                }
            }
            catch (error: Exception)
            {
                error.printStackTrace()
                challan_recyclerView.visibility = View.GONE
            }
        }

        mESViewModel.mGetEnableServiceChallanError.observe(this) {
            try
            {
            }
            catch (error: Exception)
            {

            }
        }







    }
}
package com.nic.mparivahan.Dashboard.ui

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.EnabledServices.Adapters.EsVahanAdapterHome
import com.nic.mparivahan.Dashboard.EnabledServices.Interfaces.ESInterface
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Dashboard.EnabledServices.Repository.ESRepository
import com.nic.mparivahan.Dashboard.EnabledServices.ViewModel.ESFactory
import com.nic.mparivahan.Dashboard.EnabledServices.ViewModel.ESViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Welcome.ViewModel.WelcomeViewModel
import java.util.*
import kotlin.collections.ArrayList

lateinit var nexgenarrow:LinearLayout

class VehicleServiceHomeNew : AppCompatActivity()
{
    lateinit var lable:TextView
    lateinit var nexgenarrow:LinearLayout
    lateinit var pay_your_tax:LinearLayout
    lateinit var d_rc:LinearLayout
    lateinit var d_ht:LinearLayout
    lateinit var d_to:LinearLayout
    lateinit var change_of_address:LinearLayout
    lateinit var d_ha:LinearLayout
    lateinit var hc:LinearLayout
    lateinit var noc:LinearLayout

    lateinit var viewModel: WelcomeViewModel
    lateinit var pDialog: ProgressDialog
    lateinit var recyclerView_vahan : RecyclerView

    lateinit var sessionManager :UserSessionManager

    lateinit var mESViewModel: ESViewModel
    private lateinit var mESInterface : ESInterface

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vehicle_service_home_new)
        mESInterface = ESInterface.getInstance(this@VehicleServiceHomeNew)
        nexgenarrow = findViewById(R.id.nexgenarrow)
        lable = findViewById(R.id.lableService)

        val vehicle_title :TextView = findViewById<TextView>(R.id.vehicle_title)
        var langSession = LanguageKeySession(this)
        lable.text = langSession.getPrefsData(LanguageConstants.LABEL_VEHICLE_RELATED, getString(R.string.vehicle_related_service))

        recyclerView_vahan = findViewById<RecyclerView>(R.id.es_vahan_recyclerView)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        sessionManager = UserSessionManager(this);
        nexgenarrow.setOnClickListener {

            finish()
        }

        mESViewModel = ViewModelProvider(
                this,
                ESFactory(ESRepository(mESInterface))
        ).get(ESViewModel::class.java)

        pDialog.show()
        mESViewModel.getEnableServiceVahan(intent.getStringExtra("state_code").toString())
        mESViewModel.mGetEnableServiceVahan.observe(this, Observer {
            try
            {
                pDialog.dismiss()
                var mList: ArrayList<Enabledservice> = it.enabledservice
                Collections.sort(mList);
                recyclerView_vahan.setLayoutManager(GridLayoutManager(this,4))
                val esVahanAdapter = EsVahanAdapterHome(mList, this,intent.getStringExtra("state_code").toString())
                recyclerView_vahan.adapter = esVahanAdapter
            }
            catch (error: Exception)
            {
                pDialog.dismiss()

            }
        })

        mESViewModel.mGetEnableServiceVahanError.observe(this, Observer {
            try
            {
                pDialog.dismiss()
                          }
            catch (error: Exception)
            {

            }
        })



    }

    @SuppressLint("SetTextI18n")
    fun pop_up_msg(context: Context?)
    {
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
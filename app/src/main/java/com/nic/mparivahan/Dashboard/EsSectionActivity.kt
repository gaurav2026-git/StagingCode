package com.nic.mparivahan.Dashboard

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.preference.PreferenceManager
import android.util.Log
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.EnabledServices.Adapters.EsSarthiSectionAdapter
import com.nic.mparivahan.Dashboard.EnabledServices.Interfaces.ESInterface
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Dashboard.EnabledServices.Repository.ESRepository
import com.nic.mparivahan.Dashboard.EnabledServices.ViewModel.ESFactory
import com.nic.mparivahan.Dashboard.EnabledServices.ViewModel.ESViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import java.util.Collections

class EsSectionActivity : AppCompatActivity() {

    lateinit var mESViewModel: ESViewModel
    private lateinit var mESInterface: ESInterface
    lateinit var recyclerView: RecyclerView

    lateinit var  lableService:TextView
    lateinit var mContext: Context
    lateinit var sessionManager: UserSessionManager
    lateinit var nexgenarrow: LinearLayout
    lateinit var mLanguageKeySession: LanguageKeySession
    lateinit var dl_related_service: TextView
    var secion = ArrayList<Int>()
    var sectionList  = ArrayList<ArrayList<Enabledservice>>()
    lateinit var pDialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.sectionview)

        mContext = this@EsSectionActivity
        sessionManager = UserSessionManager(mContext);
        mLanguageKeySession = LanguageKeySession(mContext);
        mESInterface = ESInterface.getInstance(mContext)
        recyclerView = findViewById(R.id.es_vahan_recyclerView)
        lableService = findViewById(R.id.lableService)
        nexgenarrow = findViewById(R.id.nexgenarrow)

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        section()
        lableService.text = mLanguageKeySession.getPrefsData(
            LanguageConstants.LABEL_DRIVING_LICENCE_RELATED,
            "Driving Licence Related Services"
        )

        nexgenarrow.setOnClickListener {
            finish()
        }

        mESViewModel = ViewModelProvider(
            this,
            ESFactory(ESRepository(mESInterface))
        ).get(ESViewModel::class.java)

        if (CheckConnection.checkForInternet(this))
        {
            //pb_es.visibility = View.VISIBLE
            pDialog.show()
            mESViewModel.getEnableServiceVM(intent.getStringExtra("state_code").toString())
        } else {
        //    pb_es.visibility = View.GONE
            Toast.makeText(
                applicationContext,
                mLanguageKeySession.getPrefsData(
                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                    getString(R.string.kindly_check_your_internet_connection)
                ),
                Toast.LENGTH_LONG
            ).show()
        }


        mESViewModel.mGetEnableService.observe(this, androidx.lifecycle.Observer {
            try {
                pDialog.dismiss()
                //pb_es.visibility = View.GONE
                if (it.statusCode.equals("MSTR001", true))
                {
                    var mList: ArrayList<Enabledservice> = it.enabledservice
                    Collections.sort(mList)
                    setSelectionList(mList)
                    var enabledServiceList = ArrayList<String>()
                    for(item in mList.indices)
                    {
                        enabledServiceList.add(mList[item].servCode)
                    }
                    val saveSharedPrefs =  PreferenceManager.getDefaultSharedPreferences(this.applicationContext)
                    val prefsEditor = saveSharedPrefs.edit()
                    val saveGson = Gson()
                    val saveJson = saveGson.toJson(enabledServiceList)
                    prefsEditor.putString("enabledServiceList", saveJson)
                    prefsEditor.commit()
                }
                else
                {
                    pop_up_msg(it.statusDesc)
                }
            } catch (error: Exception) {
                //pb_es.visibility = View.GONE
                //pop_up_msg(getString(R.string.service_unavable_please_try))
                pop_up_msg(mLanguageKeySession.getPrefsData(
                    LanguageConstants.NO_DETAILS,
                    getString(R.string.no_Details_are_avail)
                ))
            }
        })

        mESViewModel.mGetEnableServiceError.observe(this, androidx.lifecycle.Observer {
          //  pb_es.visibility = View.GONE
            pDialog.dismiss()
        })
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    fun setSelectionList(mList: ArrayList<Enabledservice>)
    {
        for(i in secion.indices)
        {
            Log.e("Test",mList.toString())

            var list = ArrayList<Enabledservice>()
            list.clear()
            for(item in mList.indices)
            {
                if(secion[i]==mList[item].servSection)
                {
                    list.add(mList[item])
                }
            }

            if(list.size>0)
            {
                Log.e("Test",i.toString())
                sectionList.add(list)
            }
        }

        recyclerView.layoutManager = LinearLayoutManager(mContext)
        val esSarathiAdapter = EsSarthiSectionAdapter(sectionList, mContext, intent.getStringExtra("state_code").toString())
        recyclerView.adapter = esSarathiAdapter
    }
    fun section()
    {
        for(i in 0..4)
        {
            secion.add(i)
        }
    }


}
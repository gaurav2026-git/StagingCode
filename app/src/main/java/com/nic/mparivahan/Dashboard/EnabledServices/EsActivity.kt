package com.nic.mparivahan.Dashboard.EnabledServices

import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.preference.PreferenceManager
import android.view.View
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.EnabledServices.Adapters.EsSarathiScreenAdapter
import com.nic.mparivahan.Dashboard.EnabledServices.Interfaces.ESInterface
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Dashboard.EnabledServices.Repository.ESRepository
import com.nic.mparivahan.Dashboard.EnabledServices.ViewModel.ESFactory
import com.nic.mparivahan.Dashboard.EnabledServices.ViewModel.ESViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import java.util.*

class EsActivity : AppCompatActivity() {

    lateinit var mESViewModel: ESViewModel
    private lateinit var mESInterface: ESInterface
    lateinit var recyclerView: RecyclerView

    lateinit var  lableService:TextView
    lateinit var mContext: Context
    lateinit var sessionManager: UserSessionManager
    lateinit var nexgenarrow: LinearLayout
    lateinit var pb_es: ProgressBar
    lateinit var mLanguageKeySession: LanguageKeySession
    lateinit var dl_related_service: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_es)

        mContext = this@EsActivity
        sessionManager = UserSessionManager(mContext);
        mLanguageKeySession = LanguageKeySession(mContext);
        mESInterface = ESInterface.getInstance(mContext)
        recyclerView = findViewById<RecyclerView>(R.id.es_sarathi_recyclerView)
        lableService = findViewById<TextView>(R.id.lableService)


        nexgenarrow = findViewById<LinearLayout>(R.id.nexgenarrow)
        pb_es = findViewById<ProgressBar>(R.id.pb_es)
        dl_related_service = findViewById<TextView>(R.id.dl_related_service)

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

        if (CheckConnection.checkForInternet(this)) {
            pb_es.visibility = View.VISIBLE
            mESViewModel.getEnableServiceVM(intent.getStringExtra("state_code").toString())
        } else {
            pb_es.visibility = View.GONE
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
                pb_es.visibility = View.GONE
                if (it.statusCode.equals("MSTR001", true))
                {

                    var mList: ArrayList<Enabledservice> = it.enabledservice
//                    Collections.sort(mList)


/*
                    mList.add(0, Enabledservice("", "551","",551,"S",
                        "Issue of Conductor Licence", "",551,"",551))

                    mList.add(1, Enabledservice("", "552","",552,"S",
                        "Renewal of CL", "",552,"",552))

                    mList.add(2, Enabledservice("", "553","",553,"S",
                        "Change of Address in CL", "",553,"",553))

                    mList.add(3, Enabledservice("", "554","",554,"S",
                        "Duplicate CL", "",554,"",554))

                    mList.add(4, Enabledservice("", "559","",559,"S",
                        "Change of Name in  CL", "",559,"",559))

                    mList.add(5, Enabledservice("", "548","",548,"S",
                        "Change of Date of Birth", "",548,"",548))

                    mList.add(6, Enabledservice("", "524","",524,"S",
                        "Endorsement to Drive in Hill Region", "",524,"",524))

                    mList.add(7, Enabledservice("", "460","",460,"S",
                        "Appointment Cancel", "",460,"",460))
*/

                    recyclerView.layoutManager = GridLayoutManager(mContext, 4)
                    val esSarathiAdapter = EsSarathiScreenAdapter(mList, mContext, intent.getStringExtra("state_code").toString())
                    recyclerView.adapter = esSarathiAdapter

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
                pb_es.visibility = View.GONE
                //pop_up_msg(getString(R.string.service_unavable_please_try))
                pop_up_msg(mLanguageKeySession.getPrefsData(
                    LanguageConstants.NO_DETAILS,
                    getString(R.string.no_Details_are_avail)
                ))
            }
        })

        mESViewModel.mGetEnableServiceError.observe(this, androidx.lifecycle.Observer {
            pb_es.visibility = View.GONE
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

}
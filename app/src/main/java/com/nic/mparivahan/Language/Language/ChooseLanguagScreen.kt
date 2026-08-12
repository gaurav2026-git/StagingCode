package com.nic.mparivahan.Language

import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant.Companion.Nexgendebug
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Language.Adapter.LanguageAdapter
import com.nic.mparivahan.Language.Language.CommanConst
import com.nic.mparivahan.Language.Modle.Language
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Welcome.Repository.LanguageRepository
import com.nic.mparivahan.Welcome.ViewModel.LanguageModelFactory
import com.nic.mparivahan.Welcome.ViewModle.LanguageViewModle
import org.json.JSONArray
import java.util.*


class ChooseLanguagScreen : AppCompatActivity(), LanguageClickInterface {
    lateinit var viewModel: LanguageViewModle
    lateinit var retrofitService: LanguageService
    lateinit var pDialog: ProgressDialog
    lateinit var btnContinue: Button
    var langCode: String = "english"
    lateinit var languageKeySession: LanguageKeySession
    lateinit var choose_language:TextView
    lateinit var vahan_service_lable:TextView
    lateinit var languageLayout:LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_choose_languag_screen)
        retrofitService = LanguageService.getInstance(this@ChooseLanguagScreen)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        languageKeySession = LanguageKeySession(this)
        val recyclerview = findViewById<RecyclerView>(R.id.recyclerview)
        val back = findViewById<AppCompatImageView>(R.id.mvvm_back)
        choose_language = findViewById<TextView>(R.id.choose_language)
        languageLayout = findViewById(R.id.language_layout)
        vahan_service_lable = findViewById(R.id.vahan_service_lable)
        vahan_service_lable.text = languageKeySession.getPrefsData(
            LanguageConstants.choose_language,
            "Choose Language"
        )
        btnContinue = findViewById<Button>(R.id.btn_continue)
        val layoutManager = GridLayoutManager(this, 2)
        recyclerview.setLayoutManager(layoutManager)
        recyclerview.setHasFixedSize(true)

        back.setOnClickListener(View.OnClickListener {
            finish()
        })

        viewModel = ViewModelProvider(this, LanguageModelFactory(LanguageRepository(retrofitService))).get(LanguageViewModle::class.java)
        getLanguageData()
        viewModel.language_list.observe(this) {
            try
            {
                if (pDialog.isShowing)
                    pDialog.dismiss()
                languageLayout.visibility = View.VISIBLE
                languageKeySession.setTempLangCode(languageKeySession.getlangCode())
                var langList:ArrayList<Language> = it.languages as ArrayList<Language>
                Collections.sort(langList)
                val adapter = LanguageAdapter(langList, this, this)
                recyclerview.adapter = adapter
            }
            catch (e: Exception)
            {
            }
        }

        viewModel.errorMessage.observe(this) {

            if (pDialog.isShowing)
                pDialog.dismiss()
        }

        btnContinue.setOnClickListener {
            if (CheckConnection.checkForInternet(this))
            {
                pDialog.show()
                viewModel.getLanuguageValues(langCode!!)
            }
            else
            {
                Toast.makeText(
                    this, getString(R.string.kindly_check_your_internet_connection),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        viewModel.mGetLanguageStrings.observe(this, androidx.lifecycle.Observer {
            try
            {
                var langSession = LanguageKeySession(this)
                langSession.clearData()
                langSession.setLangCode(langCode)
                if (it.langJSON.size>0)
                {
                    var listVal = it.langJSON
                    for (i in listVal.indices)
                    {
                        if(DashUtils.is_Null(listVal.get(i).text_value))
                        {
                   //         Log.e("Test -1",listVal.get(i).text_code?.trim()+ " ----  "+listVal.get(i).text_value+" -")
                        }
                        langSession.setPrefsData(listVal.get(i).text_code?.trim(), listVal.get(i).text_value?.trim())
                    }
                    pDialog.dismiss()
                    var intent = Intent(this,DashBoard::class.java)
                    startActivity(intent)
                    finishAffinity()
                }



/*
               if(Nexgendebug)
                {

                    val jsonFileString: String? = CommanConst.getJsonFromAssets(this, langCode+".json")
                    var jsonString:JSONArray = JSONArray(jsonFileString)
                        for ( i in 0 until jsonString.length())
                        {
                            var jsonObj = jsonString.getJSONObject(i)
                            langSession.setPrefsData(jsonObj.getString("text_code").trim(), jsonObj.getString("text_value").trim())
                        }
                        pDialog.dismiss()
                        var intent = Intent(this,DashBoard::class.java)
                        startActivity(intent)
                        finishAffinity()
               }
*/


            }
            catch (e: Exception)
            {
                e.printStackTrace()
                try
                {
                    var langSession = LanguageKeySession(this)
                    val jsonFileString: String? = CommanConst.getJsonFromAssets(this, langCode+".json")
                    var jsonString:JSONArray = JSONArray(jsonFileString)
                    for ( i in 0 until jsonString.length())
                    {
                        var jsonObj = jsonString.getJSONObject(i)
                        langSession.setPrefsData(jsonObj.getString("text_code").trim(), jsonObj.getString("text_value").trim())
                    }

                    pDialog.dismiss()
                    var intent = Intent(this,DashBoard::class.java)
                    startActivity(intent)
                    finishAffinity()
                }
                catch (e:Exception)
                {
                    pDialog.dismiss()

                } }
        })

    }

    private fun getLanguageData() {
        try {
            if (pDialog.isShowing)
                pDialog.dismiss()
            pDialog.show()
            viewModel.getLanuguageList()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onSelectLanguage(langId: String?, position: Int)
    {
        langCode = langId!!
    }

    override fun onChooseLanguage(langId: String?, position: Int, language: String,choose:String)
    {
        langCode = langId!!
        btnContinue.setText(language)
        choose_language.setText(choose)

    }
}
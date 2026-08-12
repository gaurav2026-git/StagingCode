package com.nic.mparivahan.Dashboard

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dl.Adapter.RecentDlAdapter
import com.nic.mparivahan.Dl.DLDashboardNew
import com.nic.mparivahan.Dl.DlInterface.RecentSearchInterface
import com.nic.mparivahan.Dl.SearchDL
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Adapter.RecentRcSearchAdapter
import com.nic.mparivahan.RC.Model.RecentSearch
import com.nic.mparivahan.RC.RCDashBoard
import com.nic.mparivahan.RC.RConstant.RContants.Companion.DRIVING_LICENCE
import com.nic.mparivahan.RC.RConstant.RContants.Companion.INSURANCE
import com.nic.mparivahan.RC.RConstant.RContants.Companion.PUCC
import com.nic.mparivahan.RC.RConstant.RContants.Companion.RC_SERVICE_INTENT
import com.nic.mparivahan.RC.RConstant.RContants.Companion.VEHICLE
import com.nic.mparivahan.RC.RcInterface.CellClickListener
import com.nic.mparivahan.RC.SearchRC
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivitySearchDashboardBinding
import com.nic.mparivahan.databinding.ActivityVirtualRcScreenBinding
import java.text.ParseException
import java.util.ArrayList

class SearchDashboard : AppCompatActivity()
{
    private lateinit var binding: ActivitySearchDashboardBinding
    lateinit var databaseHelper: DatabaseHelper
    lateinit var recentSearchList: ArrayList<RecentSearch>
    lateinit var search_value:String

    lateinit var session: LanguageKeySession


    override fun onBackPressed() {
      //  super.onBackPressed()
        finish()

    }

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search_dashboard)
        binding  = ActivitySearchDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
       // databaseHelper = DatabaseHelper.getInstance(this)
        Log.e("Text","3")

        if(intent!=null)
        {
            var action_val:String = intent.getStringExtra(RC_SERVICE_INTENT).toString()
            var Value:String = intent.getStringExtra("Value").toString()
            setSpinner(action_val,Value)

        }


        binding.nexgenarrow.setOnClickListener(View.OnClickListener {

            finish()
        })

    }

    fun setSpinner(selection:String,value:String)
    {
        if(selection.equals(DRIVING_LICENCE))
        {
            var intent = Intent(this, SearchDL::class.java)
            intent.putExtra("DLNumber",value)
            startActivity( intent)
            finish()

        }
        if(selection.equals(INSURANCE))
        {

            var intent = Intent(this, SearchRC::class.java)
            intent.putExtra("RC_Number",value)
            intent.putExtra(RC_SERVICE_INTENT,INSURANCE)
            finish()



        }
        if(selection.equals(PUCC))
        {
            var intent = Intent(this, SearchRC::class.java)
            intent.putExtra("RC_Number",value)
            intent.putExtra(RC_SERVICE_INTENT,PUCC)
            finish()

        }
        if(selection.equals(VEHICLE))
        {

            var intent = Intent(this, SearchRC::class.java)
            intent.putExtra("RC_Number",value)
            finish()

        }

    }

    //for recent dl search -->
//    fun setDLRecentSearch()
//    {
//        try
//        {
//            if (databaseHelper.getRecentSearch("DL") != null)
//            {
//                binding.dlRecSearch.visibility = View.VISIBLE
//                binding.rcRecSearch.visibility = View.GONE
//
//                recentSearchList = databaseHelper.getRecentSearch("DL")
//                if (recentSearchList != null)
//                {
//                   binding.recDlRecycler.layoutManager = LinearLayoutManager(this)
//                    val adapter = RecentDlAdapter(this,recentSearchList, this)
//                    binding.recDlRecycler.adapter = adapter
//                    adapter.notifyDataSetChanged()
//
//                }
//            }
//            else
//            {
//                binding.dlRecSearch.visibility = View.GONE
//                binding.rcRecSearch.visibility = View.GONE
//
//
//            }
//
//        } catch (e: ParseException) {
//            // TODO Auto-generated catch block
//            e.printStackTrace()
//        }
//    }

    // rc recent search -->
//    fun setRcRecentSearch()
//    {
//        try {
//            databaseHelper = DatabaseHelper.getInstance(this)
//
//            if (databaseHelper.getRecentSearch("RC") != null)
//            {
//                binding.rcRecSearch.visibility = View.VISIBLE
//                binding.dlRecSearch.visibility = View.GONE
//
//
//                recentSearchList = databaseHelper.getRecentSearch("RC")
//
//                if (recentSearchList != null) {
//                    binding.recRcRecycler.layoutManager = LinearLayoutManager(this)
//                    val adapter = RecentRcSearchAdapter(this,recentSearchList, this)
//                    binding. recRcRecycler.adapter = adapter
//                }
//            } else {
//               binding.rcRecSearch.visibility = View.GONE
//                binding.dlRecSearch.visibility = View.GONE
//
//
//            }
//
//        } catch (e: ParseException) {
//            // TODO Auto-generated catch block
//            e.printStackTrace()
//        }
//
//    }



    //for search the recent search DL
//    override fun mRecentSearchInterface(searchNumber: String?)
//    {
//        var intent = Intent(this, SearchDL::class.java)
//        intent.putExtra("DLNumber",searchNumber)
//        startActivity( intent)
//
//    }


    // for delet Recent Search --
//    override fun OnDeletDLRecentSearch(searchNumber: String?)
//    {
//        try
//        {
//            databaseHelper.deletRecentSearch(searchNumber)
//            setDLRecentSearch()
//
//        }
//        catch (e:Exception)
//        {
//
//        }
//
//    }


    //for recent search rc interface
//    override fun onCellClickListener(searchNumber: String?)
//    {
//        if(!searchNumber.isNullOrEmpty())
//        {
//            var intent = Intent(this, SearchRC::class.java)
//            intent.putExtra("RC_Number",searchNumber)
//            if(binding.spinnerSearchOp.selectedItemPosition==2)
//            {
//                intent.putExtra(RC_SERVICE_INTENT,INSURANCE)
//            }
//
//            if(binding.spinnerSearchOp.selectedItemPosition==3)
//            {
//                intent.putExtra(RC_SERVICE_INTENT,PUCC)
//            }
//            startActivity(intent)
//
//        }
//
//
//    }

    // delect rc  search from the sql lite db
//    override fun onDeletRecentSearch(searchNumber: String?)
//    {
//        try
//        {
//            databaseHelper.deletRecentSearch(searchNumber)
//            setRcRecentSearch()
//
//        }
//        catch (e:Exception)
//        {
//
//        }
//
//
//    }

    // redirect to search -->
//    fun redirect_to_Search(value:String,service_type:Int)
//    {
//        var value:String = value
//        if(service_type ==1)
//        {
//            if (value.length < 10)
//            {
//                pop_up_msg(this, "Please enter minimum 10 & maximum 18 digit.Only hyphen(-), forward slash(/) & space is allowed")
//            }
//            else if (value.toString().length >= 10)
//            {
//                if (allowOnlyoneHypen(value.trim { it <= ' ' }))
//                {
//
//                    if (!getOccuringChar(
//                                    value.trim { it <= ' ' }))
//                    {
//                        if (value.substring(2, 3).contains("-") || value.substring(2, 3).contains(" "))
//                        {
//                            val d_number1 = value.replaceFirst("-".toRegex(), "")
//                            value = d_number1.replaceFirst(" ".toRegex(), "")
//                        }
//                        else
//                        {
//                            value = value
//                        }
//
//                        var intent = Intent(this, SearchDL::class.java)
//                        intent.putExtra("DLNumber",value)
//                        startActivity( intent)
//
//
//                    }
//                }
//            }
//
//
//        }
//        else
//        {
//            if (value.length == 0 || value.length < 4)
//            {
//                pop_up_msg(this, "Please enter vehicle number.Minimum 4 & maximum 10 digit with no special character")
//            }
//            else if (!value.matches("[a-zA-Z0-9]*".toRegex()))
//            {
//               // etSearchRC.requestFocus()
//                pop_up_msg(this, "Please enter vehicle number.Minimum 4 & maximum 10 digit with no special character")
//            }
//            else if (value.length >= 4)
//            {
//                if (!value.matches("^[0-9]*$".toRegex()) && !value.matches("[a-zA-Z]+".toRegex()))
//                {
//                    var intent = Intent(this, SearchRC::class.java)
//                    intent.putExtra("RC_Number",value)
//                    if(binding.spinnerSearchOp.selectedItemPosition==2)
//                    {
//                        intent.putExtra(RC_SERVICE_INTENT,INSURANCE)
//                    }
//
//                    if(binding.spinnerSearchOp.selectedItemPosition==3)
//                    {
//                        intent.putExtra(RC_SERVICE_INTENT,PUCC)
//                    }
//                    startActivity(intent)
//
//                }
//                else
//                {
//                    pop_up_msg(this, "Please enter vehicle number.Minimum 4 & maximum 10 digit with no special character")
//                }
//            }
//        }
//    }




//    fun pop_up_msg(context: Context?, message: String?)
//    {
//        val d = Dialog(context!!)
//        d.setContentView(R.layout.msg_dialog)
//        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
//
//        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
//        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
//
//        val parivahan = d.findViewById(R.id.tv_title) as TextView
//        //parivahan.text = session.getPrefsData( LanguageKey.label_log_mparivahan,"mParivahan")
//        //ok_button.text = session.getPrefsData( LanguageKey.btn_ok,"OK")
//
//        txt_dialog.text = message
//
//
//        /*when (message) {
//             "Please enter minimum 10 & maximum 18 digit.Only hyphen(-), forward slash(/) & space is allowed" -> {
//                 txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_min_max_eighte, "Please enter minimum 10 & maximum 18 digit.Only hyphen(-), forward slash(/) & space is allowed")
//             }
//             "Please enter vehicle number.Minimum 4 & maximum 10 digit with no special character" -> {
//                 txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_min_max_ten, "Please enter vehicle number.Minimum 4 & maximum 10 digit with no special character")
//             }
//         }*/
//
//        ok_button.setOnClickListener {
//
//            d.dismiss()
//
//        }
//        d.show()
//    }

    private fun allowOnlyoneHypen(str: String): Boolean {
        var nDashes = 0
        for (i in 0 until str.length) {
            if (str.get(i) == '-') nDashes++
        }
        return nDashes <= 4
    }


//    fun getOccuringChar(str: String): Boolean {
//        val count = IntArray(256)
//        val len = str.length
//        for (i in 0 until len) count[str[i].toInt()]++
//        val ch = CharArray(str.length)
//        for (i in 0 until len) {
//            ch[i] = str[i]
//            var find = 0
//            for (j in 0..i) {
//
//                if (str[i] == ch[j]) find++
//            }
//            if (find > 12) {
//                pop_up_msg(this, "Please enter minimum 10 & maximum 18 digit.Only hyphen(-), forward slash(/) & space is allowed")
//
//                return true
//            }
//        }
//        return false
//    }


    // clear all the text -->

//    fun pop_up_dlt(context: Context?) {
//        val d = Dialog(context!!)
//        d.setContentView(R.layout.dialog_history)
//        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
//        d.show()
//
//        val cancel_delete = d.findViewById(R.id.cancle) as MyTextView
//        val ok_button = d.findViewById(R.id.ok_dlt) as MyTextView
//
//		 val parivahan = d.findViewById(R.id.tv_title) as TextView
//            val messge = d.findViewById(R.id.tv_msg) as TextView
//
//           /// parivahan.text = session.getPrefsData( LanguageKey.label_log_mparivahan,"mParivahan")
//            ///messge.text = session.getPrefsData( LanguageKey.label_dash_delt_hist,"Sure to delete search history ?")
//            ///ok_button.text = session.getPrefsData( LanguageKey.btn_ok,"OK")
//            ///cancel_delete.text = session.getPrefsData( LanguageKey.button_cancel,"Cancel")
//
//        cancel_delete.setOnClickListener { d.dismiss() }
//        ok_button.setOnClickListener {
//            d.dismiss()
//            val databaseHelper = DatabaseHelper.getInstance(this)
//            val recentSearchList: List<RecentSearch>? = databaseHelper.getRecentSearch("RC")
//            if (recentSearchList != null) {
//                for (i in recentSearchList.indices)
//                {
//                    try
//                    {
//                        databaseHelper.detel_recent_rc(recentSearchList[i].searchNumber, "RC")
//                        binding.recRcRecycler.adapter=null
//                        binding.rcRecSearch.visibility = View.GONE
//
//                    }
//                    catch (e: Exception)
//                    {
//                        e.printStackTrace()
//
//                    }
//                }
//            }
//
//
//        }
//    }


//        fun pop_up_dlt_Recent(context: Context?) {
//        val d = Dialog(context!!)
//        d.setContentView(R.layout.dialog_history)
//        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
//
//            val cancel_delete = d.findViewById(R.id.cancle) as MyTextView
//            val ok_button = d.findViewById(R.id.ok_dlt) as MyTextView
//
//			 val parivahan = d.findViewById(R.id.tv_title) as TextView
//            val messge = d.findViewById(R.id.tv_msg) as TextView
//
//            //parivahan.text = session.getPrefsData( LanguageKey.label_log_mparivahan,"mParivahan")
//            //messge.text = session.getPrefsData( LanguageKey.label_dash_delt_hist,"Sure to delete search history ?")
//            //ok_button.text = session.getPrefsData( LanguageKey.btn_ok,"OK")
//            ///cancel_delete.text = session.getPrefsData( LanguageKey.button_cancel,"Cancel")
//
//            cancel_delete.setOnClickListener { d.dismiss() }
//        ok_button.setOnClickListener {
//            d.dismiss()
//            if (databaseHelper.getRecentSearch("DL") != null) {
//                recentSearchList = databaseHelper.getRecentSearch("DL")
//                if (recentSearchList != null || !recentSearchList.isEmpty()) {
//                    for (i in recentSearchList.indices) {
//                        try {
//                            databaseHelper.detel_recent_rc(
//                                recentSearchList[i].searchNumber,
//                                "DL"
//                            )
//                        } catch (e: java.lang.Exception) {
//                        }
//                    }
//                    recentSearchList.clear()
//                }
//
//                binding.dlRecSearch.visibility = View.GONE
//
//            }
//
//        }
//
//        d.show()
//    }

//    private fun languageData() {
//        session = LanguageKeySession(this)
//        binding.titleName.text = session.getPrefsData(LanguageKey.title_search_detail,"Search Details")
//        binding.dashBoard.text = session.getPrefsData(LanguageKey.butt_dl_search,"Search")
//        binding.logoRcDash.text = session.getPrefsData(LanguageKey.logo_rc_dashboard,"RC DashBoard")
//        binding.logoDlDash.text = session.getPrefsData(LanguageKey.logo_dl_dashboard,"DL DashBoard")
//        binding.txtClearDl.text = session.getPrefsData(LanguageKey.label_dl_clear_all,"Clear All")
//        binding.txtClearRc.text = session.getPrefsData(LanguageKey.label_dl_clear_all,"Clear All")
//        binding.tvDlRecent.text = session.getPrefsData(LanguageKey.label_dl_recent_search,"Recent Search")
//        binding.tvRcRecent.text = session.getPrefsData(LanguageKey.label_dl_recent_search,"Recent Search")
//
//    }



}
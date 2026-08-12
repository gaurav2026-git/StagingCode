package com.nic.mparivahan

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dl.Adapter.RecentDlAdapter
import com.nic.mparivahan.Dl.DlInterface.RecentSearchInterface
import com.nic.mparivahan.Dl.SearchDL
import com.nic.mparivahan.RC.Adapter.RecentRcSearchAdapter
import com.nic.mparivahan.RC.Model.RecentSearch
import com.nic.mparivahan.RC.RcInterface.CellClickListener
import com.nic.mparivahan.RC.SearchRC
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivitySearchDashboardBinding
import java.text.ParseException

class RcSearchHistory : AppCompatActivity(), CellClickListener, RecentSearchInterface {
    private lateinit var binding: ActivitySearchDashboardBinding
    lateinit var databaseHelper: DatabaseHelper
    lateinit var recentSearchList: ArrayList<RecentSearch>
    lateinit var search_value: String


    lateinit var session: LanguageKeySession
    var flag = 1

    override fun onBackPressed() {
        //  super.onBackPressed()
        finish()

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search_dashboard)
        binding = ActivitySearchDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        databaseHelper = DatabaseHelper.getInstance(this)
	    session = LanguageKeySession(this@RcSearchHistory)


        binding.clearAll.text = session.getPrefsData(LanguageConstants.clear_all,"Clear All")
        try {
            flag = intent.getIntExtra("RC", 0)

            if (flag == 1)
            {
                binding.lableService.setText(session.getPrefsData(
                    LanguageConstants.Vehicle_Search_History,
                    "Vehicle Search History"))
                setRcRecentSearch()
            }
            else
            {
                binding.lableService.setText(session.getPrefsData(LanguageConstants.Driving_Licence_Search_History,
                    "Driving Licence Search History"))

                setDLRecentSearch()
            }

            binding.clearAll.setOnClickListener {

                if (flag == 1) {
                    pop_up_RC_Recent(this)
                } else {
                    pop_up_dlt_Recent(this)
                }
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }

        binding.nexgenarrow.setOnClickListener(View.OnClickListener {

            finish()
        })

    }


    //for recent dl search -->
    fun setDLRecentSearch() {
        try {
            if (databaseHelper.getRecentSearch("DL") != null) {
                binding.dlRecSearch.visibility = View.VISIBLE
                binding.rcRecSearch.visibility = View.GONE
                binding.rlNotransaction.visibility = View.GONE

                recentSearchList = databaseHelper.getRecentSearch("DL")
                if (recentSearchList != null) {
                    binding.clearAll.visibility = View.VISIBLE

                    binding.recDlRecycler.layoutManager = LinearLayoutManager(this)
                    val adapter = RecentDlAdapter(this, recentSearchList, this)
                    binding.recDlRecycler.adapter = adapter
                    adapter.notifyDataSetChanged()

                }
            } else {
                binding.dlRecSearch.visibility = View.GONE
                binding.rcRecSearch.visibility = View.GONE
                binding.clearAll.visibility = View.GONE
                nodata()
               // pop_up_msg(this, "There is no DL search(s) found for your account.")


            }

        } catch (e: ParseException) {
            // TODO Auto-generated catch block
            e.printStackTrace()
        }
    }

    // rc recent search -->
    fun setRcRecentSearch() {
        try {
            databaseHelper = DatabaseHelper.getInstance(this)
            if (databaseHelper.getRecentSearch("RC") != null) {
                binding.rcRecSearch.visibility = View.VISIBLE
                binding.dlRecSearch.visibility = View.GONE
                binding.clearAll.visibility = View.VISIBLE
                binding.rlNotransaction.visibility = View.GONE

                recentSearchList = databaseHelper.getRecentSearch("RC")
                if (recentSearchList != null) {
                    binding.clearAll.visibility = View.VISIBLE
                    binding.recRcRecycler.layoutManager = LinearLayoutManager(this)
                    val adapter = RecentRcSearchAdapter(this, recentSearchList, this)
                    binding.recRcRecycler.adapter = adapter
                }
            } else {
                nodata()
               // pop_up_msg(this, "There is no RC search(s) found for your account.")
                binding.rcRecSearch.visibility = View.GONE
                binding.dlRecSearch.visibility = View.GONE
                binding.clearAll.visibility = View.GONE
            }

        } catch (e: ParseException) {
            e.printStackTrace()
        }

    }


    //for search the recent search DL
    override fun mRecentSearchInterface(searchNumber: String?) {

        if (CheckConnection.checkForInternet(this)) {
            var intent = Intent(this, SearchDL::class.java)
            intent.putExtra("DLNumber", searchNumber)
            startActivity(intent)

        } else {
            Toast.makeText(
                this,
                getString(R.string.kindly_check_your_internet_connection),
                Toast.LENGTH_SHORT
            ).show()
        }


    }


    // for delet Recent Search --
    override fun OnDeletDLRecentSearch(searchNumber: String?) {
        try {
            databaseHelper.deletRecentSearch(searchNumber)
            setDLRecentSearch()

        } catch (e: Exception) {

        }

    }


    //for recent search rc interface
    override fun onCellClickListener(searchNumber: String?) {
        if (!searchNumber.isNullOrEmpty()) {
            if (CheckConnection.checkForInternet(this)) {
                var intent = Intent(this, SearchRC::class.java)
                intent.putExtra("RC_Number", searchNumber)
                startActivity(intent)

            } else {
                Toast.makeText(
                    this,
                    getString(R.string.kindly_check_your_internet_connection),
                    Toast.LENGTH_SHORT
                ).show()
            }


        }


    }

    // delect rc  search from the sql lite db
    override fun onDeletRecentSearch(searchNumber: String?) {
        try {
            databaseHelper.deletRecentSearch(searchNumber)
            setRcRecentSearch()

        } catch (e: Exception) {

        }


    }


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


    fun pop_up_msg(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, "OK")


        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }
        d.show()
    }


    fun pop_up_dlt_Recent(context: Context?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.dialog_history)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val cancel_delete = d.findViewById(R.id.cancle) as MyTextView
        val ok_button = d.findViewById(R.id.ok_dlt) as MyTextView

        val parivahan = d.findViewById(R.id.tv_title) as TextView
        val messge = d.findViewById(R.id.tv_msg) as TextView

        cancel_delete.setOnClickListener { d.dismiss() }
        ok_button.setOnClickListener {
            d.dismiss()
            if (databaseHelper.getRecentSearch("DL") != null) {
                recentSearchList = databaseHelper.getRecentSearch("DL")
                if (recentSearchList != null || !recentSearchList.isEmpty()) {
                    for (i in recentSearchList.indices) {
                        try {
                            databaseHelper.detel_recent_rc(recentSearchList[i].searchNumber, "DL")
                            binding.clearAll.visibility = View.GONE
                            nodata()
/*                            pop_up_msg(
                                this,
                                "There is no Driving Licence Search History found in your account."
                            )*/

                        } catch (e: java.lang.Exception) {
                        }
                    }
                    recentSearchList.clear()
                }

                binding.dlRecSearch.visibility = View.GONE

            }

        }

        d.show()
    }


    // rc recent search -- >

    fun pop_up_RC_Recent(context: Context?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.dialog_history)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val cancel_delete = d.findViewById(R.id.cancle) as MyTextView
        val ok_button = d.findViewById(R.id.ok_dlt) as MyTextView

        val messge = d.findViewById(R.id.tv_msg) as TextView
        messge.text = session.getPrefsData(LanguageConstants.clear_all_history,
            "Are you sure you want to delete all the search history ?")
        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, "OK")
        cancel_delete.text = session.getPrefsData(LanguageConstants.BUTTON_CANCEL, "Cancel")


        cancel_delete.setOnClickListener { d.dismiss() }
        ok_button.setOnClickListener {
            d.dismiss()
            if (databaseHelper.getRecentSearch("RC") != null) {
                recentSearchList = databaseHelper.getRecentSearch("RC")
                if (recentSearchList != null || !recentSearchList.isEmpty()) {
                    for (i in recentSearchList.indices) {
                        try {
                            databaseHelper.detel_recent_rc(recentSearchList[i].searchNumber, "RC")
                            binding.clearAll.visibility = View.GONE

                            nodata()
/*                            pop_up_msg(
                                this,
                                "There is no Vehicle Search History found in your account."
                            )*/


                        } catch (e: java.lang.Exception) {
                        }
                    }
                    recentSearchList.clear()
                }

                binding.rcRecSearch.visibility = View.GONE

            }

        }

        d.show()
    }

    fun nodata() {

        try{
            binding.rlNotransaction.visibility = View.VISIBLE
            when (flag) {
                1 -> {
                    binding.nofounf.text =  session.getPrefsData(LanguageConstants.no_rc_search_history,
                        "There is no Search(s) History \nfound for your account.")
                    binding.myTransations.text =  session.getPrefsData(LanguageConstants.no_history_found,
                        "No History Found.")
                }
                2 -> {
                    binding.nofounf.text =  session.getPrefsData(LanguageConstants.no_rc_search_history,
                        "There is no Search(s) History \nfound for your account.")
                    binding.myTransations.text =  session.getPrefsData(LanguageConstants.no_history_found,
                        "No History Found.")
                }
            }
        }catch (e : Exception){

        }


    }
}
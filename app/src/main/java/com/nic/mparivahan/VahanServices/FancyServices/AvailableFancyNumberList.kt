package com.nic.mparivahan.VahanServices.FancyServices

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.view.View.VISIBLE
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.widget.NestedScrollView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Conts.LanguageChange.Companion.available_fancy_number_list
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyAdapter.AvailableFancyAdapter
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyModel.Data
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyRepository.AvailableFancyNumberFactory
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyRepository.AvailableFancyRepository
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyService.AvailableFancyService
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyViewModel.AvailableFancyViewModel
import com.nic.mparivahan.databinding.ActivityAvailableFancyNumberListBinding

class AvailableFancyNumberList : AppCompatActivity() {
    lateinit var binding: ActivityAvailableFancyNumberListBinding
    var pendingsearchList: ArrayList<Data> = ArrayList()
    lateinit var adapter : AvailableFancyAdapter
    lateinit var progressDialog: ProgressDialog
//    lateinit var session: LanguageKeySession
    private lateinit var retrofitService: AvailableFancyService
    private lateinit var viewModel: AvailableFancyViewModel
    lateinit var stateCode:String
    lateinit var rtoCode:String
     var fancySearchArray = ArrayList<Data>()
    var fullDataFancyNumber=ArrayList<Data>()
    lateinit var langSession: LanguageKeySession


    var page=1
    var pageSize=100
    @SuppressLint("SuspiciousIndentation")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAvailableFancyNumberListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this)

        val extras = getIntent().extras
        if (extras != null) {
            stateCode = extras.getString("stateCode","HR")
            rtoCode = extras.getString("rtoCode","0")
         //   Log.e("stateInfo",stateCode.toString())
           // Log.e("stateInfo",rtoCode.toString())
        }
    //    session = LanguageKeySession(this@ViewRcChallanActivity)

        binding.topHolder.vahanServiceLable.text="Available Fancy No. Status"
        available_fancy_number_list(this,binding)


        progressDialog = ProgressDialog(this@AvailableFancyNumberList)
        progressDialog.setCancelable(false)
        progressDialog.setCanceledOnTouchOutside(false)
     //   progressDialog.setMessage(session.getPrefsData(LanguageConstants.label_challan_please_wait, "Please wait..."))
        retrofitService = AvailableFancyService.getInstanceForEchallan(this)

        initUI()


        viewModel.availableFancyNumber.observe(this) {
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
                    if (progressDialog.isShowing)
                    {
                        progressDialog.dismiss()
                    }
                }
                else
                {
                    if (progressDialog.isShowing)
                    {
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

        viewModel.availableFancyNumberError.observe(this) {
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

    private fun initUI()
    {
        binding.nv.setOnScrollChangeListener(NestedScrollView.OnScrollChangeListener { v, scrollX, scrollY, oldScrollX, oldScrollY ->
            if (scrollY == ((v.getChildAt(0).measuredHeight) - (v.measuredHeight))) {
                page++
                getPendingList(page)
            }
        })

        viewModel = ViewModelProvider(
            this,
            AvailableFancyNumberFactory(AvailableFancyRepository(retrofitService))
        ).get(AvailableFancyViewModel::class.java)

        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }

        binding.challanListRv.layoutManager = LinearLayoutManager(this)
        adapter = AvailableFancyAdapter(this@AvailableFancyNumberList, arrayListOf())

        binding.challanListRv.adapter = adapter
        getPendingList(page)

        binding.searchTv.setOnClickListener {
            if (binding.numberEt.text.toString().isEmpty()) {

                Toast.makeText(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_4_DIGIT_REG_NO, this.getString(
                            R.string.please_enter_4_digit_reg_no
                        )
                    ),
                    Toast.LENGTH_LONG
                ).show()
            }
            else
            {
                filterFancyNumber(binding.numberEt.text.toString())
            }
        }
        binding.numberEt.addTextChangedListener(object :TextWatcher
        {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int)
            {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int)
            {
                fancySearchArray = ArrayList()
                for (item in pendingsearchList){
                   // Log.e("last4char",item.reg_no.toLowerCase().takeLast(4))
                    if (item.reg_no.toLowerCase().takeLast(4).contains(s!!,true))
                    {
                        fancySearchArray.add(item)
                    }
                }
                if(fancySearchArray.isEmpty()){
                //    Toast.makeText(applicationContext,"No Data Found...",Toast.LENGTH_SHORT).show()
                }
                else
                {
                    adapter.addList(fancySearchArray)
                }
               if (binding.numberEt.text.toString().isEmpty())
               {
                   // Log.e("checkfulldata",fancySearchArray.toString())
                    adapter.clearList(fancySearchArray)
                    page = 1
                  // Log.e("pagingData",page.toString())
                   getPendingList(page)
               }
            }
            override fun afterTextChanged(s: Editable?)
            {

            }
        })

    }
    private fun filterFancyNumber(takeLast: String) {
            //Log.e("last4char",takeLast)
        fancySearchArray=ArrayList()
        for (item in pendingsearchList){
          //  Log.e("Full data","${item.reg_no}:$takeLast")

            if (item.reg_no.toLowerCase().contains(takeLast.toLowerCase())){
                //Log.e("Full data","$item:$takeLast")

                fancySearchArray.add(item)
            }
        }
        if(fancySearchArray.isEmpty()){

            Toast.makeText(applicationContext,langSession.getPrefsData(
                LanguageConstants.NO_DATA_FOUND, this.getString(
                    R.string.no_data_found
                )
            ),Toast.LENGTH_SHORT).show()

        }
        else{
         //   Log.e("Full data",fancySearchArray.toString())

            adapter.addList(fancySearchArray)
        }

    }

    private fun getPendingList(page:Int) {
        try
        {
         //   Log.e("pagingDataget",page.toString())
            progressDialog.show()
            viewModel.getAvailbleFancyNumber(stateCode, rtoCode, pageSize.toString(),page.toString())
        }
        catch (e: Exception)
        {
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

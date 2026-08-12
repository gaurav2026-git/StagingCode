package com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt

import android.app.ProgressDialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.core.widget.NestedScrollView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Conts.LanguageChange.Companion.download_checkpost_tax_reciept_list
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptModel.CheckpostTaxReceiptDownloadItem
import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptRepository.CheckpostTaxReceiptRepo
import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptServices.CheckpostTaxReceiptFactory
import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptServices.CheckpostTaxReceiptServices
import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptViewModel.CheckpostTaxReceiptViewModel
import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.DownloadCheckpostTaxReceiptAdapter.DownloadCheckpostTaxRecieptAdapter

import com.nic.mparivahan.databinding.ActivityDownloadCheckpostTaxReceiptListBinding

class DownloadCheckpostTaxReceiptList : AppCompatActivity() {
    lateinit var binding: ActivityDownloadCheckpostTaxReceiptListBinding
    var pendingsearchList: ArrayList<CheckpostTaxReceiptDownloadItem> = ArrayList()
    lateinit var adapter : DownloadCheckpostTaxRecieptAdapter
    lateinit var progressDialog: ProgressDialog

    lateinit var stateCode:String
    lateinit var regNo:String

    private lateinit var retrofitServicetax: CheckpostTaxReceiptServices
    private lateinit var viewModeltax: CheckpostTaxReceiptViewModel



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // setContentView(R.layout.activity_download_checkpost_tax_receipt_list)
        binding = ActivityDownloadCheckpostTaxReceiptListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        download_checkpost_tax_reciept_list(this,binding)

        val extras = getIntent().extras
        if (extras != null) {
            stateCode = extras.getString("stateCode","HR")
            regNo = extras.getString("regNo","0")
            Log.e("stateInfo",stateCode.toString())
            Log.e("stateInfo",regNo.toString())
        }
        binding.topHolder.vahanServiceLable.text="Download Checkpost Tax Receipt"

        progressDialog = ProgressDialog(this@DownloadCheckpostTaxReceiptList)
        progressDialog.setCancelable(false)
        progressDialog.setCanceledOnTouchOutside(false)


        initUI()
        viewModeltax.availableFancyNumber.observe(this) {
            try
            {
                pendingsearchList = it as ArrayList<CheckpostTaxReceiptDownloadItem>
                if (pendingsearchList.size > 0)
                {
                    Log.e("chekTaxc",pendingsearchList.toString())
                    retrieveList(pendingsearchList)
                }
                else
                {

                }
            }
            catch (e:Exception){
                e.printStackTrace()
                if (progressDialog.isShowing) {
                    progressDialog.dismiss()
                }

            }
        }




    }

    private fun initUI() {

        retrofitServicetax = CheckpostTaxReceiptServices.getInstance(this)
        viewModeltax = ViewModelProvider(
            this,
            CheckpostTaxReceiptFactory(CheckpostTaxReceiptRepo(retrofitServicetax))
        ).get(CheckpostTaxReceiptViewModel::class.java)

        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }
        binding.challanListRv.layoutManager = LinearLayoutManager(this)
        adapter = DownloadCheckpostTaxRecieptAdapter(this@DownloadCheckpostTaxReceiptList, arrayListOf())
        binding.challanListRv.adapter = adapter

        try {
            progressDialog.show()
            viewModeltax.getAvailbleTaxReceipt(stateCode,regNo)
        }
        catch (e:Exception){
            e.printStackTrace()
            if (progressDialog.isShowing) {
                progressDialog.dismiss()
            }
        }


        binding.challanListRv.adapter = adapter
        if (progressDialog.isShowing) {
            progressDialog.dismiss()
        }



        /*  binding.challanListRv.layoutManager = LinearLayoutManager(this)
          adapter = AvailableFancyAdapter(this@AvailableFancyNumberList, arrayListOf())
  */

    }
    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }
    private fun retrieveList(searchList: List<CheckpostTaxReceiptDownloadItem>) {

        adapter.apply {
            addListFull(searchList)
            notifyDataSetChanged()
        }
    }

}
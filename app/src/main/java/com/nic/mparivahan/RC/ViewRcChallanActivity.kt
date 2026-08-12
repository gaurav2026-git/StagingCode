package com.nic.mparivahan.RC

import android.annotation.SuppressLint
import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Conts.LanguageChange.Companion.view_rc_challan_Activity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Echallan.Model.ChallanListResultModal
import com.nic.mparivahan.Echallan.Model.SearchChallanResultModel
import com.nic.mparivahan.Echallan.Networking.SearchChallanService
import com.nic.mparivahan.Echallan.Repository.EchallanRepository
import com.nic.mparivahan.Echallan.Repository.EchallanViewFactory
import com.nic.mparivahan.Echallan.Repository.EchallanViewModel
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.RC.Adapter.ViewChallanAdapter
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ViewRcChallanBinding

class ViewRcChallanActivity : AppCompatActivity(){

    lateinit var binding: ViewRcChallanBinding
    private var vehicleNo: String = ""
    private var type : String = ""
    private var engineNo: String = ""
    private var chassisNo: String = ""
    var pendingsearchList: ArrayList<ChallanListResultModal> = ArrayList()
    lateinit var adapter : ViewChallanAdapter
    lateinit var progressDialog: ProgressDialog
    lateinit var session: LanguageKeySession
    private lateinit var retrofitService: SearchChallanService
    private lateinit var viewModel: EchallanViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ViewRcChallanBinding.inflate(layoutInflater)
        setContentView(binding.root)
        view_rc_challan_Activity(this@ViewRcChallanActivity, binding)
        session = LanguageKeySession(this@ViewRcChallanActivity)
        if (intent.hasExtra("rcNo")){
            vehicleNo = intent.getStringExtra("rcNo")!!
        }

        if (intent.hasExtra("type")){
            type = intent.getStringExtra("type")!!
        }

        if (intent.hasExtra("engineNo")){
            engineNo = intent.getStringExtra("engineNo")!!
        }

        if (intent.hasExtra("chassisNo")){
            chassisNo = intent.getStringExtra("chassisNo")!!
        }
        progressDialog = ProgressDialog(this@ViewRcChallanActivity)
        progressDialog.setCancelable(false)
        progressDialog.setCanceledOnTouchOutside(false)
        progressDialog.setMessage(session.getPrefsData(LanguageConstants.label_challan_please_wait, "Please wait..."))
        retrofitService = SearchChallanService.getInstanceForEchallan(this)

        initUI()

        viewModel.allChallanListSuccessModal.observe(this) {
            try {
                if (it!!.status == 200) {
                    pendingsearchList = it.result
                    binding.challanListRv.visibility = View.VISIBLE
                    binding.noChallanFoundTv.visibility = View.GONE
                    if (pendingsearchList.size > 0)
                    {
                        retrieveList(pendingsearchList)
                    }
                    else
                    {
                        binding.challanListRv.visibility = View.GONE
                        binding.noChallanFoundTv.visibility = View.VISIBLE
                    }

                    if (progressDialog.isShowing) {
                        progressDialog.dismiss()
                    }
                } else {
                    if (progressDialog.isShowing) {
                        progressDialog.dismiss()
                    }
                    binding.challanListRv.visibility = View.GONE
                    binding.noChallanFoundTv.visibility = View.VISIBLE
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (progressDialog.isShowing) {
                    progressDialog.dismiss()
                }
                binding.challanListRv.visibility = View.GONE
                binding.noChallanFoundTv.visibility = View.VISIBLE
            }
        }

        viewModel.allChallanListErrorModal.observe(this) {
            if (progressDialog.isShowing) {
                progressDialog.dismiss()
            }
            binding.challanListRv.visibility = View.GONE
            binding.noChallanFoundTv.visibility = View.VISIBLE
        }
    }

    private fun initUI() {
        viewModel = ViewModelProvider(
            this,
            EchallanViewFactory(EchallanRepository(retrofitService))
        ).get(EchallanViewModel::class.java)

        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }

        binding.challanListRv.layoutManager = LinearLayoutManager(this)
        adapter = ViewChallanAdapter(this@ViewRcChallanActivity, arrayListOf(), session)

        binding.challanListRv.adapter = adapter
        getPendingList()
    }

    private fun getPendingList() {
        try {
            progressDialog.show()
            viewModel.getChallanListForAll(this@ViewRcChallanActivity, type, vehicleNo, 1, engineNo, chassisNo)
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
    private fun retrieveList(searchList: List<ChallanListResultModal>) {
        adapter.apply {
            addList(searchList)
            notifyDataSetChanged()
        }
    }

}
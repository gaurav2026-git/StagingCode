package com.nic.mparivahan.FetchVahanLog.FetchVahanViews

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.nic.mparivahan.Conts.LanguageChange.Companion.transaction
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.FetchChallanLog.FetchChallanAdapter
import com.nic.mparivahan.FetchChallanLog.FetchChallanAssets.*
import com.nic.mparivahan.FetchChallanLog.PojoChallan.MparEchallanLog
import com.nic.mparivahan.FetchVahanLog.FetchVahanLog.*
import com.nic.mparivahan.FetchVahanLog.Pojo.VahanLog
import com.nic.mparivahan.FetchVahanLog.Staging.VahanInterfaceStaging
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanApplicationTransactionStatus
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationOtpRepository
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationRepository
import com.nic.mparivahan.VahanServices.VahanService.ApplicationService
import com.nic.mparivahan.VahanServices.VahanService.ApplicationServiceOtp
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplOtpViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplOtpViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplViewFactory
import com.nic.mparivahan.databinding.ActivitySearchDashboardBinding
import com.nic.mparivahan.databinding.FetchVahanTransactionsBinding
import com.nic.mparivahan.fetchSarathiLog.*
import com.nic.mparivahan.fetchSarathiLog.FetchSarathiAssets.*
import com.nic.mparivahan.fetchSarathiLog.FetchSarthiPojo.SarathiLog
import java.util.*

class FetchVahanTransactions : AppCompatActivity(), DltVhnTrns, DltSarInterface,
    DltChllnTransaction {

    lateinit var context: Context
    lateinit var rv_vahan_trans: RecyclerView

    lateinit var mFetchVahanVM: FetchVahanVM
    lateinit var mVahanInterface: VahanInterface
    lateinit var mListVal: ArrayList<VahanLog>
    lateinit var mSession: UserSessionManager

    lateinit var mFetchSarathVMi: FetchSarathVMi
    lateinit var mSarathiInterface: SarathiInterface
    lateinit var sListVal: ArrayList<SarathiLog>

    lateinit var mFetchChallanVM: FetchChallanVM
    lateinit var mFetchChallaInterface: FetchChallaInterface
    lateinit var mMparEchallanLog: ArrayList<MparEchallanLog>
    private lateinit var viewModel: ApplViewModel

    private lateinit var otpViewModel: ApplOtpViewModel
    private lateinit var retrofitService: ApplicationService

    lateinit var trans_val: String
    lateinit var my_transations: TextView
    lateinit var rl_notransaction: RelativeLayout

    lateinit var mvvm_back: ImageView
    lateinit var trans_bar: ProgressBar

    lateinit var mFetchVahanAdapter: FetchVahanAdapter
    lateinit var mFetchSarathiAdapter: FetchSarathiAdapter
    lateinit var mFetchChallanAdapter: FetchChallanAdapter
    private lateinit var otpRetrofitService: ApplicationServiceOtp


    var VahanAdapterPos: Int = 0
    var SarthiAdapterPos: Int = 0
    var ChallanAdapterPos: Int = 0
    lateinit var pDialog: ProgressDialog

    private var mVahanInterfaceStaging = VahanInterfaceStaging.getInstanceStaging()
    //lateinit var mVahanVMStaging: VahanVMStaging

    lateinit var application:String
    lateinit var stateCd: String
    lateinit var langSession: LanguageKeySession


    private lateinit var binding: FetchVahanTransactionsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.fetch_vahan_transactions)

        binding = FetchVahanTransactionsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        context = this@FetchVahanTransactions
        transaction(context, binding)
        langSession = LanguageKeySession(context)
        mSarathiInterface = SarathiInterface.getInstance(context)
        mVahanInterface = VahanInterface.getInstance(context)
        mFetchChallaInterface = FetchChallaInterface.getInstance(context)
        otpRetrofitService = ApplicationServiceOtp.getInstance(this)

        retrofitService = ApplicationService.getInstance(this)
        viewModel = ViewModelProvider(
                this,
                VahanApplViewFactory(ApplicationRepository(retrofitService))
        ).get(ApplViewModel::class.java)

        otpViewModel = ViewModelProvider(
                this,
                VahanApplOtpViewFactory(ApplicationOtpRepository(otpRetrofitService))
        ).get(ApplOtpViewModel::class.java)

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        rv_vahan_trans = findViewById(R.id.rv_vahan_trans)
        my_transations = findViewById(R.id.my_transations)
        trans_bar = findViewById(R.id.trans_bar)
        rl_notransaction = findViewById(R.id.rl_notransaction)

        binding.topHeader.mvvmBack.setOnClickListener {
            finish()
        }

        mSession = UserSessionManager(this)
        trans_val = intent.getStringExtra("trans_val").toString()
        mFetchVahanVM = ViewModelProvider(
            this,
            FetchVahanFactory(VahanLogRepo(mVahanInterface))
        ).get(FetchVahanVM::class.java)

        mFetchChallanVM = ViewModelProvider(
            this,
            FetchchallanFactory(FetchchallanRepo(mFetchChallaInterface))
        ).get(FetchChallanVM::class.java)

        mFetchSarathVMi = ViewModelProvider(
            this,
            FetchSarFactory(fetchSarathiRepo(mSarathiInterface))
        ).get(FetchSarathVMi::class.java)


        if (trans_val == "1")
        {
            binding.topHeader.serviceLabel.text =  langSession.getPrefsData(
                LanguageConstants.Vehicle_Transactions,
                "Vehicle Transactions"
            )
            trans_bar.visibility = View.VISIBLE
            mFetchVahanVM.fetchVahan(Integer.parseInt(mSession.getID()), true)
            //mFetchVahanVM.fetchVahan(18, true)

            mFetchVahanVM.mVahanPojo.observe(this, Observer {
                trans_bar.visibility = View.GONE
                try {
                    if (it.statusCode == "AUD001")
                    {
                        try
                        {
                            rl_notransaction.visibility = View.GONE
                            rv_vahan_trans.layoutManager = LinearLayoutManager(this)
                            rv_vahan_trans.adapter = null
                            mListVal = it.vahanLogs
                            mListVal.reverse()
                           // Collections.sort(mListVal)

                            mFetchVahanAdapter = FetchVahanAdapter(mList = mListVal, context, this)
                            rv_vahan_trans.adapter = mFetchVahanAdapter

                        }
                        catch (e:Exception)
                        {
                            rv_vahan_trans.adapter = null
                            rl_notransaction.visibility = View.VISIBLE
                        }

                    }
                    else
                    {
                        rv_vahan_trans.adapter = null
                        rl_notransaction.visibility = View.VISIBLE
                    }

                } catch (e: Exception) {
                    pop_up_msg(this, "Service temporarily unavailable, Please try again later.")
                }
            })

            mFetchVahanVM.errorMessage.observe(this, Observer {
                trans_bar.visibility = View.GONE
                rl_notransaction.visibility = View.GONE

                pop_up_msg(this, "Service temporarily unavailable, Please try again later.")
            })

        }

        if (trans_val == "2") {

            binding.topHeader.serviceLabel.text = langSession.getPrefsData(
                LanguageConstants.Driving_Licence_Transactions,
                "Driving Licence Transactions"
            )

            trans_bar.visibility = View.VISIBLE
            mFetchSarathVMi.fetchSarathiVM(Integer.parseInt(mSession.getID()), true)
            //mFetchSarathVMi.fetchSarathiVM(1, true)

            mFetchSarathVMi.mFetchSarathiPojo.observe(this, Observer {

                trans_bar.visibility = View.GONE
                try {
                    if (it.statusCode == "AUD001")
                    {
                        try
                        {

                            rl_notransaction.visibility = View.GONE
                            rv_vahan_trans.layoutManager = LinearLayoutManager(this)
                            rv_vahan_trans.adapter = null
                            sListVal = it.sarathiLogs
                            sListVal.reverse()
                            //Collections.sort(sListVal)
                            mFetchSarathiAdapter = FetchSarathiAdapter(mList = sListVal, context, this)
                            rv_vahan_trans.adapter = mFetchSarathiAdapter

                        }
                        catch (e:Exception)
                        {
                            rv_vahan_trans.adapter = null
                            rl_notransaction.visibility = View.VISIBLE

                        }

                    } else {
                        rv_vahan_trans.adapter = null
                        rl_notransaction.visibility = View.VISIBLE

                        //pop_up_msg(this, it.statusDesc)
                    }
                } catch (e: Exception) {
                    pop_up_msg(this, "Service temporarily unavailable, Please try again later.")
                }
            })

            mFetchSarathVMi.errorMessage.observe(this, Observer {
                trans_bar.visibility = View.GONE
                rl_notransaction.visibility = View.GONE
                pop_up_msg(this, "Service temporarily unavailable, Please try again later.")
            })

        }

        if (trans_val == "3") {

            binding.topHeader.serviceLabel.text = langSession.getPrefsData(
                LanguageConstants.Challan_Transactions,
                "Challan Transactions"
            )
            trans_bar.visibility = View.VISIBLE
            mFetchChallanVM.fetchCallanVM((mSession.getID().toLong()), true)
            //mFetchChallanVM.fetchCallanVM(18, true)

            mFetchChallanVM.mFetchChallanResponse.observe(this, Observer {

                trans_bar.visibility = View.GONE
                Log.v("Response", it.toString())
                try {
                    Log.v("Status", it.statusCode)
                    if (it.statusCode == "AUD001") {
                        rl_notransaction.visibility = View.GONE
                        rv_vahan_trans.layoutManager = LinearLayoutManager(this)
                        rv_vahan_trans.adapter = null

                        mMparEchallanLog = it.mparEchallanLog
                       // Collections.sort(mMparEchallanLog)
                        mMparEchallanLog.reverse()
                        mFetchChallanAdapter =
                            FetchChallanAdapter(mList = mMparEchallanLog, context, this)
                        rv_vahan_trans.adapter = mFetchChallanAdapter

                    } else {
                        rv_vahan_trans.adapter = null
                        // pop_up_msg(this, it.statusDesc)
                        rl_notransaction.visibility = View.VISIBLE
                    }

                } catch (e: Exception) {

                }
            })

            mFetchChallanVM.errorMessage.observe(this, Observer {
                trans_bar.visibility = View.GONE
                rl_notransaction.visibility = View.GONE
                pop_up_msg(this, "Service temporarily unavailable, Please try again later.")
            })

        }

/*
        mVahanVMStaging = ViewModelProvider(
            this,
            VahanFactStaging(VahanLogRepoStaging(mVahanInterfaceStaging))
        ).get(VahanVMStaging::class.java)

        mVahanVMStaging.mDltVhnTransaction.observe(this, Observer {

            if (it.statusCode == "AUD001") {
                mFetchVahanAdapter.removeItem(VahanAdapterPos)
                pop_up_dlt(this, "Transaction Record deleted successfully.")
            } else {
                pop_up_dlt(this, it.statusDesc)
            }
        })

        mVahanVMStaging.mDltSarTransaction.observe(this, Observer {

            if (it.statusCode == "AUD001") {
                mFetchSarathiAdapter.removeItem(SarthiAdapterPos)
                pop_up_dlt(this, "Transaction Record deleted successfully.")
            } else {
                pop_up_dlt(this, it.statusDesc)
            }
        })

        mVahanVMStaging.mDltTransaction.observe(this, Observer {

            if (it.statusCode == "AUD001") {
                mFetchChallanAdapter.removeChllnItem(ChallanAdapterPos)
                pop_up_dlt(this, "Transaction Record deleted successfully.")
            } else {
                pop_up_dlt(this, it.statusDesc)
            }
        })
*/
        mFetchVahanVM.mDltVhnTransaction.observe(this, {

            if (it.statusCode == "AUD001")
            {
                mFetchVahanAdapter.removeItem(VahanAdapterPos)

                pop_up_dlt(this,langSession.getPrefsData(LanguageConstants.vehicle_trans_deleted,"Transaction Record deleted successfully.")
                )
            }
            else
            {
                pop_up_dlt(this, it.statusDesc)
            }
        })

        mFetchSarathVMi.mDltSarTransaction.observe(this, Observer {

            if (it.statusCode == "AUD001") {
                mFetchSarathiAdapter.removeItem(SarthiAdapterPos)
                pop_up_dlt(this,langSession.getPrefsData(LanguageConstants.dl_transc_deleted,"Transaction Record deleted successfully.")
                )
            } else {
                pop_up_dlt(this, it.statusDesc)
            }
        })

        mFetchChallanVM.mDltTransaction.observe(this, Observer {

            if (it.statusCode == "AUD001")
            {
                mFetchChallanAdapter.removeChllnItem(ChallanAdapterPos)
                pop_up_dlt(this, "Transaction Record deleted successfully.")
            }
            else
            {
                pop_up_dlt(this, it.statusDesc)
            }
        })

        otpViewModel.applStatusResponseSuccess.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            try {
                if (it.transList.size > 0)
                {
                    val intent = Intent(this, VahanApplicationTransactionStatus::class.java)
                    intent.putExtra("transList", Gson().toJson(it.transList))
                    intent.putExtra("applicationNo", application)
                    intent.putExtra("ownerName", "")
                    intent.putExtra("stateCd", stateCd)
                    intent.putExtra("regNo", "")
                    startActivity(intent)
                   // finish()
                }
                else
                {
                   // showErrorMsg("No application status found for this application no.")
                }
            }catch (e: Exception){
                e.printStackTrace()
                //showErrorMsg(getString(R.string.service_unavable_please_try))
            }

        }

        otpViewModel.applStatusError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            pop_up_msg1(this,"Service temporarily unavailable, Please try again later.")
        }


    }

    fun pop_up_msg(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val tv_title = d.findViewById(R.id.tv_title) as TextView
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView

        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK,"OK")
        tv_title.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }
        d.show()
    }

    fun pop_up_msg1(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            //finish()
        }
        d.show()
    }


    fun pop_up_dlt(context: Context, message: String?) {
        try {
            when (trans_val) {
                "1" -> {
                    if (mFetchVahanAdapter.itemCount <= 0) {
                        rl_notransaction.visibility = View.VISIBLE

                    } else {
                        rl_notransaction.visibility = View.GONE
                    }
                }
                "2" -> {
                    if (mFetchSarathiAdapter.itemCount <= 0) {
                        rl_notransaction.visibility = View.VISIBLE

                    } else {
                        rl_notransaction.visibility = View.GONE
                    }
                }
                "3" -> {
                    if (mFetchChallanAdapter.itemCount <= 0) {
                        rl_notransaction.visibility = View.VISIBLE

                    } else {
                        rl_notransaction.visibility = View.GONE
                    }
                }
            }
        } catch (e: Exception) {

        }


        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        txt_dialog.text = message
        ok_button.text =langSession.getPrefsData(LanguageConstants.BTN_OK,"ok")
        tv_title.text =langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")



        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    override fun onDltVahan(vahlogRecordId: Int?, position: Int) {
        this.VahanAdapterPos = position
        //mVahanVMStaging.dltVahanTranStg(vahlogRecordId!!, false)
        mFetchVahanVM.dltVahanTras(vahlogRecordId!!, false)
    }

    override fun onApplStatusVahan(vahlogApplicationId: String,sCd:String) {


        application = vahlogApplicationId
        stateCd = sCd

        pDialog.show()
        otpViewModel.getApplicationStatus(this,vahlogApplicationId, stateCd)
    }

    override fun onDlSarathi(recordId: Int?, position: Int) {
        this.SarthiAdapterPos = position
        //mVahanVMStaging.dltSarthiTranStg(recordId!!, false)
        mFetchSarathVMi.dltSarathiTras(recordId!!, false)
    }

    override fun onDltRecord(recordId: Long?, position: Int) {
        this.SarthiAdapterPos = position
        //mVahanVMStaging.dltTranStg(recordId!!, false)
        mFetchChallanVM.dltClnTras(recordId!!, false)
    }
}
package com.nic.mparivahan.VahanServices.FancyServices

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.InputType
import android.text.method.DigitsKeyListener
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.auction_status
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusModel.AuctionStatusModel
import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusModel.Data
import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusServices.AuctionStatusModelFactory
import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusServices.AuctionStatusRepository
import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusServices.AuctionStatusRetrofitServices
import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusViewModel.AuctionStatusViewModel
import com.nic.mparivahan.databinding.ActivityAuctionStatusBinding

class AuctionStatusActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAuctionStatusBinding
    lateinit var pDialog: ProgressDialog
    lateinit var retrofitService : AuctionStatusRetrofitServices
    lateinit var auctionViewModle: AuctionStatusViewModel
    private val digit = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890"
    lateinit  var checkObj: AuctionStatusModel


    lateinit var languageSession: LanguageKeySession
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_auction_status)
        binding = ActivityAuctionStatusBinding.inflate(layoutInflater)
        setContentView(binding.root)
        //LanguageChange.vahan_download_receipt_Activity(this, binding)
        languageSession = LanguageKeySession(this)
        auction_status(this,binding)

        binding.applicationStatusHeader.vahanServiceLable.text = intent.getStringExtra("ServiceName")


        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageSession.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        retrofitService = AuctionStatusRetrofitServices.getInstance(this)
        auctionViewModle = ViewModelProvider(this, AuctionStatusModelFactory(AuctionStatusRepository(retrofitService))).get(AuctionStatusViewModel::class.java)
        checkObj= AuctionStatusModel(Data("","","",0 ,
            "","","","","","","","",
            0,"","",""),"","")

        initUI()

        auctionViewModle.auctionStatusView.observe(this) {
            try
            {
                checkObj = it
                pDialog.dismiss()
                CallFormApi()


                //validate(this,it.toString())
            } catch (error: Exception)
            {

            }

        }

        auctionViewModle.auctionStatusError.observe(this) {
            pDialog.dismiss()
            showErrorMsg(it.toString())

            Log.e("CallingError", it.toString())


        }
    }
    @SuppressLint("SetTextI18n")
    private fun initUI() {

        try
        {
            if(intent!=null)
            {
              //  binding.idLayoutTitle.text = intent.getStringExtra("service_name")
            }
            else
            {
              //  binding.idLayoutTitle.text = "Print Receipt"

            }


        }
        catch (e:Exception)
        {

        }

        binding.applicationStatusHeader.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.applicationStatusHeader.mvvmBack.setOnClickListener { finish() }
        binding.idSubmit.setOnClickListener {
            if (validateData())
            {
                Log.e("auctionRespo02", checkObj?.message!!)

                }
        }
        binding.idCancel.setOnClickListener { finish() }
        binding.txtAcknumber.keyListener = DigitsKeyListener.getInstance(digit)
        binding.txtAcknumber.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)


    }

    private fun validateData(): Boolean {

    pDialog.show()
        return when {
            binding.txtAcknumber.text!!.isEmpty() -> {
                binding.txtAcknumber.error = languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_ACK_NO,getString(R.string.please_enter_ack_no))
                binding.txtAcknumber.requestFocus()
                pDialog.dismiss()

                false
            }
            else -> {
                auctionViewModle.validateReceipt(
                    binding.txtAcknumber.text!!.toString()
                )
                true
            }
        }
    }

    private fun CallFormApi(){
        if(checkObj?.message.equals("Record found.")){
           // Log.e("auctionRespo2", checkObj?.data?.owner_name!!)
            val intent=Intent(this, AllocateStatusDetails::class.java)
            intent.putExtra("regno", checkObj?.data?.regn_no)
            intent.putExtra("ackNo", checkObj?.data?.ack_no)
            intent.putExtra("recpno", checkObj?.data?.recp_no)
            intent.putExtra("ownerName", checkObj?.data?.owner_name)
            intent.putExtra("fatherName", checkObj?.data?.father_name)
            intent.putExtra("mobileNumber", checkObj?.data?.mobile_no)
            intent.putExtra("address", checkObj?.data?.address)
            intent.putExtra("pincode", checkObj?.data?.pincode)
            intent.putExtra("state", checkObj?.data?.state)
            intent.putExtra("rto", checkObj?.data?.rto)
            intent.putExtra("reserve_amt", checkObj?.data?.reserve_amt)
            intent.putExtra("auctionAmt", checkObj?.data?.auction_amt)
            intent.putExtra("bookingDate",checkObj?.data?.op_dt)
            intent.putExtra("allotmentType",checkObj?.data?.allotted_to)
            intent.putExtra("status",checkObj?.data?.status)
            startActivity(intent)
        }


    }



    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    @SuppressLint("SetTextI18n")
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
        ok_button.text = languageSession.getPrefsData(
            LanguageConstants.BTN_OK, this.getString(
                R.string.ok_txt
            )
        )

        ok_button.background = ContextCompat.getDrawable(this, R.drawable.shape_red)
        ok_button.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = it

        ok_button.setOnClickListener {
            d.dismiss()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        var languageSession =LanguageKeySession(context)

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        txt_dialog.text = message
        tv_title.text = languageSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        ok_button.text = languageSession.getPrefsData(LanguageConstants.BTN_OK,getString(R.string.ok_text))

        ok_button.setOnClickListener {
            d.dismiss()
            // finish()


        }
        d.show()
    }


}
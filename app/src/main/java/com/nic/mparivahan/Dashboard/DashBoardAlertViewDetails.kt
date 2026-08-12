package com.nic.mparivahan.Dashboard

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.*
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.google.zxing.BarcodeFormat
import com.google.zxing.WriterException
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import com.itextpdf.text.pdf.qrcode.EncodeHintType
import com.nic.mparivahan.Conts.LanguageChange.Companion.alertDetailsScreen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.NrvDetails
import com.nic.mparivahan.RC.RConstant.RContants.Companion.doRcRefresh
import com.nic.mparivahan.RC.RcInterface.RcImpoundService
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.Repository.RcImpoundRepository
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.ViewModel.RcImpoundModel
import com.nic.mparivahan.RC.ViewModel.RcImpoundViewModelFactory
import com.nic.mparivahan.RC.ViewModel.RcViewModel
import com.nic.mparivahan.RC.ViewModel.RcViewModelFactory
import com.nic.mparivahan.Security.AES
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.DashboardAlertsBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import org.json.JSONObject
import java.util.*

class DashBoardAlertViewDetails : AppCompatActivity()
{
    private lateinit var binding: DashboardAlertsBinding
    lateinit var  databaseHelper: DatabaseHelper
    lateinit var rcdetails : NrvDetails
    lateinit var qrImg: ImageView
    lateinit var qrBmp: Bitmap
    //lateinit var refresh_nexgen: ImageView
    lateinit var pDialog: ProgressDialog

    lateinit var mRcViewModel: RcViewModel
    lateinit var mRcService : RcService
    lateinit var rcImpoundModel : RcImpoundModel
    private lateinit var rcImpoundService : RcImpoundService

    lateinit var session: LanguageKeySession
    lateinit var userSessionManager: UserSessionManager
    lateinit var rc_number:String

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        binding = DashboardAlertsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        alertDetailsScreen(this,binding)
        rcImpoundService = RcImpoundService.getInstanceForImpound(this)
        mRcService = RcService.getInstance(this)
        userSessionManager = UserSessionManager(this)
        session = LanguageKeySession(this@DashBoardAlertViewDetails)
        qrImg = findViewById(R.id.rc_qr_img);
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        try
        {
            rc_number  = intent.getStringExtra("RcNumber").toString()
            databaseHelper = DatabaseHelper.getInstance(this)
            rcdetails = databaseHelper.getRCDetails(rc_number)
            if (rc_number != null)
            {
                binding.rcNumberTextview.text = rc_number
                setRcData(binding,rcdetails)
            }

            binding.saveButton.setOnClickListener {
                val intent = Intent(this, DashBoard::class.java)
                startActivity(intent)
                finish()
            }
            binding.nexgenArrow.setOnClickListener {
                val intent = Intent(this, DashBoard::class.java)
                startActivity(intent)
                finish()
            }
            binding.refreshNexgen.setOnClickListener {
                if(databaseHelper.getDocIdByRc(rc_number)!=null)
                {
                    pDialog.show()
                    mRcViewModel.doAlertRC(rc_number,this)

                }
            }
        }
        catch (error:Error)
        {
            Log.e("error",error.printStackTrace().toString())
        }

        mRcViewModel = ViewModelProvider(this, RcViewModelFactory(RcRepository(mRcService))).get(RcViewModel::class.java)
        rcImpoundModel = ViewModelProvider(this, RcImpoundViewModelFactory(RcImpoundRepository(rcImpoundService))).get(RcImpoundModel::class.java)

        mRcViewModel.AlertRC.observe(this) {
            pDialog.dismiss()
            try
            {
                if (it.statusCode.toString().equals("NP001", true))
                {
                    try
                    {
                        if(doRcRefresh(this,it.nrvDetails)>0)
                        {
                            setRcData(binding,databaseHelper.getRCDetails(it.nrvDetails.rc_regn_no))
                        }
                    }
                    catch (error: Exception)
                    {
                        error.printStackTrace()
                    }
                    shareDiloge(this, session.getPrefsData(LanguageConstants.va_updated,
                        "Vehicle alert successfully updated"))
                }
                else
                {
                    shareDiloge(
                        this,
                        session.getPrefsData(LanguageConstants.unable_va_updated,
                            "Unable to Update the  Vehicle alert, Please try after some times"))

                }
            } catch (ERROR: Exception) {
                pDialog.dismiss()
                shareDiloge(
                    this,
                    session.getPrefsData(LanguageConstants.unable_va_updated,
                        "Unable to Update the  Vehicle alert, Please try after some times"))

            }
        }

                mRcViewModel.UpdateRCError.observe(this) {

            pDialog.dismiss()
                    shareDiloge(
                        this,
                        session.getPrefsData(LanguageConstants.unable_va_updated,
                            "Unable to Update the  Vehicle alert, Please try after some times"))

                }
    }
    fun setRcData(binding: DashboardAlertsBinding, rcdetails:NrvDetails)
    {
        try
        {
            binding.ownerNameTxt.text = rcdetails.rc_owner_name
            binding.relationNameTxt.text = rcdetails.rc_f_name
            binding.chassisNoTxt.text = rcdetails.rc_chasi_no
            binding.engineNoTxt.text = rcdetails.rc_eng_no
            binding.rcMakerDesc.text = rcdetails.rc_maker_desc
            if(!DashUtils.is_Null(rcdetails.rc_tax_upto))
            {
                if(DashUtils.is_ValidDate(rcdetails.rc_tax_upto) && DashUtils.checkisvalidate(rcdetails?.rc_tax_upto.toString()))
                {
                    var expired_txt = DashUtils.checkExpireBeforeAfter(this,rcdetails?.rc_tax_upto.toString(), " ")
                    binding.taxValidUpTo.text = expired_txt
                    changeColor(expired_txt,binding.taxValidUpTo)
                }
                else
                {
                    binding.taxValidUpTo.text = rcdetails.rc_tax_upto
                }

            }
            else
            {
                binding.taxuptoLinear.visibility=View.GONE
            }

            if (Utility.isNotNullEmpty(rcdetails.rc_maker_model)){
                binding.rcModelDesc.text = rcdetails.rc_maker_model
            }else {
                binding.rcModelDesc.text = "NA"
            }

            if (Utility.isNotNullEmpty(rcdetails.rc_insurance_comp))
                binding.insuranceCompanyTv.text = rcdetails.rc_insurance_comp
            else
                binding.insuranceCompanyTv.text = "NA"

            if (Utility.isNotNullEmpty(rcdetails.rc_insurance_policy_no))
                binding.insuranceNoTv.text = rcdetails.rc_insurance_policy_no
            else
                binding.insuranceNoTv.text = "NA"

            binding.vehicleClassTxt.text = rcdetails.rc_vch_catg
            binding.vehicleDescTxt.text = rcdetails.rc_vh_class_desc
            binding.fuelTxt.text = rcdetails.rc_fuel_desc
            binding.colorTxt.text = rcdetails.rc_color
            binding.seatingCapacityTxt.text = rcdetails.rc_seat_cap
            binding.standingCapacityTxt.text = rcdetails.rc_stand_cap

            if(DashUtils.is_Null(rcdetails.rc_financer.toString()))
            {
                binding.financierTxt.text = "NA"
            }
            else
            {
                binding.financierTxt.text = rcdetails.rc_financer
            }

            if(DashUtils.is_ValidDate(rcdetails.rc_insurance_upto) && DashUtils.checkisvalidate(rcdetails?.rc_insurance_upto.toString()))
            {
                var expired_txt = DashUtils.checkExpireBeforeAfter(this,rcdetails?.rc_insurance_upto.toString(), " ")
                binding.insuranceUptoTxt.text = expired_txt
                changeColor(expired_txt,binding.insuranceUptoTxt)
            }
            else
            {
                binding.insuranceUptoTxt.text = rcdetails.rc_insurance_upto
            }


            if(DashUtils.is_ValidDate(rcdetails.rc_fit_upto) && DashUtils.checkisvalidate(rcdetails?.rc_fit_upto.toString()))
            {
                var expired_txt = DashUtils.checkExpireBeforeAfter(this,rcdetails?.rc_fit_upto.toString(), " ")
                binding.fitnessupto.text = expired_txt
                changeColor(expired_txt,binding.fitnessupto)

            }
            else
            {
                binding.fitnessupto.text = rcdetails.rc_fit_upto
            }

           // binding.puccNo.text = rcdetails.rc_pucc_no

            if(!DashUtils.is_Null(rcdetails.rc_pucc_upto))
            {
                if(DashUtils.is_ValidDate(rcdetails.rc_pucc_upto) && DashUtils.checkisvalidate(rcdetails?.rc_pucc_upto.toString()))
                {
                    var expired_txt = DashUtils.checkExpireBeforeAfter(this,rcdetails?.rc_pucc_upto.toString(), " ")
                    binding.puccValidatityTxt.text = expired_txt
                    changeColor(expired_txt,binding.puccValidatityTxt)
                }
                else
                {
                    binding.puccValidatityTxt.text = rcdetails.rc_pucc_upto
                }
            }
            else
            {
                binding.puccValidatity.visibility = View.GONE
                binding.puccValidatityTxt.visibility = View.GONE


            }

            binding.rtoTxt.text = rcdetails.rc_registered_at
            binding.txtRcBlackList.text = rcdetails.rc_blacklist_status

            if(rcdetails.rc_blacklist_status == "NA")
            {
                binding.layoutBlacklist.visibility = View.GONE
            }
            else
            {
                binding.layoutBlacklist.visibility = View.GONE
            }
            binding.tvBlackList.visibility = View.GONE
            binding.txtPermitNumber.text = rcdetails.rc_np_no
            if(binding.txtPermitNumber.text.isEmpty())
            {
                binding.llPermitNumber.visibility = View.GONE
            }
            else
            {
                binding.llPermitNumber.visibility = View.GONE
            }


            if(DashUtils.is_ValidDate(rcdetails.rc_np_upto) && DashUtils.checkisvalidate(rcdetails?.rc_np_upto.toString()))
            {
                var expired_txt = DashUtils.checkExpireBeforeAfter(this,rcdetails?.rc_np_upto.toString(), " ")
                binding.txtPermitNumberValid.text = expired_txt
                changeColor(expired_txt,binding.txtPermitNumberValid)

            }
            else
            {
                binding.txtPermitNumberValid.text = rcdetails.rc_np_upto
            }


            if(binding.txtPermitNumberValid.text.isEmpty())
            {
                binding.llPermitNumberValid.visibility = View.GONE
            }else{
                binding.llPermitNumberValid.visibility = View.VISIBLE
            }
           binding.txtPermitNumberValidTwo.text = rcdetails.rc_permit_valid_upto
            if(DashUtils.is_ValidDate(rcdetails.rc_permit_valid_upto) && DashUtils.checkisvalidate(rcdetails?.rc_permit_valid_upto.toString()))
            {
                var expired_txt = DashUtils.checkExpireBeforeAfter(this,rcdetails?.rc_permit_valid_upto.toString(), " ")
                binding.txtPermitNumberValidTwo.text = expired_txt
                changeColor(expired_txt,binding.txtPermitNumberValidTwo)

            }
            else
            {
                binding.txtPermitNumberValidTwo.text = rcdetails.rc_permit_valid_upto
            }

            if(binding.txtPermitNumberValidTwo.text.isEmpty())
            {
                binding.llPermitNumberValidTwo.visibility = View.GONE
            }
            else
            {
                binding.llPermitNumberValidTwo.visibility = View.VISIBLE
            }

        }
        catch (error:Exception)
        {
            error.printStackTrace()
        }
    }

    fun shareDiloge(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message
        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }

    fun changeColor(change_color:String, textView: TextView)
    {

        if(change_color.contains("Expired",true))
        {
            textView.setTextColor(ContextCompat.getColor(this, R.color.danger))
        }

        if(change_color.contains("Expiring",true))
        {
            textView.setTextColor(ContextCompat.getColor(this, R.color.vehicle_fit))
        }
    }

}
package com.nic.mparivahan.ClServices.View

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.ClServices.Factory.ClModeFactory
import com.nic.mparivahan.ClServices.Repository.ClDlRepo
import com.nic.mparivahan.ClServices.ViewModel.ClDlViewModel
import com.nic.mparivahan.ClServicesMainScreens.ClDetailsTop
import com.nic.mparivahan.ClServicesMainScreens.ClSubmitScreen
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityRenewalClBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class RenewalCl : AppCompatActivity() {

    lateinit var msBinding: ActivityRenewalClBinding
    lateinit var mContext: Context
    lateinit var session: LanguageKeySession
    lateinit var pDialog: ProgressDialog

    lateinit var mClDlViewModel: ClDlViewModel
    lateinit var mClInter: ClInter

    lateinit var dlValue: String
    lateinit var dobValue: String
    lateinit var fatherName: String
    lateinit var clName: String
    lateinit var clPhoto: String

    lateinit var rtoCode: String
    lateinit var stateCode: String
    lateinit var Mobile_no: String
    lateinit var rtoName: String
    lateinit var Mobile_No: String
    lateinit var sarathiSession: SarthiSession

    var address: String = ""
    var issuing_authority: String = ""
    var validity: String = ""
    var cl_Status: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_renewal_cl)

        msBinding = ActivityRenewalClBinding.inflate(layoutInflater)
        setContentView(msBinding.root)

        initFun()
        LanguageChange.renewalCl(this, msBinding)

        msBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        msBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        msBinding.idNextService.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {
                pop_up_confirm(
                    mContext,
                    session.getPrefsData(
                        LanguageConstants.LABEL_WANT_TO_PROCEED, MultiServiceConstants.sure_to_proceed
                    )
                )

            } else {
                Toast.makeText(
                    mContext, MultiServiceConstants.INTERNET,
                    Toast.LENGTH_LONG
                ).show()
            }
        }


        msBinding.idCancelService.setOnClickListener {
            finish()
        }

        msBinding.tvViewDetails.setOnClickListener {
            try{
                val intent = Intent(this, ClDetailsTop::class.java)
                intent.putExtra(MultiServiceConstants.dlValue, dlValue)
                intent.putExtra(MultiServiceConstants.dobValue, dobValue)
                intent.putExtra(MultiServiceConstants.fatherName, fatherName)
                intent.putExtra(MultiServiceConstants.clName, clName)
                intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
                intent.putExtra(MultiServiceConstants.address, address).toString()
                intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
                intent.putExtra(MultiServiceConstants.validity, validity).toString()
                intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

                startActivity(intent)
                
            }catch (e : Exception){}

        }
        multiService()
    }

    private fun multiService() {
        msBinding.multiHead.serviceLabel.text = sarathiSession.getName()
        msBinding.multiHead.serviceLabelDl.paintFlags = msBinding.multiHead.serviceLabelDl.paintFlags or
                Paint.UNDERLINE_TEXT_FLAG
        msBinding.multiHead.serviceLabelDl.text = dlValue!!.trim()

        msBinding.multiHead.serviceLabelDl.setOnClickListener {

            try{
                val intent = Intent(this, ClDetailsTop::class.java)
                intent.putExtra(MultiServiceConstants.dlValue, dlValue)
                intent.putExtra(MultiServiceConstants.dobValue, dobValue)
                intent.putExtra(MultiServiceConstants.fatherName, fatherName)
                intent.putExtra(MultiServiceConstants.clName, clName)
                intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
                intent.putExtra(MultiServiceConstants.address, address).toString()
                intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
                intent.putExtra(MultiServiceConstants.validity, validity).toString()
                intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

                startActivity(intent)

            }catch (e : Exception){

            }
        }

    }


    private fun initFun() {
        mContext = this@RenewalCl
        session = LanguageKeySession(mContext)
        sarathiSession = SarthiSession(mContext)

        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)


        try {
            dobValue = intent.getStringExtra(MultiServiceConstants.dobValue).toString()
            dlValue = intent.getStringExtra(MultiServiceConstants.dlValue).toString()
            fatherName = intent.getStringExtra(MultiServiceConstants.fatherName).toString()
            clName = intent.getStringExtra(MultiServiceConstants.clName).toString()
            clPhoto = intent.getStringExtra(MultiServiceConstants.clPhoto).toString()

            rtoCode = intent.getStringExtra(MultiServiceConstants.rtoCode).toString()
            rtoName = intent.getStringExtra(MultiServiceConstants.rtoName).toString()
            stateCode = intent.getStringExtra(MultiServiceConstants.stateCode).toString()
            Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()

            msBinding.tvClDetails.text =
                session.getPrefsData(LanguageConstants.CL_NO, MultiServiceConstants.CL_No) + " " + dlValue

            msBinding.mHeader.serviceLabel.text = sarathiSession.getName()

            address = intent.getStringExtra(MultiServiceConstants.address).toString()
            issuing_authority = intent.getStringExtra(MultiServiceConstants.issuing_authority).toString()
            validity = intent.getStringExtra(MultiServiceConstants.validity).toString()
            cl_Status = intent.getStringExtra(MultiServiceConstants.cl_Status).toString()

            if (clPhoto.isNullOrEmpty()) {
                msBinding.mHeader.roundCardView.visibility = View.GONE
            } else {
                msBinding.mHeader.roundCardView.visibility = View.VISIBLE
                msBinding.mHeader.ivReportTrafficViolationIcon.setImageBitmap(
                    Utility.decodeBase64Bitmap(
                        clPhoto
                    )
                )
            }


        } catch (e: Exception) {

        }


        mClInter = ClInter.getInstance(mContext)

        mClDlViewModel = ViewModelProvider(
            this,
            ClModeFactory(ClDlRepo(mClInter))
        ).get(ClDlViewModel::class.java)

        mClDlViewModel.errorM.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            pop_up_msg(
                session.getPrefsData(
                    LanguageConstants.LABEL_UNABLE_DETAILS,
                    getString(R.string.unable_to_get_details)
                )!!
            )
        })

        mClDlViewModel.mServiceSubmitResponse.observe(this) {
            pDialog.dismiss()
            try {
                when {
                    it.status_code.equals(MultiServiceConstants.DZ, true) -> {
                        if (it.ClServiceAckknowledgement[0].applicationNo.isNullOrEmpty()) {
                            pop_up_msg(
                                    session.getPrefsData(
                                            LanguageConstants.SERVICE_NOT_AVAIL, MultiServiceConstants.went_wrong
                                    )
                            )
                        } else {
                            try {
                                val intent = Intent(this, ClSubmitScreen::class.java)
                                intent.putExtra(MultiServiceConstants.appNumber, it.ClServiceAckknowledgement[0].applicationNo)
                                intent.putExtra(MultiServiceConstants.dlValue, dlValue)
                                intent.putExtra(MultiServiceConstants.dobValue, dobValue)
                                intent.putExtra(MultiServiceConstants.fatherName, fatherName)
                                intent.putExtra(MultiServiceConstants.clName, clName)
                                intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
                                intent.putExtra(MultiServiceConstants.stateCode, stateCode)
                                intent.putExtra(MultiServiceConstants.rtoCode, rtoCode)
                                intent.putExtra(MultiServiceConstants.rtoName, rtoName)
                                intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)

                                intent.putExtra(MultiServiceConstants.address, address).toString()
                                intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
                                intent.putExtra(MultiServiceConstants.validity, validity).toString()
                                intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

                                startActivity(intent)

                            } catch (e: Exception) {
                            }

                        }
                    }

                    it.status_code.equals("01", true) -> {
                        pop_up_msg(it.status_desc)
                    }

                    else -> {
                        pop_up_msg(
                                session.getPrefsData(
                                        LanguageConstants.SERVICE_NOT_AVAIL, MultiServiceConstants.went_wrong
                                )
                        )
                    }
                }
            } catch (e: Exception) {
                pop_up_msg(
                        session.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                MultiServiceConstants.went_wrong
                        )
                )
            }
        }


    }

    private fun pop_up_confirm(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.confirmation_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val pop_up_msg = d.findViewById(R.id.pop_up_msg) as TextView
        val pop_up_proceed = d.findViewById(R.id.pop_up_proceed) as TextView
        val pop_up_cancel = d.findViewById(R.id.pop_up_cancel) as TextView
        pop_up_msg.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par)
        pop_up_proceed.text = session.getPrefsData(LanguageConstants.RADIO_DL_SERV_YES, MultiServiceConstants.Proceed)
        pop_up_cancel.text = session.getPrefsData(LanguageConstants.RADIO_DL_SERV_NO, MultiServiceConstants.Cancel)

        pop_up_cancel.setOnClickListener {
            d.dismiss()
        }

        pop_up_proceed.setOnClickListener {
            d.dismiss()
            pDialog.show()
            mClDlViewModel.submitService(this@RenewalCl,
                stateCode, rtoCode, MultiServiceConstants.FFT, dlValue, dobValue)
        }
        d.show()
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par)
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, MultiServiceConstants.OK)

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

}
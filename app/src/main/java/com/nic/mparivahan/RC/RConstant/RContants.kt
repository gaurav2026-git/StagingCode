package com.nic.mparivahan.RC.RConstant

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.CountDownTimer
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import com.nic.mparivahan.Account.ViewModel.SignInViewModel
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils.Companion.hideKeyboard
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.NrvDetails
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.VahanUpdateMobiActivity

class RContants {
    companion object {
        const val RC_SERVICE_INTENT = "RCSERVICE"
        const val INSURANCE = "INS002"
        const val PUCC = "PUCC003"
        const val VEHICLE = "RC001"
        const val DRIVING_LICENCE = "DL001"

        @SuppressLint("SetTextI18n")
        fun validateOtpRc(
            activity: Activity,
            context: Context,
            mobile_no: String,
            viewModel: SignInViewModel,
            otpid: String,
            rc: String,
            docType: String,
            dob: String,
            pDialog: ProgressDialog
        ): Dialog {
            val d = Dialog(context)
            var langSession = LanguageKeySession(context)
            d.setContentView(R.layout.validateforotpscreen)
            d.setCanceledOnTouchOutside(false)
            d.setCancelable(false)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            d.show()
            val ok_button = d.findViewById(R.id.pop_up_close) as ImageView
            val resendOtp = d.findViewById(R.id.resendOtp) as TextView
            val shownPin = d.findViewById(R.id.showmpin) as ImageView
            val submitOtp = d.findViewById(R.id.submitOtp) as TextView
            val enterOtp = d.findViewById(R.id.enterOtp) as EditText
            val time_text = d.findViewById(R.id.time_text) as TextView
            val txt_reset = d.findViewById(R.id.txt_reset) as TextView
            val disPlay_mobile = d.findViewById(R.id.disPlay_mobile) as TextView
            val disPlay = d.findViewById(R.id.disPlay) as TextView
            val enter_otp_txt = d.findViewById(R.id.enter_otp_txt) as TextView
            val update_mob = d.findViewById(R.id.update_mob) as TextView
            val note_text = d.findViewById(R.id.note_text) as TextView


            enter_otp_txt.text = langSession.getPrefsData(LanguageConstants.EDIT_ENTER_OTP,context.getString(R.string.enter_otp))
            disPlay.text = langSession.getPrefsData(LanguageConstants.OTP_VERIFICATION,context.getString(R.string.otp_verification))
            submitOtp.text = langSession.getPrefsData(LanguageConstants.VAHAN_BTN_SUBMIT,context.getString(R.string.submit))
            txt_reset.text = langSession.getPrefsData(LanguageConstants.BTN_RESET, context.getString(R.string.reset))
            resendOtp.text = langSession.getPrefsData(LanguageConstants.LABEL_RESEND_OTP, context.getString(R.string.resend_otp))
            enterOtp.hint = langSession.getPrefsData(LanguageConstants.EDIT_ENTER_OTP,context.getString(R.string.enter_otp))

            if(docType.equals("RC"))
            {
                update_mob.text = langSession.getPrefsData(LanguageConstants.update_Mobile_No, context.getString(R.string.update2))
                note_text.text = langSession.getPrefsData(LanguageConstants.mobile_number_is_added, context.getString(R.string.mobile_correct_added))
            }
            else
            {
                update_mob.visibility = View.GONE
                note_text.visibility = View.GONE
            }


            var strPattern = "\\d(?=\\d{4})"
            var mobile_Sec = ""

            for (phoneNumber in mobile_no) {
                mobile_Sec = mobile_no.replace("[^0-9]".toRegex(), "").replace(strPattern.toRegex(), "X")
            }

            disPlay_mobile.text =
                langSession.getPrefsData(
                    LanguageConstants.label_otp_sent_to_mobile,
                    context.getString(R.string.otp_sent)
                ) + "\n" + "+91 $mobile_Sec"


            object : CountDownTimer(30000, 1000) {
                @SuppressLint("SetTextI18n")
                override fun onTick(millisUntilFinished: Long) {
                    //   Log.e("calling", "321")
                    time_text.text = langSession.getPrefsData(
                        LanguageConstants.TIME_REMAIN,
                        context.getString(R.string.time_remaining)
                    ) + " : " + millisUntilFinished / 1000

                    resendOtp.visibility = View.GONE
                    time_text.visibility = View.VISIBLE
                }

                override fun onFinish() {
                    resendOtp.visibility = View.VISIBLE
                    time_text.text = "0"
                    time_text.visibility = View.GONE
                }
            }.start()


            shownPin.setOnClickListener {

                if (enterOtp.transformationMethod
                        .equals(PasswordTransformationMethod.getInstance())
                ) {
                    shownPin.setImageResource(R.drawable.pass_visible)
                    enterOtp.transformationMethod = HideReturnsTransformationMethod.getInstance()
                } else {
                    shownPin.setImageResource(R.drawable.mvvm_visibility)
                    enterOtp.transformationMethod = PasswordTransformationMethod.getInstance()

                }
            }



            resendOtp.setOnClickListener {

                object : CountDownTimer(30000, 1000) {
                    override fun onTick(millisUntilFinished: Long) {
                        time_text.text = langSession.getPrefsData(
                            LanguageConstants.TIME_REMAIN,
                            context.getString(R.string.time_remaining)
                        ) + " : " + millisUntilFinished / 1000
                        resendOtp.visibility = View.GONE
                        time_text.visibility = View.VISIBLE
                    }

                    override fun onFinish() {
                        resendOtp.visibility = View.VISIBLE
                        time_text.text = "0"
                        time_text.visibility = View.GONE
                    }
                }.start()

                pDialog.show()
                viewModel.getOtpResend(otpid)
            }

            submitOtp.setOnClickListener {

                val otp = enterOtp.text.toString()
                when {
                    otp.isEmpty() -> {
                        Toast.makeText(
                            context,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_ENTR_OTP, context.getString(R.string.pls_enter_otp)
                            ),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    otp.length < 6 -> {
                        Toast.makeText(
                            context,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_ENTR_VAL_OTP, "Please enter the valid OTP"
                            ),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    else -> {
                        hideKeyboard(activity)

                        if (pDialog.isShowing) {
                            pDialog.dismiss()
                        }
                        pDialog.show()
                        viewModel.otpVerifValidRC(otp, otpid, rc, docType, dob, context)
                    }
                }

            }

            txt_reset.setOnClickListener {
                enterOtp.setText("")
            }

            ok_button.setOnClickListener {
                d.dismiss()
                // finish()
            }

            update_mob.setOnClickListener{
                d.dismiss()
                var intent  = Intent(context, VahanUpdateMobiActivity::class.java)
                context.startActivity(intent)
            }
            return d
        }

        //redirect to Update Mobile Number Screen -
        fun  dilogeToUpdate(context: Context?, message: String?)
        {
            val d = Dialog(context!!)
            var langSession = LanguageKeySession(context)
            d.setContentView(R.layout.messagedig)
            d.setCancelable(false)
            d.setCanceledOnTouchOutside(false)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
            val ok_button = d.findViewById(R.id.pop_up_close) as TextView
            val close = d.findViewById(R.id.close) as TextView
            val tv_title = d.findViewById(R.id.tv_title) as TextView
            tv_title.text = langSession.getPrefsData( LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
            ok_button.text = langSession.getPrefsData( LanguageConstants.update_Mobile_No,"Update Mobile No")
            close.text = langSession.getPrefsData( LanguageConstants.BTN_DL_SERV_CLOSE,"Close")
            txt_dialog.text = message
            close.setOnClickListener {
                d.dismiss()

            }


            ok_button.setOnClickListener {
                d.dismiss()
                var intent  = Intent(context, VahanUpdateMobiActivity::class.java)
                context.startActivity(intent)
            }
            d.show()
        }

        fun doRcRefresh(context: Context, searchNrvDetails: NrvDetails): Int {
            try {
                val databaseHelper: DatabaseHelper = DatabaseHelper.getInstance(context)
                var rcdetails: NrvDetails = databaseHelper.getRCDetails(searchNrvDetails.rc_regn_no)
                var rcdetails_copy: NrvDetails = rcdetails.copy(
                    rc_tax_upto = searchNrvDetails.rc_tax_upto,
                    rc_insurance_upto = searchNrvDetails.rc_insurance_upto,
                    rc_fit_upto = searchNrvDetails.rc_fit_upto,
                    rc_pucc_upto = searchNrvDetails.rc_pucc_upto,
                    rc_np_upto = searchNrvDetails.rc_np_upto,
                    rc_permit_valid_upto = searchNrvDetails.rc_permit_valid_upto
                )
                var result: Int =
                    databaseHelper.updateRCDetails(rcdetails_copy.rc_regn_no, rcdetails_copy)

                if (result > 0) {
                    return result;

                }
            } catch (e: Exception) {

            }

            return 0
        }
    }
}
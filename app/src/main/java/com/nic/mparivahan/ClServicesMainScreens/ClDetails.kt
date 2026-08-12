package com.nic.mparivahan.ClServicesMainScreens

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.ClServices.Factory.ClModeFactory
import com.nic.mparivahan.ClServices.Repository.ClDlRepo
import com.nic.mparivahan.ClServices.ViewModel.ClDlViewModel
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityClDetailsBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.util.*
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants

class ClDetails : AppCompatActivity() {

    private lateinit var mActivityClDetailsBinding: ActivityClDetailsBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var langSession: LanguageKeySession
    lateinit var sarathiSession: SarthiSession

    lateinit var mClDlViewModel: ClDlViewModel
    lateinit var mClInter: ClInter

    lateinit var dlValue: String
    lateinit var dobValue: String
    var mobileNumber = MultiServiceConstants.NA
    var clPhoto: String = ""

    var address: String = ""
    var issuing_authority: String = ""
    var validity: String = ""
    var cl_Status: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        initView()
        listener()
        ObserverValues()
        LanguageChange.clDetails(this, mActivityClDetailsBinding)
    }

    @SuppressLint("SetTextI18n")
    private fun initView() {

        mContext = this@ClDetails

        mActivityClDetailsBinding =
            DataBindingUtil.setContentView(this, R.layout.activity_cl_details)

        langSession = LanguageKeySession(mContext)
        sarathiSession = SarthiSession(mContext)

        pDialog = ProgressDialog(mContext)

        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        mClInter = ClInter.getInstance(mContext)

        mClDlViewModel = ViewModelProvider(
            this,
            ClModeFactory(ClDlRepo(mClInter))
        ).get(ClDlViewModel::class.java)


        try {
            dobValue = intent.getStringExtra(MultiServiceConstants.dobValue).toString()
            dlValue = intent.getStringExtra(MultiServiceConstants.dlValue).toString()

            mActivityClDetailsBinding.tvClDetails.text = "CL No. : $dlValue"
            mActivityClDetailsBinding.mHeader.serviceLabel.text = sarathiSession.getName()

            pDialog.show()

            val clNumber = dlValue.trim().toByteArray(charset(MultiServiceConstants.UTF8))
            val clNumber_base64 =
                android.util.Base64.encodeToString(clNumber, android.util.Base64.DEFAULT)

            val dob_data = dobValue.toByteArray(charset(MultiServiceConstants.UTF8))
            val dob_base64 =
                android.util.Base64.encodeToString(dob_data, android.util.Base64.DEFAULT)

            mClDlViewModel.clVM(this@ClDetails, clNumber_base64, dob_base64)

        } catch (e: Exception) {
            e.printStackTrace()
        }

    }

    private fun listener() {
        mActivityClDetailsBinding.appArrowDown.setOnClickListener {
            mActivityClDetailsBinding.llPersonalDetails.visibility = View.VISIBLE
            mActivityClDetailsBinding.appArrowUp.visibility = View.VISIBLE
            mActivityClDetailsBinding.appArrowDown.visibility = View.GONE
        }

        mActivityClDetailsBinding.appArrowUp.setOnClickListener {
            mActivityClDetailsBinding.llPersonalDetails.visibility = View.GONE
            mActivityClDetailsBinding.appArrowUp.visibility = View.GONE
            mActivityClDetailsBinding.appArrowDown.visibility = View.VISIBLE
        }

        mActivityClDetailsBinding.appArrowDownLic.setOnClickListener {
            mActivityClDetailsBinding.llDetails.visibility = View.VISIBLE
            mActivityClDetailsBinding.appArrowDownLic.visibility = View.GONE
            mActivityClDetailsBinding.appArrowUpLic.visibility = View.VISIBLE
        }

        mActivityClDetailsBinding.appArrowUpLic.setOnClickListener {
            mActivityClDetailsBinding.llDetails.visibility = View.GONE
            mActivityClDetailsBinding.appArrowDownLic.visibility = View.VISIBLE
            mActivityClDetailsBinding.appArrowUpLic.visibility = View.GONE
        }

        mActivityClDetailsBinding.btnReset.setOnClickListener {
            finish()
        }

        mActivityClDetailsBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }


        mActivityClDetailsBinding.btnSubmit.setOnClickListener {
            if (mActivityClDetailsBinding.txtYear.text.isNullOrEmpty()) {
                Toast.makeText(
                    this, langSession.getPrefsData(
                        LanguageConstants.duration_year,
                        MultiServiceConstants.DURATION_YEAR
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (mActivityClDetailsBinding.txtMonth.text.isNullOrEmpty()) {
                Toast.makeText(
                    this, langSession.getPrefsData(
                        LanguageConstants.duration_monht,
                        MultiServiceConstants.DURATION_MONTH
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (mActivityClDetailsBinding.txtMonth.text.toString().toInt() > 12) {
                Toast.makeText(
                    this, langSession.getPrefsData(
                        LanguageConstants.duration_month_0_12,
                        MultiServiceConstants.DURATION_MONTH_T
                    ), Toast.LENGTH_SHORT
                ).show()

            }
            /*
                        else if (mActivityClDetailsBinding.edMotherName.text.isNullOrEmpty()) {
                            Toast.makeText(
                                this, langSession.getPrefsData(
                                    LanguageConstants.plz_enter_mother_name,
                                    "Please enter mother name"
                                ), Toast.LENGTH_SHORT
                            ).show()
                        } else if (mActivityClDetailsBinding.edMotherName.text.length < 3) {
                            Toast.makeText(
                                this, langSession.getPrefsData(
                                    LanguageConstants.plz_enter_valid_mother_name,
                                    "Please enter valid mother name"
                                ), Toast.LENGTH_SHORT
                            ).show()
                        }

                        else if (mActivityClDetailsBinding.editPlaceOfBirth.text.isNullOrEmpty()) {
                            Toast.makeText(
                                this, langSession.getPrefsData(
                                    LanguageConstants.plz_enter_valid_mother_name,
                                    "Please enter birth place"
                                ), Toast.LENGTH_SHORT
                            ).show()
                          }


                        else if (mActivityClDetailsBinding.spnMarStatus.selectedItem.toString()
                                .equals(MultiServiceConstants.M_S, true)
                        ) {
                            Toast.makeText(
                                this, langSession.getPrefsData(
                                    LanguageConstants.plz_select_ms,
                                    MultiServiceConstants.P_M_S
                                ), Toast.LENGTH_SHORT
                            ).show()
                        } else if (mActivityClDetailsBinding.spnMarReligion.selectedItem.toString()
                                .equals(MultiServiceConstants.Select_Religion, true)
                        ) {
                            Toast.makeText(
                                this, langSession.getPrefsData(
                                    LanguageConstants.PLEASE_SELECT_REGION,
                                    MultiServiceConstants.PLS_Select_Religion
                                ), Toast.LENGTH_SHORT
                            ).show()
                        } else if (mActivityClDetailsBinding.editPlaceOfBirth.text.length < 3) {
                            Toast.makeText(
                                this, langSession.getPrefsData(
                                    LanguageConstants.EDIT_DL_SERV_ENTER_BIRTH_PLAC,
                                    MultiServiceConstants.PLS_Select_BP
                                ), Toast.LENGTH_SHORT
                            ).show()
                        } else if (mActivityClDetailsBinding.etPs.text.isNullOrEmpty()) {
                            Toast.makeText(
                                this, langSession.getPrefsData(
                                    LanguageConstants.plz_enter_ps_name,
                                    MultiServiceConstants.PLS_Select_SN
                                ), Toast.LENGTH_SHORT
                            ).show()
                        } else if (mActivityClDetailsBinding.etPs.text.length < 3) {
                            Toast.makeText(
                                this, langSession.getPrefsData(
                                    LanguageConstants.plz_enter_valid_ps_name,
                                    MultiServiceConstants.PLS_VALID_SN
                                ), Toast.LENGTH_SHORT
                            ).show()
                        }
                        else if (mActivityClDetailsBinding.spnCat.selectedItem.toString()
                                .equals("Select Category", true)
                        ) {
                            Toast.makeText(
                                this, langSession.getPrefsData(
                                    LanguageConstants.pls_select_category,
                                    "Please select category"
                                ), Toast.LENGTH_SHORT
                            ).show()
                        }
            */
            else if (mActivityClDetailsBinding.spnCrim.selectedItem.toString()
                    .equals(MultiServiceConstants.CR_HIS, true)
            ) {
                Toast.makeText(
                    this, langSession.getPrefsData(
                        LanguageConstants.pls_select_cm,
                        MultiServiceConstants.PLS_CR_HIS
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (mActivityClDetailsBinding.spnCrim.selectedItem.toString()
                    .equals("Yes", true)
            ) {
                pop_up_msg(
                    langSession.getPrefsData(
                        LanguageConstants.cm_not_eligible,
                        MultiServiceConstants.CR_HIS_T
                    )
                )
                /*Toast.makeText(
                    this, langSession.getPrefsData(
                        LanguageConstants.cm_not_eligible,
                        "You are not eligible to apply application because of your criminal history"
                    ), Toast.LENGTH_SHORT
                ).show()*/

            } else {
                if (mActivityClDetailsBinding.txtYear.text.toString().toInt() < 1) {
                    if (mActivityClDetailsBinding.txtMonth.text.toString().toInt() < 1) {
                        Toast.makeText(
                            this, langSession.getPrefsData(
                                LanguageConstants.valid_duration_year,
                                MultiServiceConstants.STAY
                            ), Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        try {
                            val intent = Intent(this, ClRtoSelect::class.java)
                            intent.putExtra(MultiServiceConstants.dlValue, dlValue)
                            intent.putExtra(MultiServiceConstants.dobValue, dobValue)
                            intent.putExtra(
                                MultiServiceConstants.fatherName,
                                mActivityClDetailsBinding.txtFatherNameValue.text
                            )
                            intent.putExtra(
                                MultiServiceConstants.clName,
                                mActivityClDetailsBinding.txtNameValue.text
                            )
                            intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
                            intent.putExtra(MultiServiceConstants.mobileNumber, mobileNumber)

                            intent.putExtra(MultiServiceConstants.address, address)
                            intent.putExtra(MultiServiceConstants.validity, validity)
                            intent.putExtra(
                                MultiServiceConstants.issuing_authority,
                                issuing_authority
                            )
                            intent.putExtra(MultiServiceConstants.cl_Status, cl_Status)

                            startActivity(intent)
                            finish()

                        } catch (e: Exception) {
                        }
                    }
                } else {

                    try {
                        val intent = Intent(this, ClRtoSelect::class.java)

                        intent.putExtra(MultiServiceConstants.dlValue, dlValue)
                        intent.putExtra(MultiServiceConstants.dobValue, dobValue)
                        intent.putExtra(
                            MultiServiceConstants.fatherName,
                            mActivityClDetailsBinding.txtFatherNameValue.text
                        )
                        intent.putExtra(
                            MultiServiceConstants.clName,
                            mActivityClDetailsBinding.txtNameValue.text
                        )
                        intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
                        intent.putExtra(MultiServiceConstants.mobileNumber, mobileNumber)

                        intent.putExtra(MultiServiceConstants.address, address)
                        intent.putExtra(MultiServiceConstants.validity, validity)
                        intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority)
                        intent.putExtra(MultiServiceConstants.cl_Status, cl_Status)

                        startActivity(intent)
                        finish()

                    } catch (e: Exception) {
                    }
                }
            }

        }
    }

    @SuppressLint("SetTextI18n")
    private fun ObserverValues() {

        mClDlViewModel.mGetClPojo.observe(this) {

            pDialog.dismiss()

            try {
                /*
                                val maxLogSize = 1000
                                for (i in 0..it.toString().length / maxLogSize) {
                                    val start = i * maxLogSize
                                    var end = (i + 1) * maxLogSize
                                    end = if (end > it.toString().length) it.toString().length else end
                                    Log.v("getclresp", it.toString().substring(start, end))
                                }
                */

                if (it.cl_No.isNullOrEmpty()) {
                    pop_up_finish(MultiServiceConstants.details_not_avb)
                    mActivityClDetailsBinding.detailsScrollView.visibility = View.GONE
                } else {

                    address = it.address
                    validity = it.validity
                    issuing_authority = it.issuing_authority
                    cl_Status = it.cl_Status

                    if (sarathiSession.getCode() != MultiServiceConstants.FFT) {

                        val check = eligibleCheck(it.validity)

                        if (check) {

                            mActivityClDetailsBinding.detailsScrollView.visibility = View.VISIBLE

                            mActivityClDetailsBinding.txtNameValue.text = it.name.trim()
                            mActivityClDetailsBinding.txtFatherNameValue.text =
                                it.father_Name.trim()

                            if (it.mobile_No.isNullOrEmpty()) {
                                mActivityClDetailsBinding.txtMobNumValue.text =
                                    MultiServiceConstants.NA
                                mobileNumber = MultiServiceConstants.NA
                            } else {
                                mActivityClDetailsBinding.txtMobNumValue.text = it.mobile_No.trim()
                                mobileNumber = it.mobile_No.trim()
                            }

                            mActivityClDetailsBinding.txtAddValue.text = it.address.trim()

                            mActivityClDetailsBinding.txtLicNumVal.text = it.cl_No.trim()
                            mActivityClDetailsBinding.txtLicValidityVal.text =
                                changeDlDateFun(it.validity)
                            mActivityClDetailsBinding.txtDoiValue.text = MultiServiceConstants.NA

                            clPhoto = it.photo

                            if (clPhoto.isNullOrEmpty() || clPhoto == "") {
                                mActivityClDetailsBinding.mHeader.roundCardView.visibility =
                                    View.GONE
                            } else {
                                mActivityClDetailsBinding.mHeader.roundCardView.visibility =
                                    View.VISIBLE
                                mActivityClDetailsBinding.mHeader.ivReportTrafficViolationIcon.setImageBitmap(
                                    Utility.decodeBase64Bitmap(clPhoto)
                                )
                            }

                        } else {
                            mActivityClDetailsBinding.detailsScrollView.visibility = View.GONE
                            pop_up_finish(
                                langSession.getPrefsData(
                                    LanguageConstants.cm_not_eligible,
                                    MultiServiceConstants.expired_lic
                                ) + " "
                                        + sarathiSession.getName() + " " + langSession.getPrefsData(
                                    LanguageConstants.cl_service_not_allowed,
                                    MultiServiceConstants.service_allowed
                                )
                            )
                        }
                    } else {
                        val check = renewalEligibleCheck(it.validity)

                        if (!check) {

                            mActivityClDetailsBinding.detailsScrollView.visibility = View.VISIBLE

                            mActivityClDetailsBinding.txtNameValue.text = it.name.trim()
                            mActivityClDetailsBinding.txtFatherNameValue.text =
                                it.father_Name.trim()

                            if (it.mobile_No.isNullOrEmpty()) {
                                mActivityClDetailsBinding.txtMobNumValue.text =
                                    MultiServiceConstants.NA
                                mobileNumber = MultiServiceConstants.NA
                            } else {
                                mActivityClDetailsBinding.txtMobNumValue.text = it.mobile_No.trim()
                                mobileNumber = it.mobile_No.trim()
                            }

                            mActivityClDetailsBinding.txtAddValue.text = it.address.trim()

                            mActivityClDetailsBinding.txtLicNumVal.text = it.cl_No.trim()
                            mActivityClDetailsBinding.txtLicValidityVal.text =
                                changeDlDateFun(it.validity)
                            mActivityClDetailsBinding.txtDoiValue.text = MultiServiceConstants.NA

                            clPhoto = it.photo
                            if (clPhoto.isNullOrEmpty() || clPhoto == "") {
                                mActivityClDetailsBinding.mHeader.roundCardView.visibility =
                                    View.GONE
                            } else {
                                mActivityClDetailsBinding.mHeader.roundCardView.visibility =
                                    View.VISIBLE
                                mActivityClDetailsBinding.mHeader.ivReportTrafficViolationIcon.setImageBitmap(
                                    Utility.decodeBase64Bitmap(clPhoto)
                                )
                            }

                        } else {
                            mActivityClDetailsBinding.detailsScrollView.visibility = View.GONE
                            pop_up_finish(
                                langSession.getPrefsData(
                                    LanguageConstants.cl_is_valid_till,
                                    MultiServiceConstants.cl_valid + " " + changeDlDateFun(it.validity) + " " + sarathiSession.getName() +
                                            langSession.getPrefsData(
                                                LanguageConstants.cl_service_not_allowed,
                                                MultiServiceConstants.service_allowed
                                            )
                                )
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        mClDlViewModel.errorM.observe(this) {
            pDialog.dismiss()
            Log.d("mGetClPojo_error", "error")
            pop_up_finish(MultiServiceConstants.details_not_avb)
            mActivityClDetailsBinding.detailsScrollView.visibility = View.GONE

        }

    }

    @SuppressLint("SimpleDateFormat")
    fun changeDlDateFun(date: String): String {
        return try {
            val inputFormat = SimpleDateFormat(MultiServiceConstants.yyyyMMdd)
            val outFormat = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
            outFormat.format(inputFormat.parse(date))
        } catch (e: Exception) {
            e.printStackTrace()
            changeDlDateFun(date)
        }
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =
            langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN,
                MultiServiceConstants.NextGen_Par
            )
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, MultiServiceConstants.OK)

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun pop_up_finish(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =
            langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN,
                MultiServiceConstants.NextGen_Par
            )
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, MultiServiceConstants.OK)

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }
        d.show()
    }


    private fun renewalEligibleCheck(validity: String?): Boolean {
        try {
            @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("yyyy-MM-dd")

            val currentDate: String =
                SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

            val currentDateVal = sdf.parse(currentDate)
            Log.d("date_date1", currentDateVal.toString())

            val mLocalDate: LocalDate = LocalDate.parse(validity)
            Log.d("date_mLocalDate", mLocalDate.toString())

            val newCurrentLocalDate = mLocalDate.minusDays(0)
            Log.d("date_newCurrentLocalDate", newCurrentLocalDate.toString())

            val newCurrentDate = sdf.parse(newCurrentLocalDate.toString())
            Log.d("date_newCurrentDate", newCurrentDate.toString())

            if (newCurrentDate < currentDateVal) {
                return false
            }
        } catch (ex: Exception) {
            ex.printStackTrace()
        }
        return true
    }

    private fun eligibleCheck(validity: String?): Boolean {
        try {
            @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("yyyy-MM-dd")

            val currentDate: String =
                SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

            val date1 = sdf.parse(validity)
            val date2 = sdf.parse(currentDate)

            if (date1 < date2) {
                return false
            }
        } catch (ex: Exception) {
            ex.printStackTrace()
        }
        return true
    }
}
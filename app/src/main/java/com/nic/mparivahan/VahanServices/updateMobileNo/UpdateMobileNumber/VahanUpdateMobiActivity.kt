package com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_update_mobile_activity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.redirectToHome
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.UpdateMobileUpdated
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.UpdateMobileViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileUpdateModel.UpdateModelVehDetails
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel.UpdateMobRespository
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel.UpdateMobViewModel
import com.nic.mparivahan.databinding.ActivityVahanUpdateMobileBinding
import java.util.Calendar

class VahanUpdateMobiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVahanUpdateMobileBinding
    lateinit var viewModel: UpdateMobViewModel
    lateinit var retrofitService: UpdateMobileUpdated
    private lateinit var dialog: ProgressDialog
    var registrationDateEtString: String = ""
    var registrationUptoEtString: String = ""
    lateinit var languageSession: LanguageKeySession

    //lateinit var rc_number: String
    var off_code: String = ""
    var aadhar_name: String = ""
    var aadhar_address: String = ""
    var isFaceless: Boolean = false
    lateinit var vahanService: VahanProService
    lateinit var vahanViewModle: VahanProViewModle
    var updateMobile: UpdateModelVehDetails? = null

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vahan_update_mobile)
        binding = ActivityVahanUpdateMobileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        vahan_update_mobile_activity(this, binding)
        languageSession = LanguageKeySession(this)
        retrofitService = UpdateMobileUpdated.getInstance(this)
        vahanService = VahanProService.getInstance(this)
        vahanViewModle =
            ViewModelProvider(this, VahanProViewFactory(VahanProRespository(vahanService))).get(
                VahanProViewModle::class.java
            )

        dialog = ProgressDialog(this)
        dialog.setCancelable(false)
        dialog.setCanceledOnTouchOutside(false)
        dialog.setMessage(
            languageSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        initUI()
    }

    override fun onBackPressed() {
        super.onBackPressed()
        VContant.redirectToHome(this)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun initUI() {

        /*binding.regNoEt.setText("DL8CZ1357")
        binding.chassisNoEt.setText("TMBBDJNA7CG030872")
        binding.engineNoEt.setText("CLS109919")
        binding.registrationDateEt.setText("04-03-2013")
        binding.registrationUptoEt.setText("03-03-2028")
*/
        registrationDateEtString = binding.registrationDateEt.text.toString()
        registrationUptoEtString = binding.registrationUptoEt.text.toString()

        viewModel =
            ViewModelProvider(
                this,
                UpdateMobileViewFactory(UpdateMobRespository(retrofitService))
            ).get(
                UpdateMobViewModel::class.java
            )

        binding.registrationDateEt.focusable = View.NOT_FOCUSABLE
        binding.registrationUptoEt.focusable = View.NOT_FOCUSABLE
        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
            redirectToHome(this)
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }

        binding.idSubmit.setOnClickListener {
            if (validateData()) {
                dialog.show()
                viewModel.getUserDetails(
                    binding.regNoEt.text.toString().trim(),
                    binding.chassisNoEt.text.toString().trim(),
                    binding.engineNoEt.text.toString().trim(),
                    registrationDateEtString,
                    registrationUptoEtString
                )

            }
        }

        binding.idCancel.setOnClickListener {
            finish()
        }
        viewModel.getUserDetailsErrorModel.observe(this) {
            if (dialog.isShowing) {
                dialog.dismiss()
            }
            // showErrorMsg(getString(R.string.service_unavable_please_try))
            showErrorMsg(this, it)
        }


        binding.registrationUptoEt.setOnClickListener {
            openRegUptoCalender()
        }

        viewModel.getUserDetailsSuccessModel.observe(this) {

            if (it?.apiMessage?.statusCode == 200 && !DashUtils.is_Null(it.data?.ownerDetailEntity!![0].regn_no) && !DashUtils.is_Null(
                    it.data?.ownerDetailEntity!![0].state_cd as String?
                )
            ) {
                if (dialog.isShowing) {
                    dialog.dismiss()
                }

                var chassiNo = binding.chassisNoEt.text.toString()
                // vahanViewModle.getRcDetails(this,it.data?.ownerDetailEntity!![0].regn_no.toString(),it.data?.ownerDetailEntity!![0].state_cd.toString(), VContant.UPDATE_MOBILE_PURPOSE_CODE,chassiNo.substring(chassiNo.length.minus(5),chassiNo.length))
                updateMobile = it
                if (!it.data.ownerDetailEntity.get(0).regn_no.isNullOrEmpty()) {
                    if (updateMobile?.apiMessage?.statusCode == 200) {
                        Log.e("off_code", it.data.ownerDetailEntity[0].off_cd.toString())

                        val intent = Intent(this, VahanValidateUpdateMobileActivity::class.java)
                        intent.putExtra("isAadharEnable", updateMobile!!.data?.renderAdharDtls)
                        intent.putExtra("RC", it.data.ownerDetailEntity[0].regn_no)
                        val gson = Gson()
                        val ownerGson = gson.toJson(it.data.ownerDetailEntity)
                        intent.putExtra("OwnerDetails", ownerGson)
                        intent.putExtra(
                            "chassiNo",
                            chassiNo.substring(chassiNo.length.minus(5), chassiNo.length)
                        )
                        intent.putExtra("off_code", it.data.ownerDetailEntity[0].off_cd)
                        intent.putExtra(
                            VContant.NEXGEN_isFACELESS,
                            updateMobile!!.data?.renderAdharDtls
                        )
                        intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
                        intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
                        if (updateMobile!!.data?.ownerDetailEntity != null) {
                            if (updateMobile!!.data?.ownerDetailEntity!!.isNotEmpty()) {
                                intent.putExtra(
                                    "regNo",
                                    updateMobile?.data?.ownerDetailEntity!![0]?.regn_no
                                )
                                intent.putExtra(
                                    "stateCd",
                                    updateMobile!!.data?.ownerDetailEntity!![0].state_cd
                                )
                                intent.putExtra(
                                    "stateName",
                                    updateMobile!!.data?.ownerDetailEntity!![0].state_name
                                )
                                intent.putExtra(
                                    "ownerName",
                                    updateMobile!!.data?.ownerDetailEntity!![0].owner_name
                                )
                            }
                        }

                        if (updateMobile!!.data?.vtOwnerIdentitificationEntity != null) {
                            if (updateMobile!!.data?.vtOwnerIdentitificationEntity!!.size > 0) {
                                if (updateMobile!!.data?.vtOwnerIdentitificationEntity!![0].mobileNo != null) {
                                    intent.putExtra(
                                        "mobileNo",
                                        updateMobile!!.data?.vtOwnerIdentitificationEntity!![0].mobileNo.toString()
                                    )
                                } else {
                                    intent.putExtra("mobileNo", "")
                                }
                                if (updateMobile!!.data?.vtOwnerIdentitificationEntity!![0].aadharNo != null) {
                                    intent.putExtra(
                                        "aadharNo",
                                        updateMobile!!.data?.vtOwnerIdentitificationEntity!![0].aadharNo
                                    )
                                } else {
                                    intent.putExtra("aadharNo", "")
                                }

                                if (updateMobile!!.data?.vtOwnerIdentitificationEntity!![0].emailId != null) {
                                    intent.putExtra(
                                        "emailId",
                                        updateMobile!!.data?.vtOwnerIdentitificationEntity!![0].emailId
                                    )
                                } else {
                                    intent.putExtra("emailId", "")
                                }
                            }
                        }
                        startActivity(intent)
                    }
                }
            } else {
                if (dialog.isShowing) {
                    dialog.dismiss()
                }
            }
        }
        binding.registrationDateEt.setOnClickListener {
            openRegDateCalender()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun openRegDateCalender() {
        val mcurrentDate = Calendar.getInstance()
        val year = mcurrentDate[Calendar.YEAR]
        val month = mcurrentDate[Calendar.MONTH]
        val day = mcurrentDate[Calendar.DAY_OF_MONTH]
        lateinit var dayStartString: String
        lateinit var dayStartMonth: String

        val mDatePicker = DatePickerDialog(
            this,
            { _, selectedyear, selectedmonth, selectedday ->

                dayStartString = if (selectedday.toString().length < 2) {
                    "0$selectedday"
                } else {
                    selectedday.toString()
                }

                dayStartMonth = if ((selectedmonth + 1).toString().length < 2) {
                    "0" + (selectedmonth + 1).toString()
                } else {
                    (selectedmonth + 1).toString()
                }
                registrationDateEtString = "$selectedyear-$dayStartMonth-$dayStartString"
                binding.registrationDateEt.setText("$dayStartString-$dayStartMonth-$selectedyear")
            },
            year,
            month,
            day
        )
        //mDatePicker.setTitle("Please select date")
        mDatePicker.datePicker.maxDate = System.currentTimeMillis()

        mDatePicker.show()
        mDatePicker.getButton(DatePickerDialog.BUTTON_POSITIVE)
            .setTextColor(ContextCompat.getColor(this, R.color.black))
        mDatePicker.getButton(DatePickerDialog.BUTTON_NEGATIVE)
            .setTextColor(ContextCompat.getColor(this, R.color.red_new))

    }

    @SuppressLint("SetTextI18n")
    private fun openRegUptoCalender() {
        val mcurrentDate = Calendar.getInstance()
        val year = mcurrentDate[Calendar.YEAR]
        val month = mcurrentDate[Calendar.MONTH]
        val day = mcurrentDate[Calendar.DAY_OF_MONTH]
        lateinit var dayStartString: String
        lateinit var dayStartMonth: String
        val mDatePicker = DatePickerDialog(
            this,
            { _, selectedyear, selectedmonth, selectedday ->

                dayStartString = if (selectedday.toString().length < 2) {
                    "0$selectedday"
                } else {
                    selectedday.toString()
                }

                dayStartMonth = if ((selectedmonth + 1).toString().length < 2) {
                    "0" + (selectedmonth + 1).toString()
                } else {
                    (selectedmonth + 1).toString()
                }


                registrationUptoEtString = "$selectedyear-$dayStartMonth-$dayStartString"
                binding.registrationUptoEt.setText(
                    "$dayStartString-$dayStartMonth-$selectedyear"
                )
            },
            year,
            month,
            day
        )
        //mDatePicker.setTitle("Please select date")
        //mDatePicker.datePicker.maxDate = System.currentTimeMillis()
        mDatePicker.show()
        mDatePicker.getButton(DatePickerDialog.BUTTON_POSITIVE)
            .setTextColor(ContextCompat.getColor(this, R.color.black))
        mDatePicker.getButton(DatePickerDialog.BUTTON_NEGATIVE)
            .setTextColor(ContextCompat.getColor(this, R.color.red_new))

    }

    private fun validateData(): Boolean {
        when {
            binding.regNoEt.text?.isEmpty() == true -> {
                binding.regNoEt.error = languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_REG,
                    this.getString(R.string.please_enter_reg_no)
                )
                binding.regNoEt.requestFocus()
                return false
            }

            binding.regNoEt.text.toString().length < 4 == true -> {
                binding.regNoEt.error = languageSession.getPrefsData(
                    LanguageConstants.label_challan_rc_validation,
                    "Please enter vehicle number.Minimum 4 & maximum 10 character with no special character"
                )
                binding.regNoEt.requestFocus()
                return false
            }

            binding.chassisNoEt.text?.isEmpty() == true -> {
                binding.chassisNoEt.error = languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_CHASSI,
                    this.getString(R.string.please_enter_chassis_no)
                )
                binding.chassisNoEt.requestFocus()
                return false
            }

            binding.chassisNoEt.text.toString().length < 5 -> {
                binding.chassisNoEt.error = languageSession.getPrefsData(
                    LanguageConstants.INVALID_CHASSI,
                    this.getString(R.string.invalid_chassis_no)
                )
                binding.chassisNoEt.requestFocus()
                return false
            }

            binding.engineNoEt.text?.isEmpty() == true -> {
                binding.engineNoEt.error = languageSession.getPrefsData(
                    LanguageConstants.label_challan_enter_engine_no,
                    this.getString(R.string.invalid_chassis_no)
                )
                binding.engineNoEt.requestFocus()
                return false
            }

            binding.engineNoEt.text.toString().length < 5 -> {
                binding.engineNoEt.error = languageSession.getPrefsData(
                    LanguageConstants.INVALID_ENGINE,
                    this.getString(R.string.invalid_engine_no)
                )
                binding.engineNoEt.requestFocus()
                return false
            }

            binding.registrationDateEt.text?.isEmpty() == true -> {
                binding.registrationDateEt.error = languageSession.getPrefsData(
                    LanguageConstants.REG_DATE,
                    this.getString(R.string.please_enter_reg_date)
                )
                binding.registrationDateEt.requestFocus()
                return false
            }

            binding.registrationUptoEt.text?.isEmpty() == true -> {
                binding.registrationUptoEt.error = languageSession.getPrefsData(
                    LanguageConstants.REG_UPTO,
                    this.getString(R.string.please_enter_reg_upto)
                )
                binding.registrationUptoEt.requestFocus()
                return false
            }

            else -> return true
        }
    }

    @SuppressLint("SetTextI18n")
    private fun showErrorMsg(context: Context, it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        var languageSession = LanguageKeySession(context)

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        cancle.visibility = View.GONE
        ok_button.text = languageSession.getPrefsData(LanguageConstants.BTN_OK, "ok")
        tv_title.text =
            languageSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")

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

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }
}
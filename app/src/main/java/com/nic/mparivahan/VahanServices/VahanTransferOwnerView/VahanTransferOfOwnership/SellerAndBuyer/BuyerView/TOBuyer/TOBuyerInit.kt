package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.text.InputType
import android.text.method.DigitsKeyListener
import android.util.Log
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.TextView
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanEkyc.AadharModle.DoAadhaarResponse
import com.nic.mparivahan.VahanServices.SingletonInstance.InstanceObj
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.TO_BUYER_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.TRANFER_OF_OWNERSHIP_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.OwnerDetailPuccPermit
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.AadhaarVerification.ToAadharVerification
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer.TOBuyerApplication.TOBuyerModel.TOFetchApplicationDetails
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer.TOBuyerSelectionScreen
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer.VahanOVForBuyer
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerApplicationRepo.TOBuyerApplicationRepo
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerApplicationService.TOBuyerApplicationService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerApplicationService.TOBuyerFactoryService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerApplicationViewModel.TOBuyerApplicationViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityTobuyerApplicationBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import java.util.regex.Pattern

class TOBuyerInit : AppCompatActivity() {
    private lateinit var binding: ActivityTobuyerApplicationBinding
    private lateinit var viewModel: TOBuyerApplicationViewModel
    private lateinit var retrofitService: TOBuyerApplicationService
    lateinit var pDialog: ProgressDialog

    private val digit = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890"
    private var tabSelected = "ApplicationNo"
    lateinit var languageSession: LanguageKeySession

    lateinit var vahanViewModle: VahanProViewModle
    lateinit var vahanService: VahanProService
    lateinit var nrvDetails: NrvDetails
    lateinit var langSession: LanguageKeySession
    var rc_number: String = ""
    var mobile_number: String = "NA"
    var off_code: String? = "0"
    var serviceSelectionHashMap: HashMap<String, String> = HashMap()
    var application_no: String = " "
    var authmode = "M"
    var ToBuyerObject: TOFetchApplicationDetails? = null
    var vehicle_number = ""
    var stateCd = ""
    var chassiLastDig = ""
    var isFaceless: Boolean = false
    var aadhar_name: String = "NA"
    var aadhar_address: String = "NA"
    var getAddharrdetails: DoAadhaarResponse? = null
    lateinit var session1: VahanSession

    val messageLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult())
        {
            if (it.resultCode == Activity.RESULT_OK) {
                /*vahanViewModle.getRcDetails(
                    this,
                    vehicle_number.toString(),
                    stateCd.toString(),
                    TRANFER_OF_OWNERSHIP_PURPOSE_CODE,
                    chassiLastDig
                )*/
                vahanViewModle.getRcDetails(
                    this,
                    vehicle_number.toString(),
                    stateCd.toString(),
                    TO_BUYER_PURPOSE_CODE,
                    chassiLastDig
                )
            }
        }


    val launcherAadhaar = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    )
    { result: ActivityResult ->
        if (result.resultCode == RESULT_OK) {
            pDialog.show()
            val data = result.data
            authmode = data!!.getStringExtra(VContant.AUTHMODE).toString()
            isFaceless = data.getBooleanExtra(VContant.NEXGEN_isFACELESS, true)
            aadhar_name = data.getStringExtra(VContant.NEXGEN_addahar_name).toString()
            aadhar_address = data.getStringExtra(VContant.NEXGEN_addahar_address).toString()
            getAddharrdetails = data.getSerializableExtra("AadhaarDetails") as DoAadhaarResponse?
            Log.e("AadharToBuyerL", getAddharrdetails.toString())
            /*vahanViewModle.getRcDetails(
                this,
                vehicle_number.toString(),
                stateCd.toString(),
                TRANFER_OF_OWNERSHIP_PURPOSE_CODE,
                chassiLastDig
            )*/
            vahanViewModle.getRcDetails(
                this,
                vehicle_number.toString(),
                stateCd.toString(),
                TO_BUYER_PURPOSE_CODE,
                chassiLastDig
            )
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //  setContentView(R.layout.activity_tobuyer_application)
        binding = ActivityTobuyerApplicationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        languageSession = LanguageKeySession(this)
        retrofitService = TOBuyerApplicationService.getInstance(this)
        vahanService = VahanProService.getInstance(this)
        vahanViewModle =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(vahanService))
            )[VahanProViewModle::class.java]
        session1 = VahanSession(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            languageSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        binding.applicationStatusHeader.vahanServiceLable.text = languageSession.getPrefsData(
            LanguageConstants.toBuyerHeader,
            "Transfer of Ownership" + "(Buyer)"
        ).toString()
        langSession = LanguageKeySession(this)

        serviceSelectionHashMap[VContant.TRANFER_OF_OWNERSHIP] = VContant.TRANFER_OF_OWNERSHIP_CODE
        initUI()
        viewModel.getApplicantDetailSuccess.observe(this) {

            if (it.apiMessage?.statusCode == 200) {
                ToBuyerObject = it
                val session = UserSessionManager(this)
                application_no = it.data?.applNo.toString()
                off_code = it.data?.officeCode.toString()
                val chassisNo = it.data?.chassisNo.toString()
                chassiLastDig = chassisNo.substring(chassisNo.length.minus(5), chassisNo.length)

                if (DashUtils.is_Null(it.data?.transferOwnershipDto?.mobileNo.toString())) {
                    mobile_number = session.getMobileNo()
                } else {
                    mobile_number = it.data?.transferOwnershipDto?.mobileNo.toString()
                }
                rc_number = it.data?.regnNo.toString()
                authmode = it.data?.transferOwnershipDto?.authMode.toString()
                vehicle_number = it.data?.regnNo.toString()
                stateCd = it.data?.stateCode.toString()
                /// vahanViewModle.getRcDetails(this, vehicle_number.toString(),stateCd.toString(), VContant.TRANFER_OF_OWNERSHIP,chassiLastDig)
                vahanViewModle.getcheckStateCost(this, stateCd.toString())
                redirectOtherActivity(authmode)
            } else {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                showErrorMsg(this, it.apiMessage?.developerMessage.toString())
            }
        }

        viewModel.getApplicatntDetailError.observe(this)
        {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            if (it.equals("Error", ignoreCase = true)) {

            } else {
                showErrorMsg(this, it)
            }
        }

        vahanViewModle.rclist1.observe(this) {
            try {
                if (!it.regn_no.isNullOrEmpty()) {
                    pDialog.dismiss()
                    Log.e("AadharDByu", getAddharrdetails.toString())
                    val ownerdetails: OwnerDetailPuccPermit = it
                    val ownerdetailsCopy = ownerdetails.copy(chasi_no = chassiLastDig)
                    nrvDetails = VContant.OwnerConvertRcDetails(ownerdetailsCopy)
                    val intent = Intent(this, TOBuyerSelectionScreen::class.java)
                    intent.putExtra("RC", nrvDetails.rc_regn_no)
                    intent.putExtra("applNo", application_no)
                    intent.putExtra("Buyerdetails", ToBuyerObject)
                    intent.putExtra("RcDetails", nrvDetails)
                    intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                    intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                    if (authmode.equals("A")) {
                        intent.putExtra(VContant.NEXGEN_isFACELESS, true)
                        intent.putExtra("AadhaarDetails", getAddharrdetails)
                    } else {
                        intent.putExtra(VContant.NEXGEN_isFACELESS, false)
                    }
                    startActivity(intent)
                    finish()
                } else {
                    pDialog.dismiss()
                    ValidationDiloge(this, "No details found")
                }
            } catch (e: Exception) {
                pDialog.dismiss()
                e.printStackTrace()
            }
        }


        vahanViewModle.rcListError1.observe(this) {
            pDialog.dismiss()
        }

        vahanViewModle.getstateCostLiveData.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            val slot_code = it.book_app.split(",")
            if (slot_code.contains(VContant.TRANFER_OF_OWNERSHIP)) {
                val vahanSession = VahanSession(this)
                vahanSession.saveAppoinment(true)
            }
        }

        vahanViewModle.getstateCostLiveDataError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
        }

    }


    private fun initUI() {
        viewModel = ViewModelProvider(
            this,
            TOBuyerFactoryService(TOBuyerApplicationRepo(retrofitService))
        )[TOBuyerApplicationViewModel::class.java]


        binding.applicationStatusHeader.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.applicationStatusHeader.mvvmBack.setOnClickListener { finish() }
        binding.idSubmit.setOnClickListener {
            if (validateData()) {
                if (tabSelected == "ApplicationNo") {
                    callApplStatusApi(binding.txtApplicationNo.text.toString(), false)
                } else {
                    callApplStatusApi(binding.txtApplicationNo.text.toString(), true)
                }
            }

        }
        binding.idCancel.setOnClickListener { finish() }

        binding.txtRegNo.keyListener = DigitsKeyListener.getInstance(digit)
        binding.txtRegNo.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)

        binding.txtChassisNo.keyListener = DigitsKeyListener.getInstance(digit)
        binding.txtChassisNo.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)

        binding.txtApplicationNo.keyListener = DigitsKeyListener.getInstance(digit)
        binding.txtApplicationNo.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)

        binding.applicationNoRb.setOnClickListener {
            if (!binding.applicationNoRb.isSelected) {
                binding.applicationNoRb.isChecked = true
                binding.applicationNoRb.isSelected = true
                binding.applicationNoLl.setBackgroundResource(R.drawable.corner_circle_14_selected)
                binding.vehicleNoRb.isChecked = false
                binding.vehicleNoRb.isSelected = false
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)

                binding.txtApplicationNo.visibility = View.VISIBLE
                binding.applNoTv.visibility = View.VISIBLE
                binding.rcNoTv.visibility = View.GONE
                binding.txtRegNo.visibility = View.GONE
                binding.chassisTv.visibility = View.GONE
                binding.txtChassisNo.visibility = View.GONE
                tabSelected = "ApplicationNo"

            } else {
                binding.applicationNoRb.isChecked = false
                binding.applicationNoRb.isSelected = false
                binding.applicationNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)

            }
        }

        binding.vehicleNoRb.setOnClickListener {
            if (!binding.vehicleNoRb.isSelected) {
                binding.applicationNoRb.isChecked = false
                binding.applicationNoRb.isSelected = false
                binding.applicationNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.vehicleNoRb.isChecked = true
                binding.vehicleNoRb.isSelected = true
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_14_selected)
                binding.txtApplicationNo.visibility = View.GONE
                binding.applNoTv.visibility = View.GONE
                binding.rcNoTv.visibility = View.VISIBLE
                binding.txtRegNo.visibility = View.VISIBLE
                binding.chassisTv.visibility = View.VISIBLE
                binding.txtChassisNo.visibility = View.VISIBLE
                tabSelected = "Vehicle"

            } else {
                binding.vehicleNoRb.isChecked = false
                binding.vehicleNoRb.isSelected = false
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)

            }
        }
    }

    @SuppressLint("ObsoleteSdkInt")
    private fun validateData(): Boolean {

        var enterApplNo: String = binding.txtApplicationNo.text.toString()
        if (Utility.isNotNullEmpty(enterApplNo)) {
            enterApplNo = enterApplNo.substring(0, 2)
        }
        //stateCdFromApplNo = enterApplNo

        return when {
            binding.txtApplicationNo.isVisible && binding.txtApplicationNo.text!!.isEmpty() -> {
                binding.txtApplicationNo.error = languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_APPLICATION, this.getString(
                        R.string.please_enter_valid_app_no
                    )
                )
                binding.txtApplicationNo.requestFocus()
                false
            }

            binding.txtApplicationNo.isVisible && binding.txtApplicationNo.text!!.isNotEmpty() -> {
                val checkChar: Boolean = when {
                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.N -> {
                        enterApplNo.chars().allMatch(Character::isLetter)
                    }

                    Pattern.matches("[a-zA-Z]+", enterApplNo) -> {
                        true
                    }

                    else -> {
                        false
                    }
                }

                if (!checkChar) {
                    binding.txtApplicationNo.error = "Invalid Application No."
                    binding.txtApplicationNo.requestFocus()
                    false
                } else {
                    true
                }

            }

            binding.txtRegNo.isVisible && binding.txtRegNo.text!!.isEmpty() -> {
                binding.txtRegNo.error = languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_REG, this.getString(
                        R.string.please_enter_reg_no
                    )
                )
                binding.txtRegNo.requestFocus()
                false
            }

            binding.txtRegNo.text.toString().length < 4 -> {
                binding.txtRegNo.error = languageSession.getPrefsData(
                    LanguageConstants.label_challan_invalid_vehicle_no, this.getString(
                        R.string.invalid_rc_no
                    )
                )
                binding.txtRegNo.requestFocus()
                false
            }

            binding.txtChassisNo.isVisible && binding.txtChassisNo.text!!.isEmpty() -> {
                binding.txtChassisNo.error = languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_CHASSI, this.getString(
                        R.string.please_enter_chassis_no
                    )
                )
                binding.txtChassisNo.requestFocus()
                false
            }

            binding.txtChassisNo.text.toString().length < 5 -> {
                binding.txtChassisNo.error = languageSession.getPrefsData(
                    LanguageConstants.INVALID_CHASSI, this.getString(
                        R.string.invalid_chassis_no
                    )
                )
                binding.txtChassisNo.requestFocus()
                false
            }

            else -> true
        }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    @SuppressLint("SetTextI18n")
    private fun showErrorMsg(context: Context, it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val languageSession = LanguageKeySession(context)
        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)
        val tv_title: TextView = d.findViewById(R.id.tv_title)

        cancle.visibility = View.GONE
        ok_button.text =
            languageSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_text))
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

    private fun callApplStatusApi(applNo: String, isRC: Boolean) {
        if (isRC) {
            pDialog.show()
            viewModel.getAppDetails(
                applNo,
                true,
                binding.txtRegNo.text.toString(),
                binding.txtChassisNo.text.toString()
            )
        } else {
            pDialog.show()
            viewModel.getAppDetails(applNo, false, "", "")
        }
    }

    fun ValidationDiloge(context: Context, title: String) {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.mvvm_number_dialog)
        val body: TextView = dialog.findViewById(R.id.txt_dialog)
        body.text = title
        val yesBtn: TextView = dialog.findViewById(R.id.ok)

        val langSession = LanguageKeySession(context)
        yesBtn.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))

        yesBtn.setOnClickListener {
            dialog.dismiss()
        }
        dialog.show()

    }

    //Changes as per manish sir on 10-Sept-25
    private fun redirectOtherActivity(authModeFromApi: String) {
        try {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            if (authModeFromApi.equals("A", true)) {
                val intent = Intent(this, ToAadharVerification::class.java)
                val genrateData = InstanceObj.getGenDataObj(
                    rc_number, serviceSelectionHashMap, off_code!!, stateCd, chassiLastDig,
                    VContant.MAINSCREEN,
                    TRANFER_OF_OWNERSHIP_PURPOSE_CODE
                )
                intent.putExtra(VContant.AAHARAUTH, genrateData)
                intent.putExtra(VContant.APP_NO, application_no)
                launcherAadhaar.launch(intent)
            } else {
                val intent = Intent(this, VahanOVForBuyer::class.java)
                val genrateData = InstanceObj.getGenDataObjTo(
                    rc_number, off_code!!, stateCd, chassiLastDig,
                    VContant.MAINSCREEN,
                    TRANFER_OF_OWNERSHIP_PURPOSE_CODE, mobile_number
                )
                intent.putExtra(VContant.MOBAUTH, genrateData)
                messageLauncher.launch(intent)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
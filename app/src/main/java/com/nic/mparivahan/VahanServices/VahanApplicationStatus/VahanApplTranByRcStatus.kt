package com.nic.mparivahan.VahanServices.VahanApplicationStatus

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
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.ApplicationStatusModel.Applnolist
import com.nic.mparivahan.VahanServices.SlotAppointmentBookingActivity
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.RequireDataForBePaymet
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository
import com.nic.mparivahan.VahanServices.VahanService.ApplicationServiceOtp
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanService.VahanServiceConnection
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanDmsAPI
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewM
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewMFactory
import com.nic.mparivahan.databinding.LayoutAplicationTransactionStatusBinding


class VahanApplTranByRcStatus : AppCompatActivity() {
    private val mContext: Context = this
    private lateinit var binding: LayoutAplicationTransactionStatusBinding

    private var applNo: String = ""
    private var ownerName: String = ""
    private var stateCd: String = ""
    private var registratioNo: String = ""
    lateinit var nrvDetails: NrvDetails
    var p_code: String = "0"
    private lateinit var otpRetrofitService: ApplicationServiceOtp
    private var stateList: HashMap<String, String> = HashMap()
    var facelesstransaction: Boolean = false
    var appointmentpending: Boolean = false
    lateinit var pDialog: ProgressDialog
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var reqBeforPayment: RequireDataForBePaymet
    var pur_code: String = "0"
    lateinit var viewModel1: VahanViewM
    lateinit var retrofitService1: VahanServiceConnection
    var isdocuploadpending: Boolean = false
    var isrtorejection: Boolean = false

    lateinit var slotService: VahanProService
    lateinit var slotViewModel: VahanProViewModle
    lateinit var current_status: String
    lateinit var status: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_aplication_transaction_status)
        binding = LayoutAplicationTransactionStatusBinding.inflate(layoutInflater)
        slotService = VahanProService.getInstance(this)
        otpRetrofitService = ApplicationServiceOtp.getInstance(this)
        slotViewModel =
            ViewModelProvider(this, VahanProViewFactory(VahanProRespository(slotService)))[VahanProViewModle::class.java]

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        retrofitService = VahanProService.getInstance(this)
        retrofitService1 = VahanServiceConnection.getInstance(this)
        viewModel1 =
            ViewModelProvider(this, VahanViewMFactory(VahanRepository(retrofitService1)))[VahanViewM::class.java]
        viewModel =
            ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService)))[VahanProViewModle::class.java]
        setContentView(binding.root)

        if (intent != null) {
            try {
                val appNoList: Applnolist = intent.getSerializableExtra("list") as Applnolist
                if (!DashUtils.is_Null(appNoList.appl_no)) {
                    applNo = appNoList.appl_no
                    registratioNo = appNoList.regno
                    stateCd = registratioNo.substring(0, 2)
                    p_code = appNoList.purCd.toString()
                    pur_code = appNoList.purCd.toString()

                    binding.applicantNameTv.text = "--"
                    binding.applNoTv.text = applNo
                    binding.applDateTv.text = appNoList.appl_dt
                    binding.registrationNoValue.text = appNoList.regno
                    binding.RTO.text = appNoList.offName
                    facelesstransaction = appNoList.facelesstransaction
                    isdocuploadpending = appNoList.isdocuploadpending
                    isrtorejection = appNoList.isrtorejection
                    current_status = appNoList.statusDesc
                    appointmentpending = appNoList.appointmentpending
                    binding.appStatus.text = current_status
                    binding.appliedService.text = appNoList.purCdDescr
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
        createStateList()

        initUI()


        binding.idStatusDocumentDownload.setOnClickListener {
            binding.idStatusDocumentDownload.visibility = View.GONE
            val d = Dialog(mContext, android.R.style.Theme_Black_NoTitleBar_Fullscreen)
            d.setContentView(R.layout.layout_download_documents)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            val img_dialog_cancel: ImageView = d.findViewById(R.id.id_statusDocumentCancel)
            img_dialog_cancel.setOnClickListener {
                d.dismiss()
                binding.idStatusDocumentDownload.visibility = View.VISIBLE
            }
            d.show()
        }

        binding.uploadButton.setOnClickListener {
            pDialog.show()
            viewModel.getBeforePayment(this, applNo)

        }

        binding.slotButton.setOnClickListener {

            try {
                if (!isdocuploadpending) {
                    pDialog.show()
                    checkPaymentStatus(applNo)
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getBeforeLiveData.observe(this) {
            pDialog.dismiss()
            if (it != null) {
                reqBeforPayment = it
                if (pur_code.contains(".0")) {
                    p_code = pur_code.substring(0, pur_code.length - 2).trim()
                } else {
                    p_code = pur_code.trim()
                }
                viewModel1.getRcDetails(this, it.regn_no, it.state_cd, p_code, "")
            }

        }

        viewModel.getBeforeLiveDataError.observe(this) {
            pDialog.dismiss()

        }

        viewModel1.rclist.observe(this) {
            try {
                if (!it.regn_no.isNullOrEmpty()) {

                    val perma_address = it.p_add1 + ", " + it.p_add2 + "," + it.p_add3
                    val curre_add = it.c_add1 + ", " + it.c_add2 + "," + it.c_add3

                    nrvDetails = NrvDetails(
                        it.fit_upto,
                        "",
                        "",
                        "",
                        "",
                        "",
                        "",
                        "",
                        "",
                        "",
                        "",
                        "",
                        "",
                        "",
                        "",
                        "",
                        it.norms_descr,
                        it.fuel_descr,
                        it.regn_dt,
                        it.model_name,
                        it.maker_name,
                        it.vch_catg_desc.toString(),
                        it.vh_class_desc,
                        it.f_name,
                        it.owner_name,
                        it.c_state,
                        it.chasi_no,
                        it.eng_no,
                        it.mobile_no.toString(),
                        it.off_cd.toString(),
                        it.owner_sr.toString(),
                        perma_address,
                        curre_add,
                        it.regn_no,
                        it.state_cd,
                        it.vch_catg,
                        it.vh_class.toString(),
                        it.vehType,
                        it.vehTypeAsInt,
                        it.seat_cap?.toInt(),
                        0,
                        "0",
                        "0",
                        "",
                        null,
                        it.off_name
                    )


                    val intent = Intent(this, VahanDmsAPI::class.java)
                    intent.putExtra("state_code", it.state_cd)
                    intent.putExtra("App_no", applNo)
                    intent.putExtra("rc_number", registratioNo)
                    intent.putExtra("purpose_code", p_code)

                    val paymentRequest: BeforePaymentRequest = BeforePaymentRequest(
                        null,
                        null,
                        "",
                        applNo,
                        null,
                        0,
                        null,
                        " ",
                        " ",
                        null,
                        null,
                        0,
                        " ",
                        0,
                        "",
                        "",
                        null,
                        it.off_cd.toString(),
                        " ",
                        " ",
                        " ",
                        p_code,
                        reqBeforPayment.rcpt_dt,
                        reqBeforPayment.return_rcpt_no,
                        reqBeforPayment.rcpt_amt.toDouble(),
                        0,
                        it.regn_no,
                        reqBeforPayment.state_cd,
                        "",
                        "",
                        "",
                        nrvDetails.rc_vh_class_cd?.toInt(),
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null, null
                    )
                    intent.putExtra("off_code", it.off_cd)
                    intent.putExtra(VContant.FINAL_SUBMIT, paymentRequest)
                    intent.putExtra(VContant.NEXGEN_isFACELESS, facelesstransaction)
                    intent.putExtra("RC", registratioNo)
                    intent.putExtra("RcDetails", nrvDetails)
                    intent.putExtra("vahlogReptDate", reqBeforPayment.rcpt_dt)
                    intent.putExtra("vahlogFeeAmt", reqBeforPayment.rcpt_amt)
                    intent.putExtra("vahlogReptNo", reqBeforPayment.return_rcpt_no)
                    intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
                    intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
                    startActivity(intent)
                    finish()

                } else {
                    pDialog.dismiss()
                }

            } catch (e: java.lang.Exception) {
                pDialog.dismiss()
                e.printStackTrace()
            }

        }

        viewModel1.rcListError.observe(this) {

            pDialog.dismiss()
            validate(this, getString(R.string.service_unavable_please_try))
        }


        //SLOT BOOKING -->
        slotViewModel.slotUserDataResponseData.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

                val intent = Intent(this, SlotAppointmentBookingActivity::class.java)
                intent.putExtra("appl_no", it.appl_no)
                intent.putExtra("stateCd", it.state_cd)
                intent.putExtra("purCd", p_code)
                intent.putExtra("offCd", it.off_cd)
                intent.putExtra("rcNo", it.regn_no)
                intent.putExtra("vehicleClass", it.owner_dobj.vh_class)
                intent.putExtra("vehicleCat", it.owner_dobj.vch_catg)
                intent.putExtra("ownerName", it.owner_dobj.owner_name)
                intent.putExtra("vehicleClassDes", it.owner_dobj.vh_class_desc)
                intent.putStringArrayListExtra("availableDates", it.availableDates)
                intent.putStringArrayListExtra("alreadyBookedDates", it.alreadyBookedDates)
                intent.putStringArrayListExtra("holidayDeclareDates", it.holidayDeclareDates)
                intent.putExtra("RC", registratioNo)
                intent.putExtra("RcDetails", nrvDetails)
                intent.putExtra(VContant.NEXGEN_isFACELESS, false)
                intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
                intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
                startActivity(intent)
                finish()

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        slotViewModel.slotUserDataErrorData.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

                if (it.equals("Internet Issue", true)) {
                    Toast.makeText(
                        this,
                        getString(R.string.no_internet),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    if (it.isNullOrBlank()) {
                        popUpErrorSlotMsg(getString(R.string.service_unavable_please_try))

                    } else {
                        popUpErrorSlotMsg(it)

                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

    }

    @SuppressLint("SetTextI18n", "UseCompatLoadingForDrawables")
    private fun initUI() {
        binding.applicantLl.visibility = View.GONE
        binding.applicationStatusHeader.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.applicationStatusHeader.nexGenHolder.setOnClickListener { openHomeActivity() }

        try {


            status = current_status
            if (current_status.contains("PENDING IN DRAFT")) {
                binding.feeLayout.visibility = View.GONE
                binding.uploadLayout.visibility = View.GONE
                binding.slotLayout.visibility = View.GONE
                //   Log.e("Pending","jbbkssk")

            } else {
                //       Log.e("Pending3","jbbkssk")

                if (status.contains("DOCUMENT UPLOAD PENDING AT ONLINE SERVICE") && isdocuploadpending == true) {
                    Log.e("Pending311", "jbbkssk")

                    binding.feeLayout.visibility = View.VISIBLE
                    binding.uploadLayout.visibility = View.VISIBLE
                    binding.uploadTxt.visibility = View.VISIBLE
                    binding.uploadButton.visibility = View.VISIBLE
                    binding.slotLayout.visibility = View.VISIBLE

                    if (facelesstransaction) {
                        binding.slotLayout.visibility = View.GONE
                    } else {
                        binding.slotLayout.visibility = View.VISIBLE
                    }

                } else if (isdocuploadpending == false) {
                    binding.feeLayout.visibility = View.VISIBLE
                    binding.uploadLayout.visibility = View.VISIBLE
                    binding.uploadTxt.visibility = View.VISIBLE
                    binding.uploadButton.visibility = View.VISIBLE
                    binding.slotLayout.visibility = View.VISIBLE
                    binding.uploadTxt.text = "Completed"
                    binding.uploadTxt.setTextColor(getColor(R.color.green500))
                    binding.circleImageTwo.setBackgroundDrawable(getDrawable(R.drawable.circle_blue))
                    binding.circleImageTwo.setTextColor(getColor(R.color.white))
                    binding.uploadSuccuss.visibility = View.VISIBLE
                    binding.uploadButton.visibility = View.GONE

                    if (facelesstransaction) {
                        binding.slotLayout.visibility = View.GONE
                    } else {
                        binding.slotLayout.visibility = View.VISIBLE
                    }

                }

                if (isrtorejection) {
                    binding.uploadLayout.visibility = View.VISIBLE
                    binding.uploadButton.visibility = View.GONE
                    binding.uploadTxt.text = "Rejected"
                    binding.uploadButton.text = "Reupload"
                }

                if (facelesstransaction == false && appointmentpending == false) {
                    Log.e("Pending4", "jbbkssk")
                    binding.slotLayout.visibility = View.VISIBLE
                    binding.slotText.text = "Completed"
                    binding.slotText.setTextColor(getColor(R.color.green500))
                    binding.circleImageThree.setBackgroundDrawable(getDrawable(R.drawable.circle_blue))
                    binding.circleImageThree.setTextColor(getColor(R.color.white))
                    binding.slotButton.visibility = View.GONE
                    binding.slotSuccuss.visibility = View.VISIBLE

                } else if (facelesstransaction == false && appointmentpending == true) {
                    binding.slotLayout.visibility = View.VISIBLE
                    binding.slotText.text = "Pending"
                    binding.slotButton.visibility = View.VISIBLE
                    binding.slotSuccuss.visibility = View.GONE
                    binding.circleImageThree.setBackgroundDrawable(getDrawable(R.drawable.circle_white_gray))
                    binding.circleImageThree.setTextColor(getColor(R.color.white_grey))
                }

            }

        } catch (e: Exception) {
            e.printStackTrace()
        }



        if (applNo.isNotEmpty()) {
            binding.applNoTv.text = applNo
        }

        if (ownerName.isNotEmpty()) {
            binding.applicantNameTv.text = ownerName
        }

        if (stateCd.isNotEmpty()) {
            val itr = stateList.keys.iterator()
            while (itr.hasNext()) {
                val key = itr.next()
                val value = stateList[key]

                if (key == stateCd) {
                    binding.stateNameTv.text = value
                    return
                } else {
                    binding.stateNameTv.text = stateCd
                }
            }

        }

    }


    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    override fun onBackPressed() {
        VUtility.exitAppPopUp(this, "Are you sure you want to leave?")

    }

    private fun createStateList() {
        stateList["AN"] = "Andaman and Nicobar Islands"
        stateList["AP"] = "Andhra Pradesh"
        stateList["AR"] = "Arunachal Pradesh"
        stateList["AS"] = "Assam"
        stateList["BR"] = "Bihar"
        stateList["CG"] = "Chhattisgarh"
        stateList["CH"] = "Chandigarh"
        stateList["DH"] = "Dadra and Nagar Haveli"
        stateList["DD"] = "Daman and Diu"
        stateList["DL"] = "Delhi"
        stateList["GA"] = "Goa"
        stateList["GJ"] = "Gujarat"
        stateList["HR"] = "Haryana"
        stateList["HP"] = "Himachal Pradesh"
        stateList["JK"] = "Jammu and Kashmir"
        stateList["JH"] = "Jharkhand"
        stateList["KA"] = "Karnataka"
        stateList["KL"] = "Kerala"
        stateList["LD"] = "Lakshadweep"
        stateList["MP"] = "Madhya Pradesh"
        stateList["MH"] = "Maharashtra"
        stateList["MN"] = "Manipur"
        stateList["ML"] = "Meghalaya"
        stateList["MZ"] = "Mizoram"
        stateList["NL"] = "Nagaland"
        stateList["OR"] = "Odisha"
        stateList["PY"] = "Puducherry"
        stateList["PB"] = "Punjab"
        stateList["RJ"] = "Rajasthan"
        stateList["SK"] = "Sikkim"
        stateList["TN"] = "Tamil Nadu"
        stateList["TS"] = "Telangana"
        stateList["TR"] = "Tripura"
        stateList["UK"] = "Uttarakhand"
        stateList["UP"] = "Uttar Pradesh"
        stateList["WB"] = "West Bengal"
    }


    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            // finish()


        }
        d.show()
    }

    private fun checkPaymentStatus(appl_no: String) {
        try {
            slotViewModel.checkSlotEligility(this, appl_no)

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


    @SuppressLint("SetTextI18n")
    private fun popUpErrorSlotMsg(it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)
        cancle.visibility = View.GONE
        ok_button.text = "Ok"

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


}
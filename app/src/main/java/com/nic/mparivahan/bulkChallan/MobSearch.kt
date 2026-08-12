package com.nic.mparivahan.bulkChallan

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.bulkChallan.models.Data
import com.nic.mparivahan.bulkChallan.wrap.BulkModel
import com.nic.mparivahan.bulkChallan.wrap.bulkSecurity
import com.nic.mparivahan.bulkChallan.wrap.bulkinterface
import com.nic.mparivahan.bulkChallan.wrap.bulkrepo
import com.nic.mparivahan.databinding.ActivityMobSearchBinding

class MobSearch : AppCompatActivity() {

    private lateinit var binding: ActivityMobSearchBinding
    private lateinit var mContext: Context
    private lateinit var mbulkinterface: bulkinterface
    private lateinit var mbulkModel: BulkModel
    lateinit var pDialog: ProgressDialog
    var MobileNo = ""
    var regNo = ""
    private var mData = ArrayList<Data>()

    //private lateinit var mAdapter: MobSearchAdap
    lateinit var sessionManager: UserSessionManager
    lateinit var pr_pwm: ProgressBar
    lateinit var langSession: LanguageKeySession
    lateinit var validateDialog: Dialog

    private var currentPage = 0
    private val pageSize = 10
    private var isLoading = false
    private var isLastPage = false
    private var mAdapter: MobSearchAdap? = null

    @SuppressLint("SuspiciousIndentation")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMobSearchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@MobSearch

        LanguageChange.mobSearch(this, binding)

        langSession = LanguageKeySession(mContext)

        binding.headerAccDash.serviceLabel.text = langSession.getPrefsData(
            LanguageConstants.validate_Mobile,
            getString(R.string.validate_Mobile)
        )

        binding.headerAccDash.mvvmBack.setOnClickListener {
            finish()
        }

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")

        MobileNo = intent.getStringExtra("MobSearch") as String
        binding.evTmsId.setText(MobileNo)

        sessionManager = UserSessionManager(mContext)
        mbulkinterface = bulkinterface.mInterface(this)
        mbulkModel = ViewModelProvider(
            this, bulkSecurity(bulkrepo(mbulkinterface))
        )[BulkModel::class.java]

        val layoutManager = LinearLayoutManager(this)
        binding.searchRecycler.layoutManager = layoutManager

        binding.searchRecycler.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)

                if (dy > 0) {
                    val visibleItemCount = layoutManager.childCount
                    val totalItemCount = layoutManager.itemCount
                    val firstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition()

                    if (!isLoading && !isLastPage) {
                        if ((visibleItemCount + firstVisibleItemPosition) >= totalItemCount && firstVisibleItemPosition >= 0) {
                            currentPage++
                            fetchNextPageData(currentPage)
                        }
                    }
                }
            }
        })




        mbulkModel.mVehicleValidity.observe(this) {
            pDialog.dismiss()
            isLoading = false

            try {
                if (it.apiMessage.statusCode == 200) {
                    val incomingData = it.data.content

                    // ---- TOTAL ELEMENTS ----
                    val totalElements = it.data.totalElements
                        ?: 0 // Agar aapke response object me 'totalElements' ka field hai

                    if (incomingData.isEmpty()) {
                        isLastPage = true
                        if (currentPage == 1) {
                            binding.searchRecycler.visibility = View.GONE
                            binding.mobileLayout.visibility = View.VISIBLE
                        }
                        return@observe
                    }

                    // PAGINATION LOGIC: Pehle page ke liye naya adapter, baaki ke liye addData
                    if (currentPage == 1) {
                        mAdapter =
                            MobSearchAdap(mList = ArrayList(incomingData), mContext = mContext)
                        binding.searchRecycler.adapter = mAdapter

                        binding.searchRecycler.visibility = View.VISIBLE
                        binding.mobileLayout.visibility = View.GONE
                    } else {
                        mAdapter?.addData(incomingData)
                    }

                    // ---- CHECK IF LAST PAGE REACHED ----
                    // Agar RecyclerView ke total items 'totalElements' ke barabar ya zyaada ho gaye hain, toh aage API hit nahi hogi
                    val currentTotalItems = binding.searchRecycler.adapter?.itemCount ?: 0
                    if (currentTotalItems >= totalElements) {
                        isLastPage = true
                    }

                } else {
                    Toast.makeText(mContext, it.apiMessage.developerMessage, Toast.LENGTH_LONG)
                        .show()
                    if (currentPage == 1) {
                        binding.searchRecycler.visibility = View.GONE
                        binding.mobileLayout.visibility = View.VISIBLE
                    } else {
                        currentPage-- // Fail hone par page rollback karein
                    }
                }
            } catch (e: Exception) {
                isLoading = false
                if (currentPage > 1) currentPage--
            }
        }


        /*        mbulkModel.mMobSearchPojo.observe(this) {
                    pDialog.dismiss()

                    try {
                        if (it.apiMessage.statusCode == 200) {
                            binding.headerAccDash.serviceLabel.text = "Vehicle Validity Details"

                            mData = ArrayList(it.data)

                            mAdapter = MobSearchAdap(mList = ArrayList(mData), mContext = mContext)
                            binding.searchRecycler.layoutManager = LinearLayoutManager(this)
                            binding.searchRecycler.adapter = mAdapter

                            binding.searchRecycler.visibility = View.VISIBLE
                            binding.mobileLayout.visibility = View.GONE

                        } else {
                            Toast.makeText(mContext, it.apiMessage.developerMessage, Toast.LENGTH_LONG)
                                .show()
                            binding.searchRecycler.visibility = View.GONE
                            binding.mobileLayout.visibility = View.VISIBLE
                        }
                    } catch (e: Exception) {
                        Toast.makeText(mContext, "No Record(s) Found.", Toast.LENGTH_LONG)
                            .show()
                        binding.searchRecycler.visibility = View.GONE
                        binding.mobileLayout.visibility = View.VISIBLE

                    }
                }*/

        mbulkModel.mError.observe(this) {
            pDialog.dismiss()
            if (currentPage == 1) {
                Toast.makeText(mContext, "Service is temporary unavailable", Toast.LENGTH_LONG)
                    .show()
                binding.searchRecycler.visibility = View.GONE
                binding.mobileLayout.visibility = View.VISIBLE
            }
        }

        mbulkModel.mOtpSendMob.observe(this) {
            pDialog.dismiss()
            if (::validateDialog.isInitialized && validateDialog.isShowing) {
                validateDialog.dismiss()
            }
            try {
                if (it.apiMessage.statusCode == 200) {
                    regNo = it.data.regNo
                    validate_otp(this, MobileNo, it.data.otp, it.apiMessage.developerMessage)
                } else {
                    Toast.makeText(mContext, it.apiMessage.developerMessage, Toast.LENGTH_LONG)
                        .show()
                }
            } catch (e: Exception) {
                Toast.makeText(mContext, "No Record(s) Found.", Toast.LENGTH_LONG)
                    .show()
            }
        }

        mbulkModel.otperror.observe(this) {
            pDialog.dismiss()
            Toast.makeText(mContext, "No Record(s) Found.", Toast.LENGTH_LONG)
                .show()

        }

        mbulkModel.mOtpVerify.observe(this) {
            pr_pwm.visibility = View.GONE
            try {
                if (it.apiMessage.statusCode == 200) {
                    validateDialog.dismiss()
                    /*                    mbulkModel.mobSearchModel(
                                            binding.evTmsId.text.toString()
                                        )*/

                    mbulkModel.upDatedMobSearchModel(
                        binding.evTmsId.text.toString(),
                        currentPage,
                        pageSize,
                        sessionManager.getID()
                    )

                } else {
                    pDialog.dismiss()
                    Toast.makeText(
                        mContext,
                        it.apiMessage.developerMessage.toString(),
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                pDialog.dismiss()
                Toast.makeText(mContext, "Service is temporary unavailable", Toast.LENGTH_LONG)
                    .show()
            }
        }

        mbulkModel.otpverify.observe(this) {

            pDialog.dismiss()
            validateDialog.dismiss()
            Toast.makeText(mContext, "Service is temporary unavailable.", Toast.LENGTH_LONG)
                .show()
        }
        binding.ivSearch.setOnClickListener {
            if (binding.evTmsId.text.length < 10) {
                Toast.makeText(
                    mContext, "Please enter 10 digit Mobile No.", Toast.LENGTH_LONG
                ).show()
            } else {
                pDialog.show()
                MobileNo = binding.evTmsId.text.toString()
                mbulkModel.mobOtpModel(MobileNo, sessionManager.getID())
            }
        }

    }

    fun validate_otp(context: Context, mobile_no: String, otp: String, msg: String) {

        validateDialog = Dialog(context)
        validateDialog.setContentView(R.layout.validateotp)
        validateDialog.setCanceledOnTouchOutside(false)
        validateDialog.setCancelable(false)
        validateDialog.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        pr_pwm = validateDialog.findViewById(R.id.pr_pwm)

        val ok_button: ImageView = validateDialog.findViewById(R.id.pop_up_close)
        var resendOtp: TextView = validateDialog.findViewById(R.id.resendOtp)
        val shownPin: ImageView = validateDialog.findViewById(R.id.showmpin)
        val submitOtp: TextView = validateDialog.findViewById(R.id.submitOtp)
        val enterOtp: EditText = validateDialog.findViewById(R.id.enterOtp)
        val time_text: TextView = validateDialog.findViewById(R.id.time_text)
        val txt_reset = validateDialog.findViewById(R.id.txt_reset) as TextView
        val disPlay_mobile: TextView = validateDialog.findViewById(R.id.disPlay_mobile)

        val disPlay = validateDialog.findViewById(R.id.disPlay) as TextView
        val enter_otp_txt = validateDialog.findViewById(R.id.enter_otp_txt) as TextView

        disPlay.text = langSession.getPrefsData(
            LanguageConstants.OTP_VERIFICATION,
            getString(R.string.otp_verification)
        )
        submitOtp.text =
            langSession.getPrefsData(LanguageConstants.VAHAN_BTN_SUBMIT, getString(R.string.submit))
        txt_reset.text =
            langSession.getPrefsData(LanguageConstants.BTN_RESET, getString(R.string.reset))

        resendOtp.text = langSession.getPrefsData(
            LanguageConstants.LABEL_RESEND_OTP,
            getString(R.string.resend_otp)
        )
        enterOtp.hint = langSession.getPrefsData(
            LanguageConstants.EDIT_ENTER_OTP,
            getString(R.string.enter_otp)
        )
        enter_otp_txt.text = langSession.getPrefsData(
            LanguageConstants.EDIT_ENTER_OTP,
            getString(R.string.enter_otp)
        )
        disPlay_mobile.text = msg
        /*
                try {
                    disPlay_mobile.text = "$msg\n($otp)"
                } catch (e: Exception) {
                    disPlay_mobile.text = langSession.getPrefsData(
                        LanguageConstants.label_otp_sent_to_mobile,
                        getString(R.string.otp_sent)
                    )
                }
        */

        object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                time_text.text = langSession.getPrefsData(
                    LanguageConstants.TIME_REMAIN,
                    getString(R.string.time_remaining)
                ) + " : " + millisUntilFinished / 1000
                resendOtp.visibility = View.GONE
                time_text.visibility = View.VISIBLE
            }

            override fun onFinish() {
                resendOtp.visibility = View.VISIBLE
                time_text.text = MultiServiceConstants.ZERO
                time_text.visibility = View.GONE
            }
        }.start()

        shownPin.setOnClickListener {

            if (enterOtp.transformationMethod.equals(PasswordTransformationMethod.getInstance())
            ) {
                shownPin.setImageResource(R.drawable.pass_visible)
                enterOtp.transformationMethod = HideReturnsTransformationMethod.getInstance()
            } else {
                shownPin.setImageResource(R.drawable.mvvm_visibility)
                enterOtp.transformationMethod = PasswordTransformationMethod.getInstance()

            }
        }


        resendOtp.setOnClickListener {

            mbulkModel.mobOtpModel(MobileNo, sessionManager.getID())

            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    time_text.text = langSession.getPrefsData(
                        LanguageConstants.TIME_REMAIN,
                        getString(R.string.time_remaining)
                    ) + " : " + millisUntilFinished / 1000
                    resendOtp.visibility = View.GONE
                    time_text.visibility = View.VISIBLE
                }

                override fun onFinish() {
                    resendOtp.visibility = View.VISIBLE
                    time_text.text = MultiServiceConstants.ZERO
                    time_text.visibility = View.GONE
                }
            }.start()


        }

        submitOtp.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                if (enterOtp.text!!.isEmpty()) {

                    Toast.makeText(
                        this,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_OTP, getString(R.string.pls_enter_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (enterOtp.text!!.length < 6) {
                    Toast.makeText(
                        this,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_VAL_OTP,
                            getString(R.string.pls_enter_valid_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    pDialog.show()
                    submitOtp.isClickable = false
                    txt_reset.isClickable = false
                    pr_pwm.visibility = View.VISIBLE
                    mbulkModel.mobVerifyOtpModel(
                        MobileNo,
                        sessionManager.getID(),
                        enterOtp.text.toString(),
                        regNo
                    )
                }

            } else {
                Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        txt_reset.setOnClickListener {
            enterOtp.setText("")
        }

        ok_button.setOnClickListener {
            validateDialog.dismiss()
        }
        validateDialog.show()
    }

    private fun fetchNextPageData(page: Int) {
        isLoading = true
        pDialog.show() // Optional: Agar aap har page par dialog dikhana chahte hain

        // Yahan aap apni ViewModel ka woh function call karein jo API hit karta hai.
        // Usme 'page' parameter ko pass karein jo humne upar se bheja hai (e.g., 2, 3, etc.)
        // Eg: mbulkModel.searchMobileRecords(mobileNo = "9818671741", page = page, size = pageSize)

        mbulkModel.upDatedMobSearchModel(
            binding.evTmsId.text.toString(),
            page, // Yeh scroll listener se pass kiya hua page number (1, 2, 3..) lega
            pageSize,
            sessionManager.getID()
        )
    }
}
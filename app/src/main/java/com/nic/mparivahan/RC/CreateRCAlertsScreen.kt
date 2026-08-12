package com.nic.mparivahan.RC

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.nic.mparivahan.Account.CitizenLogin
import com.nic.mparivahan.Account.GenerateSecurity
import com.nic.mparivahan.Account.Model.SecurityViewModal
import com.nic.mparivahan.Account.Model.State
import com.nic.mparivahan.Account.Model.StateMaster
import com.nic.mparivahan.Account.NewUserIdRequest
import com.nic.mparivahan.Account.Repository.SecurityRepo
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.SecurityFactory
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.ViewModel.SignInModleFactory
import com.nic.mparivahan.Account.ViewModel.SignInViewModel
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.MPARIVAHAN_DOC
import com.nic.mparivahan.Conts.Contstant.Companion.randomString
import com.nic.mparivahan.Conts.LanguageChange.Companion.create_rc_alert_screen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.Interface.UpdateDashboardRc
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Adapter.AlertAdapterInCreateAlets
import com.nic.mparivahan.RC.Adapter.CreateRcAlertsAdapter
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.RC.Model.NrvDetails
import com.nic.mparivahan.RC.Model.RcModelsDet
import com.nic.mparivahan.RC.RConstant.RContants
import com.nic.mparivahan.RC.RConstant.RContants.Companion.doRcRefresh
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.ViewModel.RcViewModel
import com.nic.mparivahan.RC.ViewModel.RcViewModelFactory
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.PaggingSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.CreaterRcAlertsBinding
import java.util.*

class CreateRCAlertsScreen : AppCompatActivity(), UpdateDashboardRc {
    lateinit var mRcViewModel: RcViewModel
    lateinit var mRcService: RcService
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var nexgenarrow: LinearLayout
    lateinit var createvirtualrc: MyTextView
    lateinit var createvirtualrcbutton: TextView
    lateinit var rc: String
    lateinit var sessionManager: UserSessionManager
    lateinit var rcdetails: RcModelsDet
    lateinit var chassis_no_et: EditText
    lateinit var engine_no_et: EditText
    lateinit var recyclerview: RecyclerView
    lateinit var etSearchRC: EditText
    lateinit var databaseHelper: DatabaseHelper
    lateinit var enter_chassi: String
    lateinit var enter_engin: String
    lateinit var nrvDetails: NrvDetails
    lateinit var rec_rc_recycler: RecyclerView
    lateinit var alerst_recycle_view: RecyclerView
    lateinit var alerst_adapter: AlertAdapterInCreateAlets
    lateinit var alerts_layout: LinearLayout
    lateinit var arrayList: ArrayList<Document>
    lateinit var myRcAdapter: CreateRcAlertsAdapter
    lateinit var virtualrc_layout: LinearLayout
    lateinit var session: LanguageKeySession
    private lateinit var binding: CreaterRcAlertsBinding
    var doc_id: String = "0"
    lateinit var selectedRcNumber: String
    var updatePosition: Int = 0
    var MyRcAdapterPosition: Int = 0
    lateinit var viewModel: SignInViewModel
    private lateinit var retrofitService: SignService
    var diloge: Dialog? = null
    lateinit var viewModelAddMob: VahanProViewModle
    lateinit var retrofitServiceAddMob: VahanProService
    var stateCode = " "
    var offCode = " "
    var mobile_no = " "
    lateinit var pSession: PaggingSession

    //Protect AI change
    private lateinit var mSecurityViewModal: SecurityViewModal
    private lateinit var mGenerateSecurity: GenerateSecurity
    var apiNumber = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = CreaterRcAlertsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        mContext = this@CreateRCAlertsScreen
        sessionManager = UserSessionManager(this)
        pSession = PaggingSession(this)
        create_rc_alert_screen(mContext, binding)
        session = LanguageKeySession(mContext)
        mRcService = RcService.getInstance(this@CreateRCAlertsScreen)
        databaseHelper = DatabaseHelper.getInstance(mContext)
        mRcViewModel = ViewModelProvider(
            this,
            RcViewModelFactory(RcRepository(mRcService))
        ).get(RcViewModel::class.java)
        retrofitService = SignService.getInstance(this)
        retrofitServiceAddMob = VahanProService.getInstance(this)
        viewModel =
            ViewModelProvider(this, SignInModleFactory(SignInRepository(retrofitService))).get(
                SignInViewModel::class.java
            )
        viewModelAddMob = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitServiceAddMob))
        ).get(VahanProViewModle::class.java)

        //Protect AI change
        mGenerateSecurity = GenerateSecurity.getInstance(this@CreateRCAlertsScreen)
        mSecurityViewModal = ViewModelProvider(
            this,
            SecurityFactory(SecurityRepo(mGenerateSecurity))
        )[SecurityViewModal::class.java]

        getID()

        mRcViewModel.UpdateRC.observe(this, Observer
        {
            pDialog.cancel()
            if (it.statusCode.equals("NP001", true)) {
                binding.etSearchRc.setText("")
                binding.chassisNoEt.setText("")
                binding.enginNo.setText("")
                rcdetails = it
                confirmation(
                    mContext, session.getPrefsData(
                        LanguageConstants.vehicle_Added,
                        "My Vehicle added successfully!"
                    ), rcdetails, doc_id
                )
            } else if (!DashUtils.is_Null(it.statusDesc)) {
                pop_up_msg(mContext, it.statusDesc)
            } else {
                pop_up_msg(
                    mContext, session.getPrefsData(
                        LanguageConstants.unable_to_Add_vehicle,
                        "Unable to add the Vehicle, Please try after some time"
                    )
                )
            }

        })

        mRcViewModel.errorMessage.observe(this, Observer
        {
            pop_up_msg(
                mContext, session.getPrefsData(
                    LanguageConstants.unable_to_Add_vehicle,
                    "Unable to add the Vehicle, Please try after some times"
                )
            )
            pDialog.cancel()
        })


        // for getting the OTP Response --
        viewModel.getSendOTPRes.observe(this, Observer {

            try {
                pDialog.dismiss()
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    var sessionManager = UserSessionManager(this)
                    if (pSession.getIngmp() < 2) {
                        mobile_no = sessionManager.getMobileNo()
                    }
                    diloge = RContants.validateOtpRc(
                        this,
                        this, mobile_no,
                        viewModel,
                        it.recordId.toString(), binding.etSearchRc.text.toString(), "RC",
                        " ", pDialog
                    )
                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    pop_up_msg(this, it.statusDesc)
                }
            } catch (error: Exception) {
                pDialog.dismiss()
            }

        })

        viewModel.getOTPSendResERROE.observe(this, Observer {

            pDialog.dismiss()
            pop_up_msg(
                this, session.getPrefsData(
                    LanguageConstants.unable_to_crate_virtual_rc,
                    "Unable to create the virtual RC, Please try after some time"
                )
            )

        })


        viewModel.otpDocverifyResult.observe(this, Observer {
            try {
                if (it.statusCode.equals("AL001")) {
                    if (DashUtils.is_Null(it.param)) {
                        if (diloge != null) {
                            diloge!!.dismiss()
                            doc_id = it.citizenDocInfo?.docId.toString()
                            mRcViewModel.doUpdatelRC(sessionManager.getID(), doc_id, this)
                        }
                    } else {
                        if (pDialog.isShowing) {
                            pDialog.dismiss()
                        }

                        if (!DashUtils.is_Null(it.param)) {
                            if (diloge != null) {
                                diloge!!.dismiss()
                            }

                            pop_up_msg(this, it.param)
                        } else {
                            if (diloge != null) {
                                diloge!!.dismiss()
                            }

                            pop_up_msg(
                                this, session.getPrefsData(
                                    LanguageConstants.unable_to_crate_virtual_rc,
                                    "Unable to create the virtual RC, Please try after some time"
                                )
                            )
                        }
                    }

                } else {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }
                    Toast.makeText(this, it.statusDesc, Toast.LENGTH_LONG).show()
                }

            } catch (error: Exception) {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                if (diloge != null) {
                    diloge!!.dismiss()
                }
                pop_up_msg(
                    this, session.getPrefsData(
                        LanguageConstants.unable_to_crate_virtual_rc,
                        "Unable to create the virtual RC, Please try after some time"
                    )
                )
            }
        })
        viewModel.errDocMessResult.observe(this, Observer {

            Log.e("Test", it.toString())
            pDialog.dismiss()
            if (diloge != null) {
                diloge!!.dismiss()
            }
            pop_up_msg(
                this, session.getPrefsData(
                    LanguageConstants.unable_to_crate_virtual_rc,
                    "Unable to create the virtual RC, Please try after some time"
                )
            )
        })


        viewModel.resendotpResponse.observe(this) {

            pDialog.dismiss()
            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {

                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_RESEND_OTP,
                            "We have resent the OTP to your Mobile Number"
                        ), Toast.LENGTH_LONG
                    ).show()
                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    Toast.makeText(this, it.statusDesc, Toast.LENGTH_LONG).show()

                } else {
                    pDialog.dismiss()
                    pop_up_msg(
                        this,
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_INVALID_OTP,
                            "The OTP you entered is invalid, Please enter the correct OTP"
                        )
                    )
                }


            } catch (error: Exception) {
                pDialog.dismiss()
                pop_up_msg(
                    this,
                    session.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_RESEND_OTP,
                        "Unable to resend the OTP, Please try after sometime."
                    )

                )
            }

        }

        viewModel.resendotpError.observe(this) {
            pDialog.dismiss()
            pop_up_msg(
                this,
                session.getPrefsData(
                    LanguageConstants.LABEL_LOG_UNBL_RESEND_OTP,
                    "Unable to resend the OTP, Please try after sometime."
                )
            )
        }

        mRcViewModel.virtualRcError.observe(this, Observer
        {
            //    Log.e("error", it.toString())
            pDialog.cancel()
            pop_up_msg(
                this, session.getPrefsData(
                    LanguageConstants.unable_to_Add_vehicle,
                    "Unable to add the My Vehicle, Please try after some time"
                )
            )
        })


        mRcViewModel.validateRcSucessLiveData.observe(this, Observer {

            if (it.statusCode.equals("NP001", true)) {
                //0020
                var stateMast = PaggingSession(this)
                val gson = Gson()
                val mStateMaster: StateMaster = gson.fromJson(
                    stateMast.getStateMaster(),
                    com.nic.mparivahan.Account.Model.StateMaster::class.java
                )
                var stateList: ArrayList<State> = mStateMaster.states
                val matchesstates = stateList.filter {
                    it.stateCode == stateCode && it.isNgmp == 2
                }
                if (!matchesstates.isEmpty()) {
                    //   Log.e("cracking --","in conditions")
                    viewModelAddMob.getOwnerdetails(
                        this,
                        etSearchRC.text.toString(),
                        stateCode,
                        binding.chassisNoEt.text.toString(),
                        offCode,""
                    )
                } else {
                    //0021
                    viewModel.sendOtpForRCVerify(this, sessionManager.getMobileNo(), 1)
                }
            } else if (it.statusCode.equals("NR090")) {
                Contstant.logout_msg(mContext, it.statusDesc, 1)
            } else if (it.statusCode.equals("NR091")) {
                Contstant.logout_msg(mContext, it.statusDesc, 2)
            } else {
                pDialog.dismiss()
                pop_up_msg(mContext, it.statusDesc)
            }

        })
        mRcViewModel.validateRcSucessLiveDataError.observe(this, Observer {

            pDialog.dismiss()
            Toast.makeText(
                applicationContext, session.getPrefsData(
                    LanguageConstants.unable_to_crate_virtual_rc,
                    "Unable to add the Virtual RC, Please try again"
                ),
                Toast.LENGTH_LONG
            ).show()


        })

        //get the mn  -
        viewModelAddMob.ownerDetails_Livedata.observe(this, Observer {
            try {
                if (!DashUtils.is_Null(it)) {
                    mobile_no = it
                    viewModel.sendOtpForRCVerify(this, mobile_no, 1)
                } else {
                    pDialog.dismiss()
                    var langSession = LanguageKeySession(this)
                    var validString = langSession.getPrefsData(
                        LanguageConstants.validateMobile,
                        getString(R.string.validate1)
                    )
                    RContants.dilogeToUpdate(this, validString)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        })

        //Error-- >
        viewModelAddMob.ownerDetails_LivedataError.observe(this, Observer {
            pDialog.dismiss()
            if (it.equals("Error", true)) {
                Toast.makeText(
                    applicationContext, session.getPrefsData(
                        LanguageConstants.unable_to_crate_virtual_rc,
                        "Unable to add the Virtual RC, Please try again"
                    ),
                    Toast.LENGTH_LONG
                ).show()
            } else {
                var langSession = LanguageKeySession(this)
                var validString = langSession.getPrefsData(
                    LanguageConstants.validateMobile,
                    getString(R.string.validate1)
                )
                RContants.dilogeToUpdate(this, validString)
            }
        })

        mRcViewModel.AlertRC.observe(this)
        {
            try {
                if (it.statusCode.toString().equals("NP001", true)) {
                    if (doRcRefresh(this, it.nrvDetails) > 0) {
                        myRcAdapter.notifyItemChanged(updatePosition)
                    }
                    shareDiloge(
                        this, session.getPrefsData(
                            LanguageConstants.virtualrc_updated,
                            "Virtual RC successfully updated!"
                        )
                    )

                }
            } catch (ERROR: Exception) {
                pDialog.dismiss()
            }
        }
    }

    private fun getID() {
        chassis_no_et = findViewById(R.id.chassis_no_et)
        engine_no_et = findViewById(R.id.engin_no)
        etSearchRC = findViewById(R.id.et_search_rc)
        createvirtualrc = findViewById(R.id.createvirtualrc)
        alerst_recycle_view = findViewById(R.id.alerst_recycle_view)
        alerts_layout = findViewById(R.id.alerts_layout)
        nexgenarrow = findViewById(R.id.nexgenarrow)
        virtualrc_layout = findViewById(R.id.virtualrc_layout)
        rec_rc_recycler = findViewById<View>(R.id.rec_rc_recycler) as RecyclerView
        rec_rc_recycler.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        alerst_recycle_view.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)


        show_virtual_Rc()
        showAlerts()

        nexgenarrow.setOnClickListener(View.OnClickListener {

            finish()
        })

        chassis_no_et.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                if (s.toString().length == 5) {
                    engine_no_et.requestFocus()
                }
            }
        })

        nexgenarrow.setOnClickListener(View.OnClickListener
        {
            finish()
        })

        createvirtualrc.setOnClickListener(View.OnClickListener
        {
            rc = etSearchRC.text.toString()
            enter_chassi = chassis_no_et.text.toString()
            enter_engin = engine_no_et.text.toString()

            etSearchRC.text.toString()
            if (etSearchRC.text.toString().length == 0 || etSearchRC.text.toString().length < 4) {
                etSearchRC.requestFocus()
                pop_up_msg(
                    mContext,
                    session.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_RC_VALIDATION,
                        "Please enter vehicle number.Minimum 4 & maximum 10 characters with no special character"
                    )
                )
            } else if (!etSearchRC.text.toString().matches("[a-zA-Z0-9]*".toRegex())) {
                etSearchRC.requestFocus()
                pop_up_msg(
                    mContext,
                    session.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_RC_VALIDATION,
                        "Please enter vehicle number.Minimum 4 & maximum 10 characters with no special character"
                    )
                )
            } else if (enter_chassi.length < 5) {
                Toast.makeText(
                    applicationContext,
                    session.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_VALID_CHASSIS_NO,
                        "Please enter the valid last 5 digit of chassis no."
                    ),
                    Toast.LENGTH_LONG
                ).show()
            } else if (enter_engin.length < 5) {
                Toast.makeText(
                    applicationContext,
                    session.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_VALID_ENGINE_NO,
                        "Please enter the valid last 5 digit of engine no"
                    ),

                    Toast.LENGTH_LONG
                ).show()
            } else if (etSearchRC.text.toString().length >= 4) {
                if (!etSearchRC.text.toString()
                        .matches("^[0-9]*$".toRegex()) && !etSearchRC.text.toString()
                        .matches("[a-zA-Z]+".toRegex())
                ) {
                    pDialog = ProgressDialog(mContext)
                    pDialog.setMessage("Please wait...")

                    pDialog.setCancelable(false)
                    pDialog.setCanceledOnTouchOutside(false)
                    pDialog.show()
//028
                    /*
                                            if(pSession.getIngmp()==2)
                                            {
                                                viewModelAddMob.doStateCode(this,etSearchRC.text.toString())
                                            }
                                            else
                                            {
                                                mRcViewModel.doRcValidate(etSearchRC.text.toString(),sessionManager.getID().toString(),enter_chassi,enter_engin,this, MPARIVAHAN_DOC)
                                            }
                    */

                    viewModelAddMob.doStateCode(this, etSearchRC.text.toString())

                } else {
                    pop_up_msg(
                        mContext,
                        session.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_RC_VALIDATION,
                            getString(R.string.rc_text)
                        )
                    )
                }
            }
        })

        // get state code response - -->
        viewModelAddMob.getStateCode.observe(this) {
            if (it != null) {
                try {
                    if (!DashUtils.is_Null(it.stateCd)) {
                        stateCode = it.stateCd
                        offCode = it.offCd.toString()
                        mRcViewModel.doRcValidate(
                            etSearchRC.text.toString(),
                            sessionManager.getID().toString(),
                            enter_chassi,
                            enter_engin,
                            this,
                            MPARIVAHAN_DOC
                        )
                    }
                } catch (e: Exception) {
                }
            }
        }

        viewModelAddMob.getStateCodeError.observe(this)
        {
            // pDialog.dismiss()
            //028
            var stateMast = PaggingSession(this)
            stateMast.saveIngmp(0)
            mRcViewModel.doRcValidate(
                etSearchRC.text.toString(),
                sessionManager.getID().toString(),
                enter_chassi,
                enter_engin,
                this,
                MPARIVAHAN_DOC
            )

        }

        mRcViewModel.getMyRcdeletResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("VTLD001", ignoreCase = true)) {
                    try {
                        myRcAdapter.removeItem(MyRcAdapterPosition)
                        databaseHelper.deleteRCDetails(selectedRcNumber)
                        shareDiloge(
                            this, session.getPrefsData(
                                LanguageConstants.rc_deleted,
                                "Virtual RC successfully deleted!"
                            )
                        )

                    } catch (error: Exception) {
                        error.printStackTrace()

                        val toast = Toast.makeText(
                            applicationContext,
                            session.getPrefsData(
                                LanguageConstants.unable_dlt_rc,
                                "Unable to delete the Virtual Rc, Please try after some time"
                            ),
                            Toast.LENGTH_LONG
                        )
                        toast.show()
                    }

                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    shareDiloge(this, it.statusDesc)
                } else {

                    val toast = Toast.makeText(
                        applicationContext,
                        session.getPrefsData(
                            LanguageConstants.unable_dlt_rc,
                            "Unable to delete the Virtual Rc, Please try after some time"
                        ),
                        Toast.LENGTH_LONG
                    )
                    toast.show()

                }

            } catch (error: Exception) {
                pDialog.dismiss()
                Log.e("error-1-", it.toString())
                val toast = Toast.makeText(
                    applicationContext,
                    session.getPrefsData(
                        LanguageConstants.unable_dlt_rc,
                        "Unable to delete the Virtual Rc, Please try after some times"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()
            }
        }


        mRcViewModel.getMyRcdeletResponseError.observe(this) {

            pDialog.dismiss()
            val toast = Toast.makeText(
                applicationContext,
                session.getPrefsData(
                    LanguageConstants.unable_dlt_rc,
                    "Unable to delete the Virtual Rc, Please try after some times"
                ),
                Toast.LENGTH_LONG
            )
            toast.show()
        }
    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, "OK")


        ok_button.setOnClickListener {

            d.dismiss()
            chassis_no_et.text = null
            engine_no_et.text = null
            chassis_no_et.requestFocus()

        }
        d.show()
    }

    fun confirmation(context: Context?, message: String?, details: RcModelsDet, doc_id: String) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.setCancelable(false)
        d.setCanceledOnTouchOutside(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, "OK")

        txt_dialog.text = message
        ok_button.setOnClickListener {
            d.dismiss()

            try {
                databaseHelper.saveRCDetails(
                    details.nrvDetails.rc_regn_no,
                    doc_id,
                    details.nrvDetails,
                    0
                )

                show_virtual_Rc()
                showAlerts()
            } catch (error: Exception) {
                error.printStackTrace()
            }
        }
        d.show()
    }

    fun showAlerts() {
        if (databaseHelper.checkRCExpire() != null) {
            if (databaseHelper.checkRCExpire().size > 0) {
                //Protect AI change
                apiNumber = 1
                createrequest()
                /*
                                alerts_layout.visibility = View.GONE
                                var arrylits_Expire = databaseHelper.checkRCExpire()
                                alerst_recycle_view.adapter = null
                                alerst_adapter = AlertAdapterInCreateAlets(arrylits_Expire, this)
                                alerst_recycle_view.adapter = alerst_adapter
                                alerst_adapter.notifyDataSetChanged()
                */
            } else {
                alerts_layout.visibility = View.GONE
            }
        } else {
            alerts_layout.visibility = View.GONE

        }

    }

    fun show_virtual_Rc() {
        arrayList = databaseHelper.getRcListForHomeAdapter() as ArrayList<Document>

        //Protect AI change
        apiNumber = 2
        createrequest()
        /*
                if (arrayList.size > 0) {
                    virtualrc_layout.visibility = View.VISIBLE
                    rec_rc_recycler.visibility = View.VISIBLE

                    myRcAdapter = this?.let { CreateRcAlertsAdapter(arrayList, it, this) }!!
                    rec_rc_recycler.adapter = myRcAdapter
                } else {
                    rec_rc_recycler.visibility = View.GONE
                    virtualrc_layout.visibility = View.GONE
                }
        */
    }

    override fun onUpdateRecycleView(position: Int?) {
        if (position!! > -1) {
            showAlerts()
        }

    }

    override fun onUpdateRc(rc: String, position: Int?) {
        try {
            updatePosition = position!!;
            val docId = databaseHelper.getDocIdByRc(rc)
            mRcViewModel.doAlertRC(rc, this)
        } catch (e: Exception) {

        }
    }


    override fun deletRC(rc_number: String?, position: Int) {
        if (CheckConnection.checkForInternet(this)) {
            this.MyRcAdapterPosition = position
            selectedRcNumber = rc_number.toString();
            pop_up_confirm(
                this,
                session.getPrefsData(
                    LanguageConstants.LABEL_WANT_TO_PROCEED,
                    "Are you sure, You want to delete ?"
                ), selectedRcNumber
            )
        } else {
            Toast.makeText(
                this,
                session.getPrefsData(
                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                    getString(R.string.kindly_check_your_internet_connection)
                ),
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun shareDiloge(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView

        parivahan.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, "OK")

        txt_dialog.text = message


        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }


    private fun pop_up_confirm(context: Context?, message: String?, rc_number: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.confirmation_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val pop_up_msg = d.findViewById(R.id.pop_up_msg) as TextView
        val pop_up_proceed = d.findViewById(R.id.pop_up_proceed) as TextView
        val pop_up_cancel = d.findViewById(R.id.pop_up_cancel) as TextView
        pop_up_msg.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        pop_up_proceed.text = session.getPrefsData(LanguageConstants.RADIO_DL_SERV_YES, "Proceed")
        pop_up_cancel.text = session.getPrefsData(LanguageConstants.RADIO_DL_SERV_NO, "No")


        pop_up_cancel.setOnClickListener {
            d.dismiss()
        }

        pop_up_proceed.setOnClickListener {

            d.dismiss()

            if (databaseHelper.getDocIdByRc(rc_number) != null) {
                val doc_id = databaseHelper.getDocIdByRc(rc_number)
                if (!DashUtils.is_Null(doc_id)) {
                    pDialog = ProgressDialog(mContext)
                    pDialog.setMessage(
                        session.getPrefsData(
                            LanguageConstants.label_challan_please_wait,
                            "please wait"
                        )
                    )
                    pDialog.setCancelable(false)
                    pDialog.setCanceledOnTouchOutside(false)
                    pDialog.show()
                    mRcViewModel.deletMYRc(doc_id, this)
                }
            }
        }
        d.show()
    }

    private fun createrequest() {
        Contstant.keySet = randomString(10)
        var request = generateRequest()
        mSecurityViewModal.generateUserIdApi(request)
    }

    private fun generateRequest(): NewUserIdRequest {
        Log.d("keyAfterLogin==", Contstant.keySet)

        val mm = UserSessionManager(this@CreateRCAlertsScreen)
        return NewUserIdRequest(
            citizenLogin = CitizenLogin(
                ctzRecordId = mm.getID().toInt(), ctzMobile = mm.getMobileNo()
            ), recordId = mm.getID().toInt(), mid = mm.getMobileNo(), cgid = Contstant.keySet
        )
    }
}

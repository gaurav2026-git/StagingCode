package com.nic.mparivahan.Dl

import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.provider.Settings
import android.text.Editable
import android.text.TextWatcher
import android.text.format.DateFormat
import android.util.Base64
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.ViewModel.SignInModleFactory
import com.nic.mparivahan.Account.ViewModel.SignInViewModel
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.search_dl
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils.Companion.changedateformat1
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dl.DLWDLModel.DLServiceModelForRecentSear
import com.nic.mparivahan.Dl.DlInterface.DlService
import com.nic.mparivahan.Dl.DlInterface.RecentSearchInterface
import com.nic.mparivahan.Dl.DlUtils.DlUtilFields
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.Dl.Repository.DlRepository
import com.nic.mparivahan.Dl.ViewModel.DlViewModel
import com.nic.mparivahan.Dl.ViewModel.DlViewModelFactory
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.RecentSearch
import com.nic.mparivahan.RC.RConstant.RContants
import com.nic.mparivahan.RC.RcInterface.RcImpoundService
import com.nic.mparivahan.RC.Repository.RcImpoundRepository
import com.nic.mparivahan.RC.ViewModel.RcImpoundModel
import com.nic.mparivahan.RC.ViewModel.RcImpoundViewModelFactory
import com.nic.mparivahan.RC.ViewRcChallanActivity
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.SecurityNexGen
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivitySearchDlBinding
import de.hdodenhof.circleimageview.CircleImageView
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.text.SimpleDateFormat
import java.util.*

class  SearchDL : AppCompatActivity(), RecentSearchInterface {

    lateinit var mDlViewModel: DlViewModel
    lateinit var mDlService : DlService
    lateinit var pDialog: ProgressDialog

    lateinit var mContext: Context
    lateinit var etSearchDL: EditText
    lateinit var llCreateDl: LinearLayout
    lateinit var vehicleImpoundLl: LinearLayout
    lateinit var rcImpoundModel : RcImpoundModel
    private lateinit var rcImpoundService : RcImpoundService
    lateinit var txtDlHolderName: TextView
    lateinit var txtLicAuthCode: TextView
    lateinit var txtVehicleClass: TextView
    lateinit var txtLicValidityCode: TextView
    lateinit var txtLicAuthority: TextView
    lateinit var txtIssueDate: TextView
    lateinit var tap_to_dl_impound: TextView
    lateinit var txt_dl_number: TextView
    lateinit var dl_layout: LinearLayout
    lateinit var owner_image: CircleImageView
    //lateinit var et_date_dl: TextView

    lateinit var dateValeMain: String
    lateinit var doc_id:String
    lateinit var recentSearchList: ArrayList<RecentSearch>
    lateinit var databaseHelper: DatabaseHelper
    lateinit var ll_create_dl: LinearLayout
    lateinit var viewChallanLl : LinearLayout
    var cal = Calendar.getInstance()
    lateinit var userSessionManager: UserSessionManager
    lateinit var dl_number: String
    lateinit var dob_dl: String
    lateinit var d_number: String
    lateinit var dlobjx: DldetobjX
    lateinit var redirect_Rcdashboard: LinearLayout
    lateinit var mDldetobj: DldetobjX
    lateinit var nexgenarrow: LinearLayout
    lateinit var dl_number_intent:String

    private lateinit var binding: ActivitySearchDlBinding
    lateinit var session: LanguageKeySession
    lateinit var viewModel: SignInViewModel
    private lateinit var retrofitService: SignService
    var diloge:Dialog? = null
    lateinit var transvalidity_tv: TextView
    lateinit var transport_layout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchDlBinding.inflate(layoutInflater)
        setContentView(binding.root)
        search_dl(this,binding)
        //setContentView(R.layout.activity_search_dl)
        mContext = this@SearchDL
        session = LanguageKeySession(mContext)
        userSessionManager = UserSessionManager(this)
        databaseHelper = DatabaseHelper.getInstance(mContext)
        mDlService = DlService.getInstance(mContext)
        rcImpoundService = RcImpoundService.getInstanceForImpound(mContext)
        dl_number_intent = intent.getStringExtra("DLNumber").toString()
        getID()
        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(session.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        retrofitService = SignService.getInstance(this)

        mDlViewModel = ViewModelProvider(this, DlViewModelFactory(DlRepository(mDlService))).get(DlViewModel::class.java)
        rcImpoundModel = ViewModelProvider(this, RcImpoundViewModelFactory(RcImpoundRepository(rcImpoundService))).get(RcImpoundModel::class.java)


        viewModel = ViewModelProvider(this, SignInModleFactory(SignInRepository(retrofitService))).get(
            SignInViewModel::class.java)

        if(!dl_number_intent.isNullOrEmpty())
        {
            pDialog.show()
            mDlViewModel.getWithoutDOBSearch(dl_number_intent,null,mContext)
        }

        mDlViewModel.dl_withoutDOBLiveData.observe(this, Observer
        {
            pDialog.dismiss()
            try
            {
                if (it.errorcd == 1)
                {
                    dl_layout.visibility = View.VISIBLE
                    txt_dl_number.text = it.dlobj.dlLicno
                    dateValeMain = it.bioObj.bioDob.trim()
                    dl_number = it.dlobj.dlLicno.toString().trim()

                    if(!DashUtils.is_Null(it.dlobj.dlStatus))
                    {
                        DlUtilFields.isDlStatus(it.dlobj.dlStatus,binding.active,this)
                    }
                    if (it.bioImgObj?.biPhoto.isNullOrEmpty())
                    {
                        owner_image.setImageResource(R.drawable.ic_no_pic)
                    }
                    else
                    {
                        owner_image.setImageBitmap(decodeBase64Bitmap(it.bioImgObj?.biPhoto))
                    }
                    if (!DashUtils.is_Null(it.dlobj?.dlOldLicno))
                    {
                        binding.drivinglicOldnametxt.text = it.dlobj?.dlOldLicno
                    }
                    else
                    {
                        binding.dloldlinear.visibility = View.GONE
                    }
                    if (it.toString().contains("bioFullName"))
                    {
                        if (it.bioObj.bioNatName != null)
                        {
                            txtDlHolderName.text = DlUtilFields.getMasking(it.bioObj.bioNatName.toString())
                        }
                        else
                        {
                            txtDlHolderName.text = "NA"
                        }
                    }
                    else
                    {
                        txtDlHolderName.text = "NA"
                    }

                    if (it.toString().contains("dlRtoCode"))
                    {
                        if (it.dlobj.dlRtoCode != null)
                        {
                            txtLicAuthCode.setText(it.dlobj.dlRtoCode)
                        }
                        else
                        {
                            txtLicAuthCode.text = "NA"
                        }
                    }
                    else
                    {
                        txtLicAuthCode.text = "NA"
                    }

                    if (it.toString().contains("dlIssuedt"))
                    {
                        if (it.dlobj.dlIssuedt != null)
                        {
                            txtIssueDate.text = sutils.dateformatrequest_sarthi(it.dlobj.dlIssuedt)
                        }
                        else
                        {
                            txtIssueDate.text = "NA"
                        }
                    }
                    else
                    {
                        txtIssueDate.text = "NA"
                    }

                    if (it.toString().contains("dlNtValdtoDt"))
                    {
                        if (it.dlobj.dlNtValdtoDt != null)
                        {
                            txtLicValidityCode.text = sutils.dateformatrequest_sarthi(it.dlobj.dlNtValdtoDt.toString())

                        }
                        else
                        {
                            txtLicValidityCode.text = "NA"
                        }
                    }
                    else {
                        txtLicValidityCode.text = "NA"
                    }

                    if (it.toString().contains("dlTrValdtoDt"))
                    {
                        if (it.dlobj.dlTrValdtoDt != null)
                        {
                            transvalidity_tv.text = sutils.dateformatrequest_sarthi(it.dlobj.dlTrValdtoDt.toString())
                        }
                        else
                        {
                            transport_layout.visibility = View.GONE
                        }
                    } else {
                        transport_layout.visibility = View.GONE
                    }



                    if(!it.dlobj.omRtoFullname.isNullOrEmpty())
                    {
                        txtLicAuthority.text = it.dlobj.omRtoFullname
                    }
                    else if (!it.dlobj.olaName.isNullOrEmpty())
                    {
                        txtLicAuthority.text = it.dlobj.olaName

                    }
                    else
                    {

                    }
                    if (databaseHelper.checkRecentSearchAvailableDetails(it.dlobj.dlLicno) == 0)
                    {
                        if (it.bioImgObj?.biPhoto != null)
                        {
                            databaseHelper.saveRecentSearch(
                                    it.dlobj.dlLicno,
                                    it.bioObj.bioFullName,
                                    "DL",
                                    SimpleDateFormat("yyyyMMddHHmmss").format(Date()),
                                    it.bioImgObj?.biPhoto
                            )
                        }
                        else
                        {
                            databaseHelper.saveRecentSearch(
                                    it.dlobj.dlLicno,
                                    it.bioObj.bioFullName,
                                    "DL",
                                    SimpleDateFormat("yyyyMMddHHmmss").format(
                                            Date()
                                    ),
                                    ""
                            )
                        }
                    } else {
                        databaseHelper.recentSearchNumber(
                                it.dlobj.dlLicno,
                                SimpleDateFormat("yyyyMMddHHmmss").format(
                                        Date()
                                ),
                                it.bioObj.bioFullName
                        )
                    }
                    try
                    {
                        var vehicleClassCat:String = ""
                        var dlcovs = it.dlcovs
                        for (item in dlcovs.indices)
                        {
                            vehicleClassCat = vehicleClassCat +  dlcovs[item].covabbrv+", "
                        }

                        if(!DashUtils.is_Null(vehicleClassCat))
                        {
                      //      Log.e("vehicleClass -> ",vehicleClassCat)

                            binding.vtxt.text = vehicleClassCat.trim().substring(0,vehicleClassCat.length-2)

                        }
                        else
                        {
                            binding.vclassLinear.visibility = View.GONE
                        }

                    }
                    catch (e:Exception)
                    {

                    }

                }
                else if (!DashUtils.is_Null(it.statusCode))
                {

                    if(it.statusCode.equals("NR090"))
                    {
                        dl_layout.visibility = View.INVISIBLE
                        Contstant.logout_msg(mContext, it.statusDesc, 1)
                    }
                    else if(it.statusCode.equals("NR091"))
                    {
                        dl_layout.visibility = View.INVISIBLE
                        Contstant.logout_msg(mContext, it.statusDesc, 2)
                    }
                    else
                    {
                        dl_layout.visibility = View.INVISIBLE
                        popDobForDL(this,dl_number_intent)

                    }

                }
                else
                {
                    dl_layout.visibility = View.INVISIBLE
                    popDobForDL(this,dl_number_intent)

                }
            }

            catch (error: Exception)
            {
                error.printStackTrace()
                dl_layout.visibility = View.INVISIBLE
                popDobForDL(this,dl_number_intent)
            }
        })


        mDlViewModel.dl_withoutDOBLiveDataError.observe(this, Observer
        {
            pDialog.dismiss()
            dl_layout.visibility = View.INVISIBLE
            popDobForDL(this,dl_number_intent)

        })


        //dl details search observer -- >
        mDlViewModel.dlService_Livedata.observe(this, Observer
        {
            pDialog.dismiss()
            try
            {
                if (it.dldetobj[0].errorcd == 0)
                {
                    dlobjx = it.dldetobj[0]
                    confirmation(mContext,
                        session.getPrefsData(
                            LanguageConstants.dl_created,
                            "Virtual DL Successfully Created!"),
                        dl_number, dlobjx,doc_id)
                }
            }
            catch (error: Exception)
            {
                error.printStackTrace()
                dl_layout.visibility = View.INVISIBLE
                pop_up_msg(mContext,
                    session.getPrefsData(LanguageConstants.NO_DETAILS,
                        "No Details are available."))

            }
        })

        mDlViewModel.dlService_LivedataError.observe(this, Observer
        {
            //  Log.e("error", it.toString())
            pDialog.dismiss()
            dl_layout.visibility = View.INVISIBLE
            pop_up_msg(mContext,
                session.getPrefsData(LanguageConstants.NO_DETAILS,
                    "No Details are available."))
        })



        //   dlService_LiveV4data
        mDlViewModel.dlService_LiveV4data.observe(this, Observer
        {
            pDialog.dismiss()
            //    Log.e("dl_resp-->", it.toString())
            try
            {
                if (it.dldetobj[0].errorcd == 0)
                {
                    dl_layout.visibility = View.VISIBLE
                    txt_dl_number.text = it.dldetobj[0].dlobj.dlLicno
                    dateValeMain = it.dldetobj[0].bioObj.bioDob.trim()
                    dl_number = it.dldetobj[0].dlobj.dlLicno.toString().trim()
                    if (it.dldetobj[0].bioImgObj?.biPhoto.isNullOrEmpty())
                    {
                        owner_image.setImageResource(R.drawable.ic_no_pic)
                    }
                    else
                    {
                        owner_image.setImageBitmap(decodeBase64Bitmap(it.dldetobj[0].bioImgObj?.biPhoto))

                    }

                    if (it.toString().contains("bioFullName"))
                    {
                        if (it.dldetobj[0].bioObj.bioNatName != null)
                        {
                            txtDlHolderName.text = DlUtilFields.getMasking(it.dldetobj[0].bioObj.bioNatName.toString())
                        }
                        else
                        {
                            txtDlHolderName.text = "NA"
                        }
                    } else {
                        txtDlHolderName.text = "NA"
                    }

                    if (it.toString().contains("dlRtoCode"))
                    {
                        if (it.dldetobj[0].dlobj.dlRtoCode != null)
                        {
                            txtLicAuthCode.setText(it.dldetobj[0].dlobj.dlRtoCode)
                        }
                        else
                        {
                            txtLicAuthCode.text = "NA"
                        }
                    }
                    else
                    {
                        txtLicAuthCode.text = "NA"
                    }

                    if (it.toString().contains("dlIssuedt")) {
                        if (it.dldetobj[0].dlobj.dlIssuedt != null)
                        {
                            txtIssueDate.text = sutils.dateformatrequest_sarthi(it.dldetobj[0].dlobj.dlIssuedt)

                            // txtIssueDate.text = it.dlobj.dlIssuedt.toString()

                        } else {
                            txtIssueDate.text = "NA"
                        }
                    } else {
                        txtIssueDate.text = "NA"
                    }

                    if (it.toString().contains("dlNtValdtoDt"))
                    {
                        if (it.dldetobj[0].dlobj.dlNtValdtoDt != null)
                        {
                            txtLicValidityCode.text = sutils.dateformatrequest_sarthi(it.dldetobj[0].dlobj.dlNtValdtoDt.toString())
                        }
                        else
                        {
                            txtLicValidityCode.text = "NA"
                        }
                    } else {
                        txtLicValidityCode.text = "NA"
                    }

                    if(!it.dldetobj[0].dlobj.omRtoFullname.isNullOrEmpty())
                    {
                        txtLicAuthority.text = it.dldetobj[0].dlobj.omRtoFullname
                    }
                    else if (!it.dldetobj[0].dlobj.olaName.isNullOrEmpty())
                    {
                        txtLicAuthority.text = it.dldetobj[0].dlobj.olaName

                    }
                    else
                    {

                    }

                    if (databaseHelper.checkRecentSearchAvailableDetails(it.dldetobj[0].bioObj.bioDlno) == 0) {
                        if (it.dldetobj[0].bioImgObj?.biPhoto != null) {
                            databaseHelper.saveRecentSearch(
                                    it.dldetobj[0].bioObj.bioDlno,
                                    it.dldetobj[0].bioObj.bioFullName,
                                    "DL",
                                    SimpleDateFormat("yyyyMMddHHmmss").format(Date()),
                                    it.dldetobj[0].bioImgObj?.biPhoto
                            )
                        } else {
                            databaseHelper.saveRecentSearch(
                                    it.dldetobj[0].bioObj.bioDlno,
                                    it.dldetobj[0].bioObj.bioFullName,
                                    "DL",
                                    SimpleDateFormat("yyyyMMddHHmmss").format(
                                            Date()
                                    ),
                                    ""
                            )
                        }
                    } else {
                        databaseHelper.recentSearchNumber(
                                it.dldetobj[0].bioObj.bioDlno,
                                SimpleDateFormat("yyyyMMddHHmmss").format(
                                        Date()
                                ),
                                it.dldetobj[0].bioObj.bioFullName
                        )


                    }
                }
                else
                {
                    //  pop_up_msg(mContext, it.statusDesc)
                    dl_layout.visibility = View.INVISIBLE
                    if (it.dldetobj[0].errorcd == -2)
                    {
                        pop_up_msg(mContext,
                            session.getPrefsData(LanguageConstants.KINDLY_ENTER_CORRECT_DETAILS,
                                "Kindly enter correct details"))

                    }
                    else
                    {
                        pop_up_msg(mContext,
                            session.getPrefsData(LanguageConstants.NO_DETAILS,
                                "No Details are available."))

                    }

                }
            }

            catch (error: Exception)
            {
                error.printStackTrace()
                //   Log.e("error1-->", it.toString())
                dl_layout.visibility = View.INVISIBLE
                pop_up_msg(mContext,session.getPrefsData(LanguageConstants.NO_DETAILS,
                    "No Details are available."))

            }
        })


        mDlViewModel.dlService_LiveV4dataError.observe(this, Observer
        {
            //   Log.e("LiveDataError", it.toString())
            pDialog.dismiss()
            dl_layout.visibility = View.INVISIBLE
            pop_up_msg(mContext,
                session.getPrefsData(LanguageConstants.NO_DETAILS,
                    "No Details are available."))

        })


        // DL IMPOUND -- >
        rcImpoundModel.dlImpoundSuccess.observe(this, {

            if (pDialog.isShowing)
            {
                pDialog.dismiss()
            }
            try
            {
                for (i in it.result.indices)
                {
                    if (it.result[i].impound_type.equals("document", true))
                    {
                        vehicleImpoundLl.visibility = View.VISIBLE
                    }

                    if (it.result[i].impound_type.equals("vehicle", true))
                    {

                    }
                }
            }
            catch (e:Exception)
            {

            }


        })

        rcImpoundModel.dlImpoundError.observe(this, {
            if (pDialog.isShowing) {
                pDialog.dismiss()
                vehicleImpoundLl.visibility = View.GONE

            }
            popUpMsgImpound(this, "No Vehicle or Seizure Document impound against the searched DL number.")
        })





        viewModel.getSendOTPRes.observe(this, Observer {
            try
            {

                pDialog.dismiss()
                if (it.statusCode.equals("AL001", ignoreCase = true))
                {
                    var sessionManager = UserSessionManager(this)
                    diloge = RContants.validateOtpRc(this,
                        this,
                        sessionManager.getMobileNo(),
                        viewModel,
                        it.recordId.toString(),txt_dl_number.text.toString().trim(),"DL",
                        dateValeMain,pDialog
                    )
                }
                else if(!DashUtils.is_Null(it.statusDesc))
                {
                    pop_up_msg(this, it.statusDesc)
                }
            }
            catch (error: Exception)
            {
                pDialog.dismiss()
            }

        })

        viewModel.getOTPSendResERROE.observe(this, Observer {

         //   Log.e("Test",it)
            pDialog.dismiss()
            pop_up_msg(this, session.getPrefsData(LanguageConstants.unable_to_crate_virtual_rc,
                "Unable to create the virtual RC, Please try after some time"))

        })


        viewModel.otpDocverifyResult.observe(this, Observer {
            try
            {

                if(it.statusCode.equals("AL001"))
                {

                    if(diloge!=null)
                    {
                        diloge!!.dismiss()
                        pDialog.dismiss()

                    }


                    if (DashUtils.is_Null(it.param))
                    {
                        if(diloge!=null)
                        {
                            diloge!!.dismiss()
                        }

                        doc_id =  it.citizenDocInfo?.docId.toString()
                        mDlViewModel.getDlDetailsServiceV1(dl_number, dateValeMain.toString(),this)
                    }
                    else
                    {
                        if (pDialog.isShowing)
                        {
                            pDialog.dismiss()
                        }

                        if (!DashUtils.is_Null(it.param))
                        {
                            if(diloge!=null) {
                                diloge!!.dismiss()
                            }

                            pop_up_msg(this, it.param)
                        }
                        else
                        {
                            if(diloge!=null) {
                                diloge!!.dismiss()
                            }
                            pop_up_msg(
                                mContext, session.getPrefsData(LanguageConstants.unable_to_add_dl,
                                    "Unable to Create the Virtual DL, Please try after some time."
                                ))
                        }
                    }

                }
                else
                {
                    pDialog.dismiss()
                    Toast.makeText(this,it.statusDesc,Toast.LENGTH_LONG).show()
                }

            }
            catch (error: Exception)
            {
                if (pDialog.isShowing)
                {
                    pDialog.dismiss()
                }
                if(diloge!=null) {
                    diloge!!.dismiss()
                }
                pop_up_msg(
                    mContext, session.getPrefsData(LanguageConstants.unable_to_add_dl,
                        "Unable to Create the Virtual DL, Please try after some time."
                    ))

            }
        })
        viewModel.errDocMessResult.observe(this, Observer {

            Log.e("Test",it.toString())
            pDialog.dismiss()
            if(diloge!=null) {
                diloge!!.dismiss()
            }

            pop_up_msg(
                mContext, session.getPrefsData(LanguageConstants.unable_to_add_dl,
                    "Unable to Create the Virtual DL, Please try after some time."
                ))
        })



        viewModel.resendotpResponse.observe(this) {

            pDialog.dismiss()
            try
            {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {

                    Toast.makeText(this,
                        session.getPrefsData(LanguageConstants.LABEL_LOG_RESEND_OTP,
                            "We have resent the OTP to your Mobile Number"),Toast.LENGTH_LONG).show()

                }
                else if (!DashUtils.is_Null(it.statusDesc))
                {
                    Toast.makeText(this,it.statusDesc,Toast.LENGTH_LONG).show()

                } else {
                    pDialog.dismiss()
                    pop_up_msg(this,
                        session.getPrefsData(LanguageConstants.LABEL_LOG_INVALID_OTP,
                            "The OTP you entered is invalid, Please enter the correct OTP"))
                }


            } catch (error: Exception) {
                pDialog.dismiss()
                pop_up_msg(
                    this,
                    session.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_RESEND_OTP,
                        "Unable to resend the OTP, Please try after sometime.")
                )
            }

        }


        viewModel.resendotpError.observe(this) {
            pDialog.dismiss()
            pop_up_msg(
                this,
                session.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_RESEND_OTP,
                    "Unable to resend the OTP, Please try after sometime.")
            )
        }


    }

    private fun getID()
    {
        txtDlHolderName = findViewById(R.id.txt_dl_holder_name)
        txtLicAuthCode = findViewById(R.id.txt_lic_auth)
        txtVehicleClass = findViewById(R.id.txt_vehicle_class)
        txtLicValidityCode = findViewById(R.id.txt_lic_validity)
        txtLicAuthority = findViewById(R.id.txt_lic_authority)
        // llCreateDl = findViewById(R.id.ll_create_dl)
        txt_dl_number = findViewById(R.id.txt_dl_number)
        txtIssueDate = findViewById(R.id.txt_issue_date)
        owner_image = findViewById(R.id.owner_image)
        dl_layout = findViewById(R.id.dl_layout)
        dl_layout.visibility = View.INVISIBLE
        ll_create_dl = findViewById(R.id.ll_create_dl)
        viewChallanLl = findViewById(R.id.viewChallanLl)
        nexgenarrow = findViewById(R.id.nexgenarrow)
        tap_to_dl_impound = findViewById(R.id.tv_tap_check_dl)
        vehicleImpoundLl = findViewById(R.id.vehicleImpoundLl)
        transvalidity_tv = findViewById(R.id.transvalidity_tv)
        transport_layout = findViewById(R.id.transport_layout)

        tap_to_dl_impound.setOnClickListener {

            try
            {
                if (pDialog.isShowing)
                {
                    pDialog.dismiss()
                }
                pDialog.show()
				val mId = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID)
                val UserSessionManager = UserSessionManager(this@SearchDL)
                val jsonObject = JSONObject()
                jsonObject.put("dl_no", dl_number)
				jsonObject.put("did", mId)
                jsonObject.put("mid", UserSessionManager.getMobileNo())
                jsonObject.put("tid", UserSessionManager.getCitizenToken())
                jsonObject.put("recordId", UserSessionManager.getID().toLong())
                rcImpoundModel.getImpoundDl(jsonObject)
            }catch (e: Exception){
                e.printStackTrace()
            }

        }




        nexgenarrow.setOnClickListener(View.OnClickListener {

            finish()
        })

        //for crating the virtual DL-->
        ll_create_dl.setOnClickListener(View.OnClickListener {
            try
            {
                pop_up_dob_for_verifyDL(this, "DL Verification", dl_number, 0)

            }
            catch (e:Exception)
            {
                e.printStackTrace()
            }

        })

        //for creating view challan
        viewChallanLl.setOnClickListener {

            try
            {
                var doc_id:String = databaseHelper.getDocIdByDL(dl_number)
                if(!doc_id.equals("0"))
                {
                    val intent = Intent(this@SearchDL, ViewRcChallanActivity::class.java)
                    intent.putExtra("rcNo", dl_number.trim())
                    intent.putExtra("type", "DL")
                    startActivity(intent)
                }
                else
                {
                    pop_up_dob_for_verifyDL(this, "Challan DL Verification", dl_number, 1)

                }


            }
            catch (e:Exception)
            {
                e.printStackTrace()
            }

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

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )


        ok_button.setOnClickListener { d.dismiss()
            finish()}
        d.show()
    }

    fun decodeBase64Bitmap(encodedImage: String?): Bitmap? {
        try {
            val decodedString = Base64.decode(encodedImage, Base64.DEFAULT)
            return BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }


    override fun onBackPressed()
    {

        finish()
    }


    override fun mRecentSearchInterface(searchNumber: String?) {
        if (searchNumber != null) {

            // pop_up_dob(mContext, searchNumber)
            pDialog.show()
            getDOB(searchNumber)


        }
    }

    override fun OnDeletDLRecentSearch(searchNumber: String?) {
    }


    //diloge box for opening the date diloge for recent search -- >
    fun pop_up_dob(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.mvvm_dl_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val verify_card = d.findViewById(R.id.verify_card) as CardView
        val cancel = d.findViewById(R.id.cancel) as CardView

        val dobYear = d.findViewById(R.id.applicant_year) as EditText
        val dobMonth = d.findViewById(R.id.applicant_month) as EditText
        val dobDate = d.findViewById(R.id.applicant_date) as EditText

        cancel.setOnClickListener { d.dismiss() }
        verify_card.setOnClickListener {
            if (message != null) {

                pDialog = ProgressDialog(mContext)
                pDialog.setMessage(session.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
                pDialog.setCancelable(false)
                pDialog.setCanceledOnTouchOutside(false)
                pDialog.show()


                if (dobYear.text.toString().trim { it <= ' ' }.length != 0 &&
                        dobMonth.text.toString().trim { it <= ' ' }.length != 0 &&
                        dobDate.text.toString().trim { it <= ' ' }.length != 0
                ) {
                    var date_value = dobYear.text.toString()
                            .trim { it <= ' ' } + "-" + dobMonth.text.toString()
                            .trim { it <= ' ' } + "-" + dobDate.text.toString()
                            .trim { it <= ' ' }

                    d.dismiss()
                    pDialog.show()
                    mDlViewModel.getDlDetailsServiceV1(message, date_value.toString(),this)

                } else {
                    Toast.makeText(this, "Please enter the valid dob", Toast.LENGTH_SHORT).show()
                }
            }

        }
        d.show()
    }

    // POP UP diloge for virtual DL-->
    fun pop_up_dob_for_verifyDL(context: Context?, message: String?, dl_number: String, forChallan: Int) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.mvvm_dl_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.window!!.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        val verify_card = d.findViewById(R.id.verify_card) as CardView
        val cancel = d.findViewById(R.id.cancel) as CardView
        val dobYear = d.findViewById(R.id.applicant_year) as EditText
        val dobMonth = d.findViewById(R.id.applicant_month) as EditText
        val dobDate = d.findViewById(R.id.applicant_date) as EditText
        val dob_cal = d.findViewById(R.id.dob_cal) as ImageView

        val head = d.findViewById(R.id.head) as TextView
        val verify_text_view = d.findViewById(R.id.verify_text_view) as TextView
        val cancle_txt = d.findViewById(R.id.cancle_txt) as TextView

        head.text = session.getPrefsData(LanguageConstants.verify_your_dl,"Verify your DL")
        verify_text_view.text = session.getPrefsData(LanguageConstants.VAHAN_BTN_VERIFY,"Verify")
        cancle_txt.text = session.getPrefsData(LanguageConstants.BUTTON_CANCEL,"Cancel")

        val dob_title = d.findViewById(R.id.dob_badge) as TextView
        dob_title.text = session.getPrefsData(LanguageConstants.EDIT_DL_SERV_DOB,"Please Enter Date of Birth")

        val dateSetListenerDialog = object : DatePickerDialog.OnDateSetListener {
            override fun onDateSet(
                    view: DatePicker, year: Int, monthOfYear: Int,
                    dayOfMonth: Int
            ) {
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format("dd", cal.getTime()) as String
                val month = DateFormat.format("MM", cal.getTime()) as String
                val year = DateFormat.format("yyyy", cal.getTime()) as String

                try {
                    dobDate.setText(day)
                    dobMonth.setText(month)
                    dobYear.setText(year)
                    dobDate.clearFocus()
                    dobMonth.clearFocus()
                    dobYear.clearFocus()


                } catch (erro: Exception) {

                }

            }
        }

        dob_cal.setOnClickListener(object : View.OnClickListener {
            override fun onClick(view: View) {
                val mDatePicker = DatePickerDialog(
                        mContext,
                        dateSetListenerDialog,
                        cal.get(Calendar.YEAR),
                        cal.get(Calendar.MONTH),
                        cal.get(Calendar.DAY_OF_MONTH)
                )
                mDatePicker.datePicker.maxDate = System.currentTimeMillis()
                mDatePicker.show()
            }
        })

        dobDate.setOnEditorActionListener(TextView.OnEditorActionListener { v, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH ||
                    actionId == EditorInfo.IME_ACTION_DONE || event != null &&
                    event.action == KeyEvent.ACTION_DOWN &&
                    event.keyCode == KeyEvent.KEYCODE_ENTER
            ) {
                true
            } else false
        })

        dobDate.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (s.length >= 2) {
                    dobMonth.isFocusableInTouchMode = true
                }
            }

            override fun afterTextChanged(s: Editable) {
            }
        })

        dobDate.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
                dobDate.requestFocus()
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (start == 1 && before == 0) {
                    dobMonth.requestFocus()
                }
                if (s.toString().trim { it <= ' ' }.length == 2) {
                    val value = s.toString().trim { it <= ' ' }.toInt()
                    if (value == 0 || value > 31) {
                        dobDate.setText("")
                    }
                }
            }

            override fun afterTextChanged(s: Editable) {}
        })


        dobMonth.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (s.length >= 2) {
                    dobYear.isFocusableInTouchMode = true
                }
            }

            override fun afterTextChanged(s: Editable) {}
        })

        dobMonth.setOnKeyListener { v, keyCode, event -> //You can identify which key pressed buy checking keyCode value with KeyEvent.KEYCODE_
            if (keyCode == KeyEvent.KEYCODE_DEL) {
                if (dobMonth.text.length == 0) //this is for backspace
                    dobDate.requestFocus()
            }
            false
        }
        dobMonth.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
                dobMonth.requestFocus()
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (start == 1 && before == 0) {
                    dobYear.requestFocus()
                }
                if (s.toString().trim { it <= ' ' }.length == 2) {
                    val value = s.toString().trim { it <= ' ' }.toInt()
                    if (value == 0 || value > 12) {
                        dobMonth.setText("")
                    }
                }
            }

            override fun afterTextChanged(s: Editable) {}
        })

        cancel.setOnClickListener { d.dismiss() }
        verify_card.setOnClickListener {

            if (message != null) {

                pDialog = ProgressDialog(mContext)
                pDialog.setMessage("Please wait...")

                pDialog.setCancelable(false)
                pDialog.setCanceledOnTouchOutside(false)

                if (!(!dobYear.text.toString().trim { it <= ' ' }.isNotEmpty() || !dobMonth.text.toString().trim { it <= ' ' }.isNotEmpty() || !dobDate.text.toString().trim { it <= ' ' }.isNotEmpty()))
                {
                    if (forChallan ==1)
                    {
                        var date_value = dobYear.text.toString().trim { it <= ' ' } + "-" + dobMonth.text.toString().trim { it <= ' ' } + "-" + dobDate.text.toString().trim { it <= ' ' }
                        dateValeMain = changedateformat1(dateValeMain.trim())

                        if (date_value == dateValeMain)
                        {
                            d.dismiss()
                            val intent = Intent(this@SearchDL, ViewRcChallanActivity::class.java)
                            intent.putExtra("rcNo", dl_number.trim())
                            intent.putExtra("type", "DL")
                            startActivity(intent)
                        }
                        else
                        {
                            Toast.makeText(this,
                                session.getPrefsData(LanguageConstants.please_enter_valid_dob,"Please enter the valid dob"),
                                Toast.LENGTH_SHORT).show()
                        }
                    }
                    else
                    {
                        var date_value = dobYear.text.toString().trim { it <= ' ' } + "-" + dobMonth.text.toString().trim { it <= ' ' } + "-" + dobDate.text.toString().trim { it <= ' ' }

                        dateValeMain = changedateformat1(dateValeMain.trim())
                        if (date_value == dateValeMain)
                        {
                            d.dismiss()
                            pDialog.show()
                            //0023
                          //  mDlViewModel.CreateVirtualDL(userSessionManager.getID(), dl_number, dateValeMain,this)

                            viewModel.sendOtpForRCVerify(this,userSessionManager.getMobileNo(),2)

                        }
                        else
                        {
                            Toast.makeText(this,
                                session.getPrefsData(LanguageConstants.please_enter_valid_dob,"Please enter the valid dob"),
                                Toast.LENGTH_SHORT).show()
                        }
                    }
                } else {
                    Toast.makeText(this,
                        session.getPrefsData(LanguageConstants.please_enter_valid_dob,"Please enter the valid dob"),
                        Toast.LENGTH_SHORT).show()
                }
            }
        }
        d.show()
    }

    fun confirmation(context: Context?, message: String?,doc_number: String?, dlobj: DldetobjX,doc_id: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )
        txt_dialog.text = message
        //txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_virt_dl_cret_succ, "Virtual DL Successfully Created")

        ok_button.setOnClickListener {
            d.dismiss()
            try
            {
                //  var str:String = doc_number.toString().replace("\\s".toRegex(), "")
                var result:Long = databaseHelper.saveDLDetails(doc_number, dlobj,doc_id,sutils.dateformat_for_dl(dlobj.bioObj.bioDob.toString()))
                if(result>-1)
                {

                }

                var intent = Intent(this, DLVirtualRcScreen::class.java)
                startActivity(intent)
                //overridePendingTransition(R.anim.activity_in, R.anim.activity_out)
            } catch (error: Exception) {
                error.printStackTrace()
            }
        }
        d.show()
    }



    fun getDOB(dl: String) {
        val mId = Settings.Secure.getString(this.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(this)
        var currentTime: String = System.currentTimeMillis().toString()
        val mDlService = DlService.getInstance(mContext)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                DlUtilFields.getRequestParamV1(dl, null,mContext,mId,UserSessionManager.getMobileNo()).toString()
        )
        val response = mDlService.getDlDetailsForRecentSearch(NapixCons.getNexgenNrapi()+ APIController.getInstance().GetLicenceDetails(),requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {
                try {
                    val res = response?.body()
                    var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {

                                SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(java.util.Base64.getDecoder().decode(res?.data))
                                ).toString()
                            } else {
                                SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                            }
                    //     Log.d("getDlDetails", decryptedString)
                    val gson = Gson()
                    val mDLServiceModelForRecentSear: DLServiceModelForRecentSear =
                            gson.fromJson(
                                    decryptedString.toString(),
                                    DLServiceModelForRecentSear::class.java
                            )
                    if(mDLServiceModelForRecentSear.errorcd==1)
                    {
                        mDlViewModel.getDlDetailsServiceV1(dl, mDLServiceModelForRecentSear.bioObj?.bioDob.toString(),mContext)
                    }

/*
                    if(response.body()?.errorcd==1)
                    {
                        mDlViewModel.getDlDetailsServiceV1(dl, response.body()?.bioObj?.bioDob.toString())
                    }
*/
                } catch (erro: Exception) {
                    //     Log.d("getDlDetails-", erro.localizedMessage)
                    erro.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable?) {

                //      Log.e("Fails", t.toString())
                pDialog.dismiss()

            }
        })
    }




    // diloge box for entered the dob --

    fun popDobForDL(context: Context?, dl_number: String) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.mvvm_dl_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.window!!.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        val verify_card = d.findViewById(R.id.verify_card) as CardView
        val cancel = d.findViewById(R.id.cancel) as CardView
        val dobYear = d.findViewById(R.id.applicant_year) as EditText
        val dobMonth = d.findViewById(R.id.applicant_month) as EditText
        val dobDate = d.findViewById(R.id.applicant_date) as EditText
        val dob_cal = d.findViewById(R.id.dob_cal) as ImageView

        val head = d.findViewById(R.id.head) as TextView
        val verify_text_view = d.findViewById(R.id.verify_text_view) as TextView
        val cancle_txt = d.findViewById(R.id.cancle_txt) as TextView

        head.text = session.getPrefsData(LanguageConstants.verify_your_dl,"Verify your DL")
        verify_text_view.text = session.getPrefsData(LanguageConstants.VAHAN_BTN_VERIFY,"Verify")
        cancle_txt.text = session.getPrefsData(LanguageConstants.BUTTON_CANCEL,"Cancel")

        val dob_title = d.findViewById(R.id.dob_badge) as TextView
        dob_title.text = session.getPrefsData(LanguageConstants.EDIT_DL_SERV_DOB,"Please Enter Date of Birth")

        val dateSetListenerDialog = object : DatePickerDialog.OnDateSetListener {
            override fun onDateSet(
                    view: DatePicker, year: Int, monthOfYear: Int,
                    dayOfMonth: Int
            ) {
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format("dd", cal.getTime()) as String
                val month = DateFormat.format("MM", cal.getTime()) as String
                val year = DateFormat.format("yyyy", cal.getTime()) as String

                try {
                    dobDate.setText(day)
                    dobMonth.setText(month)
                    dobYear.setText(year)
                    dobDate.clearFocus()
                    dobMonth.clearFocus()
                    dobYear.clearFocus()


                } catch (erro: Exception) {

                }

            }
        }

        dob_cal.setOnClickListener(object : View.OnClickListener {
            override fun onClick(view: View) {
                val mDatePicker = DatePickerDialog(
                        mContext,
                        dateSetListenerDialog,
                        cal.get(Calendar.YEAR),
                        cal.get(Calendar.MONTH),
                        cal.get(Calendar.DAY_OF_MONTH)
                )
                mDatePicker.datePicker.maxDate = System.currentTimeMillis()
                mDatePicker.show()
            }
        })

        dobDate.setOnEditorActionListener(TextView.OnEditorActionListener { v, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH ||
                    actionId == EditorInfo.IME_ACTION_DONE || event != null &&
                    event.action == KeyEvent.ACTION_DOWN &&
                    event.keyCode == KeyEvent.KEYCODE_ENTER
            ) {
                true
            } else false
        })

        dobDate.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (s.length >= 2) {
                    dobMonth.isFocusableInTouchMode = true
                }
            }

            override fun afterTextChanged(s: Editable) {
            }
        })

        dobDate.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
                dobDate.requestFocus()
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (start == 1 && before == 0) {
                    dobMonth.requestFocus()
                }
                if (s.toString().trim { it <= ' ' }.length == 2) {
                    val value = s.toString().trim { it <= ' ' }.toInt()
                    if (value == 0 || value > 31) {
                        dobDate.setText("")
                    }
                }
            }

            override fun afterTextChanged(s: Editable) {}
        })


        dobMonth.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (s.length >= 2) {
                    dobYear.isFocusableInTouchMode = true
                }
            }

            override fun afterTextChanged(s: Editable) {}
        })

        dobMonth.setOnKeyListener { v, keyCode, event -> //You can identify which key pressed buy checking keyCode value with KeyEvent.KEYCODE_
            if (keyCode == KeyEvent.KEYCODE_DEL) {
                if (dobMonth.text.length == 0) //this is for backspace
                    dobDate.requestFocus()
            }
            false
        }
        dobMonth.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
                dobMonth.requestFocus()
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (start == 1 && before == 0) {
                    dobYear.requestFocus()
                }
                if (s.toString().trim { it <= ' ' }.length == 2) {
                    val value = s.toString().trim { it <= ' ' }.toInt()
                    if (value == 0 || value > 12) {
                        dobMonth.setText("")
                    }
                }
            }

            override fun afterTextChanged(s: Editable) {}
        })

        cancel.setOnClickListener {
            d.dismiss()
            finish()
        }
        verify_card.setOnClickListener {


            pDialog = ProgressDialog(mContext)
            pDialog.setMessage("Please wait...")
            pDialog.setCancelable(false)
            pDialog.setCanceledOnTouchOutside(false)

            if (!(!dobYear.text.toString().trim { it <= ' ' }.isNotEmpty() || !dobMonth.text.toString().trim { it <= ' ' }.isNotEmpty() || !dobDate.text.toString().trim { it <= ' ' }.isNotEmpty()))
            {
                var date_value =
                        dobYear.text.toString().trim { it <= ' ' } + "-" + dobMonth.text.toString().trim { it <= ' ' } + "-" + dobDate.text.toString().trim { it <= ' ' }

                //   Log.e("DateFormat -->",dateValeMain.trim())
                //   Log.e("DateFormat -->",changedateformat1(dateValeMain.trim()))
                //   dateValeMain = changedateformat1(dateValeMain.trim())
                d.dismiss()
                pDialog.show()
                mDlViewModel.getDlDetailsServiceV4(dl_number_intent,date_value,this)

            } else {
                Toast.makeText(this,
                    session.getPrefsData(LanguageConstants.EDIT_DL_SERV_DOB,
                        "Please enter the valid dob"), Toast.LENGTH_SHORT).show()

            }

        }
        d.show()
    }



    fun popUpMsgImpound(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView

        //parivahan.text = session.getPrefsData( LanguageKey.label_log_mparivahan,"mParivahan")
        //ok_button.text = session.getPrefsData( LanguageKey.btn_ok,"OK")

        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )
        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

}
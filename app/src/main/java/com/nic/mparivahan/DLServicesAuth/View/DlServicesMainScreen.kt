package com.nic.mparivahan.DLServicesAuth.View


import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.format.DateFormat
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.Window
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageChange.Companion.dlServiceMainScreen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.DLServicesAuth.Model.Eligible.DLEligibleMasterData
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils.Companion.checkFutureDate
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils.Companion.checkFutureDateDLRenweal
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils.Companion.getSmallerDate
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityDlServciesMainViewScreenBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.sarathithreeservices.adharmobile.MobUpdateAdhar
import org.json.JSONObject
import java.text.FieldPosition
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.util.Calendar
import java.util.Date
import java.util.Locale

class DlServicesMainScreen : BaseActivity() {

    private lateinit var sarthiSession: SarthiSession
    lateinit var binding: ActivityDlServciesMainViewScreenBinding
    lateinit var databaseHelper: DatabaseHelper
    lateinit var arrayList: ArrayList<Document>
    var cal = Calendar.getInstance()
    lateinit var pDialog: ProgressDialog
    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var retrofitService: DlServiceInt
    lateinit var dlDetails: DldetobjX
    lateinit var dl_number: EditText
    lateinit var dl_dob: TextView
    private lateinit var formated_date: String
    var dlservicesValidationdto: DLEligibleMasterData.DlservicesValidationdto? = null
    lateinit var rto_code: String
    lateinit var select_Value: String
    lateinit var sahi_session: SarthiSession
    lateinit var bioRecGenesis: String

    lateinit var langSession: LanguageKeySession
    var multiCheck = MultiServiceConstants.valid

    private var isDateError = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding =
            DataBindingUtil.setContentView(this, R.layout.activity_dl_servcies_main_view_screen)
        sahi_session = SarthiSession(this)
        langSession = LanguageKeySession(this)

        initView()
        listener()
        initViewModel()

        binding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        // Multi Service Changes
        binding.multiHead.serviceLabelDl.visibility = View.GONE
        if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
            binding.multiHead.serviceLabel.text = langSession.getPrefsData(
                LanguageConstants.dl_services,
                getString(R.string.dl_services)
            )!!
            binding.multiHead.serviceLabel.paintFlags =
                binding.multiHead.serviceLabel.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        } else {
            binding.multiHead.serviceLabel.text = sarthiSession.getName()
            binding.multiHead.plusIcons.visibility = View.GONE

        }

        binding.multiHead.serviceLabel.setOnClickListener {

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                val d = Dialog(this)
                d.setContentView(R.layout.layout_multi)
                d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


                val service_label_cross = d.findViewById(R.id.service_label_cross) as ImageView
                val pop_up_close = d.findViewById(R.id.pop_up_close) as TextView
                val service_label_list = d.findViewById(R.id.service_label_list) as TextView
                val service_label_list_serial =
                    d.findViewById(R.id.service_label_list_serial) as TextView

                val dl_services = d.findViewById(R.id.dl_services) as TextView

                pop_up_close.text = langSession.getPrefsData(LanguageConstants.BTN_OK, "OK")

                dl_services.text = langSession.getPrefsData(
                    LanguageConstants.TITLE_DL_SERVICES,
                    "Driving Licence Services"
                )

                service_label_cross.setOnClickListener {
                    d.dismiss()
                }

                service_label_list_serial.setText(R.string.multi_string_serial)

                var str = langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_DUPL_DL,
                    MultiServiceConstants.DL_DUPLICATE_NEW
                ) + "\n" + langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                    MultiServiceConstants.DL_RENEWAL_NEW
                ) + "\n" + langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                    MultiServiceConstants.DL_COA_NEW
                ) + "\n" + langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                    MultiServiceConstants.DL_REPLACEMENT_NEW
                ) + "\n" + langSession.getPrefsData(
                    LanguageConstants.hill_region_title,
                    MultiServiceConstants.DL_HILL_REGION_NEW
                ) + "\n" + langSession.getPrefsData(
                    LanguageConstants.change_name_dl,
                    MultiServiceConstants.DL_CHANGE_NAME_NEW
                ) + "\n" + langSession.getPrefsData(
                    LanguageConstants.change_birth_dl,
                    MultiServiceConstants.DL_CHANGE_DOB_NEW
                ) + "\n" + langSession.getPrefsData(
                    LanguageConstants.LABEL_INTERNATIONAL_DRIV_PERMIT,
                    MultiServiceConstants.DL_IDP_NEW
                )

                //service_label_list.setText(R.string.multi_string)
                service_label_list.text = str
                pop_up_close.setOnClickListener {
                    d.dismiss()
                }

                val window: Window = d.window!!
                window.setGravity(Gravity.TOP)

                window.setLayout(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                d.show()
            }
        }
    }

    private fun initView() {

        databaseHelper = DatabaseHelper.getInstance(this)
        sarthiSession = SarthiSession(this)
        dlServiceMainScreen(this, binding)

        retrofitService = DlServiceInt.getDlInstance(this@DlServicesMainScreen)

        binding.txtDlService.text = sarthiSession.getName()

        setDlDetails()

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

    }

    private fun initViewModel() {
        dlServicesViewModel.dlService_Livedata.observe(this) {
            //Log.d("dlService_Livedata", it.toString())

            try {
                bioRecGenesis = it.dldetobj[0].bioObj.bioRecGenesis

                // Log.d("bioRecGenesis",bioRecGenesis)

                if (it.dldetobj[0].bioObj.bioApplicantCatg.isNullOrEmpty()) {
                    sahi_session.saveAppCatValue(MultiServiceConstants.ZERO)
                } else {
                    sahi_session.saveAppCatValue(it.dldetobj[0].bioObj.bioApplicantCatg!!.trim())
                }

                if (it.dldetobj[0].errorcd == 0 || it.dldetobj[0].errorcd == 1) {
                    if (sarthiSession.getCode() == MultiServiceConstants.TZF) {
                        pDialog.dismiss()
                        dlDetails = it.dldetobj[0]
                        /*
                                                val dlMobileUpdate = SarathiMobileUpdateActivity()
                                                dlMobileUpdate.start(this, dlDetails)
                        */
                        // Aadhar Mobile Changes
                        try {
                            val intent = Intent(this, MobUpdateAdhar::class.java)
                            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
                            intent.putExtra(MultiServiceConstants.DL, dlDetails.bioObj.bioDlno)
                            intent.putExtra(
                                MultiServiceConstants.dob,
                                formatdate(dlDetails.bioObj.bioDob)
                            )
                            startActivity(intent)

                        } catch (e: Exception) {
                        }

                    } else {
                        if (select_Value == MultiServiceConstants.ZERO) {

                            if (databaseHelper.getDLDetailsList() != null) {

                                binding.dlVirtual.visibility = View.VISIBLE
                                var dlList = databaseHelper.getDLDetailsList()
                                dlDetails = it.dldetobj[0]

                                if (dlList[0].docnumber!!.trim() == dlList[0].dob!!.trim()) {
                                    dlServicesViewModel.getLastEndorsedRTO(
                                        this@DlServicesMainScreen,
                                        dlList[0].docnumber!!.trim().trim(),
                                        changeDlDate1(databaseHelper.dlDetailsList[0].dldetails!!.bioObj.bioDob.trim())
                                    )
                                } else {
                                    dlServicesViewModel.getLastEndorsedRTO(
                                        this@DlServicesMainScreen,
                                        dlList[0].docnumber!!.trim(),
                                        changeDlDate1(dlList[0].dob!!)
                                    )
                                }

                                // need to last end rto -->
                                /*
                                                                val randam_key2: Int = DlServicesUtilFields.getRandomIntegerBetweenRange(9999.0, 99999.0)
                                                                val random_key: String = DlServicesUtilFields.generate_random_key(randam_key2).toString().trim()

                                                                dlServicesViewModel.getLastEndorsedRTO(
                                                                    dlList[0].docnumber!!,
                                                                    dlList[0].dob!!,
                                                                    random_key,
                                                                    randam_key2
                                                                );
                                */

                            }
                        } else {
                            // need to last end rto -->
                            dlDetails = it.dldetobj[0]
                            dlServicesViewModel.getLastEndorsedRTO(
                                this@DlServicesMainScreen,
                                dl_number.text.toString(),
                                dl_dob.text.toString()
                            )

                            /*
                            val randam_key2: Int = DlServicesUtilFields.getRandomIntegerBetweenRange(9999.0, 99999.0)
                            val random_key: String = DlServicesUtilFields.generate_random_key(randam_key2).toString().trim()
                            dlServicesViewModel.getLastEndorsedRTO(
                            dl_number.text.toString(),
                            dl_dob.text.toString(),
                            random_key,
                            randam_key2
                            );
                            */
                        }
                    }


                } else {
                    pDialog.dismiss();
                    //pop_up_msg(getString(R.string.no_Details_are_avail))
                    pop_up_msg(
                        langSession.getPrefsData(
                            LanguageConstants.NO_DETAILS,
                            getString(R.string.no_Details_are_avail)
                        )!!
                    )
                }

            } catch (e: Exception) {
                pDialog.dismiss()
                //Log.d("it.toString()", it.toString())
                pop_up_msg(
                    langSession.getPrefsData(
                        LanguageConstants.KINDLY_ENTER_CORRECT_DETAILS,
                        getString(R.string.kindly_enter_correct_Details)
                    )!!
                )
            }
        }


        dlServicesViewModel.dlService_LivedataError.observe(this) {
            pDialog.dismiss();
            //Log.e("dlService_LivedataError", it.toString())
            pop_up_msg(
                langSession.getPrefsData(
                    LanguageConstants.LABEL_WENT_WRONG,
                    getString(R.string.something_please_try_after_some_time)
                )!!
            )
        }

        dlServicesViewModel.dlRto.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            try {
                if (it.status_code == "00" && it.status_desc == "success") {
                    var result = it.Result
                    if (result != null) {
                        rto_code = result[0].rtoCode!!

                        if (sahi_session.getStateCode() == MultiServiceConstants.DL) {
                            dlServicesViewModel.dlEligibleRequest(
                                this@DlServicesMainScreen, result[0].dlno.toString(),
                                result[0].applDateOfBirth.toString(), "DL3", "G"
                            )
                        } else {
                            dlServicesViewModel.dlEligibleRequest(
                                this@DlServicesMainScreen, result[0].dlno.toString(),
                                result[0].applDateOfBirth.toString(), rto_code, "G"
                            )
                        }
                    }
                } else {
                    pDialog.dismiss()
                    pop_up_msg(it.ReqStatus.toString())
                }
            } catch (e: Exception) {
                pDialog.dismiss()
                pop_up_msg(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_WENT_WRONG,
                        getString(R.string.something_please_try_after_some_time)
                    )!!
                )
            }
        })

        dlServicesViewModel.dlRtoerror.observe(this, androidx.lifecycle.Observer {

            try {
                pDialog.dismiss()
//                Log.d("respnse", it.toString())
                var jsonVal = it.toString()
                val obj = JSONObject(jsonVal)
                pop_up_msg(obj.getString(MultiServiceConstants.Result))

            } catch (t: Exception) {
                pop_up_msg(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_WENT_WRONG,
                        getString(R.string.something_please_try_after_some_time)
                    )!!
                )
            }
        })

        dlServicesViewModel.errorMessage.observe(this, androidx.lifecycle.Observer {
            pop_up_msg(
                langSession.getPrefsData(
                    LanguageConstants.LABEL_WENT_WRONG,
                    getString(R.string.something_please_try_after_some_time)
                )!!
            )
        })


        dlServicesViewModel.dlservice.observe(this) {

            try {

                pDialog.dismiss()

                // Multi service changes
                val multiList: ArrayList<String> = ArrayList()

                if (!it.Result?.get(0)?.eligibleDLSerList?._513.isNullOrEmpty()) {
                    multiList.add(
                        langSession.getPrefsData(
                            LanguageConstants.CHECK_DL_SERV_DUPL_DL,
                            MultiServiceConstants.DL_DUPLICATE_NEW
                        )!!
                    )
                }

                if (!it.Result?.get(0)?.eligibleDLSerList?._514.isNullOrEmpty()) {
                    multiList.add(
                        langSession.getPrefsData(
                            LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                            MultiServiceConstants.DL_RENEWAL_NEW
                        )!!
                    )
                }

                if (!it.Result?.get(0)?.eligibleDLSerList?._515.isNullOrEmpty()) {

                    multiList.add(
                        langSession.getPrefsData(
                            LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                            MultiServiceConstants.DL_COA_NEW
                        )!!
                    )
                }

                if (!it.Result?.get(0)?.eligibleDLSerList?._516.isNullOrEmpty()) {

                    multiList.add(
                        langSession.getPrefsData(
                            LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                            MultiServiceConstants.DL_REPLACEMENT_NEW
                        )!!
                    )
                }

                if (!it.Result?.get(0)?.eligibleDLSerList?._523.isNullOrEmpty()) {

                    multiList.add(
                        langSession.getPrefsData(
                            LanguageConstants.CHECK_DL_SERV_EXTRACT_DL,
                            MultiServiceConstants.DL_EXTRACT_NEW
                        )!!
                    )
                }

                if (!it.Result?.get(0)?.eligibleDLSerList?._524.isNullOrEmpty()) {

                    multiList.add(
                        langSession.getPrefsData(
                            LanguageConstants.hill_region_title,
                            MultiServiceConstants.DL_HILL_REGION_NEW
                        )!!
                    )
                }

                if (!it.Result?.get(0)?.eligibleDLSerList?._537.isNullOrEmpty()) {
                    multiList.add(
                        langSession.getPrefsData(
                            LanguageConstants.revalidtion_expired_dl,
                            MultiServiceConstants.DL_RENEWAL_EXPIRED
                        )!!
                    )
                }

                if (!it.Result?.get(0)?.eligibleDLSerList?._526.isNullOrEmpty()) {

                    multiList.add(
                        langSession.getPrefsData(
                            LanguageConstants.change_name_dl,
                            MultiServiceConstants.DL_CHANGE_NAME_NEW
                        )!!
                    )
                }

                if (!it.Result?.get(0)?.eligibleDLSerList?._548.isNullOrEmpty()) {

                    multiList.add(
                        langSession.getPrefsData(
                            LanguageConstants.change_birth_dl,
                            MultiServiceConstants.DL_CHANGE_DOB_NEW
                        )!!
                    )
                }

                if (!it.Result?.get(0)?.eligibleDLSerList?._548.isNullOrEmpty()) {

                    multiList.add(
                        langSession.getPrefsData(
                            LanguageConstants.change_birth_dl,
                            MultiServiceConstants.DL_CHANGE_DOB_NEW
                        )!!
                    )
                }

                if (!it.Result?.get(0)?.eligibleDLSerList?._528.isNullOrEmpty()) {

                    multiList.add(
                        langSession.getPrefsData(
                            LanguageConstants.PHOTO_SIGNATURE,
                            MultiServiceConstants.CHANGE_PHOTO_SIGNATURE
                        )!!
                    )
                }

                if (it.status_desc.isNullOrEmpty()) {
                    if (it.ReqStatus.isNullOrEmpty()) {
                        pop_up_msg(getString(R.string.no_Details_are_avail))
                    } else {
                        pop_up_msg(it.ReqStatus!!)
                    }
                } else {

                    if (it.status_desc != null) {

                        if (it.status_code.equals(MultiServiceConstants.DZ) && it.status_desc.equals(
                                MultiServiceConstants.success
                            )
                        ) {

                            if (it.Result?.get(0)?.AllowIDPfromIndEmb.isNullOrEmpty()) {
                                sahi_session.saveIdpValue(MultiServiceConstants.false_flag)
                            } else {
                                if (it.Result?.get(0)?.AllowIDPfromIndEmb.equals(
                                        "YES",
                                        ignoreCase = true
                                    )
                                ) {
                                    sahi_session.saveIdpValue(MultiServiceConstants.true_flag)
                                } else {
                                    sahi_session.saveIdpValue(MultiServiceConstants.false_flag)
                                }
                            }

                            if (it.Msg.isNullOrEmpty() || it.Msg.equals("allowed") || it.Msg.equals(
                                    "Allowed"
                                )
                            ) {

                                if (sarthiSession.getCode()
                                        .equals(SContant.DL_EXTRACT_CODE, true)
                                ) {
                                    Log.e(
                                        MultiServiceConstants.dl_ex_case,
                                        MultiServiceConstants.dl_ex_case_allow
                                    )
                                    allowService(multiList)
                                }

                                if (sarthiSession.getCode()
                                        .equals(SContant.PHOTO_SIGNATURE, true)
                                ) {

                                    if (validate_dl(
                                            dlDetails.dlobj.dlNtValdtoDt,
                                            dlDetails.dlobj.dlTrValdtoDt
                                        )
                                    ) {
                                        if (!it.Result?.get(0)?.eligibleDLSerList?._528.isNullOrEmpty()) {
                                            allowService(multiList)
                                        } else {
                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_PHOTO_NOT_ALLOWED_,
                                                    getString(R.string.dl_photo_not_allowed)
                                                )!!
                                            )
                                            pop_up_msg("Change Of Photo and Signature in DL Service is not allowed for your Driving Licence.\n In case of any issue kindly mail us at helpdesk-sarathi@gov.in or call on +91-0120-4925505")
                                        }
                                    } else {
                                        if (isDateError) {
                                            pop_up_msg("Service is temporary unavailable.\nTry After some time") // 👈 new message
                                        } else {
                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_PHOTO_EXPIRED,
                                                    getString(R.string.change_photo_not_allowed)
                                                )!!
                                            )
                                        }
                                    }
                                }

                                if (sarthiSession.getCode().equals(SContant.DL_CHANGE_NAME, true)) {

                                    if (validate_dl(
                                            dlDetails.dlobj.dlNtValdtoDt,
                                            dlDetails.dlobj.dlTrValdtoDt
                                        )
                                    ) {
                                        if (!it.Result?.get(0)?.eligibleDLSerList?._526.isNullOrEmpty()) {
                                            Log.e(
                                                MultiServiceConstants.dl_name_case,
                                                MultiServiceConstants.dl_case_allow
                                            )
                                            allowService(multiList)
                                        } else {
                                            pop_up_msg(getString(R.string.name_dl_not_allowed))
                                        }
                                    } else {
                                        if (isDateError) {
                                            pop_up_msg("Service is temporary unavailable.\nTry After some time") // 👈 new message
                                        } else {
                                            Log.e(
                                                MultiServiceConstants.dl_name_case,
                                                MultiServiceConstants.dl_name_case_not_allow
                                            )

                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_DDL_EXPIRED,
                                                    getString(R.string.change_name_not_allowed)
                                                )!!
                                            )
                                        }
                                    }
                                }

                                if (sarthiSession.getCode()
                                        .equals(SContant.DUPLICATE_DL_CODE, true)
                                ) {

                                    if (validate_dl(
                                            dlDetails.dlobj.dlNtValdtoDt,
                                            dlDetails.dlobj.dlTrValdtoDt
                                        )
                                    ) {
                                        if (!it.Result?.get(0)?.eligibleDLSerList?._513.isNullOrEmpty()) {
                                            Log.e(
                                                MultiServiceConstants.dl_dup_case,
                                                MultiServiceConstants.dl_case_allow
                                            )
                                            allowService(multiList)
                                        } else {

                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_DUPLICATE_DL_NOT_ALLOWED_,
                                                    getString(R.string.dup_dl_not_allowed)
                                                )!!
                                            )
                                        }
                                    } else {
                                        if (isDateError) {
                                            pop_up_msg("Service is temporary unavailable.\nTry After some time") // 👈 new message
                                        } else {
                                            Log.e(
                                                MultiServiceConstants.dl_dup_case,
                                                MultiServiceConstants.dl_dup_case_not_allow
                                            )

                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_DDL_EXPIRED,
                                                    getString(R.string.dup_dl_not_allowed2)
                                                )!!
                                            )

                                        }
                                    }
                                }

                                if (sarthiSession.getCode()
                                        .equals(SContant.SERVICE_IDP_OF_DL_CODE, true)
                                ) {

                                    if (validate_dl(
                                            dlDetails.dlobj.dlNtValdtoDt,
                                            dlDetails.dlobj.dlTrValdtoDt
                                        )
                                    ) {
                                        if (!it.Result?.get(0)?.eligibleDLSerList?._513.isNullOrEmpty()) {
                                            Log.e(
                                                MultiServiceConstants.SERVICE_IDP_OF_DL,
                                                MultiServiceConstants.dl_case_allow
                                            )
                                            allowService(multiList)
                                        } else {
                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_IDP_NOT_ALLOWED_,
                                                    getString(R.string.idp_dl_not_allowed)
                                                )!!
                                            )

                                        }
                                    } else {
                                        if (isDateError) {
                                            pop_up_msg("Service is temporary unavailable.\nTry After some time") // 👈 new message
                                        } else {
                                            Log.e(
                                                "SERVICE_IDP_OF_DL",
                                                "SERVICE_IDP_OF_DL -->  NOT allowed"
                                            )
                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_IDP_EXPIRED,
                                                    getString(R.string.idp_dl_not_allowed2)
                                                )!!
                                            )
                                        }
                                    }
                                }

                                if (sarthiSession.getCode()
                                        .equals(SContant.DL_REPLACEMENT_CODE, true)
                                ) {
                                    if (validate_dl(
                                            dlDetails.dlobj.dlNtValdtoDt,
                                            dlDetails.dlobj.dlTrValdtoDt
                                        )
                                    ) {
                                        if (!it.Result?.get(0)?.eligibleDLSerList?._513.isNullOrEmpty()) {
                                            Log.e(
                                                MultiServiceConstants.DL_REPLACEMENT,
                                                MultiServiceConstants.dl_case_allow
                                            )
                                            allowService(multiList)
                                        } else {
                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_REPLACE_DL_NOT_ALLOWED,
                                                    getString(R.string.rep_dl_not_allowed)
                                                )!!
                                            )
                                        }
                                    } else {
                                        if (isDateError) {
                                            pop_up_msg("Service is temporary unavailable.\nTry After some time") // 👈 new message
                                        } else {
                                            Log.e(
                                                MultiServiceConstants.DL_REPLACEMENT,
                                                MultiServiceConstants.DL_REPLACEMENT_NO
                                            )
                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_REPLACEMENT_EXPIRED,
                                                    getString(R.string.rep_dl_not_allowed2)
                                                )!!
                                            )

                                        }
                                    }
                                }

                                if (sarthiSession.getCode()
                                        .equals(SContant.CHANGE_OF_ADDRESS_CODE, true)
                                ) {

                                    if (validate_dl(
                                            dlDetails.dlobj.dlNtValdtoDt,
                                            dlDetails.dlobj.dlTrValdtoDt
                                        )
                                    ) {

                                        if (!it.Result?.get(0)?.eligibleDLSerList?._513.isNullOrEmpty()) {
                                            Log.e(
                                                "CHANGE_OF_ADDRESS",
                                                "CHANGE_OF_ADDRESS -->    allowed"
                                            )
                                            allowService(multiList)
                                        } else {
                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_COA_NOT_ALLOWED,
                                                    getString(R.string.coa_dl_not_allowed)
                                                )!!
                                            )
                                        }

                                    } else {
                                        if (isDateError) {
                                            pop_up_msg("Service is temporary unavailable.\nTry After some time") // 👈 new message
                                        } else {
                                            Log.e(
                                                "CHANGE_OF_ADDRESS",
                                                "CHANGE_OF_ADDRESS -->  NOT  allowed"
                                            )
                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_COA_EXPIRED,
                                                    getString(R.string.coa_dl_not_allowed2)
                                                )!!
                                            )

                                        }
                                    }
                                }

                                if (sarthiSession.getCode()
                                        .equals(SContant.DL_RENEWAL_CODE, true)
                                ) {
                                    if (validate_dlRenewal(
                                            dlDetails.dlobj.dlNtValdtoDt,
                                            dlDetails.dlobj.dlTrValdtoDt
                                        ) && !it.Result?.get(0)?.eligibleDLSerList?._514.isNullOrEmpty()
                                    ) {
                                        Log.e("DL_RENEWAL", "DL_RENEWAL -->    allowed")

                                        allowService(multiList)
                                    } else if (validate_dlRenewal(
                                            dlDetails.dlobj.dlNtValdtoDt,
                                            dlDetails.dlobj.dlTrValdtoDt

                                        ) && !it.Result?.get(0)?.eligibleDLSerList?._537.isNullOrEmpty()
                                    ) {
                                        Log.e(
                                            "DL_RENEWAL",
                                            "DL_RENEWAL -->    _537  ALLOWED WITH POPUP"
                                        )
                                        ConfirmPopUp(
                                            this,
                                            langSession.getPrefsData(
                                                LanguageConstants.LABEL_RENEWAL_NOT_ALLOWED,
                                                getString(R.string.skill_test_req)
                                            ),
                                            0,
                                            multiList
                                        )
                                    } else {
                                        Log.e(
                                            MultiServiceConstants.DL_RENEWAL,
                                            MultiServiceConstants.DL_RENEWAL_NO
                                        )
                                        var validity_date: String = getLessValidit(
                                            dlDetails.dlobj.dlNtValdtoDt,
                                            dlDetails.dlobj.dlTrValdtoDt
                                        )
                                        pop_up_msg(
                                            langSession.getPrefsData(
                                                LanguageConstants.LABEL_RENEWAL_EXPIRED,
                                                getString(R.string.dl_service_is_currently)
                                            )!!
                                        )
                                    }
                                }

                                if (sarthiSession.getCode().equals(SContant.DL_HILL_REGION, true)) {
                                    if (validate_dl(
                                            dlDetails.dlobj.dlNtValdtoDt,
                                            dlDetails.dlobj.dlTrValdtoDt
                                        )
                                    ) {

                                        if (!it.Result?.get(0)?.eligibleDLSerList?._524.isNullOrEmpty()) {
                                            Log.e(
                                                MultiServiceConstants.DL_HILL_REGION,
                                                MultiServiceConstants.dl_case_allow
                                            )
                                            allowService(multiList)
                                        } else {
                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_HG_NOT_ALLOWED,
                                                    getString(R.string.hill_region_not_allowed)
                                                )!!
                                            )
                                        }

                                    } else {
                                        if (isDateError) {
                                            pop_up_msg("Service is temporary unavailable.\nTry After some time") // 👈 new message
                                        } else {
                                            Log.e(
                                                "DL_HILL_REGION",
                                                "DL_HILL_REGION -->  NOT  allowed"
                                            )
                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_HG_EXPIRED,
                                                    getString(R.string.hill_region_expired)
                                                )!!
                                            )

                                        }
                                    }
                                }

                                if (sarthiSession.getCode().equals(SContant.DL_CHANGE_DOB, true)) {
                                    if (validate_dl(
                                            dlDetails.dlobj.dlNtValdtoDt,
                                            dlDetails.dlobj.dlTrValdtoDt
                                        )
                                    ) {
                                        if (!it.Result?.get(0)?.eligibleDLSerList?._548.isNullOrEmpty()) {
                                            Log.e(
                                                MultiServiceConstants.DL_DOB_CHANGE,
                                                MultiServiceConstants.dl_case_allow
                                            )
                                            allowService(multiList)
                                        } else {
                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_DOB_NOT_ALLOWED,
                                                    getString(R.string.dob_change_not_allowed)
                                                )!!
                                            )
                                        }

                                    } else {
                                        if (isDateError) {
                                            pop_up_msg("Service is temporary unavailable.\nTry After some time") // 👈 new message
                                        } else {
                                            Log.e(
                                                "DL_DOB_CHANGE",
                                                "DL_DOB_CHANGE -->  NOT  allowed"
                                            )
                                            pop_up_msg(
                                                langSession.getPrefsData(
                                                    LanguageConstants.LABEL_DOB_EXPIRED,
                                                    getString(R.string.dob_change_expired)
                                                )!!
                                            )
                                        }
                                    }
                                }

                                if (sarthiSession.getCode()
                                        .equals(MultiServiceConstants.NFZ, true)
                                ) {
                                    if (validate_dlRenewal(
                                            dlDetails.dlobj.dlNtValdtoDt,
                                            dlDetails.dlobj.dlTrValdtoDt
                                        ) && !it.Result?.get(0)?.eligibleDLSerList?._514.isNullOrEmpty()
                                    ) {
                                        multiCheck = langSession.getPrefsData(
                                            LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                            MultiServiceConstants.DL_RENEWAL_NEW
                                        )!!
                                        allowService(multiList)
                                    } else if (validate_dlRenewal(
                                            dlDetails.dlobj.dlNtValdtoDt,
                                            dlDetails.dlobj.dlTrValdtoDt

                                        ) && !it.Result?.get(0)?.eligibleDLSerList?._537.isNullOrEmpty()
                                    ) {
                                        multiCheck = langSession.getPrefsData(
                                            LanguageConstants.revalidtion_expired_dl,
                                            MultiServiceConstants.DL_RENEWAL_EXPIRED
                                        )!!
                                        allowService(multiList)
                                    } else {
                                        multiCheck = MultiServiceConstants.valid
                                        allowService(multiList)

                                    }

                                }
                            } else {
                                it.Msg?.let { it1 -> pop_up_msg(it1!!) }
                            }
                        } else if (it.status_code.equals("01") && it.status_desc.equals("failure")) {

                            pop_up_msg(it.ReqStatus.toString())
                        }
                    } else {
                        pDialog.dismiss()
                        pop_up_msg(
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_UNABLE_DETAILS,
                                getString(R.string.unable_to_get_details)
                            )!!
                        )
                        //pop_up_msg("Unable to get the detail, Please try after some time.")
                    }
                }
            } catch (e: Exception) {
                pDialog.dismiss()
                pop_up_msg(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_UNABLE_DETAILS,
                        getString(R.string.unable_to_get_details)
                    )!!
                )
                //pop_up_msg(getString(R.string.something_please_try_after_some_time))
            }
        }


        dlServicesViewModel.dlserviceError.observe(this) {
            //pop_up_msg(getString(R.string.something_please_try_after_some_time))
            pop_up_msg(
                langSession.getPrefsData(
                    LanguageConstants.LABEL_WENT_WRONG,
                    getString(R.string.unable_to_get_details)
                )!!
            )
        }


        dlServicesViewModel.dlSerWithODob.observe(this) {
            try {
                //Log.d("dlService_dlSerWithODob", it.toString())
                if (it.errorcd == 1) {
                    dlServicesViewModel.getDlDetailsServiceV1(
                        this@DlServicesMainScreen,
                        it.dlobj.dlLicno.toString().trim(),
                        it.bioObj.bioDob.toString()
                    )
                } else {
                    pDialog.dismiss();

                    pop_up_msg(
                        langSession.getPrefsData(
                            LanguageConstants.NO_DETAILS,
                            getString(R.string.no_Details_are_avail)
                        )!!
                    )

                }
            } catch (e: Exception) {
                pDialog.dismiss();
                pop_up_msg(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_WENT_WRONG,
                        getString(R.string.unable_to_get_details)
                    )!!
                )
                //pop_up_msg(getString(R.string.something_please_try_after_some_time))

                //e.message?.let { it1 -> Log.d("DlServicesMainScreen_L", it1) }

            }
        }

        dlServicesViewModel.dlService_WithOutdataError.observe(this) {
            pop_up_msg(
                langSession.getPrefsData(
                    LanguageConstants.LABEL_WENT_WRONG,
                    getString(R.string.unable_to_get_details)
                )!!
            )
            //pop_up_msg(getString(R.string.something_please_try_after_some_time))
        }
    }

    private fun listener() {


        binding.dlGo.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {
                select_Value = "0"
                try {
                    var dlList = databaseHelper.getDLDetailsList()


                    if (dlList != null) {
                        pDialog.show()

                        if (dlList[0].dob.isNullOrEmpty()) {
                            pDialog.dismiss()
                            pop_up_msg(
                                langSession.getPrefsData(
                                    LanguageConstants.LABEL_WENT_WRONG,
                                    getString(R.string.unable_to_get_details)
                                )!!
                            )
                            //pop_up_msg("Please try after some time.")
                        } else {/*
                                                        Don't delete
                                                        Log.d("dl_date_1", dl_data.bioObj.bioDob.trim() + "-" + changeDlDate1(dl_data.bioObj.bioDob.trim()))
                                                        Log.d("dl_date_0", dlList[0].dob!! + "-" + changeDlDate1(dlList[0].dob!!))
                            */

                            if (dlList[0].docnumber!!.trim() == dlList[0].dob!!.trim()) {

                                dlServicesViewModel.getDlDetailsServiceV1(
                                    this@DlServicesMainScreen,
                                    dlList[0].docnumber!!.trim().trim(),
                                    changeDlDate1(databaseHelper.dlDetailsList[0].dldetails!!.bioObj.bioDob.trim())

                                )
                            } else {
                                dlServicesViewModel.getDlDetailsServiceV1(
                                    this@DlServicesMainScreen,
                                    dlList[0].docnumber!!.trim(),
                                    changeDlDate1(dlList[0].dob!!)
                                )
                            }

                        }
                    }

                } catch (e: Exception) {
                    Toast.makeText(
                        this,
                        "Service temporarily unavailable, Please try again later.",
                        Toast.LENGTH_SHORT
                    ).show()
                    //   Log.d("error--", e.localizedMessage)

                }
            } else {
            }

        }


        binding.vehicleServiceRecycler.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        dl_number = findViewById(R.id.dl_number)
        dl_dob = findViewById(R.id.dl_dob)


        dlServicesViewModel = ViewModelProvider(
            this, DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))

        ).get(DlServicesViewModel::class.java)
        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format("dd", cal.getTime()) as String
                val month = DateFormat.format("MM", cal.getTime()) as String
                val year = DateFormat.format("yyyy", cal.getTime()) as String

                formated_date = year + "-" + month + "-" + day
                binding.dlDob.text = day + "-" + month + "-" + year
            }


        binding.dlDob.setOnClickListener {
            hideKeyboard()
            val datePickerDialog = DatePickerDialog(
                this,
                dateSetListener,
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            )

            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)


        }

        binding.btnOtheVehicle.setOnClickListener {
            binding.btnSubmit.visibility = View.VISIBLE
            binding.btnReset.visibility = View.VISIBLE
            binding.btnCancelButton.visibility = View.GONE
            binding.dlVirtual.visibility = View.GONE

            binding.btnMyVehicle.setBackgroundResource(R.drawable.other_new_shape_grey)
            binding.btnOtheVehicle.setBackgroundResource(R.drawable.button_style)
            binding.btnOtheVehicle.setTextColor(ContextCompat.getColor(this, R.color.white))
            binding.btnMyVehicle.setTextColor(ContextCompat.getColor(this, R.color.black))
            binding.otherNewVehicleLayout.visibility = View.VISIBLE
        }

        if (databaseHelper.dlDetailsList != null) {
            binding.llLayout.visibility = View.VISIBLE
            binding.llNoteLayout.visibility = View.VISIBLE
            binding.otherNewVehicleLayout.visibility = View.GONE
            binding.btnSubmit.visibility = View.GONE
            binding.btnReset.visibility = View.GONE
            binding.btnMyVehicleTwo.visibility = View.GONE
            binding.btnCancelButton.visibility = View.VISIBLE
        } else {
            binding.llLayout.visibility = View.GONE
            binding.llNoteLayout.visibility = View.VISIBLE
            binding.otherNewVehicleLayout.visibility = View.VISIBLE
            binding.btnSubmit.visibility = View.VISIBLE
            binding.btnReset.visibility = View.VISIBLE
            binding.btnMyVehicleTwo.visibility = View.VISIBLE
            binding.btnCancelButton.visibility = View.GONE
        }


        binding.btnMyVehicle.setOnClickListener {
            binding.btnSubmit.visibility = View.GONE
            binding.btnReset.visibility = View.GONE
            binding.btnCancelButton.visibility = View.VISIBLE

            if (databaseHelper.getDLDetailsList() != null) {
                binding.btnMyVehicleTwo.visibility = View.GONE

                binding.dlVirtual.visibility = View.VISIBLE
                binding.btnMyVehicle.setBackgroundResource(R.drawable.button_style)
                binding.btnOtheVehicle.setBackgroundResource(R.drawable.other_new_shape_grey)
                binding.btnMyVehicle.setTextColor(ContextCompat.getColor(this, R.color.white))
                binding.btnOtheVehicle.setTextColor(ContextCompat.getColor(this, R.color.black))
                binding.otherNewVehicleLayout.visibility = View.GONE
                binding.btnCancelButton.visibility = View.VISIBLE

            } else {
                binding.btnMyVehicleTwo.visibility = View.GONE
                binding.btnCancelButton.visibility = View.GONE
                binding.dlVirtual.visibility = View.GONE
                binding.btnMyVehicle.setBackgroundResource(R.drawable.button_style)
                binding.btnOtheVehicle.setBackgroundResource(R.drawable.other_new_shape_grey)
                binding.btnMyVehicle.setTextColor(ContextCompat.getColor(this, R.color.white))
                binding.btnOtheVehicle.setTextColor(ContextCompat.getColor(this, R.color.black))
                binding.otherNewVehicleLayout.visibility = View.GONE
            }
        }

        binding.btnReset.setOnClickListener {
            binding.dlNumber.setText("")
            binding.dlDob.setText("")
        }


        binding.btnCancelButton.setOnClickListener {
            finish()
        }

        binding.btnSubmit.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {
                select_Value = "1"
                if (dl_number.text.isEmpty()) {
                    Toast.makeText(
                        this,
                        langSession.getPrefsData(
                            LanguageConstants.KINDLY_ENTER_DL_DETAILS,
                            getString(R.string.please_enter_dl_details)
                        ),
                        Toast.LENGTH_LONG
                    ).show()
                } else if (dl_number.text.length < 10) {
                    //Toast.makeText(this, langSession.getPrefsData(LanguageConstants.DL_VALID_MSG,""), Toast.LENGTH_LONG).show()
                    Toast.makeText(
                        this,
                        langSession.getPrefsData(
                            LanguageConstants.DL_VALID_MSG,
                            getString(R.string.validate_message_dl)
                        ),
                        Toast.LENGTH_LONG
                    ).show()
                } else if (dl_dob.text.isEmpty()) {
                    Toast.makeText(
                        this,
                        langSession.getPrefsData(
                            LanguageConstants.KINDLY_ENTER_BD,
                            getString(R.string.please_enter_bd)
                        ),
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    try {
                        pDialog.show()
                    } catch (e: Exception) {
                    }
                    dlServicesViewModel.getDlDetailsServiceV1(
                        this@DlServicesMainScreen,
                        dl_number.text.toString(),
                        formatdate(dl_dob.text.toString())!!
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
    }

    fun pop_up_msg(message: String) {
        sarathiCustomDailog(
            langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN,
                getString(R.string.app_name)
            )!!,
            message,
            1,
            langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
        ) {}
    }


    fun setDlDetails() {
        if (databaseHelper.getDLDetailsList() != null) {
            binding.dlVirtual.visibility = View.VISIBLE
            var dlList = databaseHelper.getDLDetailsList()
            if (dlList != null && dlList.size > 0) {
                binding.dlDashNumber.text = dlList[0].docnumber

            }
        } else {
            binding.dlVirtual.visibility = View.GONE
        }

    }

    fun formatdate(fdate: String?): String? {
        var datetime: String? = null
        val inputFormat: java.text.DateFormat = SimpleDateFormat("dd-MM-yyyy")
        val d = SimpleDateFormat("yyyy-MM-dd")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }

    fun formatdate2(fdate: String?): String? {
        var datetime: String? = null
        val inputFormat: java.text.DateFormat = SimpleDateFormat("dd-MMM-yyyy")
        val d = SimpleDateFormat("yyyy-MM-dd")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }

    fun allowService() {
        val intent = Intent(this, DlServiceListActivity::class.java)
        intent.putExtra(MultiServiceConstants.DL, dlDetails.dlobj.dlLicno)
        val dobFormatConversion = formatdate2(dlDetails.bioObj.bioDob)
        dlDetails.bioObj.bioDob = dobFormatConversion.toString()
        intent.putExtra(MultiServiceConstants.dob, dlDetails.bioObj.bioDob)
        intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
        intent.putExtra(MultiServiceConstants.bioRecGenesis, bioRecGenesis)
        startActivity(intent)
    }

    fun allowService(multiList: ArrayList<String>) {

        try {
            val intent = Intent(this, DlServiceListActivity::class.java)

            intent.putExtra(MultiServiceConstants.DL, dlDetails.dlobj.dlLicno)
            val dobFormatConversion = formatdate2(dlDetails.bioObj.bioDob)
            dlDetails.bioObj.bioDob = dobFormatConversion.toString()
            intent.putExtra(MultiServiceConstants.dob, dlDetails.bioObj.bioDob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.bioRecGenesis, bioRecGenesis)

            // Multi service changes
            intent.putExtra(MultiServiceConstants.multiList, multiList)
            intent.putExtra(MultiServiceConstants.multiCheck, multiCheck)

            startActivity(intent)

        } catch (e: Exception) {
        }
    }

//pop for dl renewal

    fun ConfirmPopUp(
        context: Context,
        message: String?,
        checkedValue: Int,
        multiList: ArrayList<String>,
    ) {
        val d = Dialog(context)
        d.setContentView(R.layout.confirm_pop1)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val pop_up_close = d.findViewById(R.id.pop_up_close) as TextView
        val process = d.findViewById(R.id.process) as TextView
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val sarathi_popup_title = d.findViewById(R.id.sarathi_popup_title) as TextView

        sarathi_popup_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")

        process.text = langSession.getPrefsData(
            LanguageConstants.BUTTON_PROCEED,
            context.getString(R.string.Proceed)
        )
        pop_up_close.text = langSession.getPrefsData(
            LanguageConstants.BUTTON_CANCEL,
            context.getString(R.string.cancel)
        )

        txt_dialog.text = message

        pop_up_close.setOnClickListener {
            d.dismiss()

        }

        process.setOnClickListener {
            d.dismiss()
            sahi_session.savePage(
                langSession.getPrefsData(
                    LanguageConstants.revalidtion_expired_dl,
                    MultiServiceConstants.DL_RENEWAL_EXPIRED
                )!!, "537"
            )
            allowService(multiList)
        }
        d.show()
    }

    fun formatMonth(inputDate: String): String? {
        return try {
            // Parse the input date
            val inputFormat = SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH)
            val date = inputFormat.parse(inputDate)
            // Format the date to have 'Sept' instead of 'Sep'
            val outputFormat = object : SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH) {
                override fun format(
                    date: Date,
                    toAppendTo: StringBuffer,
                    pos: FieldPosition
                ): StringBuffer {
                    val sb = super.format(date, toAppendTo, pos)
                    val start = sb.indexOf("Sep")
                    if (start != -1) {
                        sb.replace(start, start + 3, "Sept")
                    }
                    return sb
                }
            }
            outputFormat.format(date)
        } catch (e: ParseException) {
            e.printStackTrace()
            inputDate
        }
    }


    fun validate_dl(nt_valitade: String?, tr_valitade: String?): Boolean {

        var f_validity: String? = null

        if (!nt_valitade.isNullOrEmpty() && tr_valitade.isNullOrBlank()) {
            f_validity = nt_valitade
        } else if (nt_valitade.isNullOrEmpty() && !tr_valitade.isNullOrEmpty()) {
            f_validity = tr_valitade
        } else if (!nt_valitade.isNullOrEmpty() && !tr_valitade.isNullOrEmpty()) {
            f_validity = getSmallerDate(nt_valitade, tr_valitade)
        }

        if (f_validity!!.contains("Sep") || f_validity.contains("sep")) {
            f_validity = formatMonth(f_validity)
        }

        try {
            val date: LocalDate = LocalDate.parse(sutils.changeUpdateDlDate(f_validity.toString()))
            val newDate = date.minusDays(0)

            return checkFutureDate(newDate.toString())
        } catch (e: Exception) {
            return false
            isDateError = true
        }
    }


    fun validate_dlRenewal(nt_valitade: String?, tr_valitade: String?): Boolean {
        var f_validity: String? = null

        if (!nt_valitade.isNullOrEmpty() && tr_valitade.isNullOrBlank()) {
            f_validity = nt_valitade
        } else if (nt_valitade.isNullOrEmpty() && !tr_valitade.isNullOrEmpty()) {
            f_validity = tr_valitade
        } else if (!nt_valitade.isNullOrEmpty() && !tr_valitade.isNullOrEmpty()) {
            f_validity = getSmallerDate(nt_valitade, tr_valitade)
        }
        try {
            val date: LocalDate = LocalDate.parse(sutils.changeUpdateDlDate(f_validity.toString()))
            val newDate = date.minusMonths(12)
            return checkFutureDateDLRenweal(newDate.toString())
        } catch (e: Exception) {
            return false
        }
    }


    fun getLessValidit(nt_valitade: String?, tr_valitade: String?): String {
        var f_validity: String? = null

        if (!nt_valitade.isNullOrEmpty() && tr_valitade.isNullOrBlank()) {
            f_validity = nt_valitade
            return f_validity.toString()

        } else if (nt_valitade.isNullOrEmpty() && !tr_valitade.isNullOrEmpty()) {
            f_validity = tr_valitade
            return f_validity.toString()

        } else if (!nt_valitade.isNullOrEmpty() && !tr_valitade.isNullOrEmpty()) {
            f_validity = getSmallerDate(nt_valitade, tr_valitade)
            return f_validity.toString()
        }

        return f_validity.toString()
    }

    @SuppressLint("SimpleDateFormat")
    fun changeDlDate(date: String): String {
        return try {
            val inputFormat = SimpleDateFormat(MultiServiceConstants.MMMddyyyy)
            val outFormat = SimpleDateFormat(MultiServiceConstants.yyyyMMdd)
            outFormat.format(inputFormat.parse(date))
        } catch (e: Exception) {
            e.printStackTrace()
            date
        }
    }

    @SuppressLint("SimpleDateFormat")
    fun changeDlDate1(date: String): String {
        return try {
            val inputFormat = SimpleDateFormat(MultiServiceConstants.DD_MMM_YYYY)
            val outFormat = SimpleDateFormat(MultiServiceConstants.yyyyMMdd)
            outFormat.format(inputFormat.parse(date))
        } catch (e: Exception) {
            e.printStackTrace()

            changeDlDate(date)

        }
    }
}




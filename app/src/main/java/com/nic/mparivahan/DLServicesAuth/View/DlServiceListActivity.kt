package com.nic.mparivahan.DLServicesAuth.View

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.dlServiceListScreen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Model.GetCurrentRTO.RtosMaster
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.State.CurrentRTOAdapter
import com.nic.mparivahan.DLServicesAuth.State.CurrentStateAdapter
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.AadharInterface
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharFactory
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharRepo
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.NewService.NewServPojo.EkycImplState
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.DlServices11Binding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.sarathiStateApi.StateMaster
import com.nic.mparivahan.dlservices.utilities.DOB_CHANGE_DL
import com.nic.mparivahan.dlservices.utilities.DOB_CHANGE_Name
import com.nic.mparivahan.dlservices.utilities.HILL_REGION_DL
import com.nic.mparivahan.dlservices.utilities.RE_VALIDATION_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_ABS_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_CHANGE_OF_ADDRESS_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_DUBLICATE_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_IDP_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_RENEWAL_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_REPLACE_OF_DL
import com.nic.mparivahan.dlservices.utilities.CHANGE_PHOTO_SIGNATURE
import com.nic.mparivahan.dlservices.utilities.Utility.decodeBase64Bitmap
import org.json.JSONObject

class DlServiceListActivity : BaseActivity() {

    lateinit var binding: DlServices11Binding
    lateinit var arrayList: ArrayList<Document>

    var dlNo: String? = null;
    var dob: String? = null;

    var otp: String? = null;
    var string: String? = null;
    var lastEndorseRtoCode: String = ""
    var lastEndorseStateCode: String = ""
    lateinit var dlDetails: DldetobjX
    lateinit var sarthiSession: SarthiSession
    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var ll_home: LinearLayout
    var whatServiceRequired: HashMap<String?, String?> = HashMap()

    lateinit var state_code: String

    var rto_code = MultiServiceConstants.ZERO

    lateinit var rto_name: String
    lateinit var state_name: String

    lateinit var state_list: ArrayList<StateMaster>
    lateinit var mRtosMaster: ArrayList<RtosMaster>

    lateinit var mContext: Context
    lateinit var sahi_session: SarthiSession
    lateinit var retrofitService: DlServiceInt
    lateinit var bioRecGenesis: String

    lateinit var langSession: LanguageKeySession

    lateinit var mAadharViewModel: AdharViewModel
    lateinit var mAadharInterface: AadharInterface

    lateinit var multiList: ArrayList<String>
    var multiCheck = "valid"

//     List changes
//    lateinit var enabledServiceList: java.util.ArrayList<Enabledservice>
//    lateinit var mNewServModel: NewServModel
//    lateinit var mNewServiceInterface: NewServiceInterface

    lateinit var enabledService: ArrayList<EkycImplState>
    lateinit var eService: ArrayList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DlServices11Binding.inflate(layoutInflater)

        mContext = this@DlServiceListActivity
        sahi_session = SarthiSession(this)
        langSession = LanguageKeySession(this)

        mAadharInterface = AadharInterface.getInstance(this@DlServiceListActivity)
        mAadharViewModel = ViewModelProvider(
            this,
            AdharFactory(AdharRepo(mAadharInterface))
        ).get(AdharViewModel::class.java)

//        mNewServiceInterface = NewServiceInterface.getInstance(this@DlServiceListActivity)
//
//        mNewServModel = ViewModelProvider(
//            this,
//            NewServFactory(NewServRepo(mNewServiceInterface))
//        )[NewServModel::class.java]


        dlServiceListScreen(this, binding)

        retrofitService = DlServiceInt.getDlInstance(this@DlServiceListActivity)

        setContentView(binding.root)
        sarthiSession = SarthiSession(this)

        if (sarthiSession.getCode() == MultiServiceConstants.FOUR || sarthiSession.getCode() == MultiServiceConstants.FIVE ||
            sarthiSession.getCode() == MultiServiceConstants.FTF || sarthiSession.getCode() == MultiServiceConstants.FFE ||
            sarthiSession.getCode() == MultiServiceConstants.FT_SIX || sarthiSession.getCode() == MultiServiceConstants.FTE
        ) {
            binding.txtReqSubmit.visibility = View.GONE
            binding.layoutRequestState.visibility = View.GONE
            binding.txtReqSubmitRto.visibility = View.GONE
            binding.layoutReqSubmitRto.visibility = View.GONE
        } else {
            binding.txtReqSubmit.visibility = View.VISIBLE
            binding.layoutRequestState.visibility = View.VISIBLE
            binding.txtReqSubmitRto.visibility = View.VISIBLE
            binding.layoutReqSubmitRto.visibility = View.VISIBLE
        }

        ll_home = findViewById(R.id.ll_home)
        ll_home.setOnClickListener {
            val intent = Intent(this, DashBoard::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }

        try {
            bioRecGenesis = intent.getStringExtra(MultiServiceConstants.bioRecGenesis).toString()

            dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
            dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
            dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX

            binding.dlNoTxt.text =
                langSession.getPrefsData(
                    LanguageConstants.DL_NO,
                    MultiServiceConstants.dlno
                ) + " " + dlNo
            binding.dlNumberNew.text =
                langSession.getPrefsData(
                    LanguageConstants.DL_NO,
                    MultiServiceConstants.dlno
                ) + " " + dlNo

            if (dlDetails.bioImgObj?.biPhoto == null) {
                binding.roundCardView.visibility = View.GONE
                binding.iconImage.visibility = View.VISIBLE
            } else {
                binding.roundCardView.visibility = View.VISIBLE
                binding.iconImage.visibility = View.GONE
                binding.ivReportTrafficViolationIcon.setImageBitmap(decodeBase64Bitmap(dlDetails.bioImgObj.biPhoto))
            }

            // Multi Service Changes
            multiCheck = intent.getStringExtra(MultiServiceConstants.multiCheck).toString()
            multiList =
                intent.getSerializableExtra(MultiServiceConstants.multiList) as ArrayList<String>

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                //enabledServiceList = intent.getSerializableExtra("enabledServiceList") as ArrayList<Enabledservice>
            }

        } catch (e: Exception) {

        }

        dlServicesViewModel = ViewModelProvider(
            this,
            DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        ).get(DlServicesViewModel::class.java)

        binding.progressBarAct.visibility = View.VISIBLE

        if (CheckConnection.checkForInternet(this)) {
            dlServicesViewModel.getLastEndorsedRTO(
                this@DlServiceListActivity,
                dlNo!!,
                dob!!
            )
        } else {
            Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                    getString(R.string.msg_no_internet)
                ),
                Toast.LENGTH_LONG
            ).show()
        }


        dlServicesViewModel.dlRto.observe(this, androidx.lifecycle.Observer {

            try {
                if (it.status_code == MultiServiceConstants.DZ) {
                    var result = it.Result
                    if (result != null) {
                        binding.state.text = result.get(0).lastEndState
                        binding.rto.text = result.get(0).lastEndRTO
                        lastEndorseRtoCode = result.get(0).rtoCode!!
                        lastEndorseStateCode = result.get(0).stCode!!

                        if (sarthiSession.getCode() == MultiServiceConstants.FOUR
                            || sarthiSession.getCode() == MultiServiceConstants.FIVE
                            || sarthiSession.getCode() == MultiServiceConstants.FTF
                            || sarthiSession.getCode() == MultiServiceConstants.FFE
                            || sarthiSession.getCode() == MultiServiceConstants.FT_SIX
                            || sarthiSession.getCode() == MultiServiceConstants.FTE
                        ) {
                            binding.progressBarAct.visibility = View.GONE
                        } else {
                            binding.progressBarAct.visibility = View.GONE
                            dlServicesViewModel.getCurrentState(this@DlServiceListActivity)
                        }
                        if (result.get(0).lastEndRTO.isNullOrEmpty()) {
                            sahi_session.saveRtoValue(MultiServiceConstants.NA)
                        } else {
                            sahi_session.saveRtoValue(result[0].lastEndRTO.toString())
                        }
                    }
                } else {
                    pop_up_msg(it.status_desc)
                }

            } catch (e: Exception) {
                pop_up_msg(getString(R.string.service_unavable_please_try))
            }

        })

        dlServicesViewModel.dlRtoerror.observe(this, androidx.lifecycle.Observer {

            try {
                var jsonVal = it.toString()
                val obj = JSONObject(jsonVal)
                pop_up_msg(obj.getString(MultiServiceConstants.Result))

            } catch (t: Exception) {
                pop_up_msg(getString(R.string.service_unavable_please_try))
            }
        })

        dlServicesViewModel.errorMessage.observe(this, androidx.lifecycle.Observer {
            pop_up_msg(getString(R.string.service_unavable_please_try))
        })


        binding.ivDown.setOnClickListener(View.OnClickListener {

            binding.currentRto.performClick()
        })

        binding.dlServiceNew.text = sarthiSession.getName()

        binding.txtServiceSubmit.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {
                try {
                    var serviceCode = 0

                    if (sarthiSession.getCode() == MultiServiceConstants.ONE) {
                        serviceCode = 514
                    } else if (sarthiSession.getCode() == MultiServiceConstants.TWO) {
                        serviceCode = 513
                    } else if (sarthiSession.getCode() == MultiServiceConstants.THREE) {
                        serviceCode = 515
                    } else if (sarthiSession.getCode() == MultiServiceConstants.FOUR) {
                        serviceCode = 525
                    } else if (sarthiSession.getCode() == MultiServiceConstants.FIVE) {
                        serviceCode = 523
                    } else if (sarthiSession.getCode() == MultiServiceConstants.SIX) {
                        serviceCode = 516
                    } else if (sarthiSession.getCode() == MultiServiceConstants.FT_SEVEN) {
                        serviceCode = 537
                    } else if (sarthiSession.getCode() == MultiServiceConstants.FTF) {
                        serviceCode = 524
                    } else if (sarthiSession.getCode() == MultiServiceConstants.FT_SIX) {
                        serviceCode = 526
                    } else if (sarthiSession.getCode() == MultiServiceConstants.FFE) {
                        serviceCode = 548
                    } else if (sarthiSession.getCode() == MultiServiceConstants.FTE) {
                        serviceCode = 528
                    } else {
                        serviceCode = sarthiSession.getCode().toInt()
                    }

                    if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                        if (rto_code == MultiServiceConstants.ZERO) {
                            pop_up_msg(
                                langSession.getPrefsData(
                                    LanguageConstants.SELECT_RTO,
                                    getString(R.string.please_select_rto)
                                )
                            )
                        } else {
                            binding.txtServiceSubmit.setInProgress(true)

                            mAadharViewModel.newCheckList(
                                sarthiSession.getStateCode(),
                                rto_code.trim()
                            )
                        }
                    } else if (sarthiSession.getCode() == MultiServiceConstants.ONE ||
                        sarthiSession.getCode() == MultiServiceConstants.TWO ||
                        sarthiSession.getCode() == MultiServiceConstants.THREE ||
                        sarthiSession.getCode() == MultiServiceConstants.SIX ||
                        sarthiSession.getCode() == MultiServiceConstants.FT_SEVEN
                    ) {
                        if (rto_code == MultiServiceConstants.ZERO) {
                            pop_up_msg(
                                langSession.getPrefsData(
                                    LanguageConstants.SELECT_RTO,
                                    getString(R.string.please_select_rto)
                                )
                            )
                        } else {
                            if (Contstant.Nexgendebug) {
                                popForAdharOrMobileNo(
                                    this@DlServiceListActivity,
                                    dlNo,
                                    dlDetails,
                                    true
                                )
                            } else {
                                binding.txtServiceSubmit.setInProgress(true)
                                mAadharViewModel.checkAdhar(
                                    sarthiSession.getStateCode(),
                                    serviceCode, rto_code.trim()
                                )
                            }
                        }
                    } else {
                        if (Contstant.Nexgendebug) {
                            popForAdharOrMobileNo(this@DlServiceListActivity, dlNo, dlDetails, true)
                        } else {
                            binding.txtServiceSubmit.setInProgress(true)
                            mAadharViewModel.checkAdhar(
                                sarthiSession.getStateCode(),
                                serviceCode, lastEndorseRtoCode.trim()
                            )
                        }
                    }
                } catch (e: Exception) {

                }
            } else {
                Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.msg_no_internet)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        binding.dlNo.text = dlNo

        mAadharViewModel.mCheckByState.observe(this, androidx.lifecycle.Observer {
            binding.txtServiceSubmit.setInProgress(false)
            try {
                if (it.ekycRequired.equals(MultiServiceConstants.N, true)) {
                    proceedWithMobile()
                } else {
                    popForAdharOrMobileNo(this@DlServiceListActivity, dlNo, dlDetails, true)
                }
            } catch (e: Exception) {
                proceedWithMobile()
            }
        })

        mAadharViewModel.errorM.observe(this) {
            binding.txtServiceSubmit.setInProgress(false)
            proceedWithMobile()
        }


        enabledService = ArrayList<EkycImplState>()
        eService = ArrayList<String>()

        mAadharViewModel.mServPojo.observe(this) {
            binding.txtServiceSubmit.setInProgress(false)
            try {
                if (it.responseMsg.statusCode == 200) {
                    if (it.ekycRequired.equals(MultiServiceConstants.N, true)) {
                        proceedWithMobile()
                    } else {
                        enabledService = it.ekycImplStates

                        if (enabledService.size > 0) {
                            for (item in enabledService.indices) {
                                eService.add(enabledService[item].ekycIsTrcd.toString())
                            }
                            if (eService.contains(MultiServiceConstants.FOT) || eService.contains(
                                    MultiServiceConstants.FOF
                                ) ||
                                eService.contains(MultiServiceConstants.FO_FIVE) || eService.contains(
                                    MultiServiceConstants.FOS
                                ) ||
                                eService.contains(MultiServiceConstants.FT_SIX) || eService.contains(
                                    MultiServiceConstants.FT_SIX
                                ) ||
                                eService.contains(MultiServiceConstants.FTF) || eService.contains(
                                    MultiServiceConstants.FTF
                                ) ||
                                eService.contains(MultiServiceConstants.FT_SEVEN) || eService.contains(
                                    MultiServiceConstants.FFE
                                ) ||
                                eService.contains(MultiServiceConstants.FTE) || eService.contains(
                                    MultiServiceConstants.FTE
                                )
                            ) {
                                popForAdharOrMobileNo(
                                    this@DlServiceListActivity,
                                    dlNo,
                                    dlDetails,
                                    true
                                )
                            } else {
                                proceedWithMobile()
                            }
                        } else {
                            proceedWithMobile()
                        }
                    }
                } else {
                    Toast.makeText(
                        this@DlServiceListActivity,
                        it.responseMsg.developerMessage,
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                pop_up_msg(MultiServiceConstants.Service_temporary_unavailable)
            }
        }

        mAadharViewModel.errorM.observe(this) {
            binding.txtServiceSubmit.setInProgress(false)
            pop_up_msg(MultiServiceConstants.Service_temporary_unavailable)
        }



        dlServicesViewModel.mCurrentStateSarathi.observe(this, androidx.lifecycle.Observer {
            //binding.progressBarAct.visibility = View.GONE
            try {
                if (it.status_code.equals(MultiServiceConstants.DZ, ignoreCase = true)) {
                    state_list = it.StateMaster as ArrayList<StateMaster>
                    //state_list.add(0, StateMaster("Select State", "0"))
                    state_list.add(
                        0,
                        StateMaster(MultiServiceConstants.Select_State, MultiServiceConstants.ZERO)
                    )
                    val adapter = CurrentStateAdapter(this, state_list as ArrayList<StateMaster?>?)
                    binding.currentState.adapter = adapter
                    Log.d("getStateCode", sahi_session.getStateCode())

                    for (counter in 0 until state_list.size) {

                        if (sahi_session.getStateCode()
                                .equals(MultiServiceConstants.OR, ignoreCase = true)
                            && state_list[counter].state_code.trim()
                                .equals(MultiServiceConstants.OD, ignoreCase = true)
                        ) {
                            binding.currentState.setSelection(counter)
                            break
                        } else {
                            if (sahi_session.getStateCode() == state_list[counter].state_code.trim()) {
                                binding.currentState.setSelection(counter)
                                break
                            }
                        }
                    }

                    binding.currentState.setEnabled(false);
                    binding.currentState.setClickable(false)

                } else {
                    state_list = ArrayList<StateMaster>()
                    state_list.add(
                        0,
                        StateMaster(MultiServiceConstants.Select_State, MultiServiceConstants.ZERO)
                    )
                    val adapter = CurrentStateAdapter(this, state_list as ArrayList<StateMaster?>?)
                    binding.currentState.adapter = adapter
                }
            } catch (error: Exception) {
                Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            }
        })


        dlServicesViewModel.mErrorCurrentStateSarathi.observe(this, androidx.lifecycle.Observer {
            binding.progressBarAct.visibility = View.GONE
            Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                ),
                Toast.LENGTH_LONG
            ).show()
        })

        binding.currentState.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                if (i == 0) {
                    state_code = MultiServiceConstants.ZERO
                } else {
                    try {
                        state_code = state_list[i].state_code
                        state_name = state_list[i].state_name
                        dlServicesViewModel.getCurrentRTO(this@DlServiceListActivity, state_code)

                    } catch (e: Exception) {
                        e.localizedMessage
                    }
                }
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }

        dlServicesViewModel.mCurrentRTO.observe(this, androidx.lifecycle.Observer {
            binding.progressBarAct.visibility = View.GONE

            try {
                if (it.status_code.equals(MultiServiceConstants.DZ, ignoreCase = true)) {

                    if (state_code == MultiServiceConstants.DL) {
                        mRtosMaster = it.RtosMaster as ArrayList<RtosMaster>
                        mRtosMaster.add(
                            0,
                            RtosMaster(
                                MultiServiceConstants.DY_DIR_ZONAL,
                                MultiServiceConstants.DL3
                            )
                        )
                        val adapter =
                            CurrentRTOAdapter(this, mRtosMaster as ArrayList<RtosMaster?>?)
                        binding.currentRto.adapter = adapter

                        binding.currentRto.setEnabled(false);
                        binding.currentRto.setClickable(false)
                        binding.ivDown.isClickable = false
                    } else {
                        binding.ivDown.isClickable = true
                        mRtosMaster = it.RtosMaster as ArrayList<RtosMaster>
                        mRtosMaster.add(
                            0,
                            RtosMaster(
                                langSession.getPrefsData(
                                    LanguageConstants.SELECT_RTO,
                                    getString(R.string.please_select_rto)
                                )!!, MultiServiceConstants.ZERO
                            )
                        )
                        val adapter =
                            CurrentRTOAdapter(this, mRtosMaster as ArrayList<RtosMaster?>?)
                        binding.currentRto.adapter = adapter

                        binding.currentRto.setEnabled(true);
                        binding.currentRto.setClickable(true)
                    }

                } else {
                    mRtosMaster = it.RtosMaster as ArrayList<RtosMaster>
                    mRtosMaster.add(
                        0,
                        RtosMaster(
                            langSession.getPrefsData(
                                LanguageConstants.SELECT_RTO,
                                getString(R.string.please_select_rto)
                            )!!, MultiServiceConstants.ZERO
                        )
                    )
                    val adapter = CurrentRTOAdapter(this, mRtosMaster as ArrayList<RtosMaster?>?)
                    binding.currentRto.adapter = adapter
                }
            } catch (error: Exception) {
                binding.progressBarAct.visibility = View.GONE
                pop_up_msg(
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        })

        dlServicesViewModel.mErrorCurrentRTO.observe(this, androidx.lifecycle.Observer {
            binding.progressBarAct.visibility = View.GONE
            pop_up_msg(
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )
        })


        binding.currentRto.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                if (i == 0 && state_code.trim() == MultiServiceConstants.DL) {
                    rto_code = MultiServiceConstants.DL3
                    rto_name = MultiServiceConstants.DY_DIR_ZONAL
                } else if (i == 0 && state_code.trim() != MultiServiceConstants.DL) {
                    rto_code = MultiServiceConstants.ZERO
                } else {
                    rto_name = mRtosMaster[i].rto_name
                    rto_code = mRtosMaster[i].rto_code
                }
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }


        binding.txtServiceCancel.setOnClickListener {
            finish()
        }

    }

    private fun openMobileClass(whatServiceRequired: HashMap<String?, String?>) {

        val intent = Intent(this, SarthiProcessWithMobile::class.java)

        intent.putExtra(MultiServiceConstants.DL, dlNo)
        intent.putExtra(MultiServiceConstants.dob, dob)
        intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
        intent.putExtra(MultiServiceConstants.whatServiceRequired, whatServiceRequired)

        if (lastEndorseStateCode.trim().equals(MultiServiceConstants.DL, ignoreCase = true)) {
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, MultiServiceConstants.DL3)
        } else {
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRtoCode)
        }

        intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
        intent.putExtra(MultiServiceConstants.lastEndorsedState, binding.state.text.toString())
        intent.putExtra(MultiServiceConstants.lastEndorsedRTO, binding.rto.text.toString())
        intent.putExtra(MultiServiceConstants.state_value, MultiServiceConstants.same)
        intent.putExtra(MultiServiceConstants.bioRecGenesis, bioRecGenesis)

        // Multi service changes
        intent.putExtra(MultiServiceConstants.multiList, multiList)
        intent.putExtra(MultiServiceConstants.multiCheck, multiCheck)

        startActivity(intent)
        finish()
    }

    private fun openAdharClass(whatServiceRequired: HashMap<String?, String?>) {

        val intent = Intent(this, SarthiProcessWithAdhar::class.java)

        intent.putExtra(MultiServiceConstants.DL, dlNo)
        intent.putExtra(MultiServiceConstants.dob, dob)
        intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
        intent.putExtra(MultiServiceConstants.whatServiceRequired, whatServiceRequired)

        if (lastEndorseStateCode.trim().equals(MultiServiceConstants.DL, ignoreCase = true)) {
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, MultiServiceConstants.DL3)
        } else {
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRtoCode)
        }

        intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
        intent.putExtra(MultiServiceConstants.lastEndorsedState, binding.state.text.toString())
        intent.putExtra(MultiServiceConstants.lastEndorsedRTO, binding.rto.text.toString())
        intent.putExtra(MultiServiceConstants.state_value, MultiServiceConstants.same)
        intent.putExtra(MultiServiceConstants.bioRecGenesis, bioRecGenesis)

        // Multi service changes
        if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
            intent.putExtra(MultiServiceConstants.multiList, eService)
        } else {
            intent.putExtra(MultiServiceConstants.multiList, multiList)
        }

        intent.putExtra(MultiServiceConstants.multiCheck, multiCheck)

        startActivity(intent)
        finish()
    }

    fun popForAdharOrMobileNo(
        context: Context,
        dl_number: String?,
        dl_details: DldetobjX,
        vis: Boolean
    ) {
        val d = Dialog(context)
        d.setContentView(R.layout.vahan_process_diloge)
        d.setCanceledOnTouchOutside(true)
        d.setCancelable(true)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.window?.attributes?.windowAnimations = R.style.PauseDialogAnimation

        val process_with_Adhar = d.findViewById(R.id.process_with_Adhar) as TextView
        val process_with_mobile = d.findViewById(R.id.process_with_mobile) as TextView

        if (vis) {
            process_with_Adhar.visibility = View.VISIBLE
        } else {
            process_with_Adhar.visibility = View.GONE
        }

        process_with_Adhar.setOnClickListener {
            d.dismiss()

            try {
                if (sarthiSession.getCode() == MultiServiceConstants.FOUR) {

                    whatServiceRequired[MultiServiceConstants.FT_FIVE] = SERVICE_IDP_OF_DL

                    openAdharClass(whatServiceRequired)


                } else if (sarthiSession.getCode() == MultiServiceConstants.FIVE) {

                    whatServiceRequired[MultiServiceConstants.FTT] = SERVICE_ABS_OF_DL

                    openAdharClass(whatServiceRequired)

                } else if (sarthiSession.getCode() == MultiServiceConstants.FTF) {

                    whatServiceRequired[MultiServiceConstants.FTF] = HILL_REGION_DL

                    openAdharClass(whatServiceRequired)

                } else if (sarthiSession.getCode() == MultiServiceConstants.FT_SIX) {

                    whatServiceRequired[MultiServiceConstants.FT_SIX] = DOB_CHANGE_Name

                    openAdharClass(whatServiceRequired)

                } else if (sarthiSession.getCode() == MultiServiceConstants.FFE) {

                    whatServiceRequired[MultiServiceConstants.FFE] = DOB_CHANGE_DL

                    openAdharClass(whatServiceRequired)

                } else if (sarthiSession.getCode() == MultiServiceConstants.FTE) {

                    whatServiceRequired[MultiServiceConstants.FTE] = CHANGE_PHOTO_SIGNATURE

                    openAdharClass(whatServiceRequired)

                } else {
                    if (state_code.equals(MultiServiceConstants.ZERO, true)) {
                        pop_up_msg(
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_SEL_STATE,
                                getString(R.string.please_select_state)
                            )
                        )
                    } else if (rto_code.equals(
                            MultiServiceConstants.ZERO,
                            true
                        ) && state_code.trim() != MultiServiceConstants.DL
                    ) {
                        pop_up_msg(
                            langSession.getPrefsData(
                                LanguageConstants.SELECT_RTO,
                                getString(R.string.please_select_rto)
                            )
                        )
                    } else {
                        when {
                            sarthiSession.getCode().equals(MultiServiceConstants.ONE, true) -> {
                                whatServiceRequired[MultiServiceConstants.FOF] =
                                    SERVICE_RENEWAL_OF_DL
                            }

                            sarthiSession.getCode().equals(MultiServiceConstants.TWO, true) -> {
                                whatServiceRequired[MultiServiceConstants.FOT] =
                                    SERVICE_DUBLICATE_OF_DL
                            }

                            sarthiSession.getCode()
                                .equals(MultiServiceConstants.FT_SEVEN, true) -> {
                                whatServiceRequired[MultiServiceConstants.FT_SEVEN] =
                                    RE_VALIDATION_OF_DL
                            }

                            sarthiSession.getCode().equals(MultiServiceConstants.THREE, true) -> {
                                whatServiceRequired[MultiServiceConstants.FO_FIVE] =
                                    SERVICE_CHANGE_OF_ADDRESS_DL
                            }

                            sarthiSession.getCode().equals(MultiServiceConstants.SIX, true) -> {
                                whatServiceRequired[MultiServiceConstants.FOS] =
                                    SERVICE_REPLACE_OF_DL
                            }

                            sarthiSession.getCode().equals(MultiServiceConstants.NFZ, true) -> {
                                whatServiceRequired[MultiServiceConstants.NFZ] =
                                    MultiServiceConstants.Multi_Service
                            }

                        }

                        val intent = Intent(this, SarthiProcessWithAdhar::class.java)
                        intent.putExtra(MultiServiceConstants.DL, dlNo)
                        intent.putExtra(MultiServiceConstants.dob, dob)
                        intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
                        intent.putExtra(
                            MultiServiceConstants.whatServiceRequired,
                            whatServiceRequired
                        )
                        intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, rto_code)
                        intent.putExtra(MultiServiceConstants.lastEndorseStateCode, state_code)
                        intent.putExtra(MultiServiceConstants.lastEndorsedState, state_name)
                        intent.putExtra(MultiServiceConstants.lastEndorsedRTO, rto_name)
                        intent.putExtra(MultiServiceConstants.bioRecGenesis, bioRecGenesis)

                        if (lastEndorseStateCode.trim().equals(state_code.trim(), true)) {
                            intent.putExtra(
                                MultiServiceConstants.state_value,
                                MultiServiceConstants.same
                            )
                        } else {
                            intent.putExtra(
                                MultiServiceConstants.state_value,
                                MultiServiceConstants.differ
                            )
                        }

                        // Multi service changes
                        if (sarthiSession.getCode() == "950") {
                            intent.putExtra(MultiServiceConstants.multiList, eService)
                        } else {
                            intent.putExtra(MultiServiceConstants.multiList, multiList)
                        }

                        intent.putExtra(MultiServiceConstants.multiCheck, multiCheck)

                        startActivity(intent)

                        finish()
                    }

                }

            } catch (e: Exception) {
                Log.d("valueListActivity", e.localizedMessage)
            }


        }

        process_with_mobile.setOnClickListener {
            d.dismiss()
            proceedWithMobile()
        }

        d.show()
    }

    private fun proceedWithMobile() {
        try {
            if (sarthiSession.getCode() == MultiServiceConstants.FOUR) {

                whatServiceRequired[MultiServiceConstants.FT_FIVE] = SERVICE_IDP_OF_DL

                openMobileClass(whatServiceRequired)

            } else if (sarthiSession.getCode() == MultiServiceConstants.FIVE) {

                whatServiceRequired[MultiServiceConstants.FTT] = SERVICE_ABS_OF_DL

                openMobileClass(whatServiceRequired)

            } else if (sarthiSession.getCode() == MultiServiceConstants.FTF) {

                whatServiceRequired[MultiServiceConstants.FTF] = HILL_REGION_DL

                openMobileClass(whatServiceRequired)

            } else if (sarthiSession.getCode() == MultiServiceConstants.FT_SIX) {

                whatServiceRequired[MultiServiceConstants.FT_SIX] = DOB_CHANGE_Name

                openMobileClass(whatServiceRequired)

            } else if (sarthiSession.getCode() == MultiServiceConstants.FFE) {

                whatServiceRequired[MultiServiceConstants.FFE] = DOB_CHANGE_DL

                openMobileClass(whatServiceRequired)

            }else if (sarthiSession.getCode() == MultiServiceConstants.FTE) {

                whatServiceRequired[MultiServiceConstants.FTE] = CHANGE_PHOTO_SIGNATURE

                openMobileClass(whatServiceRequired)

            } else {
                if (state_code.equals(MultiServiceConstants.ZERO, true)) {
                    pop_up_msg(
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_SEL_STATE,
                            getString(R.string.please_select_state)
                        )
                    )
                } else if (rto_code.equals(MultiServiceConstants.ZERO, true) &&
                    state_code.trim() != MultiServiceConstants.DL
                ) {
                    pop_up_msg(
                        langSession.getPrefsData(
                            LanguageConstants.SELECT_RTO,
                            getString(R.string.please_select_rto)
                        )
                    )
                } else {
                    when {
                        sarthiSession.getCode().equals(MultiServiceConstants.ONE, true) -> {
                            whatServiceRequired[MultiServiceConstants.FOF] = SERVICE_RENEWAL_OF_DL
                        }

                        sarthiSession.getCode().equals(MultiServiceConstants.TWO, true) -> {
                            whatServiceRequired[MultiServiceConstants.FOT] = SERVICE_DUBLICATE_OF_DL
                        }

                        sarthiSession.getCode().equals(MultiServiceConstants.FT_SEVEN, true) -> {
                            whatServiceRequired[MultiServiceConstants.FT_SEVEN] =
                                RE_VALIDATION_OF_DL
                        }

                        sarthiSession.getCode().equals(MultiServiceConstants.THREE, true) -> {
                            whatServiceRequired[MultiServiceConstants.FO_FIVE] =
                                SERVICE_CHANGE_OF_ADDRESS_DL
                        }

                        sarthiSession.getCode().equals(MultiServiceConstants.SIX, true) -> {
                            whatServiceRequired[MultiServiceConstants.FOS] = SERVICE_REPLACE_OF_DL
                        }
                    }

                    val intent = Intent(this, SarthiProcessWithMobile::class.java)
                    intent.putExtra(MultiServiceConstants.DL, dlNo)
                    intent.putExtra(MultiServiceConstants.dob, dob)
                    intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
                    intent.putExtra(MultiServiceConstants.whatServiceRequired, whatServiceRequired)
                    intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, rto_code)
                    intent.putExtra(MultiServiceConstants.lastEndorseStateCode, state_code)
                    intent.putExtra(MultiServiceConstants.lastEndorsedState, state_name)
                    intent.putExtra(MultiServiceConstants.lastEndorsedRTO, rto_name)
                    intent.putExtra(MultiServiceConstants.bioRecGenesis, bioRecGenesis)

                    if (lastEndorseStateCode.trim().equals(state_code.trim(), true)) {
                        intent.putExtra(
                            MultiServiceConstants.state_value,
                            MultiServiceConstants.same
                        )
                    } else {
                        intent.putExtra(
                            MultiServiceConstants.state_value,
                            MultiServiceConstants.differ
                        )
                    }

                    // Multi service changes
                    intent.putExtra("multiList", multiList)
                    intent.putExtra("multiCheck", multiCheck)

                    startActivity(intent)
                    finish()
                }

            }

        } catch (e: Exception) {
            Log.d("valueListActivity", e.localizedMessage)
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

}
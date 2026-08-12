package com.nic.mparivahan.Dashboard.ui

import ai.protectt.app.security.main.AppProtecttInteractor
import android.annotation.SuppressLint
import android.annotation.TargetApi
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.text.format.DateFormat
import android.util.Base64
import android.util.Log
import android.view.*
import android.view.inputmethod.EditorInfo
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Account.CitizenLogin
import com.nic.mparivahan.Account.GenerateSecurity
import com.nic.mparivahan.Account.Model.SecurityViewModal
import com.nic.mparivahan.Account.NewUserIdRequest
import com.nic.mparivahan.Account.Repository.SecurityRepo
import com.nic.mparivahan.Account.SecurityFactory
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.randomString
import com.nic.mparivahan.Conts.LanguageChange.Companion.virtual_doc_screen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dl.DLVirtualRcScreen
import com.nic.mparivahan.Dl.DlInterface.DlService
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.Dl.Repository.DlRepository
import com.nic.mparivahan.Dl.ViewModel.DlViewModel
import com.nic.mparivahan.Dl.ViewModel.DlViewModelFactory
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Adapter.MyRecivedRcAdapter
import com.nic.mparivahan.RC.Adapter.MySharedRcAdapter
import com.nic.mparivahan.RC.Model.SharedDoc
import com.nic.mparivahan.RC.RcInterface.DeletMyRcRcDeletListner
import com.nic.mparivahan.RC.RcInterface.DeletSharedRcDeletListner
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.RcInterface.ReceivedRcInterface
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.ViewModel.RcViewModel
import com.nic.mparivahan.RC.ViewModel.RcViewModelFactory
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.VirtualDocumentLayoutBinding
import java.util.*
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.RC.Adapter.RCDownloderAdapter
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.RC.Model.ReceivedDoc
import kotlin.collections.ArrayList


class VirtualDocScreen : AppCompatActivity(), DeletSharedRcDeletListner,
    DeletMyRcRcDeletListner,
    ReceivedRcInterface {
    lateinit var mRcViewModel: RcViewModel
    lateinit var mRcService: RcService
    lateinit var mDlViewModel: DlViewModel
    lateinit var mDlService: DlService
    lateinit var databaseHelper: DatabaseHelper
    lateinit var arrayList: ArrayList<Document>
    lateinit var sessionManager: UserSessionManager
    lateinit var pDialog: ProgressDialog
    lateinit var shared_adapter: MySharedRcAdapter
    lateinit var received_adapter: MyRecivedRcAdapter
    var position: Int = 0
    var MyRcAdapterPosition: Int = 0
    lateinit var myRcAdapter: RCDownloderAdapter
    lateinit var selectedRcNumber: String
    lateinit var binding: VirtualDocumentLayoutBinding
    lateinit var progress_bar: ProgressBar
    lateinit var dl_data: DldetobjX
    private var selectedRc: String = ""
    lateinit var session: LanguageKeySession

    //Protect AI change
    private lateinit var mSecurityViewModal: SecurityViewModal
    private lateinit var mGenerateSecurity: GenerateSecurity
    var apiNumber = 0

    @SuppressLint("SetTextI18n")
    @TargetApi(Build.VERSION_CODES.HONEYCOMB)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.virtual_document_layout)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        mDlService = DlService.getInstance(this@VirtualDocScreen)
        mRcService = RcService.getInstance(this@VirtualDocScreen)
        sessionManager = UserSessionManager(this)
        session = LanguageKeySession(this@VirtualDocScreen)
        binding = VirtualDocumentLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        virtual_doc_screen(this, binding)
        databaseHelper = DatabaseHelper.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        mDlViewModel = ViewModelProvider(
            this,
            DlViewModelFactory(DlRepository(mDlService))
        ).get(DlViewModel::class.java)
        binding.nexgenarrow.setOnClickListener {

            finish()
        }

        //Protect AI change
        mGenerateSecurity = GenerateSecurity.getInstance(this@VirtualDocScreen)
        mSecurityViewModal = ViewModelProvider(
            this,
            SecurityFactory(SecurityRepo(mGenerateSecurity))
        )[SecurityViewModal::class.java]

        binding.optionMenuDlLinear.setOnClickListener {

            val popup = PopupMenu(this, binding.optionMenuDlLinear)
            popup.inflate(R.menu.dl_menu)

            /////Language Key Add
            val menuView: MenuItem = popup.menu.findItem(R.id.menu1)
            val menuRefresh: MenuItem = popup.menu.findItem(R.id.menu2)
            val menuDelete: MenuItem = popup.menu.findItem(R.id.menu3)

            menuView.title = session.getPrefsData(LanguageConstants.LABEL_VIEW, "View")
            menuRefresh.title = session.getPrefsData(LanguageConstants.refresh, "Refresh")
            menuDelete.title = session.getPrefsData(LanguageConstants.delete, "Delete")

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                popup.gravity = Gravity.RIGHT
            }
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.menu1 -> {
                        val intent = Intent(this@VirtualDocScreen, DLVirtualRcScreen::class.java)
                        startActivity(intent)
                    }

                    R.id.menu2 -> {

                        try {
                            if (CheckConnection.checkForInternet(this)) {
                                binding.progressBar.visibility = View.VISIBLE
                                dl_data = databaseHelper.dlDetailsList[0].dldetails!!
                                val str: String = dl_data.dlobj.dlLicno.trim()
                                var docId = databaseHelper.getDocIdByDL(str)
                                if (docId.equals("0")) {
                                    docId = databaseHelper.getDocIdByDL(
                                        binding.dlN.text.toString().replace("\\s".toRegex(), "")
                                    )
                                }
                                mDlViewModel.updateDlDoc(
                                    docId,
                                    "DL",
                                    sutils.changeUpdateDlDate(dl_data.bioObj.bioDob.trim()), this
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

                            //mDlViewModel.getDlDetailsServiceV3(dl_data.dlobj.dlLicno.toString().trim(), sutils.changedateformat1(dl_data.bioObj.bioDob.toString().trim()))
                        } catch (e: Exception) {
                            binding.progressBar.visibility = View.GONE
                            e.printStackTrace()

                        }
                    }

                    R.id.menu3 -> {

                        if (CheckConnection.checkForInternet(this)) {
                            if (!binding.dlN.text.toString().isNullOrEmpty()) {
                                try {
                                    pDialog.show()
                                    val str: String = binding.dlN.text.toString()
                                    var doc_id = databaseHelper.getDocIdByDL(str)
                                    if (doc_id.equals("0")) {
                                        doc_id = databaseHelper.getDocIdByDL(
                                            binding.dlN.text.toString().replace("\\s".toRegex(), "")
                                        )
                                    }
                                    if (!doc_id.isNullOrEmpty()) {
                                        mRcViewModel.deletMYDL(doc_id, this)
                                    }
                                } catch (e: Exception) {
                                    pDialog.dismiss()
                                    e.printStackTrace()
                                }
                            }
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
                }
                false
            }
            //displaying the popup
            //displaying the popup
            popup.show()

        }


        binding.btnOtheVehicle.setOnClickListener {

            binding.btnMyVehicle.setBackgroundColor(
                ContextCompat.getColor(
                    this,
                    R.color.gery_doc_color
                )
            )
            binding.btnOtheVehicle.setBackgroundResource(R.drawable.round_title_shape_doc)
            binding.btnOtheVehicle.setTextColor(ContextCompat.getColor(this, R.color.white))
            binding.btnMyVehicle.setTextColor(ContextCompat.getColor(this, R.color.black))
            binding.rcLayout.visibility = View.GONE
            binding.dlLayout.visibility = View.VISIBLE
            try {
                setDlDetails()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        binding.btnMyVehicle.setOnClickListener {

            binding.btnMyVehicle.setBackgroundResource(R.drawable.round_title_shape_doc)
            binding.btnOtheVehicle.setBackgroundColor(
                ContextCompat.getColor(
                    this,
                    R.color.gery_doc_color
                )
            )
            binding.btnMyVehicle.setTextColor(ContextCompat.getColor(this, R.color.white))
            binding.btnOtheVehicle.setTextColor(ContextCompat.getColor(this, R.color.black))
            //    binding.vehicleServiceRecycler.visibility = View.VISIBLE
            binding.rcLayout.visibility = View.VISIBLE
            binding.dlLayout.visibility = View.GONE
            binding.statusLinear.visibility = View.GONE

            try {
                binding.shareIcon.setBackgroundResource(R.drawable.shared_recieved_rc_background)
                binding.recivedIcon.setBackgroundResource(R.drawable.shared_recieved_rc_background)
                binding.myRcIcon.setBackgroundResource(R.drawable.shared_received_rc_background_ontap)
                binding.myRcTxt.setTextColor(ContextCompat.getColor(this, R.color.white))
                binding.sharedRcText.setTextColor(ContextCompat.getColor(this, R.color.black))
                binding.recivedRcText.setTextColor(ContextCompat.getColor(this, R.color.black))

                binding.recivedRcImg.setImageResource(R.drawable.received_rc_ontap)
                binding.sharedRcImg.setImageResource(R.drawable.shared_rc_ontap)
                binding.myRcIconImg.setImageResource(R.drawable.my_rc_ontap)

                //Protect AI Change
                apiNumber = 1
                createRequest()
                /*
                                var  arrayList:ArrayList<Document> = databaseHelper.getRcListForHomeAdapter() as ArrayList<Document>
                                if (arrayList.size > 0)
                                {
                                    binding.statusTxt.visibility = View.GONE
                                    binding.recyclerview.adapter = null
                                    myRcAdapter = RCDownloderAdapter(arrayList, this, this)
                                    binding.recyclerview.adapter = myRcAdapter
                                }
                                else
                                {
                                    binding.recyclerview.adapter = null
                                    binding.statusTxt.visibility = View.VISIBLE
                                    binding.statusTxt.text = session.getPrefsData(LanguageConstants.no_rc_found, "No Virtual RC Found")
                                    binding.statusLinear.visibility = View.VISIBLE
                                    binding.statusTxt2.text = session.getPrefsData(LanguageConstants.no_virtual_rc,
                                        "There is no Virtual RC \nfound for your account")
                                }
                */


            } catch (error: Exception) {
                error.printStackTrace()
            }


        }


        binding.recyclerview.layoutManager = LinearLayoutManager(applicationContext)
        mRcViewModel = ViewModelProvider(
            this,
            RcViewModelFactory(RcRepository(mRcService))
        ).get(RcViewModel::class.java)
        try {
            arrayList = databaseHelper.getRcListForHomeAdapter() as ArrayList<Document>
            //Protect AI Change
            apiNumber = 2
            createRequest()
            /*
                        if (arrayList.size > 0)
                        {
                            binding.myRcIcon.setBackgroundResource(R.drawable.shared_received_rc_background_ontap)
                            binding.myRcTxt.setTextColor(ContextCompat.getColor(this, R.color.white))
                            binding.sharedRcText.setTextColor(ContextCompat.getColor(this, R.color.black))
                            binding.recivedRcText.setTextColor(ContextCompat.getColor(this, R.color.black))

                            binding.recivedRcImg.setImageResource(R.drawable.received_rc_ontap)
                            binding.sharedRcImg.setImageResource(R.drawable.shared_rc_ontap)
                            binding.myRcIconImg.setImageResource(R.drawable.my_rc_ontap)

                            binding.statusLinear.visibility = View.GONE
                            binding.statusTxt.visibility=View.GONE
                            myRcAdapter = RCDownloderAdapter(arrayList, this, this)
                            binding.recyclerview.adapter = myRcAdapter
                        }
                        else
                        {
                            binding.statusTxt.visibility=View.VISIBLE
                            binding.statusTxt.text=     session.getPrefsData(LanguageConstants.no_rc_found,
                                "No Virtual RC Found")

                            binding.statusLinear.visibility = View.VISIBLE
                            binding.statusTxt2.text =  session.getPrefsData(LanguageConstants.no_virtual_rc,
                                "There is no Virtual RC \nfound for your account")

                        }
            */
        } catch (error: Exception) {
            error.printStackTrace()
        }

        binding.myRcIcon.setOnClickListener {

            try {
                binding.shareIcon.setBackgroundResource(R.drawable.shared_recieved_rc_background)
                binding.recivedIcon.setBackgroundResource(R.drawable.shared_recieved_rc_background)
                binding.myRcIcon.setBackgroundResource(R.drawable.shared_received_rc_background_ontap)
                binding.myRcTxt.setTextColor(ContextCompat.getColor(this, R.color.white))
                binding.sharedRcText.setTextColor(ContextCompat.getColor(this, R.color.black))
                binding.recivedRcText.setTextColor(ContextCompat.getColor(this, R.color.black))

                binding.recivedRcImg.setImageResource(R.drawable.received_rc_ontap)
                binding.sharedRcImg.setImageResource(R.drawable.shared_rc_ontap)
                binding.myRcIconImg.setImageResource(R.drawable.my_rc_ontap)


                arrayList = databaseHelper.getRcListForHomeAdapter() as ArrayList<Document>
                //Protect AI Change
                apiNumber = 3
                createRequest()
                /*
                                if (arrayList.size > 0)
                                {
                                    binding.statusTxt.visibility = View.GONE
                                    binding.statusLinear.visibility = View.GONE
                                    binding.recyclerview.adapter = null
                                    myRcAdapter = RCDownloderAdapter(arrayList, this, this)
                                    binding.recyclerview.adapter = myRcAdapter
                                }
                                else
                                {
                                    binding.recyclerview.adapter = null
                                    binding.statusTxt.visibility = View.VISIBLE
                                    binding.statusTxt.text =    session.getPrefsData(LanguageConstants.no_rc_found,
                                        "No Virtual RC Found")

                                    binding.statusLinear.visibility = View.VISIBLE
                                    binding.statusTxt2.text =  session.getPrefsData(LanguageConstants.no_virtual_rc,
                                        "There is no Virtual RC \nfound for your account")


                                }
                */

            } catch (error: Exception) {
                error.printStackTrace()
            }
        }

        binding.shareIcon.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {

                binding.shareIcon.setBackgroundResource(R.drawable.shared_received_rc_background_ontap)
                binding.recivedIcon.setBackgroundResource(R.drawable.shared_recieved_rc_background)
                binding.myRcIcon.setBackgroundResource(R.drawable.shared_recieved_rc_background)
                binding.myRcTxt.setTextColor(ContextCompat.getColor(this, R.color.black))
                binding.sharedRcText.setTextColor(ContextCompat.getColor(this, R.color.white))
                binding.recivedRcText.setTextColor(ContextCompat.getColor(this, R.color.black))

                binding.recivedRcImg.setImageResource(R.drawable.received_rc_ontap)
                binding.sharedRcImg.setImageResource(R.drawable.shared_rc_org)
                binding.myRcIconImg.setImageResource(R.drawable.my_rc_org)


                pDialog.show()
                mRcViewModel.getSharedRecivedDocResponse(sessionManager.getID(), this)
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

        binding.recivedIcon.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {
                binding.shareIcon.setBackgroundResource(R.drawable.shared_recieved_rc_background)
                binding.recivedIcon.setBackgroundResource(R.drawable.shared_received_rc_background_ontap)
                binding.myRcIcon.setBackgroundResource(R.drawable.shared_recieved_rc_background)
                binding.recivedRcImg.setImageResource(R.drawable.received_rc_org)
                binding.sharedRcImg.setImageResource(R.drawable.shared_rc_ontap)
                binding.myRcIconImg.setImageResource(R.drawable.my_rc_org)
                binding.myRcTxt.setTextColor(ContextCompat.getColor(this, R.color.black))
                binding.sharedRcText.setTextColor(ContextCompat.getColor(this, R.color.black))
                binding.recivedRcText.setTextColor(ContextCompat.getColor(this, R.color.white))

                pDialog.show()
                mRcViewModel.getRecivedRc(sessionManager.getID(), this)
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


        // calling shared rc adapter -- >
        mRcViewModel.getShareRecivedDoc.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("VTLD001", ignoreCase = true)) {
                    if (it.sharedDocs.size > 0) {
                        binding.statusLinear.visibility = View.GONE
                        binding.statusTxt.visibility = View.GONE
                        binding.recyclerview.adapter = null
                        shared_adapter =
                            MySharedRcAdapter(it.sharedDocs as ArrayList<SharedDoc>, this, this)
                        binding.recyclerview.adapter = shared_adapter

                    } else {
                        binding.recyclerview.adapter = null
                        binding.statusTxt.visibility = View.VISIBLE
                        binding.statusLinear.visibility = View.VISIBLE
                        binding.statusTxt2.text = session.getPrefsData(
                            LanguageConstants.no_shared_rc_account,
                            "There is no Shared RC \nfound for your account"
                        )
                        binding.statusTxt.text = session.getPrefsData(
                            LanguageConstants.no_shared_rc,
                            "No Shared RC Found"
                        )

                    }

                } else if (it.statusCode.equals("VTLD007", ignoreCase = true)) {
                    binding.recyclerview.adapter = null
                    binding.statusLinear.visibility = View.VISIBLE
                    binding.statusTxt2.text = session.getPrefsData(
                        LanguageConstants.no_shared_rc_account,
                        "There is no Shared RC \nfound for your account"
                    )
                    binding.statusTxt.visibility = View.VISIBLE
                    binding.statusTxt.text = session.getPrefsData(
                        LanguageConstants.no_shared_rc,
                        "No Shared RC Found"
                    )
                    ///binding.statusTxt.text = session.getPrefsData(LanguageKey.title_no_shared_rc_found,"No Shared RC Found")
                } else if (it.statusCode.equals("VTLD090", true)) {
                    pDialog.dismiss()
                    Contstant.logout_msg(this, it.statusDesc, 1)

                } else if (it.statusCode.equals("VTLD091", true)) {
                    pDialog.dismiss()
                    Contstant.logout_msg(this, it.statusDesc, 2)
                } else {
                    binding.recyclerview.adapter = null
                    binding.statusLinear.visibility = View.VISIBLE
                    binding.statusTxt2.text = session.getPrefsData(
                        LanguageConstants.no_shared_rc_account,
                        "There is no Shared RC \nfound for your account"
                    )
                    binding.statusTxt.visibility = View.VISIBLE
                    binding.statusTxt.text = session.getPrefsData(
                        LanguageConstants.no_shared_rc,
                        "No Shared RC Found"
                    )
                    ///binding.statusTxt.text = session.getPrefsData(LanguageKey.title_no_shared_rc_found,"No Shared RC Found")
                }
            } catch (error: Exception) {
                pDialog.dismiss()

                Log.e("error-1-", it.toString())
                error.printStackTrace()

                val toast = Toast.makeText(
                    applicationContext,
                    session.getPrefsData(
                        LanguageConstants.number_mparivahan,
                        "Number is not registered with the mParivahan"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()

            }
        }

        mRcViewModel.getRecivedDoc.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("VTLD001", ignoreCase = true)) {

                    if (it.receivedDocs.size > 0) {
                        binding.statusLinear.visibility = View.GONE
                        binding.statusTxt.visibility = View.GONE
                        binding.recyclerview.adapter = null
                        received_adapter = MyRecivedRcAdapter(
                            it.receivedDocs as ArrayList<ReceivedDoc>,
                            this,
                            this
                        )
                        binding.recyclerview.adapter = received_adapter

                    } else {
                        binding.statusLinear.visibility = View.VISIBLE
                        binding.statusLinear.visibility = View.VISIBLE

                        binding.statusTxt.visibility = View.VISIBLE
                        binding.recyclerview.adapter = null
                        binding.statusTxt.text = session.getPrefsData(
                            LanguageConstants.no_rcv_rc,
                            "No Received RC Found"
                        )
                        binding.statusTxt2.text = session.getPrefsData(
                            LanguageConstants.no_rcv_rc_acc,
                            "There is no Received RC \nfound for your account"
                        )
                    }

                } else if (it.statusCode.equals("VTLD007", ignoreCase = true)) {
                    binding.recyclerview.adapter = null
                    binding.statusLinear.visibility = View.VISIBLE

                    binding.statusTxt.visibility = View.VISIBLE
                    binding.recyclerview.adapter = null
                    binding.statusTxt.text =
                        session.getPrefsData(LanguageConstants.no_rcv_rc, "No Received RC Found")
                    binding.statusTxt2.text = session.getPrefsData(
                        LanguageConstants.no_rcv_rc_acc,
                        "There is no Received RC \nfound for your account"
                    )
                } else if (it.statusCode.equals("VTLD090", true)) {
                    pDialog.dismiss()
                    Contstant.logout_msg(this, it.statusDesc, 1)

                } else if (it.statusCode.equals("VTLD091", true)) {
                    pDialog.dismiss()
                    Contstant.logout_msg(this, it.statusDesc, 2)
                } else if (it.statusCode.equals("VTLD099", true)) {
                    binding.statusTxt.visibility = View.VISIBLE
                    binding.statusLinear.visibility = View.VISIBLE

                    binding.recyclerview.adapter = null
                    binding.statusTxt.text =
                        session.getPrefsData(LanguageConstants.no_rcv_rc, "No Received RC Found")
                    binding.statusTxt2.text = session.getPrefsData(
                        LanguageConstants.no_rcv_rc_acc,
                        "There is no Received RC \nfound for your account"
                    )
                } else {
                    binding.statusTxt.visibility = View.VISIBLE
                    binding.statusLinear.visibility = View.VISIBLE

                    binding.recyclerview.adapter = null
                    binding.statusTxt.text =
                        session.getPrefsData(LanguageConstants.no_rcv_rc, "No Received RC Found")
                    binding.statusTxt2.text = session.getPrefsData(
                        LanguageConstants.no_rcv_rc_acc,
                        "There is no Received RC \nfound for your account"
                    )
                }
            } catch (error: Exception) {
                pDialog.dismiss()

                Log.e("error-1-", it.toString())
                error.printStackTrace()

                binding.statusLinear.visibility = View.VISIBLE
                binding.statusTxt.visibility = View.VISIBLE
                binding.statusTxt.text =
                    session.getPrefsData(LanguageConstants.no_rcv_rc, "No Received RC Found")
                binding.statusTxt2.text = session.getPrefsData(
                    LanguageConstants.no_rcv_rc_acc,
                    "There is no Received RC \nfound for your account"
                )
                binding.statusTxt.visibility = View.VISIBLE
                binding.recyclerview.adapter = null


            }
        }

        mRcViewModel.getRecivedDoc_error.observe(this) {
            pDialog.dismiss()

            val toast = Toast.makeText(
                applicationContext,
                session.getPrefsData(
                    LanguageConstants.NO_DETAILS,
                    "Unable to get the details, Please try after sometimes!"
                ),
                Toast.LENGTH_LONG
            )
            toast.show()

        }

        // for delet the shared Rc
        mRcViewModel.getSharedRcDeletedResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("VTLD001", ignoreCase = true)) {
                    try {
                        shared_adapter.removeItem(position)
                        shareDiloge(
                            this, session.getPrefsData(
                                LanguageConstants.share_rc_deleted,
                                "Shared RC Successfully Deleted"
                            )
                        )

                    } catch (error: Exception) {
                        error.printStackTrace()
                    }

                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    shareDiloge(this, it.statusDesc)
                } else {
                    val toast = Toast.makeText(
                        applicationContext,
                        session.getPrefsData(
                            LanguageConstants.unable_share_rc_deleted,
                            "Unable to delete the shared Rc, Please try after some time"
                        ),
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                }
            } catch (error: Exception) {
                pDialog.dismiss()

                error.printStackTrace()
                val toast = Toast.makeText(
                    applicationContext,
                    session.getPrefsData(
                        LanguageConstants.unable_share_rc_deleted,
                        "Unable to delete the shared Rc, Please try after some time"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()

            }
        }

        mRcViewModel.getSharedRcDeletedResponseError.observe(this) {
            val toast = Toast.makeText(
                applicationContext,
                session.getPrefsData(
                    LanguageConstants.unable_share_rc_deleted,
                    "Unable to delete the shared Rc, Please try after some time"
                ),
                Toast.LENGTH_LONG
            )
            toast.show()
        }

        mRcViewModel.getReceivedRcDeletedResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("VTLD001", ignoreCase = true)) {
                    try {
                        received_adapter.removeItem(position)
                        shareDiloge(
                            this, session.getPrefsData(
                                LanguageConstants.rcv_rc_deleted,
                                "Received RC Successfully Deleted!"
                            )
                        )
                    } catch (error: Exception) {
                        error.printStackTrace()
                    }
                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    shareDiloge(this, it.statusDesc)
                } else {
                    val toast = Toast.makeText(
                        applicationContext,
                        session.getPrefsData(
                            LanguageConstants.unable_rcv_rc_deleted,
                            "Unable to delete the Received RC, Please try after some times"
                        ),
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                }
            } catch (error: Exception) {
                pDialog.dismiss()

                error.printStackTrace()
                val toast = Toast.makeText(
                    applicationContext,
                    session.getPrefsData(
                        LanguageConstants.unable_rcv_rc_deleted,
                        "Unable to delete the Received RC, Please try after some times"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()

            }
        }

        //for delet the MyRc--
        mRcViewModel.getMyRcdeletResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("VTLD001", ignoreCase = true)) {
                    try {
                        myRcAdapter.removeItem(MyRcAdapterPosition)
                        databaseHelper.deleteRCDetails(selectedRcNumber)
                        if (!DashUtils.is_Null(it.statusDesc)) {
                            shareDiloge(
                                this, session.getPrefsData(
                                    LanguageConstants.rc_deleted,
                                    "Virtual RC successfully deleted!"
                                )
                            )
                        } else {
                            shareDiloge(
                                this, session.getPrefsData(
                                    LanguageConstants.rc_deleted,
                                    "Virtual RC successfully deleted!"
                                )
                            )
                        }

                        try {
                            arrayList =
                                databaseHelper.getRcListForHomeAdapter() as ArrayList<Document>
                            if (arrayList.size > 0) {

                            } else {
                                binding.recyclerview.adapter = null
                                binding.statusTxt.visibility = View.VISIBLE
                                binding.statusTxt.text = session.getPrefsData(
                                    LanguageConstants.no_rc_found,
                                    "No Virtual RC Found"
                                )

                                binding.statusLinear.visibility = View.VISIBLE
                                binding.statusTxt2.text = session.getPrefsData(
                                    LanguageConstants.no_virtual_rc,
                                    "There is no Virtual RC \nfound for your account"
                                )
                            }
                        } catch (e: Exception) {

                        }
                    } catch (error: Exception) {
                        error.printStackTrace()

                        val toast = Toast.makeText(
                            applicationContext, session.getPrefsData(
                                LanguageConstants.unable_dlt_rc,
                                "Unable to delete the Virtual Rc, Please try after some time"
                            ),
                            Toast.LENGTH_LONG
                        )
                        toast.show()
                    }

                } else if (it.statusCode.equals("VTLD090", true)) {
                    Contstant.logout_msg(this, it.statusDesc, 1)

                } else if (it.statusCode.equals("VTLD091", true)) {
                    Contstant.logout_msg(this, it.statusDesc, 2)
                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    shareDiloge(this, it.statusDesc)
                } else {
                    val toast = Toast.makeText(
                        applicationContext, session.getPrefsData(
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
                error.printStackTrace()

                val toast = Toast.makeText(
                    applicationContext, session.getPrefsData(
                        LanguageConstants.unable_dlt_rc,
                        "Unable to delete the Virtual Rc, Please try after some time"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()
            }
        }
        mRcViewModel.getMyRcdeletResponseError.observe(this) {

            pDialog.dismiss()
            val toast = Toast.makeText(
                applicationContext, session.getPrefsData(
                    LanguageConstants.unable_dlt_rc,
                    "Unable to delete the Virtual Rc, Please try after some time"
                ),
                Toast.LENGTH_LONG
            )
            toast.show()
        }

        // delet the DL --->
        mRcViewModel.getMyDLdeletResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("VTLD001", ignoreCase = true)) {
                    try {
                        //delete Table DL Details
                        databaseHelper.deleteCreateDLDetailsTable()
                        shareDiloge(
                            this, session.getPrefsData(
                                LanguageConstants.virtualdl_dltd,
                                "Virtual DL successfully deleted!"
                            )
                        )
                        setDlDetails()

                    } catch (error: Exception) {
                        error.printStackTrace()

                        val toast = Toast.makeText(
                            applicationContext, session.getPrefsData(
                                LanguageConstants.unable_dlt_dl,
                                "Unable to delete the Virtual DL, Please try after some times"
                            ),
                            Toast.LENGTH_LONG
                        )
                        toast.show()
                        /* val toast = Toast.makeText(
                            applicationContext,
                            session.getPrefsData(LanguageKey.label_dash_unbl_del_dl,"Unable to delete the Virtual DL, Please try after some times"),
                            Toast.LENGTH_LONG
                        )
                        toast.show()*/
                    }

                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    shareDiloge(this, it.statusDesc)
                } else {
                }
            } catch (error: Exception) {
                pDialog.dismiss()

                Log.e("error-1-", it.toString())
                error.printStackTrace()

                val toast = Toast.makeText(
                    applicationContext,
                    session.getPrefsData(
                        LanguageConstants.unable_dlt_dl,
                        "Unable to delete the Virtual DL, Please try after some time"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()
                /* val toast = Toast.makeText(
                            applicationContext,
                            session.getPrefsData(LanguageKey.label_dash_unbl_del_dl,"Unable to delete the Virtual DL, Please try after some times"),
                            Toast.LENGTH_LONG
                        )
                        toast.show()*/

            }
        }

        mRcViewModel.getMyDLdeletResponseError.observe(this) {

            pDialog.dismiss()
            val toast = Toast.makeText(
                applicationContext,
                session.getPrefsData(
                    LanguageConstants.unable_dlt_dl,
                    "Unable to delete the Virtual DL, Please try after some time"
                ),
                Toast.LENGTH_LONG
            )
            toast.show()
            /* val toast = Toast.makeText(
                            applicationContext,
                            session.getPrefsData(LanguageKey.label_dash_unbl_del_dl,"Unable to delete the Virtual DL, Please try after some times"),
                            Toast.LENGTH_LONG
                        )
                        toast.show()*/

        }

        //for update the Virtual Rc -->
        mRcViewModel.UpdateRC.observe(this) {

            pDialog.dismiss()
            try {
                if (it.statusCode.toString().equals("NP001", true)) {
                    try {
                        databaseHelper.UploadRc(it.nrvDetails.rc_regn_no, it.nrvDetails, 0)
                        myRcAdapter.notifyDataSetChanged()
                        shareDiloge(
                            this,
                            session.getPrefsData(
                                LanguageConstants.virtualrc_updated,
                                "Virtual RC successfully updated"
                            )
                        )
                    } catch (e: Exception) {

                    }

                } else {
                    shareDiloge(
                        this, session.getPrefsData(
                            LanguageConstants.unable_update_rc,
                            "Unable to Update the Virtual RC, Please try after some time"
                        )
                    )
                }
            } catch (ERROR: Exception) {
                pDialog.dismiss()
                shareDiloge(
                    this, session.getPrefsData(
                        LanguageConstants.unable_update_rc,
                        "Unable to Update the Virtual RC, Please try after some time"
                    )
                )
            }
        }

        mRcViewModel.UpdateRCError.observe(this) {

            pDialog.dismiss()
            try {
                shareDiloge(
                    this, session.getPrefsData(
                        LanguageConstants.unable_update_rc,
                        "Unable to Update the Virtual RC, Please try after some time"
                    )
                )

            } catch (ERROR: Exception) {

            }
        }

        mDlViewModel.dlServiceMYDL_Livedata.observe(this) {
            try {
                binding.progressBar.visibility = View.GONE
                try {
                    binding.dlHolderNameN.text = it.dldetobj[0].bioObj.bioFullName
                    binding.dlHolderAddressN.text =
                        it.dldetobj[0].bioObj.bioPermAdd1 + " " + it.dldetobj[0].bioObj.bioPermAdd2
                    binding.dlHolderIssueDateN.text =
                        session.getPrefsData(
                            LanguageConstants.issue_date,
                            "Issue Date"
                        ) + sutils.dateformatSarthi(it.dldetobj[0].dlobj.dlIssuedt)
                    binding.dlHolderValidUptoN.text =
                        session.getPrefsData(
                            LanguageConstants.LABEL_DL_SERV_VALID_UPTO,
                            "Valid Upto"
                        ) + sutils.dateformatSarthi(it.dldetobj[0].dlobj.dlNtValdtoDt)
                    binding.optionMenuDlLinear.visibility = View.VISIBLE

                    val long = databaseHelper.saveDLDetailsForVirtualDoc(
                        it.dldetobj[0].dlobj.dlLicno.trim(),
                        it.dldetobj[0]
                    )
                } catch (error: Exception) {
                    error.printStackTrace()
                    binding.innerDlLayout.alpha = .5f
                    binding.downloadDl.visibility = View.VISIBLE
                }
            } catch (e: Exception) {
                e.printStackTrace()
                binding.progressBar.visibility = View.GONE
                binding.innerDlLayout.alpha = .5f
                binding.downloadDl.visibility = View.VISIBLE

            }
        }

        mDlViewModel.dlServiceMYDL_LivedataError.observe(this) {

            try {
                Log.e("Track", "111")
                //  Log.e("Track", it.dldetobj[0].toString())
                binding.progressBar.visibility = View.GONE
                binding.innerDlLayout.alpha = .5f
                binding.downloadDl.visibility = View.VISIBLE
            } catch (e: Exception) {
                e.printStackTrace()
                binding.progressBar.visibility = View.GONE

            }
        }

        mDlViewModel.dlServiceMYDL3_Livedata.observe(this) {
            try {
                Log.e("Track", "111")
                Log.e("Track", it.dldetobj[0].toString())
                binding.progressBar.visibility = View.GONE
                try {

                    databaseHelper.saveDLDetailsForVirtualDoc(
                        it.dldetobj[0].dlobj.dlLicno.trim(),
                        it.dldetobj[0]
                    )

                    setDlDetails()
                    shareDiloge(
                        this, session.getPrefsData(
                            LanguageConstants.dl_updated,
                            "Virtual DL Successfully updated!"
                        )
                    )
                } catch (error: Exception) {
                    error.printStackTrace()
                    shareDiloge(
                        this, session.getPrefsData(
                            LanguageConstants.unable_update_dl,
                            "Unable to update the Virtual DL, Please try after some time"
                        )
                    )

                }
            } catch (e: Exception) {
                e.printStackTrace()
                binding.progressBar.visibility = View.GONE

            }
        }

        mDlViewModel.dlServiceMYDL3_LivedataError.observe(this) {

            try {
                Log.e("Track", "111")
                //  Log.e("Track", it.dldetobj[0].toString())
                binding.progressBar.visibility = View.GONE
                shareDiloge(
                    this, session.getPrefsData(
                        LanguageConstants.unable_update_dl,
                        "Unable to update the Virtual DL, Please try after some time"
                    )
                )

            } catch (e: Exception) {
                e.printStackTrace()
                binding.progressBar.visibility = View.GONE

            }


        }

        mDlViewModel.dlVirtualDocUpdateSuccess.observe(this) {
            /*if (pDialog.isShowing) {
                pDialog.dismiss()
            }*/
            if (it.statusCode == "VTLD001") {
                mDlViewModel.getDlDetailsServiceV3(
                    dl_data.dlobj.dlLicno.toString().trim(),
                    sutils.changedateformat1(dl_data.bioObj.bioDob.toString().trim()),
                    this
                )
            } else if (it.statusCode.equals("VTLD090", true)) {
                pDialog.dismiss()
                Contstant.logout_msg(this, it.statusDesc, 1)

            } else if (it.statusCode.equals("VTLD091", true)) {
                pDialog.dismiss()
                Contstant.logout_msg(this, it.statusDesc, 2)
            } else {
                if (!DashUtils.is_Null(it.statusDesc)) {
                    pDialog.dismiss()
                    shareDiloge(this, it.statusDesc)

                } else {

                }
            }


        }

        mDlViewModel.dlVirtualDocUpdateError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            shareDiloge(
                this, session.getPrefsData(
                    LanguageConstants.unable_update_dl,
                    "Unable to update the Virtual DL, Please try after some time"
                )
            )
        }

        mRcViewModel.updateVirtualDocSuccess.observe(this) {

            if (it.statusCode == "VTLD001") {
                try {
                    //Protect AI Change
                    apiNumber = 4
                    createRequest()
                    /*
                        val docId = databaseHelper.getDocIdByRc(selectedRc)
                        mRcViewModel.doUpdatelRC(sessionManager.getID(), docId, this)
                    */
                } catch (e: Exception) {

                }

            } else if (it.statusCode.equals("VTLD090", true)) {
                pDialog.dismiss()
                Contstant.logout_msg(this, it.statusDesc, 1)

            } else if (it.statusCode.equals("VTLD091", true)) {
                pDialog.dismiss()
                Contstant.logout_msg(this, it.statusDesc, 2)
            } else if (!DashUtils.is_Null(it.statusDesc)) {
                pDialog.dismiss()
                shareDiloge(this, it.statusDesc)


            } else {

            }


        }

        mRcViewModel.updateVirtualDocError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            shareDiloge(
                this, session.getPrefsData(
                    LanguageConstants.unable_update_rc,
                    "Unable to Update the Virtual RC, Please try after some times!"
                )
            )
        }

        binding.downloadDl.setOnClickListener(View.OnClickListener {

            try {
                binding.downloadDl.visibility = View.GONE
                popDobForDL(this, binding.dlN.text.toString().trim())

            } catch (e: Exception) {
                e.printStackTrace()
            }


        })

        //Protect AI change
        mSecurityViewModal.mUpdateApiResponse.observe(this) {
            try {
                if (it.statusCode == "TSSP001") {
                    Contstant.keyAfterLogin = AppProtecttInteractor.getProtecttTrust(
                        it.data.toString(),
                        applicationContext,
                        "prod"
                    )
                    when (apiNumber) {
                        1 -> {
                            Log.d("apiNumber -- 1", "Enter")
                            var arrayList: ArrayList<Document> =
                                databaseHelper.getRcListForHomeAdapter() as ArrayList<Document>
                            if (arrayList.size > 0) {

                                binding.statusTxt.visibility = View.GONE
                                binding.recyclerview.adapter = null
                                myRcAdapter = RCDownloderAdapter(arrayList, this, this)
                                binding.recyclerview.adapter = myRcAdapter
                            } else {
                                binding.recyclerview.adapter = null
                                binding.statusTxt.visibility = View.VISIBLE
                                binding.statusTxt.text =
                                    session.getPrefsData(
                                        LanguageConstants.no_rc_found,
                                        "No Virtual RC Found"
                                    )
                                binding.statusLinear.visibility = View.VISIBLE
                                binding.statusTxt2.text = session.getPrefsData(
                                    LanguageConstants.no_virtual_rc,
                                    "There is no Virtual RC \nfound for your account"
                                )
                            }
                        }

                        2 -> {
                            Log.d("apiNumber -- 2", "Enter")
                            if (arrayList.size > 0) {
                                binding.myRcIcon.setBackgroundResource(R.drawable.shared_received_rc_background_ontap)
                                binding.myRcTxt.setTextColor(
                                    ContextCompat.getColor(
                                        this,
                                        R.color.white
                                    )
                                )
                                binding.sharedRcText.setTextColor(
                                    ContextCompat.getColor(
                                        this,
                                        R.color.black
                                    )
                                )
                                binding.recivedRcText.setTextColor(
                                    ContextCompat.getColor(
                                        this,
                                        R.color.black
                                    )
                                )

                                binding.recivedRcImg.setImageResource(R.drawable.received_rc_ontap)
                                binding.sharedRcImg.setImageResource(R.drawable.shared_rc_ontap)
                                binding.myRcIconImg.setImageResource(R.drawable.my_rc_ontap)

                                binding.statusLinear.visibility = View.GONE
                                binding.statusTxt.visibility = View.GONE
                                myRcAdapter = RCDownloderAdapter(arrayList, this, this)
                                binding.recyclerview.adapter = myRcAdapter
                            } else {
                                binding.statusTxt.visibility = View.VISIBLE
                                binding.statusTxt.text = session.getPrefsData(
                                    LanguageConstants.no_rc_found,
                                    "No Virtual RC Found"
                                )

                                binding.statusLinear.visibility = View.VISIBLE
                                binding.statusTxt2.text = session.getPrefsData(
                                    LanguageConstants.no_virtual_rc,
                                    "There is no Virtual RC \nfound for your account"
                                )
                            }
                        }

                        3 -> {
                            Log.d("apiNumber -- 3", "Enter")
                            if (arrayList.size > 0) {
                                binding.statusTxt.visibility = View.GONE
                                binding.statusLinear.visibility = View.GONE
                                binding.recyclerview.adapter = null
                                myRcAdapter = RCDownloderAdapter(arrayList, this, this)
                                binding.recyclerview.adapter = myRcAdapter
                            } else {
                                binding.recyclerview.adapter = null
                                binding.statusTxt.visibility = View.VISIBLE
                                binding.statusTxt.text = session.getPrefsData(
                                    LanguageConstants.no_rc_found,
                                    "No Virtual RC Found"
                                )

                                binding.statusLinear.visibility = View.VISIBLE
                                binding.statusTxt2.text = session.getPrefsData(
                                    LanguageConstants.no_virtual_rc,
                                    "There is no Virtual RC \nfound for your account"
                                )
                            }

                        }

                        4 -> {
                            val docId = databaseHelper.getDocIdByRc(selectedRc)
                            mRcViewModel.doUpdatelRC(sessionManager.getID(), docId, this)
                        }
                    }

                } else {
                    shareDiloge(this@VirtualDocScreen, it.statusDesc)
                }
            } catch (e: Exception) {
                shareDiloge(
                    this@VirtualDocScreen,
                    getString(R.string.something_please_try_after_some_time)
                )
            }

        }

        mSecurityViewModal.errorM.observe(this) {
            shareDiloge(this@VirtualDocScreen, "Unable to process your request, Please try later.")
        }

    }

    // shared Diloge -- >
    fun shareDiloge(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message


        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, "OK")

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }


    //Shared Rc Delet Listner -->
    override fun onDeletListnerSharedRc(shared_id: String?, position: Int) {
        this.position = position
        pDialog.show()
        mRcViewModel.deletSharedRc(shared_id.toString(), sessionManager.getID(), this)
    }


    //My Rc Delet Listner -->
    override fun onDeletListnerMyRc(rc_number: String?, position: Int) {
        Log.e("MyRc", rc_number.toString());
        if (CheckConnection.checkForInternet(this)) {
            this.MyRcAdapterPosition = position
            selectedRcNumber = rc_number.toString();
            if (databaseHelper.getDocIdByRc(rc_number) != null) {
                val doc_id = databaseHelper.getDocIdByRc(rc_number)
                if (!DashUtils.is_Null(doc_id)) {
                    pDialog.show()
                    mRcViewModel.deletMYRc(doc_id, this)

                }
            }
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

    override fun onUpateListner(rc: String?, position: Int) {

        try {
            if (CheckConnection.checkForInternet(this)) {
                if (databaseHelper.getDocIdByRc(rc) != null) {
                    pDialog.show()
                    selectedRc = rc!!
                    val docId = databaseHelper.getDocIdByRc(rc)
                    mRcViewModel.update_virtualRcDoc(docId, "RC", this)

                }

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

        } catch (e: Exception) {
            e.printStackTrace()
        }
        /* pDialog.show()
         mRcViewModel.getRcDetails(rc.toString())*/
    }


    // on Update Reviced Rc
    override fun onUpdateRecivedRc(rc: String?, position: Int) {

    }

    override fun onDeletListnerReceivedRc(shared_id: String?, position: Int) {
        this.position = position
        pDialog.show()
        mRcViewModel.deletReceivedRc(shared_id.toString(), sessionManager.getID(), this)
    }

    @SuppressLint("SetTextI18n")
    fun setDlDetails() {
        if (databaseHelper.getDLDetailsListDoc() != null) {
            binding.statusLinear.visibility = View.GONE
            binding.statusTxt.visibility = View.GONE
            binding.dlHolder.visibility = View.GONE
            val dlList = databaseHelper.getDLDetailsListDoc()
            val mDldetobj = dlList[0].dldetails

            if (!dlList[0].docnumber.isNullOrEmpty()) {
                binding.dlN.text = dlList[0].docnumber.toString()
                if (dlList[0].dldetails != null) {
                    binding.optionMenuDlLinear.visibility = View.VISIBLE
                    binding.dlHolderNameN.text = mDldetobj?.bioObj?.bioFullName

                    if (DashUtils.is_Null(mDldetobj?.bioObj?.bioTempAdd1) && DashUtils.is_Null(
                            mDldetobj?.bioObj?.bioTempAdd2
                        ) && DashUtils.is_Null(mDldetobj?.bioObj?.bioTempAdd3)
                    ) {
                        if (!DashUtils.is_Null(mDldetobj?.bioObj?.bioPermAdd1) && !DashUtils.is_Null(
                                mDldetobj?.bioObj?.bioPermAdd2
                            )
                        ) {
                            binding.dlHolderAddressN.text =
                                mDldetobj?.bioObj?.bioPermAdd1 + " " + mDldetobj?.bioObj?.bioPermAdd2
                        } else if (DashUtils.is_Null(mDldetobj?.bioObj?.bioPermAdd1) && !DashUtils.is_Null(
                                mDldetobj?.bioObj?.bioPermAdd2
                            )
                        ) {
                            binding.dlHolderAddressN.text = mDldetobj?.bioObj?.bioPermAdd2
                        } else if (!DashUtils.is_Null(mDldetobj?.bioObj?.bioPermAdd1) && DashUtils.is_Null(
                                mDldetobj?.bioObj?.bioPermAdd2
                            )
                        ) {
                            binding.dlHolderAddressN.text = mDldetobj?.bioObj?.bioPermAdd1
                        } else if (DashUtils.is_Null(mDldetobj?.bioObj?.bioPermAdd1) && DashUtils.is_Null(
                                mDldetobj?.bioObj?.bioPermAdd2
                            ) && !DashUtils.is_Null(mDldetobj?.bioObj?.bioPermAdd3)
                        ) {
                            binding.dlHolderAddressN.text = mDldetobj?.bioObj?.bioPermAdd3
                        }
                    } else {
                        Log.e("Test", "2")

                        if (!DashUtils.is_Null(mDldetobj?.bioObj?.bioTempAdd1) && !DashUtils.is_Null(
                                mDldetobj?.bioObj?.bioTempAdd2
                            ) && !DashUtils.is_Null(mDldetobj?.bioObj?.bioTempAdd3)
                        ) {
                            binding.dlHolderAddressN.text =
                                mDldetobj?.bioObj?.bioTempAdd1 + " " + mDldetobj?.bioObj?.bioTempAdd2 + mDldetobj?.bioObj?.bioTempAdd3
                        } else if (DashUtils.is_Null(mDldetobj?.bioObj?.bioTempAdd1) && !DashUtils.is_Null(
                                mDldetobj?.bioObj?.bioTempAdd2
                            ) && !DashUtils.is_Null(mDldetobj?.bioObj?.bioTempAdd3)
                        ) {
                            binding.dlHolderAddressN.text =
                                mDldetobj?.bioObj?.bioTempAdd2 + " " + mDldetobj?.bioObj?.bioTempAdd3
                        } else if (!DashUtils.is_Null(mDldetobj?.bioObj?.bioTempAdd1) && DashUtils.is_Null(
                                mDldetobj?.bioObj?.bioTempAdd2
                            )
                        ) {
                            binding.dlHolderAddressN.text = mDldetobj?.bioObj?.bioTempAdd1
                        } else if (DashUtils.is_Null(mDldetobj?.bioObj?.bioTempAdd1) && DashUtils.is_Null(
                                mDldetobj?.bioObj?.bioTempAdd2
                            ) && !DashUtils.is_Null(mDldetobj?.bioObj?.bioTempAdd3)
                        ) {
                            binding.dlHolderAddressN.text = mDldetobj?.bioObj?.bioTempAdd3

                        }

                    }

                    binding.dlHolderIssueDateN.text =
                        session.getPrefsData(LanguageConstants.issue_date, "Issue Date") + " : " +
                                sutils.dateformatSarthi(mDldetobj?.dlobj?.dlIssuedt.toString())

                    if (mDldetobj?.dlobj?.dlNtValdtoDt.isNullOrEmpty()) {
                        Log.e("details", "call1")
                        binding.dlHolderValidUptoN.text = session.getPrefsData(
                            LanguageConstants.LABEL_DL_SERV_VALID_UPTO,
                            "Valid Upto"
                        ) + " : "
                        sutils.dateformatSarthi(mDldetobj?.dlobj?.dlTrValdtoDt.toString())

                    } else {
                        Log.e("details", "call2")
                        binding.dlHolderValidUptoN.text = session.getPrefsData(
                            LanguageConstants.LABEL_DL_SERV_VALID_UPTO,
                            "Valid Upto"
                        ) +
                                " " + sutils.dateformatSarthi(mDldetobj?.dlobj?.dlNtValdtoDt.toString())

                    }

                } else {
                    // binding.progressBar.visibility = View.VISIBLE
                    if (DashUtils.is_Null(dlList[0].dob)) {
                        // binding.innerDlLayout.alpha = .5f
                        binding.downloadDl.visibility = View.VISIBLE
                        binding.optionMenuDlLinear.visibility = View.GONE
                        popDobForDL(this, dlList[0].docnumber.toString())
                    } else {
                        binding.progressBar.visibility = View.VISIBLE
                        binding.downloadDl.visibility = View.GONE

                        var date: String = sutils.changedateformat1(dlList[0].dob.toString())
                        mDlViewModel.getDlDetailsServiceV2(
                            dlList[0].docnumber.toString(),
                            date.trim(),
                            this
                        )
                    }
                }

            }

        } else {
            Log.e("details", "Null")

            binding.dlHolder.visibility = View.GONE
            binding.dlLayout.visibility = View.GONE
            binding.statusLinear.visibility = View.VISIBLE
            binding.statusTxt.visibility = View.VISIBLE
            binding.statusTxt.text =
                session.getPrefsData(LanguageConstants.no_virtual_dl_found, "No Virtual DL Found")
            binding.statusTxt2.text = session.getPrefsData(
                LanguageConstants.no_virtual_dl_found_Acc,
                "There is no Virtual DL \nfound for your account"
            )

            ///binding.statusTxt.text = session.getPrefsData(LanguageKey.label_no_virtual_dl_found,"No Virtual DL Found")


        }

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


    fun popDobForDL(context: Context?, dl_number: String) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.mvvm_dl_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.window!!.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        val verify_card = d.findViewById(R.id.verify_card) as CardView
        val cancel = d.findViewById(R.id.cancel) as CardView
        val dobYear = d.findViewById(R.id.applicant_year) as EditText
        val dobMonth = d.findViewById(R.id.applicant_month) as EditText
        val dobDate = d.findViewById(R.id.applicant_date) as EditText
        val dob_cal = d.findViewById(R.id.dob_cal) as ImageView
        var cal = Calendar.getInstance()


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
                    context,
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
            // finish()
        }
        verify_card.setOnClickListener {

            if (!(!dobYear.text.toString().trim { it <= ' ' }
                    .isNotEmpty() || !dobMonth.text.toString().trim { it <= ' ' }
                    .isNotEmpty() || !dobDate.text.toString().trim { it <= ' ' }.isNotEmpty())) {
                var date_value =
                    dobYear.text.toString().trim { it <= ' ' } + "-" + dobMonth.text.toString()
                        .trim { it <= ' ' } + "-" + dobDate.text.toString().trim { it <= ' ' }
                d.dismiss()
                //   pDialog.show()
                binding.downloadDl.visibility = View.GONE
                binding.progressBar.visibility = View.VISIBLE
                mDlViewModel.getDlDetailsServiceV2(dl_number, date_value, this)

            } else {
                Toast.makeText(
                    this,
                    session.getPrefsData(
                        LanguageConstants.please_enter_valid_dob,
                        "Please enter the valid dob"
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            }

        }
        d.show()
    }

    private fun createRequest() {
        Contstant.keySet = randomString(10)
        var request = generateRequest()
        mSecurityViewModal.generateUserIdApi(request)
    }

    private fun generateRequest(): NewUserIdRequest {
        Log.d("keyAfterLogin==", Contstant.keySet)
        Log.d("keyAfterLogin=====", apiNumber.toString())
        val mm = UserSessionManager(this@VirtualDocScreen)
        return NewUserIdRequest(
            citizenLogin = CitizenLogin(
                ctzRecordId = mm.getID().toInt(), ctzMobile = mm.getMobileNo()
            ), recordId = mm.getID().toInt(), mid = mm.getMobileNo(), cgid = Contstant.keySet
        )
    }
}
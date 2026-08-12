package com.nic.mparivahan.RC

import ai.protectt.app.security.main.AppProtecttInteractor
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Account.CitizenLogin
import com.nic.mparivahan.Account.GenerateSecurity
import com.nic.mparivahan.Account.Model.SecurityViewModal
import com.nic.mparivahan.Account.NewUserIdRequest
import com.nic.mparivahan.Account.Repository.SecurityRepo
import com.nic.mparivahan.Account.SecurityFactory
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.randomString
import com.nic.mparivahan.Conts.LanguageChange.Companion.rc_dash_board
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Adapter.MyRcAdapter
import com.nic.mparivahan.RC.Adapter.MyRecivedRcAdapter
import com.nic.mparivahan.RC.Adapter.MySharedRcAdapter
import com.nic.mparivahan.RC.Model.NrvDetails
import com.nic.mparivahan.RC.Model.ReceivedDoc
import com.nic.mparivahan.RC.Model.SharedDoc
import com.nic.mparivahan.RC.RcInterface.DeletMyRcRcDeletListner
import com.nic.mparivahan.RC.RcInterface.DeletSharedRcDeletListner
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.RcInterface.ReceivedRcInterface
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.ViewModel.RcViewModel
import com.nic.mparivahan.RC.ViewModel.RcViewModelFactory
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityRcDashboardBinding

class RCDashBoard : AppCompatActivity(), DeletSharedRcDeletListner, DeletMyRcRcDeletListner,
    ReceivedRcInterface {
    lateinit var mRcViewModel: RcViewModel
    lateinit var mRcService: RcService
    lateinit var databaseHelper: DatabaseHelper
    lateinit var arrayList: ArrayList<NrvDetails>
    private lateinit var binding: ActivityRcDashboardBinding
    lateinit var sessionManager: UserSessionManager
    lateinit var pDialog: ProgressDialog
    lateinit var shared_adapter: MySharedRcAdapter
    var position: Int = 0
    var MyRcAdapterPosition: Int = 0
    lateinit var myRcAdapter: MyRcAdapter
    lateinit var selectedRcNumber: String
    lateinit var session: LanguageKeySession

    //Protect AI change
    private lateinit var mSecurityViewModal: SecurityViewModal
    private lateinit var mGenerateSecurity: GenerateSecurity
    private var rcNumber = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRcDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        rc_dash_board(this@RCDashBoard, binding)

        //setContentView(R.layout.activity_rc_dashboard)

        sessionManager = UserSessionManager(this)

        mRcService = RcService.getInstance(this@RCDashBoard)

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)


        binding.nexgenarrow.setOnClickListener(View.OnClickListener {

            finish()
        })



        binding.recyclerview.layoutManager = LinearLayoutManager(applicationContext)
        databaseHelper = DatabaseHelper.getInstance(this)
        mRcViewModel = ViewModelProvider(
            this,
            RcViewModelFactory(RcRepository(mRcService))
        ).get(RcViewModel::class.java)

        //Protect AI change
        mGenerateSecurity = GenerateSecurity.getInstance(this@RCDashBoard)
        mSecurityViewModal = ViewModelProvider(
            this,
            SecurityFactory(SecurityRepo(mGenerateSecurity))
        )[SecurityViewModal::class.java]

        try {
            arrayList = databaseHelper.getRCDetailsList() as ArrayList<NrvDetails>
            if (arrayList.size > 0) {
                binding.dashBoardMenu.setBackgroundResource(R.drawable.corner_rectangle_bg_17)
                binding.dashBoard.setTextColor(Color.parseColor("#FFFFFF"))
                binding.myRcIcon.setImageResource(R.drawable.white_myrc)
                binding.statusTxt.visibility = View.GONE

                myRcAdapter = MyRcAdapter(arrayList, this, this)
                binding.recyclerview.adapter = myRcAdapter
            } else {
                binding.dashBoardMenu.setBackgroundResource(R.drawable.corner_rectangle_bg_17)
                binding.dashBoard.setTextColor(Color.parseColor("#FFFFFF"))
                binding.statusTxt.visibility = View.VISIBLE
                binding.statusTxt.text =
                    session.getPrefsData(LanguageConstants.no_virtual_rc, "No Virtual RC Found")
                ///binding.statusTxt.text = session.getPrefsData(LanguageKey.title_no_virt_rc_found,"No Virtual RC Found")


            }

        } catch (error: Exception) {
            error.printStackTrace()
        }

        //Protect AI change
        mSecurityViewModal.mUpdateApiResponse.observe(this) {
            try {
                if (it.statusCode == "TSSP001") {
                    Contstant.keyAfterLogin = AppProtecttInteractor.getProtecttTrust(
                        it.data.toString(),
                        applicationContext,
                        "prod"
                    )
                    var doc_id = databaseHelper.getDocIdByRc(rcNumber)
                    pDialog.show()
                    mRcViewModel.doUpdatelRC(sessionManager.getID(), doc_id, this)

                } else {
                    shareDiloge(this@RCDashBoard, it.statusDesc)
                }
            } catch (e: Exception) {
                shareDiloge(
                    this@RCDashBoard,
                    getString(R.string.something_please_try_after_some_time)
                )
            }
        }

        mSecurityViewModal.errorM.observe(this) {
            shareDiloge(this@RCDashBoard, "Unable to process your request, Please try later.")
        }


        binding.dashBoardMenu.setOnClickListener(View.OnClickListener {

            try {

                binding.dashBoardMenu.setBackgroundResource(R.drawable.corner_rectangle_bg_17)
                binding.sharedRcMenu.setBackgroundResource(R.drawable.dashboard)
                binding.RecivedRcMenu.setBackgroundResource(R.drawable.dashboard)
                binding.myRcIcon.setImageResource(R.drawable.white_myrc)
                binding.blackShareicon.setImageResource(R.drawable.black_shareicon)
                binding.recivedIcon.setImageResource(R.drawable.black_recived)


                binding.dashBoard.setTextColor(Color.parseColor("#FFFFFF"))
                binding.sharedRcText.setTextColor(Color.parseColor("#000000"))
                binding.recivedRcText.setTextColor(Color.parseColor("#000000"))

                arrayList = databaseHelper.getRCDetailsList() as ArrayList<NrvDetails>
                if (arrayList.size > 0) {
                    binding.statusTxt.visibility = View.GONE

                    binding.recyclerview.adapter = null
                    myRcAdapter = MyRcAdapter(arrayList, this, this)
                    binding.recyclerview.adapter = myRcAdapter
                } else {
                    binding.recyclerview.adapter = null
                    binding.statusTxt.visibility = View.VISIBLE
                    binding.statusTxt.text = session.getPrefsData(
                        LanguageConstants.no_virtual_rc,
                        "No Virtual RC Found"
                    )                     ///binding.statusTxt.text = session.getPrefsData(LanguageKey.title_no_virt_rc_found,"No Virtual RC Found")


                }

            } catch (error: Exception) {
                error.printStackTrace()
            }
        })

        binding.sharedRcMenu.setOnClickListener(View.OnClickListener
        {

            binding.dashBoardMenu.setBackgroundResource(R.drawable.dashboard)
            binding.sharedRcMenu.setBackgroundResource(R.drawable.sign_in_new)
            binding.RecivedRcMenu.setBackgroundResource(R.drawable.dashboard)

            binding.myRcIcon.setImageResource(R.drawable.myrcicon)
            binding.blackShareicon.setImageResource(R.drawable.white_shared)
            binding.recivedIcon.setImageResource(R.drawable.black_recived)



            binding.dashBoard.setTextColor(Color.parseColor("#000000"))
            binding.sharedRcText.setTextColor(Color.parseColor("#FFFFFF"))
            binding.recivedRcText.setTextColor(Color.parseColor("#000000"))



            pDialog.show()
            mRcViewModel.getSharedRecivedDocResponse(sessionManager.getID(), this)
        })

        binding.RecivedRcMenu.setOnClickListener(View.OnClickListener {

            binding.dashBoardMenu.setBackgroundResource(R.drawable.dashboard)
            binding.sharedRcMenu.setBackgroundResource(R.drawable.dashboard)
            binding.RecivedRcMenu.setBackgroundResource(R.drawable.sign_in_new)

            binding.myRcIcon.setImageResource(R.drawable.myrcicon)
            binding.blackShareicon.setImageResource(R.drawable.black_shareicon)
            binding.recivedIcon.setImageResource(R.drawable.white_reciced)

            binding.dashBoard.setTextColor(Color.parseColor("#000000"))
            binding.sharedRcText.setTextColor(Color.parseColor("#000000"))
            binding.recivedRcText.setTextColor(Color.parseColor("#FFFFFF"))

            pDialog.show()
            mRcViewModel.getRecivedRc(sessionManager.getID(), this)


        })


        // calling shared rc adapter -- >
        mRcViewModel.getShareRecivedDoc.observe(this, androidx.lifecycle.Observer {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("VTLD001", ignoreCase = true)) {
                    if (it.sharedDocs.size > 0) {
                        binding.statusTxt.visibility = View.GONE
                        binding.recyclerview.adapter = null
                        shared_adapter =
                            MySharedRcAdapter(it.sharedDocs as ArrayList<SharedDoc>, this, this)
                        binding.recyclerview.adapter = shared_adapter

                    } else {
                        binding.recyclerview.adapter = null
                        binding.statusTxt.visibility = View.VISIBLE
                        binding.statusTxt.text = session.getPrefsData(
                            LanguageConstants.no_shared_rc,
                            "No Shared RC found"
                        )

                    }

                } else if (it.statusCode.equals("VTLD007", ignoreCase = true)) {
                    binding.recyclerview.adapter = null
                    binding.statusTxt.visibility = View.VISIBLE
                    binding.statusTxt.text = session.getPrefsData(
                        LanguageConstants.no_shared_rc,
                        "No Shared RC found"
                    )

                } else {
                    binding.recyclerview.adapter = null
                    binding.statusTxt.visibility = View.VISIBLE
                    binding.statusTxt.text = session.getPrefsData(
                        LanguageConstants.no_shared_rc,
                        "No Shared RC found"
                    )
                }


            } catch (error: Exception) {
                pDialog.dismiss()

                //  Log.e("error-1-", it.toString())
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
                /* val toast = Toast.makeText(applicationContext, session.getPrefsData(LanguageKey.label_dash_not_regt_numbr,"Number is not registered with the mParivahan"), Toast.LENGTH_LONG)
                toast.show()*/

            }
        })

        mRcViewModel.getShareRecivedDoc_error.observe(this, androidx.lifecycle.Observer {

            pDialog.dismiss()

        })

        mRcViewModel.getRecivedDoc.observe(this, androidx.lifecycle.Observer {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("VTLD001", ignoreCase = true)) {

                    if (it.receivedDocs.size > 0) {
                        binding.statusTxt.visibility = View.GONE
                        binding.recyclerview.adapter = null
                        val adapter = MyRecivedRcAdapter(
                            it.receivedDocs as ArrayList<ReceivedDoc>,
                            this,
                            this
                        )
                        binding.recyclerview.adapter = adapter

                    } else {
                        binding.statusTxt.visibility = View.VISIBLE
                        binding.recyclerview.adapter = null
                        binding.statusTxt.text = session.getPrefsData(
                            LanguageConstants.no_rcv_rc,
                            "No Received RC Found"
                        )
                        //binding.statusTxt.text = session.getPrefsData(LanguageKey.title_no_recieved_rc_found,"No Received RC Found")

                    }

                } else if (it.statusCode.equals("VTLD007", ignoreCase = true)) {
                    binding.recyclerview.adapter = null

                    binding.statusTxt.visibility = View.VISIBLE
                    binding.recyclerview.adapter = null
                    binding.statusTxt.text =
                        session.getPrefsData(LanguageConstants.no_rcv_rc, "No Received RC Found")
                    //binding.statusTxt.text = session.getPrefsData(LanguageKey.title_no_recieved_rc_found,"No Received RC Found")

                } else if (it.statusCode.equals("VTLD099", true)) {
                    binding.statusTxt.visibility = View.VISIBLE
                    binding.recyclerview.adapter = null
                    binding.statusTxt.text =
                        session.getPrefsData(LanguageConstants.no_rcv_rc, "No Received RC Found")

                } else {
                    binding.statusTxt.visibility = View.VISIBLE
                    binding.recyclerview.adapter = null
                    binding.statusTxt.text =
                        session.getPrefsData(LanguageConstants.no_rcv_rc, "No Received RC Found")

                }
            } catch (error: Exception) {
                pDialog.dismiss()

                error.printStackTrace()

                binding.statusTxt.visibility = View.VISIBLE
                binding.recyclerview.adapter = null
                binding.statusTxt.text =
                    session.getPrefsData(LanguageConstants.no_rcv_rc, "No Received RC Found")

            }
        })


        mRcViewModel.getRecivedDoc_error.observe(this, {

            pDialog.dismiss()
            val toast = Toast.makeText(
                applicationContext,
                session.getPrefsData(
                    LanguageConstants.lbl_try_after_some_time,
                    "Unable to get the details, Plese try after sometimes!"
                ), Toast.LENGTH_LONG
            )
            toast.show()
            /*val toast = Toast.makeText(applicationContext, session.getPrefsData(LanguageKey.label_dash_unbl_get_detail,"Unable to get the details, Please try after sometimes!"), Toast.LENGTH_LONG)
            toast.show()*/

        })


// for delet the shared Rc
        mRcViewModel.getSharedRcDeletedResponse.observe(this, androidx.lifecycle.Observer {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("VTLD001", ignoreCase = true)) {
                    try {
                        shared_adapter.removeItem(position)
                        shareDiloge(
                            this,
                            session.getPrefsData(
                                LanguageConstants.share_rc_deleted,
                                "Shared RC Successfully Deleted!"
                            )
                        )

                    } catch (error: Exception) {
                        error.printStackTrace()
                    }

                } else if (it.statusCode.equals("VTLD007", ignoreCase = true)) {
                    val toast = Toast.makeText(
                        applicationContext,
                        session.getPrefsData(
                            LanguageConstants.unable_share_rc_deleted,
                            "Unable to delete the shared RC, Please try after some times"
                        ),
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                } else {
                    val toast = Toast.makeText(
                        applicationContext,
                        session.getPrefsData(
                            LanguageConstants.unable_share_rc_deleted,
                            "Unable to delete the shared RC, Please try after some times"
                        ),
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                }
            } catch (error: Exception) {
                pDialog.dismiss()

                val toast = Toast.makeText(
                    applicationContext,
                    session.getPrefsData(
                        LanguageConstants.unable_share_rc_deleted,
                        "Unable to delete the shared RC, Please try after some times"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()

            }
        })


        mRcViewModel.getSharedRcDeletedResponseError.observe(this, {
            val toast = Toast.makeText(
                applicationContext,
                session.getPrefsData(
                    LanguageConstants.unable_share_rc_deleted,
                    "Unable to delete the shared RC, Please try after some times"
                ),
                Toast.LENGTH_LONG
            )
            toast.show()
        })


//for delet the MyRc--

        mRcViewModel.getMyRcdeletResponse.observe(this, androidx.lifecycle.Observer {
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
                                "Unable to delete the Virtual RC, Please try after some time"
                            ),
                            Toast.LENGTH_LONG
                        )
                        toast.show()
                    }

                } else if (it.statusCode.equals("VTLD007", ignoreCase = true)) {
                    val toast = Toast.makeText(
                        applicationContext,
                        session.getPrefsData(
                            LanguageConstants.unable_dlt_rc,
                            "Unable to delete the Virtual RC, Please try after some time"
                        ),
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                } else {
                    val toast = Toast.makeText(
                        applicationContext,
                        session.getPrefsData(
                            LanguageConstants.unable_dlt_rc,
                            "Unable to delete the Virtual RC, Please try after some time"
                        ),
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                }
            } catch (error: Exception) {
                pDialog.dismiss()

                val toast = Toast.makeText(
                    applicationContext,
                    session.getPrefsData(
                        LanguageConstants.unable_dlt_rc,
                        "Unable to delete the Virtual RC, Please try after some time"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()

            }
        })


        mRcViewModel.getMyRcdeletResponseError.observe(this, {
            pDialog.dismiss()

            val toast = Toast.makeText(
                applicationContext,
                session.getPrefsData(
                    LanguageConstants.unable_dlt_rc,
                    "Unable to delete the Virtual RC, Please try after some time"
                ),
                Toast.LENGTH_LONG
            )
            toast.show()
        })


//for update the Virtual Rc -->

        mRcViewModel.UpdateRC.observe(this, androidx.lifecycle.Observer {

            pDialog.dismiss()

            try {
                if (it.statusCode.toString().equals("NP001", true)) {

                    //  var doc_id = databaseHelper.getDocIdByRc(it.response.nrvDetails.rc_regn_no)
                    //   mRcViewModel.update_virtualRcDoc(doc_id)
                    shareDiloge(this, "Virtual RC successfully updated!");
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
        })


        mRcViewModel.UpdateRCError.observe(this, androidx.lifecycle.Observer {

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
        })


    }


    // shared Diloge -- >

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

        /*when (message) {
            "Unable to Update the Virtual RC, Please try after some times!" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_unbl_upd_rc, "Unable to Update the Virtual RC, Please try after some times!")
            }
            "Virtual Rc Sucessfully Updated!" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_virt_rc_succ, "Virtual RC Successfully Updated!")
            }
            "Virtual RC Sucessfully Deleted!" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_virt_del_rc_succ, "Virtual RC Successfully Deleted!")
            }
            "Shared RC Sucessfully Deleted!" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_dash_shar_del_rc_succ, "Shared RC Successfully Deleted!")
            }

        }*/

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }


    //Shared Rc Delet Listner -->
    override fun onDeletListnerSharedRc(shared_id: String?, position: Int) {
        //  Log.e("Shared_id",shared_id.toString());
        this.position = position
        pDialog.show()
        mRcViewModel.deletSharedRc(shared_id.toString(), sessionManager.getID(), this)
    }


    //My Rc Delet Listner -->
    override fun onDeletListnerMyRc(rc_number: String?, position: Int) {
        //  Log.e("MyRc",rc_number.toString());
        this.MyRcAdapterPosition = position
        selectedRcNumber = rc_number.toString();
        if (databaseHelper.getDocIdByRc(rc_number) != null) {
            pDialog.show()
            var doc_id = databaseHelper.getDocIdByRc(rc_number)
            mRcViewModel.deletMYRc(doc_id, this)

        } else {
        }
    }

    override fun onUpateListner(rc: String?, position: Int) {

        //Protect AI Change
        if (rc != null) {
            rcNumber = rc
        }
        Contstant.keySet = randomString(10)
        var request = generateRequest()
        mSecurityViewModal.generateUserIdApi(request)
        /*
                var doc_id = databaseHelper.getDocIdByRc(rc)
                pDialog.show()
                mRcViewModel.doUpdatelRC(sessionManager.getID(), doc_id, this)
        */
    }

    // on Update Reviced Rc
    override fun onUpdateRecivedRc(rc: String?, position: Int) {
    }

    override fun onDeletListnerReceivedRc(shared_id: String?, position: Int) {

    }

    private fun languageData() {
        session = LanguageKeySession(this)
        binding.tvVirtRegtCert.text = session.getPrefsData(
            LanguageKey.title_rc_virt_reg_cert,
            "Virtual Registration Certificate"
        )
        binding.dashBoard.text = session.getPrefsData(LanguageKey.logo_my_rc, "My RC")
        binding.sharedRcText.text = session.getPrefsData(LanguageKey.logo_shared_rc, "Shared RC")
        binding.recivedRcText.text =
            session.getPrefsData(LanguageKey.logo_received_rc, "Received RC")

    }

    private fun generateRequest(): NewUserIdRequest {
        val mm = UserSessionManager(this@RCDashBoard)
        return NewUserIdRequest(
            citizenLogin = CitizenLogin(
                ctzRecordId = mm.getID().toInt(), ctzMobile = mm.getMobileNo()
            ), recordId = mm.getID().toInt(), mid = mm.getMobileNo(), cgid = Contstant.keySet
        )
    }

}
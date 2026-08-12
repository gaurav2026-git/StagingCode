package com.nic.mparivahan.NewDesignActivity

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.view.View
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.DLVirtualRcScreen
import com.nic.mparivahan.Dl.DlInterface.DlService
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.Dl.Repository.DlRepository
import com.nic.mparivahan.Dl.ViewModel.DlViewModel
import com.nic.mparivahan.Dl.ViewModel.DlViewModelFactory
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.ViewModel.RcViewModel
import com.nic.mparivahan.RC.ViewModel.RcViewModelFactory
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.DocVirtualDlBinding

class VirtualDlActivity : AppCompatActivity() {

    lateinit var binding: DocVirtualDlBinding

    lateinit var  databaseHelper: DatabaseHelper
    lateinit var sessionManager: UserSessionManager
    lateinit var pDialog: ProgressDialog
    lateinit var mDlViewModel: DlViewModel
    lateinit var mDlService : DlService
    lateinit var dl_data: DldetobjX
    lateinit var mRcViewModel: RcViewModel
    lateinit var mRcService : RcService
    lateinit var langSession  : LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.doc_virtual_dl)
        binding = DocVirtualDlBinding.inflate(layoutInflater)
        setContentView(binding.root)

        langSession = LanguageKeySession(this@VirtualDlActivity)
        mRcService = RcService.getInstance(this@VirtualDlActivity)
        mDlService = DlService.getInstance(this@VirtualDlActivity)

        sessionManager = UserSessionManager(this)
        databaseHelper = DatabaseHelper.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        initUI()


    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        binding.scrollView.isNestedScrollingEnabled = false
        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }

        mRcViewModel = ViewModelProvider(this, RcViewModelFactory(RcRepository(mRcService))).get(RcViewModel::class.java)
        mDlViewModel = ViewModelProvider(this, DlViewModelFactory(DlRepository(mDlService))).get(DlViewModel::class.java)


        setDlDetails()

        binding.optionMenu.setOnClickListener {

            val popup = PopupMenu(this, binding.optionMenu)
            popup.inflate(R.menu.dl_menu)
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
                popup.gravity = Gravity.RIGHT
            }
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.menu1 -> {
                        val intent =
                            Intent(this@VirtualDlActivity, DLVirtualRcScreen::class.java)
                        startActivity(intent)
                    }
                    R.id.menu2 -> {

                        try {
                            if (pDialog.isShowing) {
                                pDialog.dismiss()
                            }
                            pDialog.show()
                            dl_data = databaseHelper.dlDetailsList[0].dldetails!!
                            val str: String = dl_data.dlobj.dlLicno.trim()

                            val docId = databaseHelper.getDocIdByDL(str)
                            mDlViewModel.updateDlDoc(
                                docId,
                                "DL",
                                sutils.changeUpdateDlDate(dl_data.bioObj.bioDob.trim()),this
                            )
                            /*mDlViewModel.getDlDetailsServiceV3(dl_data.dlobj.dlLicno.trim(), sutils.changedateformat1(dl_data.bioObj.bioDob.trim())
                            )*/
                        } catch (e: Exception) {
                            if (pDialog.isShowing) {
                                pDialog.dismiss()
                            }

                        }
                    }

                    R.id.menu3 -> {

                        if (binding.dlNo.text.toString().isNotEmpty()) {
                            try {
                                if (pDialog.isShowing) {
                                    pDialog.dismiss()
                                }
                                pDialog.show()
                              //  Log.e("DocId -------->1", binding.dlNo.text.toString())
                                val str:String = binding.dlNo.text.toString().replace("\\s".toRegex(), "")

                                val doc_id = databaseHelper.getDocIdByDL(str)
                             //   Log.e("DocId -------->2", doc_id.toString())

                                if (!doc_id.isNullOrEmpty()) {
                                    mRcViewModel.deletMYDL(doc_id,this)

                                }
                            } catch (e: Exception) {
                                if (pDialog.isShowing) {
                                    pDialog.dismiss()
                                }
                                e.printStackTrace()
                            }
                        }
                    }
                }
                false
            }
            //displaying the popup
            //displaying the popup
            popup.show()

        }

        mDlViewModel.dlServiceMYDL_Livedata.observe(this) {
            try {
          //      Log.e("Track", "111")
          //      Log.e("Track", it.dldetobj[0].toString())
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                try {
                    databaseHelper.saveDLDetailsForVirtualDoc(
                        it.dldetobj[0].dlobj.dlLicno.trim(),
                        it.dldetobj[0]
                    )
                    binding.ownerName.text = it.dldetobj[0].bioObj.bioSwdFullName
                    binding.address.text =
                        it.dldetobj[0].bioObj.bioPermAdd1 + " " + it.dldetobj[0].bioObj.bioPermAdd2
                    binding.issueDate.text = it.dldetobj[0].dlobj.dlIssuedt

                    if (!it.dldetobj[0]?.dlobj?.dlNtValdtoDt.isNullOrEmpty()) {
                  //      Log.e("details", "call2")

                        binding.ntValidUpTodate.text =
                            sutils.dateformatSarthi(it.dldetobj[0]?.dlobj?.dlTrValdtoDt.toString())
                    } else {
                    //    Log.e("details", "call2")

                        binding.ntValidUpTodate.text =
                            sutils.dateformatSarthi(it.dldetobj[0]?.dlobj?.dlNtValdtoDt.toString())

                    }
                } catch (error: Exception) {
                    error.printStackTrace()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }

            }
        }

        mDlViewModel.dlServiceMYDL_LivedataError.observe(this) {
            try {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }

            }
        }

        mDlViewModel.dlServiceMYDL3_Livedata.observe(this) {
            try {
                //Log.e("Track", "111")
                //Log.e("Track", it.dldetobj[0].toString())
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                try {
                    databaseHelper.saveDLDetailsForVirtualDoc(
                        it.dldetobj[0].dlobj.dlLicno.trim(),
                        it.dldetobj[0]
                    )
                    shareDiloge(this, "Virtual DL Successfully updated!")
                } catch (error: Exception) {
                    error.printStackTrace()
                    shareDiloge(
                        this,
                        "Unable to update the Virtual DL, Please try after some time!"
                    )

                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }

            }
        }

        mDlViewModel.dlServiceMYDL3_LivedataError.observe(this) {

            try {
                //Log.e("Track", "111")
                //  Log.e("Track", it.dldetobj[0].toString())
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                shareDiloge(this, "Unable to update the Virtual DL, Please try after some time!")
            } catch (e: Exception) {
                e.printStackTrace()
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }

            }


        }

        mRcViewModel.getMyDLdeletResponse.observe(this) {
            try {
                pDialog.dismiss()
                when {
                    it.statusCode.equals("VTLD001", ignoreCase = true) -> {
                        try {
                            //delete Table DL Details

                            databaseHelper.deleteCreateDLDetailsTable()
                            shareDiloge(this, "Virtual DL successfully deleted!")
                            setDlDetails()

                        } catch (error: Exception) {
                            error.printStackTrace()

                            val toast = Toast.makeText(
                                applicationContext,
                                "Unable to delete the Virtual DL, Please try after some times",
                                Toast.LENGTH_LONG
                            )
                            toast.show()
                        }

                    }
                    it.statusCode.equals("VTLD007", ignoreCase = true) -> {
                        val toast = Toast.makeText(
                            applicationContext,
                            "Unable to delete the Virtual DL, Please try after some times",
                            Toast.LENGTH_LONG
                        )
                        toast.show()
                    }
                    else -> {
                        val toast = Toast.makeText(
                            applicationContext,
                            "Unable to delete the Virtual DL, Please try after some times",
                            Toast.LENGTH_LONG
                        )
                        toast.show()
                    }
                }
            } catch (error: Exception) {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
             //   Log.e("error-1-", it.toString())
                error.printStackTrace()

                val toast = Toast.makeText(
                    applicationContext,
                    "Unable to delete the Virtual DL, Please try after some times",
                    Toast.LENGTH_LONG
                )
                toast.show()

            }
        }


        mRcViewModel.getMyDLdeletResponseError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            val toast = Toast.makeText(
                applicationContext,
                "Unable to delete the Virtual DL, Please try after some times",
                Toast.LENGTH_LONG
            )
            toast.show()

        }

        mDlViewModel.dlVirtualDocUpdateSuccess.observe(this) {
            /*if (pDialog.isShowing) {
                pDialog.dismiss()
            }*/
            if (it.statusCode == "VTLD001") {
                mDlViewModel.getDlDetailsServiceV3(
                    dl_data.dlobj.dlLicno.toString().trim(),
                    sutils.changedateformat1(dl_data.bioObj.bioDob.toString().trim()),this

                )
            }
        }

        mDlViewModel.dlVirtualDocUpdateError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            shareDiloge(this, "Unable to update the Virtual DL, Please try after some time!")
        }


    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    @SuppressLint("SetTextI18n")
    fun setDlDetails()
    {
        if (databaseHelper.dlDetailsList != null)
        {
            binding.statusTxt.visibility= View.GONE

            binding.dlHolder.visibility = View.VISIBLE

            val dlList = databaseHelper.dlDetailsList
            val mDldetobj = dlList[0].dldetails

            if(!dlList[0].docnumber.isNullOrEmpty())
            {
                binding.dlNo.text = dlList[0].docnumber.toString()

                if(dlList[0].dldetails==null)
                {
                    pDialog.show()
                    mDlViewModel.getDlDetailsServiceV2(dlList[0].docnumber.toString(), dlList[0].dob.toString().trim(),this)
                }
                else
                {
                    binding.ownerName.text = dlList[0].dldetails?.bioObj?.bioFullName
                    binding.address.text = mDldetobj?.bioObj!!.bioPermAdd1 + " " + mDldetobj.bioObj.bioPermAdd2
                    binding.issueDate.text = "Issue Date :"+sutils.dateformatSarthi(mDldetobj.dlobj.dlIssuedt)
                    binding.issueDate.text = langSession.getPrefsData(LanguageConstants.issue_date,"Issue Date")+" - " + sutils.dateformatSarthi(mDldetobj.dlobj.dlIssuedt)

                    binding.trValidUpto.visibility = View.GONE
                    if (mDldetobj?.dlobj?.dlNtValdtoDt.isNullOrEmpty())
                    {
                   //     Log.e("details", "call1")

                        binding.ntValidUpTodate.text = langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_VALID_UPTO,"Valid Upto")+
                                " " + sutils.dateformatSarthi(mDldetobj?.dlobj?.dlTrValdtoDt.toString())
                    }
                    else
                    {
                        Log.e("details", "call2")

                        binding.ntValidUpTodate.text = langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_VALID_UPTO,"Valid Upto")+
                                " " + sutils.dateformatSarthi(mDldetobj?.dlobj?.dlNtValdtoDt.toString())

                    }

                }
            }

        }
        else
        {
            binding.dlHolder.visibility = View.GONE
            binding.statusTxt.visibility= View.VISIBLE
            binding.statusTxt.text="No Virtual DL Found"


        }

    }

    fun shareDiloge(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }

}
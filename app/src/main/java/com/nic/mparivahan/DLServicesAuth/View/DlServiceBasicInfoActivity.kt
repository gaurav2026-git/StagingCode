package com.nic.mparivahan.DLServicesAuth.View


import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.DlServices10Binding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.utilities.DlServicesUtilFields
import com.nic.mparivahan.dlservices.utilities.Utility
import java.util.*

class DlServiceBasicInfoActivity : BaseActivity() {

    lateinit var binding: DlServices10Binding
    lateinit var arrayList: ArrayList<Document>

    var isMobileOrAadhar: Int? = null
    var dlNo: String? = null
    var dob: String? = null
    var Mobile_no: String? = null
    var otp: String? = null
    var lastEndorseRtoCode: String = ""
    var lastEndorseStateCode: String = ""

    lateinit var dlDetails: DldetobjX
    lateinit var sarthiSession: SarthiSession

    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var mDlService : ApiInstance
    lateinit var mvvm_back: ImageView
    lateinit var ll_home: LinearLayout
    var whatServiceRequired: HashMap<String?, String?> = HashMap()
    lateinit var retrofitService : DlServiceInt

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dl_services_10)
        binding = DlServices10Binding.inflate(layoutInflater)

        setContentView(binding.root)

        sarthiSession = SarthiSession(this)
        retrofitService = DlServiceInt.getDlInstance(this@DlServiceBasicInfoActivity)

        dlServicesViewModel = ViewModelProvider(
            this,
            DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        ).get(DlServicesViewModel::class.java)

        isMobileOrAadhar = intent.getIntExtra("isMobileOrAadhar", -1)
        if (isMobileOrAadhar == 1) {
            binding.shouldBeOpen.visibility = View.INVISIBLE
        }

        try {
            dlNo = intent.getStringExtra("DL").toString()
            dob = intent.getStringExtra("dob").toString()
            Mobile_no = intent.getStringExtra("Mobile_no").toString()
            dlDetails = intent.getSerializableExtra("DLDetails") as DldetobjX
            whatServiceRequired =
                intent.getSerializableExtra("whatServiceRequired") as HashMap<String?, String?>

            binding.txtDlNo.text = "DL No.: " + dlNo

            binding.selectService.text = sarthiSession.getName()

            if (dlDetails.bioImgObj?.biPhoto == null) {
                binding.roundCardView.visibility = View.GONE
                binding.iconImage.visibility = View.VISIBLE
            } else {
                binding.roundCardView.visibility = View.VISIBLE
                binding.iconImage.visibility = View.GONE
                binding.ivReportTrafficViolationIcon.setImageBitmap(
                    Utility.decodeBase64Bitmap(
                        dlDetails.bioImgObj.biPhoto
                    )
                )
            }
        } catch (e: Exception) {

        }

        mvvm_back = findViewById(R.id.mvvm_back)
        mvvm_back.setOnClickListener {
            onBackPressed()
        }

        ll_home = findViewById(R.id.ll_home)
        ll_home.setOnClickListener {
            val intent = Intent(this, DashBoard::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }

        try {
            binding.issueDate.text = dlDetails.dlobj.dlIssuedt

            binding.dlHolderName.setText(dlDetails.bioObj.bioFullName)

            if (dlDetails.bioObj.bioDependentRelation == "F" || dlDetails.bioObj.bioDependentRelation == "f") {
                binding.txtRelationTxt.setText("Father's Name")
            } else if (dlDetails.bioObj.bioDependentRelation == "H" || dlDetails.bioObj.bioDependentRelation == "h") {
                binding.txtRelationTxt.setText("Husband's Name")
            } else if (dlDetails.bioObj.bioDependentRelation == "G" || dlDetails.bioObj.bioDependentRelation == "g") {
                binding.txtRelationTxt.setText("Guardian's Name")
            } else if (dlDetails.bioObj.bioDependentRelation == "M" || dlDetails.bioObj.bioDependentRelation == "m") {
                binding.txtRelationTxt.setText("Mother's Name")
            } else {
                binding.txtRelationTxt.setText("on/Wife/Daughter of")
            }

            binding.txtRelation.setText(dlDetails.bioObj.bioSwdFullName)

            if (dlDetails.bioObj.bioAadhaarName != null) {
                binding.txtKycOwnerName.setText(dlDetails.bioObj.bioAadhaarName.toString())
                binding.txtCurrentAdd.setText(dlDetails.bioObj.bioPerDetAadhaar.toString())

            }
        } catch (e: Exception) {

        }


        binding.llSelectServices.setOnClickListener {

            /*   val intent = Intent(this, Screen13::class.java)
               intent.putExtra("DL", dlNo)
               intent.putExtra("DLDetails", dlDetails)
              // intent.putExtra("Mobile_no", Mobile_no)
               intent.putExtra("lastEndorsedRTO", binding.rto.text.toString())
               intent.putExtra("lastEndorsedState", binding.state.text.toString())
               intent.putExtra("lastEndorsedRTOCode", lastEndorseRtoCode)
               intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)
               startActivity(intent)
   */
            binding.llSelectServices.setInProgress(true)
            val randam_key2: Int =
                DlServicesUtilFields.getRandomIntegerBetweenRange(9999.0, 99999.0)
            val random_key: String =
                DlServicesUtilFields.generate_random_key(randam_key2).toString().trim()

/*
            dlServicesViewModel.getLastEndorsedRTO(
                dlNo!!,
                dlDetails.bioObj.bioDob,
                random_key,
                randam_key2
            );
*/
            if (CheckConnection.checkForInternet(this)) {
                dlServicesViewModel.getLastEndorsedRTO(this@DlServiceBasicInfoActivity,
                    dlNo!!,
                    dlDetails.bioObj.bioDob
                )

            } else {
                Toast.makeText(
                    applicationContext,
                    "Please Check Your Internet connection",
                    Toast.LENGTH_LONG
                ).show()
            }

        }


        dlServicesViewModel.dlRto.observe(this, androidx.lifecycle.Observer {
            binding.llSelectServices.setInProgress(false)

            try {
                if (it.status_code.equals("00") && it.status_desc.equals(
                        "success"
                    )
                ) {
                    var result = it.Result
                    if (result != null) {
//                    binding.state.text = result.get(0).lastEndState
//                    binding.rto.text = result.get(0).lastEndRTO
                        lastEndorseRtoCode = result.get(0).rtoCode!!
                        lastEndorseStateCode = result.get(0).stCode!!

                        val intent = Intent(this, DlServiceDetailsActivity::class.java)
                        intent.putExtra("DL", dlNo)
                        intent.putExtra("dob", dob)
                        intent.putExtra("DLDetails", dlDetails)
                        intent.putExtra("Mobile_no", Mobile_no)
                        intent.putExtra("lastEndorsedRTO", result.get(0).lastEndRTO)
                        intent.putExtra("lastEndorsedState", result.get(0).lastEndState)
                        intent.putExtra("lastEndorsedRTOCode", lastEndorseRtoCode)
                        intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)
                        intent.putExtra("whatServiceRequired", whatServiceRequired)
                        startActivity(intent)
                    }
                }

            } catch (e: Exception) {
                pop_up_msg(this, getString(R.string.service_unavable_please_try))
            }
        })

        dlServicesViewModel.errorMessage.observe(this, androidx.lifecycle.Observer {
            pop_up_msg(this, getString(R.string.service_unavable_please_try))
        })

    }


    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }


/* fun formtDate(fdate: String?): String? {
     var datetime: String? = null
     val inputFormat: DateFormat = SimpleDateFormat("dd-MMM-yyyy")
     val d = SimpleDateFormat("dd-MM-yyyy")
     try {
         val convertedDate: Date = inputFormat.parse(fdate)
         datetime = d.format(convertedDate)
     } catch (e: ParseException) {
     }
     return datetime
 }*/
}
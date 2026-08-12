package com.nic.mparivahan.DLServicesAuth.View

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TableLayout
import androidx.core.content.ContextCompat
import com.nic.mparivahan.Conts.LanguageChange.Companion.dlHolderDetails
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanVirtualRcAdapter
import com.nic.mparivahan.databinding.DlServiceViewDetailsBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.MyTextView
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class DlServiceDetailsActivity : BaseActivity() {
    lateinit var binding: DlServiceViewDetailsBinding
    lateinit var databaseHelper: DatabaseHelper
    lateinit var arrayList: ArrayList<Document>
    lateinit var myRcAdapter: VahanVirtualRcAdapter


    var dlNo: String? = null
    var dob: String? = null
    var Mobile_no: String? = null
    lateinit var dlDetails: DldetobjX
    var lastEndorseRto: String = ""
    var lastEndorseState: String = ""
    var lastEndorseRTOCode: String = ""

    var lastEndorseStateCode: String = ""
    lateinit var ll_home: LinearLayout
    var whatServiceRequired: HashMap<String?, String?> = HashMap()
    lateinit var sarthiSession: SarthiSession
    lateinit var langSession: LanguageKeySession

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DlServiceViewDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        sarthiSession = SarthiSession(this)
        dlHolderDetails(this, binding)
        langSession = LanguageKeySession(this@DlServiceDetailsActivity)

        ll_home = findViewById(R.id.ll_home)
        ll_home.setOnClickListener {
//            val intent = Intent(this, DashBoard::class.java)
//            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
//            startActivity(intent)
//            finish()
        }

        try {
            binding.txtservicename.serviceLabel.text = sarthiSession.getName()
            dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
            dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
            Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
            dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX
            lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String
            lastEndorseRTOCode = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTOCode) as String

            lastEndorseState = intent.getStringExtra(MultiServiceConstants.lastEndorsedState) as String
            lastEndorseStateCode = intent.getStringExtra(MultiServiceConstants.lastEndorseStateCode) as String
/*
        whatServiceRequired =
            intent.getSerializableExtra("whatServiceRequired") as HashMap<String?, String?>
*/
            binding.txtDlHolderName.text = dlDetails.bioObj.bioFullName
            binding.txtDlFatherName.text = dlDetails.bioObj.bioSwdFullName
            binding.txtDlHolderDob.text = formtDate(dlDetails.bioObj.bioDob)
            //binding.txtDlHolderDob.text = dlDetails.bioObj.bioDob
            binding.txtDlBloodGroup.text = dlDetails.bioObj.bioBloodGroup
            //binding.txtDlAddress.text = dlDetails.bioObj.bioPermAdd1

            try {
                var per1 = ""
                var per2 = ""
                var per3 = ""
                var per4 = ""

                if (dlDetails.bioObj.bioPermAdd1.isNullOrEmpty()) {
                    per1 = ""
                } else {
                    per1 = dlDetails.bioObj.bioPermAdd1
                }

                if (dlDetails.bioObj.bioPermAdd2.isNullOrEmpty()) {
                    per2 = ""
                } else {
                    per2 = dlDetails.bioObj.bioPermAdd2
                }

                if (dlDetails.bioObj.bioPermAdd3.isNullOrEmpty()) {
                    per3 = ""
                } else {
                    per3 = dlDetails.bioObj.bioPermAdd3
                }

                if (dlDetails.bioObj.bioPermPin == 0) {
                    per4 = ""
                } else {
                    per4 = dlDetails.bioObj.bioPermPin.toString()
                }

                binding.txtDlAddress.text = "$per1 $per2 $per3 $per4"

            } catch (e: Exception) {
            }

            if (dlDetails.dlobj.dlIssuedt.isNullOrEmpty()) {
                binding.txtDlIssueDate.text = MultiServiceConstants.NA
            } else {
                //binding.txtDlIssueDate.text = formtDate(dlDetails.dlobj.dlIssuedt)
                binding.txtDlIssueDate.text = dlDetails.dlobj.dlIssuedt
            }

            if (dlDetails.dlobj.omRtoShortname.isNullOrEmpty()) {
                binding.txtDlAuthority.text = MultiServiceConstants.NA
            } else {
                binding.txtDlAuthority.text = dlDetails.dlobj.omRtoShortname
            }

            if (dlDetails.dlobj.dlNtValdtoDt.isNullOrEmpty()) {
                binding.txtDlNtValid.text = MultiServiceConstants.NA
            } else {
//            binding.txtDlNtValid.text = formtDate(dlDetails.dlobj.dlNtValdtoDt)
                binding.txtDlNtValid.text = dlDetails.dlobj.dlNtValdtoDt
            }

            if (dlDetails.dlobj.dlTrValdtoDt.isNullOrEmpty()) {
                binding.txtDlTrValid.text = MultiServiceConstants.NA
            } else {
                binding.txtDlTrValid.text = dlDetails.dlobj.dlTrValdtoDt.toString()
                //binding.txtDlTrValid.text = formtDate(dlDetails.dlobj.dlTrValdtoDt.toString())
            }

            if (dlDetails.dlobj.stateName.isNullOrEmpty()) {
                binding.txtDlLastState.text = MultiServiceConstants.NA
            } else {
                binding.txtDlLastState.text = dlDetails.dlobj.stateName
            }


           if (dlDetails.dlobj.stateName.isNullOrEmpty()) {
                binding.txtDlLastState.text = MultiServiceConstants.NA
            } else {
                binding.txtDlLastState.text = dlDetails.dlobj.stateName
            }

            binding.txtDlLastRto.text = sarthiSession.getRtoValue()
            /*if (lastEndorseRto.isNullOrEmpty()) {
                binding.txtDlLastRto.text = "NA"
            } else {
                binding.txtDlLastRto.text = lastEndorseRto
            }*/

            //binding.txtDlNo.text = "DL No.: "+ dlNo
            binding.txtDlNo.text = langSession.getPrefsData(
                LanguageConstants.LOGO_DL_DETAILS,
                MultiServiceConstants.Driving_Licence_Details) + "\n" + "\n" + MultiServiceConstants.DL_No + dlNo

            binding.selectService.text = sarthiSession.getName()
            if (dlDetails.bioImgObj?.biPhoto == null) {
                binding.roundCardView.visibility = View.GONE
                binding.iconImage.visibility = View.VISIBLE
            } else {
                binding.roundCardView.visibility = View.VISIBLE
                binding.iconImage.visibility = View.GONE
                binding.ivReportTrafficViolationIcon.setImageBitmap(
                    Utility.decodeBase64Bitmap(
                        dlDetails.bioImgObj?.biPhoto
                    )
                )
            }


            if (dlDetails.dlcovs.isNotEmpty()) {
                for (i in dlDetails.dlcovs.indices) {
                    val childLayout = LinearLayout(this)
                    val childParams: LinearLayout.LayoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    )
                    childLayout.layoutParams = childParams

                    val lmvValueTv = MyTextView(this)
                    val lmvTv = MyTextView(this)


                    lmvValueTv.layoutParams = TableLayout.LayoutParams(
                        TableLayout.LayoutParams.WRAP_CONTENT,
                        TableLayout.LayoutParams.WRAP_CONTENT,
                        1f
                    )

                    lmvTv.layoutParams = TableLayout.LayoutParams(
                        TableLayout.LayoutParams.WRAP_CONTENT,
                        TableLayout.LayoutParams.WRAP_CONTENT,
                        1f
                    )

                    lmvValueTv.textSize = 14f
                    lmvTv.setTextColor(ContextCompat.getColor(this, R.color.dl_service_color))
                    lmvValueTv.setTextColor(ContextCompat.getColor(this, R.color.black))

                    lmvValueTv.gravity = Gravity.START
                    lmvValueTv.typeface = Typeface.DEFAULT

                    //Setting text value
                    lmvValueTv.text = dlDetails.dlcovs[i].covdesc
                    lmvTv.text = dlDetails.dlcovs[i].covabbrv

                    //lmvValueTv.setBackground(ContextCompat.getDrawable(this, R.drawable.sarathi_lmv));
                    //lmvTv.setBackground(ContextCompat.getDrawable(this, R.drawable.sarathi_lmv));

                    lmvValueTv.setPadding(5, 5, 5, 5)
                    lmvTv.setPadding(5, 5, 5, 5)

                    childLayout.addView(lmvValueTv, 0)
                    childLayout.addView(lmvTv, 0)

                    binding.lmvHolder.addView(childLayout)
                }
            }
        } catch (e: Exception) {

        }

        binding.vehicleDetailsCv.setOnClickListener {
            if (binding.dlPersonalInfoLinear.visibility == View.VISIBLE) {
                binding.dlPersonalInfoLinear.visibility = View.GONE
                binding.downArrow.setImageResource(R.drawable.ic_arrow_down)
            } else {
                binding.dlPersonalInfoLinear.visibility = View.VISIBLE
                binding.downArrow.setImageResource(R.drawable.ic_arrow_up)
            }
        }

        binding.perDownArrow.setOnClickListener {
            binding.perDownArrow.visibility = View.GONE
            binding.perUpArrow.visibility = View.VISIBLE
            binding.llPersonalDetails.visibility = View.VISIBLE
        }

        binding.perUpArrow.setOnClickListener {
            binding.perDownArrow.visibility = View.VISIBLE
            binding.perUpArrow.visibility = View.GONE
            binding.llPersonalDetails.visibility = View.GONE
        }

        binding.dlDownArrow.setOnClickListener {
            binding.dlDownArrow.visibility = View.GONE
            binding.dlUpArrow.visibility = View.VISIBLE
            binding.llLicenceDetails.visibility = View.VISIBLE
        }

        binding.dlUpArrow.setOnClickListener {
            binding.dlUpArrow.visibility = View.GONE
            binding.dlDownArrow.visibility = View.VISIBLE
            binding.llLicenceDetails.visibility = View.GONE
        }

        binding.vcDownArrow.setOnClickListener {
            binding.vcDownArrow.visibility = View.GONE
            binding.vcUpArrow.visibility = View.VISIBLE
            binding.lmvHolder.visibility = View.VISIBLE
        }

        binding.vcUpArrow.setOnClickListener {
            binding.vcDownArrow.visibility = View.VISIBLE
            binding.vcUpArrow.visibility = View.GONE
            binding.lmvHolder.visibility = View.GONE
        }

/*
        binding.nextRequest.setOnClickListener {
            val intent: Intent
            if (whatServiceRequired["514"].equals(SERVICE_RENEWAL_OF_DL)) {
                intent = Intent(this, RenewalOfDLActivity::class.java)
                intentVal(intent)
            } else if (whatServiceRequired["515"].equals(SERVICE_CHANGE_OF_ADDRESS_DL)) {
                intent = Intent(this, ChangeOfAddressActivity::class.java)
                intentVal(intent)
            } else if (whatServiceRequired["513"].equals(SERVICE_DUBLICATE_OF_DL)) {
                intent = Intent(this, DLDuplicateActivity::class.java)
                intentVal(intent)
                finish()
            } else if (whatServiceRequired["516"].equals(SERVICE_REPLACE_OF_DL)) {
                intent = Intent(this, DLReplecementActivity::class.java)
                intentVal(intent)
            } else if (whatServiceRequired["523"].equals(SERVICE_ABS_OF_DL)) {
                intent = Intent(this, DLExtractActivity::class.java)
                intentVal(intent)
            } else if (whatServiceRequired["525"].equals(SERVICE_IDP_OF_DL)) {
                intent = Intent(this, DLIdpActivity::class.java)
                intentVal(intent)
            } else {
                showSnackBar(
                    "Service(404) isn't available,\nPlease try after sometime.\nThank you",
                    binding.root
                )
            }
        }
*/

        binding.nextRequest.setOnClickListener {
            finish()
        }

        binding.imageCross.setOnClickListener {
            finish()
        }
    }

    private fun intentVal(intent: Intent) {
        intent.putExtra(MultiServiceConstants.DL, dlNo)
        intent.putExtra(MultiServiceConstants.dob, dob)
        intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
        intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
        intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
        intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndorseState)
        intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
        intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
        intent.putExtra(MultiServiceConstants.whatServiceRequired, whatServiceRequired)
        startActivity(intent)
    }

    fun formtDate(fdate: String?): String? {
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat(MultiServiceConstants.yyyyMMdd)
        val d = SimpleDateFormat(MultiServiceConstants.DD_MMM_YYYY)
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }
}
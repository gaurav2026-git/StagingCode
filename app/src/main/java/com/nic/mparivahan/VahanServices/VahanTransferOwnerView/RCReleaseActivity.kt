package com.nic.mparivahan.VahanServices.VahanTransferOwnerView

import android.app.DatePickerDialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.text.format.DateFormat
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_rcRelease_ativity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicateFitnessService
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessReprositry.VahanDupFitnessRespository
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFactoryFitnessCertificate
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFitessViewModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.RCReleaseModel.RCReleaseModle
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.RC_RELEASE_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.ActivityRcreleaseBinding
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class RCReleaseActivity : AppCompatActivity() {
    lateinit var binding:ActivityRcreleaseBinding
    lateinit var retrofitService : VahanProService
    lateinit var fitnessDraftViewModle: VahanFitessViewModle
    lateinit var fitnessService : DuplicateFitnessService
    lateinit var pDialog: ProgressDialog
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var cal = Calendar.getInstance()
    lateinit var formated_date: String
    var isFaceless: Boolean = false
    lateinit var languageKeySession: LanguageKeySession

    override fun onBackPressed()
    {
        VUtility.exitAppPopUp(this, languageKeySession.getPrefsData(
            LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(
                R.string.are_you_sure_you_want_to_leave)))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // setContentView(R.layout.activity_rcrelease)
        binding = ActivityRcreleaseBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_rcRelease_ativity(this,binding)
        retrofitService = VahanProService.getInstance(this)
        fitnessService = DuplicateFitnessService.getInstance(this)
        languageKeySession = LanguageKeySession(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageKeySession.getPrefsData(
            LanguageConstants.label_challan_please_wait, this.getString(
                R.string.loading_msg
            )
        ))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        fitnessDraftViewModle = ViewModelProvider(this, VahanFactoryFitnessCertificate(
            VahanDupFitnessRespository(fitnessService)
        )
        ).get(VahanFitessViewModle::class.java)

        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails

//        if(isFaceless)
//        {
//            binding.rcInd.parentLayout.weightSum = 3f
//        }
//        VContant.setVisbility(isFaceless, binding.rcInd.appMent)

        languageKeySession = LanguageKeySession(this)
        binding.vehicleNumberTv.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        )+" "+rc_number


        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        binding.vehicleView.setPaintFlags(binding.vehicleView.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)
        binding.vehicleView.setOnClickListener(View.OnClickListener {

            var intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        })

        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val myFormat = "dd-MM-yyyy"
                val sdf = SimpleDateFormat(myFormat, Locale.US)

                val day = DateFormat.format("dd", cal.time) as String
                val month = DateFormat.format("MM", cal.time) as String
                val year = DateFormat.format("yyyy", cal.time) as String
                //   Log.e("Date-", day.toString())
                formated_date = "$year-$month-$day"
                //   Log.e("Date-", formated_date.toString())
                binding.enterReleaseDate.text = sdf.format(cal.time)
            }

        binding.enterReleaseDate.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                this,
                dateSetListener,
                // set DatePickerDialog to point to today's date when it loads up
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            )

            // datePickerDialog.datePicker.minDate = System.currentTimeMillis()
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()

            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)
        }

// submit request for duplicate Rc -- >
        binding.btnSubmit.setOnClickListener {
            var languageSession = LanguageKeySession(this)
            var outputStartDate="";
            try
            {
                var release_date = binding.enterReleaseDate.text.toString()
                var file_refernce_no = binding.enterFileReferenceNo.text.toString()
                var approved_by = binding.enterApprovedBy.text.toString()
                val formatIn = SimpleDateFormat("dd-MM-yyyy")
                val formatOut = SimpleDateFormat("yyyy-MM-dd")
                try {
                    val startDate = formatIn.parse(release_date)
                    outputStartDate = formatOut.format(startDate)
                } catch (e: ParseException) {
                    e.printStackTrace()
                }
                //Toast.makeText(this,release_date+"\n"+file_refernce_no+"\n"+approved_by,Toast.LENGTH_LONG).show()
                if (release_date.length < 3)
                {

                    Toast.makeText(this, languageSession.getPrefsData(
                        LanguageConstants.ENTER_RELEASE_DATE, this.getString(
                            R.string.enter_release_date
                        )
                    ), Toast.LENGTH_SHORT).show()
                }
                else if (file_refernce_no.length < 3)
                {

                    Toast.makeText(this,languageSession.getPrefsData(
                        LanguageConstants.ENTER_FILE_REFERENCE_NUMBER, this.getString(
                            R.string.enter_file_reference_number
                        )
                    ), Toast.LENGTH_SHORT).show()

                }
                else if (approved_by.length < 3)
                {

                    Toast.makeText(this,languageSession.getPrefsData(
                        LanguageConstants.ENTER_APPROVED_BY, this.getString(
                            R.string.enter_approved_by
                        )
                    ), Toast.LENGTH_SHORT).show()

                }
                else
                {
                    pDialog.show()
                   // Log.e("releaseTest",outputStartDate+"\n"+file_refernce_no+"\n"+approved_by)

                    var cancelObject = RCReleaseModle(
                        "",
                        approved_by,
                        "",
                        "",
                        "",
                        file_refernce_no,
                        off_code.toInt(),
                        "",
                        "",
                        RC_RELEASE_PURPOSE_CODE,
                        "",
                        "",
                        "",
                        rc_number,
                        "",
                        "",
                        outputStartDate.toString(),
                        rcdetails?.state_cd.toString(),
                        "",
                        ""
                    )

                 /*   var cancelObject = RCReleaseModle(

                        "",
                        "",
                        "","","",
                        "",
                        off_code.toInt(),
                        "","",
                        RC_RELEASE_PURPOSE_CODE.toInt(),
                        rc_number,
                        rc_number,"","",approved_by,
                        file_refernce_no,
                        release_date,
                        rcdetails.state_cd.toString(),
                        "",
                        ""
                        )
                 */   fitnessDraftViewModle.sendReqForRCRelease(this,cancelObject)
                }


            }
            catch (e: Exception)
            {
                Log.e("myrequ",e.printStackTrace().toString())
            }
        }

        fitnessDraftViewModle.rcReleaseLiveData.observe(this) {

            pDialog.dismiss()

            if (it.apiMessage?.statusCode == 200)
            {
                var data =it.data?.copy(relFileRefNo = binding.enterFileReferenceNo.text.toString(), relApprovedBy = binding.enterApprovedBy.text.toString())
                var intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.RC_RELEASE_CODE)
                intent.putExtra(VContant.RC_RELEASE_CODE, data)
                intent.putExtra(VContant.APP_NO, it.data?.applNo)
                intent.putExtra("state_code", rcdetails?.state_cd)
                intent.putExtra("rc_number", rc_number)
                intent.putExtra(VContant.PURPOSE_CODE, VContant.RC_RELEASE_PURPOSE_CODE)
                intent.putExtra("off_code", off_code)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finish()
            }
            else
            {
                VContant.validate(this,it.apiMessage?.developerMessage.toString())
            }
        }

        fitnessDraftViewModle.rcReleaseLiveError.observe(this)
        {
            pDialog.dismiss()

        }


        binding.topHolder.mvvmBack.setOnClickListener {

            VUtility.exitAppPopUp(this, languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }


    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }
}
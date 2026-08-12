package com.nic.mparivahan.VahanServices.VahanTransferOwnerView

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
import android.view.View
import android.widget.AdapterView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_duplicate_Permit_ativity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DRcModle.DReasonResponseItem
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicateFitnessService
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.Doclist
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.DuplicatePermitDraft
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.DuplicatePermitRe
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessReprositry.VahanDupFitnessRespository
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFactoryFitnessCertificate
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFitessViewModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.PermitAdapter.VahanPermitDocAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanResonAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.DUPLICATE_PERMIT_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityVahanDuplicatePermitActivityBinding
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList

class VahanDuplicatePermitActivity : AppCompatActivity() {

    lateinit var binding: ActivityVahanDuplicatePermitActivityBinding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var fitnessDraftViewModle: VahanFitessViewModle
    lateinit var fitnessService: DuplicateFitnessService
    lateinit var pDialog: ProgressDialog
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var cal = Calendar.getInstance()
    public lateinit var formated_date: String
    var isFaceless: Boolean = false
    lateinit var languageKeySession: LanguageKeySession
    var list = ArrayList<Doclist>()


    override fun onBackPressed() {
        //super.onBackPressed()
        VUtility.exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vahan_duplicate_permit_activity)
        binding = ActivityVahanDuplicatePermitActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_duplicate_Permit_ativity(this,binding)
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
        viewModel = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService))).get(VahanProViewModle::class.java)
        fitnessDraftViewModle = ViewModelProvider(this, VahanFactoryFitnessCertificate(VahanDupFitnessRespository(fitnessService))).get(VahanFitessViewModle::class.java)

        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails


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

        try
        {
            pDialog.show()
            fitnessDraftViewModle.getPermitDocList(this,rc_number,rcdetails.state_cd)
            viewModel.getResonForDuplicate(this,VContant.DUPLICATE_RC_PURPOSE_CODE)
        }
        catch (e: Exception)
        {
            e.printStackTrace()
        }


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
                binding.firDateTv.text = sdf.format(cal.time)
            }

        binding.firDateTv.setOnClickListener {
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

        //for duplicate doc list -->
        fitnessDraftViewModle.duplicateListLiveData.observe(this) {

            try
            {
                if (it.data.docList.size > 0)
                {
                    list = it.data.docList
                    var doc_item = Doclist("Select Document", "Select Document");
                    list.add(0, doc_item)
                    var docAdapter = VahanPermitDocAdapter(this, list)
                    binding.requiredDocumentSpinner.adapter = docAdapter
                }
            }
            catch (e: Exception)
            {
                e.printStackTrace()
            }


        }

        fitnessDraftViewModle.duplicateListLiveDataError.observe(this) {

            // Log.e("Duplicate Reason Errr", it.toString())
        }




       // for duplicate reson list -->
        viewModel.duplicateRcLiveData.observe(this) {

            pDialog.dismiss()
            try {
                if (it.size > 0) {
                    var list = it
                    var reson_item = DReasonResponseItem("Select Reason", null);
                    list.add(0, reson_item)

                    var reasonAdapter = VahanResonAdapter(this, list)
                    binding.reasonSpinner.adapter = reasonAdapter
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModel.duplicateRcLiveDataError.observe(this) {
            pDialog.dismiss()
        }

// reason spinner -- >
        binding.reasonSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                )
                {
                    var value = binding.reasonSpinner.selectedItem as DReasonResponseItem
                    if(value.reason_desc.equals("OTHER",true) || value.reason_desc.equals("TORN",true))
                    {
                        binding.policeFirLayout.visibility = View.GONE
                    }
                    else
                    {
                        binding.policeFirLayout.visibility = View.VISIBLE
                    }


                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }


// submit request for duplicate Rc -- >
        binding.btnSubmit.setOnClickListener {
            var languageSession = LanguageKeySession(this)

            try
            {
                var remark_txt = binding.remarkTv.text.toString()
                var firnumber = binding.firNoTv.text.toString()
                var fir_date = binding.firDateTv.text.toString()
                var police_station = binding.policeStationTv.text.toString()
                var reson_code = binding.reasonSpinner.selectedItem as DReasonResponseItem
                var require_docs=binding.requiredDocumentSpinner.selectedItem as Doclist

                if (binding.requiredDocumentSpinner.selectedItemPosition == 0)
                {
                    Toast.makeText(this, languageSession.getPrefsData(LanguageConstants.pls_Select_dupPermitReqDoc,"Please select the Required Document"), Toast.LENGTH_SHORT).show()
                }
                else if (binding.reasonSpinner.selectedItemPosition == 0)
                {
                    Toast.makeText(this, languageSession.getPrefsData(LanguageConstants.PLEASE_SELECT_THE_REASON,this.getString(R.string.please_Select_the_reason)), Toast.LENGTH_SHORT).show()
                }
                else if (remark_txt.length < 3)
                {
                    Toast.makeText(this, languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_THE_REMARK,this.getString(R.string.please_enter_the_remark)), Toast.LENGTH_SHORT).show()
                }
                else if (firnumber.length < 3 && (reson_code.reason_desc.toString()
                        .equals("Lost", true) || reson_code.reason_desc.toString()
                        .equals("THEFT", true))
                )
                {
                    Toast.makeText(this, languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_THE_VALID_FIR_NO,this.getString(R.string.please_enter_the_valid_fir_no)), Toast.LENGTH_SHORT)
                        .show()

                }
                else if (fir_date.length < 3 && (reson_code.reason_desc.toString()
                        .equals("Lost", true) || reson_code.reason_desc.toString()
                        .equals("THEFT", true))
                ) {
                    Toast.makeText(this, languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_FIR_DATE,this.getString(R.string.please_enter_fir_date)), Toast.LENGTH_SHORT).show()

                }
                else if (police_station.length < 3 && (reson_code.reason_desc.toString()
                        .equals("Lost", true) || reson_code.reason_desc.toString()
                        .equals("THEFT", true)))
                {
                    Toast.makeText(this, languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_POLICE_STATION,this.getString(R.string.please_enter_police_station)), Toast.LENGTH_SHORT)
                        .show()
                }
                else
                {
                    var lisItem = binding.requiredDocumentSpinner.selectedItem as Doclist
                    var lists = ArrayList<Doclist>()
                    lists.add(lisItem)

                    pDialog.show()
                    var dfcObject = DuplicatePermitRe(
                        "",
                        require_docs.docId.toString(),
                        lists,
                        sutils.dateformatrequest(fir_date.toString()),
                        firnumber,
                        off_code.toInt(),
                        "",
                        police_station,
                        "",
                        DUPLICATE_PERMIT_PURPOSE_CODE.toInt(),
                        reson_code.reason_desc.toString(),
                        remark_txt,
                        rc_number,
                        rcdetails.state_cd.toString(),
                        "",Contstant.getCurrenTime()
                    )
                    fitnessDraftViewModle.sendReqForDupPermit(this,dfcObject)
                }
            }
            catch (e: Exception)
            {

            }
        }

        fitnessDraftViewModle.dupPermitLiveData.observe(this) {

            pDialog.dismiss()
            if (DashUtils.is_Null(it.data?.applNo))
            {
                validate(this,it.apiMessage?.developerMessage)
            }
            else
            {
                var gson = Gson()
                var taxJsonConString = gson.toJson(it)
                var draft: DuplicatePermitDraft = gson.fromJson(taxJsonConString,DuplicatePermitDraft::class.java)


                var intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.DUPLICATE_PERMIT_CODE)
                intent.putExtra(VContant.DUPLICATE_PERMIT_CODE, draft)
                intent.putExtra(VContant.APP_NO, it.data?.applNo)
                intent.putExtra("state_code", rcdetails.state_cd)
                intent.putExtra("rc_number", rc_number)
                intent.putExtra(VContant.PURPOSE_CODE, DUPLICATE_PERMIT_PURPOSE_CODE)
                intent.putExtra("off_code", off_code)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finish()
            }
        }


        fitnessDraftViewModle.dupPermitLiveDataError.observe(this) {

            pDialog.dismiss()
            //    Log.e("Duplicate Rc Error", it.toString())

        }
        binding.topHoldermenu.mvvmBack.setOnClickListener {

            VUtility.exitAppPopUp(this, languageKeySession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,this.getString(R.string.are_you_sure_you_want_to_leave)))
        }
    }

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView
        txt_dialog.text = message

        var langSession = LanguageKeySession(context)
        tv_title.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))


        ok_button.setOnClickListener {
            d.dismiss()
            // finish()


        }
        d.show()
    }


}
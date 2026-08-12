package com.nic.mparivahan.VahanServices.VahanTransferOwnerView

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.text.format.DateFormat
import android.view.View
import android.widget.AdapterView
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.Contstant.Companion.getCurrenTime
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_transfer_owner_view
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.HPA.HPAResModle
import com.nic.mparivahan.VahanServices.HPA.HpaViewModle.HPAViewFactory
import com.nic.mparivahan.VahanServices.HPA.HpaViewModle.HpaVModle
import com.nic.mparivahan.VahanServices.HPA.Network.HServices
import com.nic.mparivahan.VahanServices.HPA.Repo.HpaRespository
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HtpTypeModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModleItem
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanDisAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanHptTypeAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanMandalAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanStateAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.DistictModleItem
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.TalukaDtoResponseModal
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModle
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModleSubList
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.VahanHypothecationAdditionBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class HypothecationAdditionActivity : AppCompatActivity() {

    lateinit var binding: VahanHypothecationAdditionBinding
    lateinit var viewModel: HpaVModle
    lateinit var retrofitService: HServices
    lateinit var pDialog: ProgressDialog
    var cal = Calendar.getInstance()
    lateinit var formated_date: String
    lateinit var rc_number: String
    lateinit var off_code: String
    lateinit var rcdetails: NrvDetails
    lateinit var mvvm_back: ImageView
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false
    lateinit var languageSession: LanguageKeySession
    lateinit var finalOffCodeValue: String
    lateinit var vahanViewModel: VahanProViewModle
    lateinit var vahanRetrofitService: VahanProService

    override fun onBackPressed() {
        //super.onBackPressed()

        VUtility.exitAppPopUp(
            this,
            languageSession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )

    }

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vahan_hypothecation_addition)
        binding = VahanHypothecationAdditionBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_transfer_owner_view(this, binding)
        languageSession = LanguageKeySession(this)

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        retrofitService = HServices.getInstance(this)
        vahanRetrofitService = VahanProService.getInstance(this)
        viewModel = ViewModelProvider(
            this,
            HPAViewFactory(HpaRespository(retrofitService))
        )[HpaVModle::class.java]
        vahanViewModel =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(vahanRetrofitService))
            )[VahanProViewModle::class.java]
        rc_number = intent.getStringExtra("RC").toString()
        off_code = intent.getStringExtra("off_code").toString()
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails


        if (isFaceless) {
            binding.rcInd.parentLayout.weightSum = 3f

        }

        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        VContant.setVisbility(isFaceless, binding.rcInd.appMent)
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        binding.vehicleNumberTv.text = languageSession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        ) + " " + rc_number

        binding.vehicleView.text = languageSession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        binding.vehicleView.paintFlags =
            binding.vehicleView.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG
        binding.vehicleView.setOnClickListener {

            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        }


        binding.topHolder.mvvmBack.setOnClickListener {
            VUtility.exitAppPopUp(
                this,
                languageSession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )

        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }

        try {
            pDialog.show()
            viewModel.getStateMaster()
            vahanViewModel.getTalukaForAp(
                this,
                VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE,
                rc_number,
                rcdetails.state_cd!!
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }

        vahanViewModel.talukaResponseSucess.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            try {
                if (it.apiMessage.statusCode == 200) {
                    if (it.data.talukaEnabel) {
                        binding.mandalLl.visibility = View.VISIBLE
                        if (it.data.tmTalukDto.size > 0) {
                            val list = it.data.tmTalukDto
                            val selectItem =
                                TalukaDtoResponseModal(0, 0, "", "Select Mandal Name", 0, 0)
                            list.add(0, selectItem)
                            val adapter = VahanMandalAdapter(this, list)
                            binding.mandalSpinner.adapter = adapter
                        }
                    } else {
                        binding.mandalLl.visibility = View.GONE
                    }
                } else {
                    binding.mandalLl.visibility = View.GONE
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        vahanViewModel.talukaResponseFail.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            binding.mandalLl.visibility = View.GONE
        }

        viewModel.StateMaster.observe(this) {

            pDialog.dismiss()
            try {
                val state = VahanStateModleSubList()
                state.clear()
                state.add("Select State")
                state.add("Select State")
                state.add("Select State")
                state.add("Select State")
                val state_list: VahanStateModle = it
                state_list.add(0, state)
                val adapter = VahanStateAdapter(this, state_list)
                binding.selectSpinner.adapter = adapter

                pDialog.show()
                viewModel.getHtpType()


            } catch (e: Exception) {
                e.printStackTrace()
            }

        }


        viewModel.StateMaster_Error.observe(this) {
            pDialog.dismiss()
        }


        viewModel.disLiveData.observe(this) {
            pDialog.dismiss()
            try {
                val dis_val = DistictModleItem("Select District", 0, "Select District")
                val dis_list: ArrayList<DistictModleItem> = it
                dis_list.add(0, dis_val)
                val adapter = VahanDisAdapter(this, dis_list)
                binding.currentDisticSpinner.adapter = adapter

            } catch (e: Exception) {
                e.printStackTrace()

            }
        }


        viewModel.disLiveData_Error.observe(this) {
            pDialog.dismiss()

        }


        viewModel.getHtpTypeLiveDatat.observe(this) {

            pDialog.dismiss()
            try {
                val state_list: HtpTypeModle = it
                val item = HTPModleItem("0", "Select Type")
                state_list.add(0, item)
                val adapter = VahanHptTypeAdapter(this, state_list)
                binding.hptTypeSpinner.adapter = adapter
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }


        viewModel.getHtpTypeLiveDatat_Error.observe(this) {

            pDialog.dismiss()
            val state_list = ArrayList<HTPModleItem>()
            val item = HTPModleItem("0", "Select Type")
            state_list.add(0, item)
            val adapter = VahanHptTypeAdapter(this, state_list)
            binding.hptTypeSpinner.adapter = adapter
        }



        binding.selectSpinner?.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onNothingSelected(parent: AdapterView<*>?) {

                }

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    if (binding.selectSpinner.selectedItemPosition == 0) {

                    } else {
                        pDialog.show()
                        val value = binding.selectSpinner.selectedItem as VahanStateModleSubList
                        viewModel.getdist(value[0].toString())
                    }

                }

            }


        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                val myFormat = "dd-MM-yyyy"
                val sdf = SimpleDateFormat(myFormat, Locale.US)
                val day = DateFormat.format("dd", cal.getTime()) as String
                val month = DateFormat.format("MM", cal.getTime()) as String
                val year = DateFormat.format("yyyy", cal.getTime()) as String
                //   Log.e("Date-", day.toString())
                formated_date = year + "-" + month + "-" + day

                //  Log.e("Date-", formated_date.toString())

                binding.financeFromDateTv.text = sdf.format(cal.time)
            }

        binding.financeFromDateTv.setOnClickListener {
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


        binding.btnSubmit.setOnClickListener {

            val finance_name = binding.financerNameTv.text.toString()
            val house_number = binding.houseNo.text.toString()
            val village_town = binding.villageTown.text.toString()
            val land_mark = binding.landMark.text.toString()
            val pine_code = binding.currentPincode.text.toString()
            val finance_date = binding.financeFromDateTv.text.toString()
            val value = binding.selectSpinner.selectedItem as VahanStateModleSubList
//            viewModel.getdist(value[0].toString())

            if (binding.hptTypeSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_HYPOTHENTICATION_TYPE,
                        this.getString(R.string.please_enter_hypothentication_type)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (finance_name.length < 2) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_THE_FINANCER_NAME,
                        this.getString(R.string.please_enter_the_financer_name)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (house_number.length < 2) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_VALID_HOUSE_NO,
                        this.getString(R.string.please_enter_valid_house_no)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (village_town.length < 3) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_VILLAGE_TOWN_CITY,
                        this.getString(R.string.please_enter_village_town_city)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.selectSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_SELECT_THE_STATE,
                        this.getString(R.string.please_select_the_state)
                    ),
                    Toast.LENGTH_SHORT
                ).show()

            } else if (binding.currentDisticSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_SELECT_DISTRICT,
                        this.getString(R.string.please_select_district)
                    ),
                    Toast.LENGTH_SHORT
                ).show()

            } else if (pine_code.length < 6) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_VALID_PINCODE,
                        this.getString(R.string.please_enter_valid_pincode)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.financeFromDateTv.text.length < 2) {
                Toast.makeText(
                    this,
                    languageSession.getPrefsData(
                        LanguageConstants.PLEASE_SELECT_DATE,
                        this.getString(R.string.please_select_date)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.mandalLl.visibility == View.VISIBLE && binding.mandalSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    "Please select the mandal name",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                try {
                    finalOffCodeValue = off_code
                    if (binding.mandalLl.visibility == View.VISIBLE && binding.mandalSpinner.selectedItemPosition > 0) {
                        val mandalOffCd = binding.mandalSpinner.selectedItem as TalukaDtoResponseModal
                        finalOffCodeValue = mandalOffCd.offCd.toString()
                    }
                    getCurrenTime()
                    val htp_code = binding.hptTypeSpinner.selectedItem as HTPModleItem
                    pDialog.show()
                    val dis = binding.currentDisticSpinner.selectedItem as DistictModleItem
                    viewModel.sendRequestForHpa(
                        house_number,
                        village_town,
                        land_mark,
                        dis.dist_cd.toString(),
                        finance_name,
                        pine_code,
                        value[0].toString(),
                        sutils.dateformatrequest(finance_date),
                        getCurrenTime(),
                        rcdetails.state_cd.toString(),
                        rc_number,
                        finalOffCodeValue,
                        htp_code.hp_type_cd
                    )
                } catch (e: Exception) {
                    e.printStackTrace()
                }

            }
        }


        viewModel.HpaResLiveData.observe(this) {

            pDialog.dismiss()
            try {
                if (!it.appl_no.isNullOrEmpty()) {
                    val vahanSession = VahanSession(this)
                    val hpaDto: HPAResModle = it
                    var dto: HPAResModle? = null
                    if (isFaceless) {
                        dto = hpaDto.copy(aadhaartxno = vahanSession.getAadharTran())

                    } else {
                        dto = hpaDto.copy(aadhaartxno = " ")
                    }
                    val intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                    intent.putExtra(
                        VContant.NEXGEN_INTENT_CODE,
                        VContant.HYPOTHECATION_ADDITION_CODE
                    )
                    intent.putExtra(VContant.HYPOTHECATION_ADDITION_CODE, dto)
                    intent.putExtra(VContant.APP_NO, it.appl_no)
                    intent.putExtra("state_code", rcdetails.state_cd)
                    intent.putExtra("rc_number", rc_number)
                    intent.putExtra("off_code", finalOffCodeValue)
                    intent.putExtra(
                        VContant.PURPOSE_CODE,
                        VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE
                    )
                    intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("RcDetails", rcdetails)
                    intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
                    intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
                    startActivity(intent)
                    finish()

                }


            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModel.HpaResLiveDataError.observe(this) {
            pDialog.dismiss()
        }


    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

}
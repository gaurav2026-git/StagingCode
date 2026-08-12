package com.nic.mparivahan.VahanServices.AlterationOfVehicle

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.View
import android.view.WindowManager
import android.widget.AdapterView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.alterationOfVehicle
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVModel.VmFuel
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVRepository.AOVRepository
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVRepository.AOVSaveToDraftRepository
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVSaveToDraftModel.AOVSaveToDraftRequest
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVServices.AOVFactoryService
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVServices.AOVSaveToDraftFactoryService
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVServices.AOVSaveToDraftService
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVServices.AOVServices
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVViewModel.AOVOriginalData
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVViewModel.AOVSaveToDraftViewModel
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVViewModel.AOVViewModel
import com.nic.mparivahan.VahanServices.DuplicateFitness.PermitAdapter.TemPermitPeriodModeAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.ALTERATION_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.ActivityVahanAlterationOfVehicleBinding
import java.util.Locale

class VahanAlterationOfVehicle : AppCompatActivity() {
    lateinit var binding: ActivityVahanAlterationOfVehicleBinding
    lateinit var aovDataViewModel: AOVViewModel
    lateinit var aovDataService: AOVServices
    lateinit var aovSaveToDraftViewModel: AOVSaveToDraftViewModel
    lateinit var aovSaveToDraftService: AOVSaveToDraftService
    lateinit var languageKeySession: LanguageKeySession
    lateinit var pDialog: ProgressDialog
    lateinit var body_type: String
    lateinit var seating_capacity: String
    lateinit var standing_capacity: String
    lateinit var sleeper_capacity: String
    lateinit var no_of_cylinders: String
    lateinit var unladen_weight: String
    lateinit var laden_weight: String
    lateinit var horse_power: String
    lateinit var fuel_spinner: String
    lateinit var color: String
    lateinit var wheelbase: String
    lateinit var cubic_capacity: String
    lateinit var ac_fitted_spinner: String
    lateinit var audio_fitted_spinner: String
    lateinit var video_fitted_spinner: String
    lateinit var height: String
    lateinit var length: String
    lateinit var width: String
    lateinit var fuelCode: String
    lateinit var fitupto: String
    lateinit var floorArea: String
    lateinit var gcw: String
    lateinit var opdt: String
    lateinit var vchCat: String
    lateinit var vchClass: String
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false
    var vCode: ArrayList<Int> = ArrayList()
    var vDesc: ArrayList<String> = ArrayList()
    lateinit var originalData: AOVOriginalData


    override fun onBackPressed() {
        VUtility.exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )

    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            if (keyCode == KeyEvent.KEYCODE_BACK) {
                VUtility.exitAppPopUp(
                    this,
                    languageKeySession.getPrefsData(
                        LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                        this.getString(R.string.are_you_sure_you_want_to_leave)
                    )
                )

                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }


    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // setContentView(R.layout.activity_vahan_alteration_of_vehicle)
        binding = ActivityVahanAlterationOfVehicleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        alterationOfVehicle(this, binding)
        aovDataService = AOVServices.getInstance(this)
        aovSaveToDraftService = AOVSaveToDraftService.getInstance(this)
        pDialog = ProgressDialog(this)

        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        languageKeySession = LanguageKeySession(this)
        pDialog.setMessage(
            languageKeySession.getPrefsData(
                LanguageConstants.label_challan_please_wait, this.getString(
                    R.string.loading_msg
                )
            )
        )
        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails


        binding.vehicleNumberTv.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        ) + " " + rc_number

        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        binding.vehicleView.setPaintFlags(binding.vehicleView.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)
        binding.vehicleView.setOnClickListener {

            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        }


        val yesNo: ArrayList<String> = ArrayList()
        yesNo.add(0, "Yes")
        yesNo.add(1, "No")

        //var yesNoCod:ArrayList<String> = ArrayList()
        yesNo.add(0, "Y")
        yesNo.add(1, "N")

        languageKeySession = LanguageKeySession(this)

        languageKeySession.getPrefsData(
            LanguageConstants.ALTVH_SERVICENAME, this.getString(
                R.string.alteration_of_vehicle
            )
        )
        binding.topHolder.vahanServiceLable.text = languageKeySession.getPrefsData(
            LanguageConstants.ALTVH_SERVICENAME, this.getString(
                R.string.alteration_of_vehicle
            )
        )


        binding.topHolder.mvvmBack.setOnClickListener {


            VUtility.exitAppPopUp(
                this, languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE, this.getString(
                        R.string.are_you_sure_you_want_to_leave
                    )
                )
            )

        }
        aovDataViewModel = ViewModelProvider(
            this, AOVFactoryService(
                AOVRepository(aovDataService)
            )
        )[AOVViewModel::class.java]

        aovSaveToDraftViewModel = ViewModelProvider(
            this, AOVSaveToDraftFactoryService(
                AOVSaveToDraftRepository(aovSaveToDraftService)
            )
        )[AOVSaveToDraftViewModel::class.java]

        try {
            pDialog.show()
            aovDataViewModel.getaovData(
                rc_number,
                off_code,
                ALTERATION_PURPOSE_CODE,
                rcdetails.state_cd.toString()
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }


        aovDataViewModel.aovViewModelSuccess.observe(this) {
            try {
                pDialog.dismiss()
                if (it.apiMessage?.statusCode == 200) {

                    fitupto = checkIfNull(it.data.ownerInfo.fitupto.toString())
                    floorArea = checkIfNullInt(it.data.ownerInfo.floorarea.toString())
                    gcw = checkIfNullInt(it.data.ownerInfo.gcw.toString())
                    opdt = it.data.ownerInfo.opdt.toString()
                    vchCat = it.data.ownerInfo.vchcatg.toString()
                    vchClass = checkIfNullInt(it.data.ownerInfo.vhclass.toString())

                    binding.bodyType.setText(checkIfNull(it.data.ownerInfo.bodytype.toString()))
                    binding.seatingCapacity.setText(checkIfNullForAlte(it.data.ownerInfo.seatcap.toString()))
                    binding.sleeperCapacity.setText(checkIfNullForAlte(it.data.ownerInfo.sleepercap.toString()))

                    if (DashUtils.is_Null(it.data.ownerInfo.seatcap.toString())) {
                        binding.seatingCapacity.setText("0")
                    }
                    if (DashUtils.is_Null(it.data.ownerInfo.sleepercap.toString())) {
                        binding.sleeperCapacity.setText("0")
                    }

                    binding.standingCapacity.setText(checkIfNullForAlte(it.data.ownerInfo.standcap.toString()))


                    binding.noOfCylinders.setText(checkIfNullForAlte(it.data.ownerInfo.nocyl.toString()))
                    binding.unladenWeight.setText(checkIfNullForAlte(it.data.ownerInfo.unldwt.toString()))
                    binding.ladenWeight.setText(checkIfNullForAlte(it.data.ownerInfo.ldwt.toString()))
                    binding.horsePower.setText(checkIfNullForAlte(it.data.ownerInfo.hp.toString()))

                    val fuel = vDesc
                    fuel.add(0, "Select Fuel")
                    val fuelAdapter = TemPermitPeriodModeAdapter(this, fuel)
                    binding.fuelSpinner.adapter = fuelAdapter
                    binding.fuelSpinner.setSelection(
                        fetchFuelPosition(
                            it.data.vmFuel,
                            it.data.ownerInfo.fuel
                        )
                    )

                    binding.color.setText(checkIfNull(it.data.ownerInfo.color.toString()))
                    binding.wheelbase.setText(checkIfNullForAlte(it.data.ownerInfo.wheelbase.toString()))
                    binding.cubicCapacity.setText(checkIfNullForAlte(it.data.ownerInfo.cubiccap.toString()))
                    selectYesNo(it.data.ownerInfo.acfitted.toString())

                    val acfitted = arrayListOf("Yes", "No")
                    acfitted?.add(0, "Select Ac Fitted")
                    val acfittedAdapter = TemPermitPeriodModeAdapter(this, acfitted)
                    binding.acFittedSpinner.adapter = acfittedAdapter
                    binding.acFittedSpinner.setSelection(selectYesNo(it.data.ownerInfo.acfitted!!))


                    val audiofitted = arrayListOf("Yes", "No")
                    audiofitted?.add(0, "Select Audio Fitted")
                    val audiofittedAdapter = TemPermitPeriodModeAdapter(this, audiofitted)
                    binding.audioFittedSpinner.adapter = audiofittedAdapter
                    binding.audioFittedSpinner.setSelection(selectYesNo(it.data.ownerInfo.audiofitted!!))


                    val videoFitted = arrayListOf("Yes", "No")
                    videoFitted?.add(0, "Select Video Fitted")
                    val videoFittedAdapter = TemPermitPeriodModeAdapter(this, videoFitted)
                    binding.videoFittedSpinner.adapter = videoFittedAdapter
                    binding.videoFittedSpinner.setSelection(selectYesNo(it.data.ownerInfo.videofitted!!))


                    binding.height.setText(checkIfNullForAlte(it.data.ownerInfo.height.toString()))
                    binding.length.setText(checkIfNullForAlte(it.data.ownerInfo.length.toString()))
                    binding.width.setText(checkIfNullForAlte(it.data.ownerInfo.width.toString()))

                    originalData = AOVOriginalData(
                        bodyType = binding.bodyType.text.toString(),
                        seatingCapacity = binding.seatingCapacity.text.toString(),
                        standingCapacity = binding.standingCapacity.text.toString(),
                        sleeperCapacity = binding.sleeperCapacity.text.toString(),
                        noOfCylinders = binding.noOfCylinders.text.toString(),
                        unladenWeight = binding.unladenWeight.text.toString(),
                        ladenWeight = binding.ladenWeight.text.toString(),
                        horsePower = binding.horsePower.text.toString(),
                        fuel = binding.fuelSpinner.selectedItem.toString(),
                        color = binding.color.text.toString(),
                        wheelbase = binding.wheelbase.text.toString(),
                        cubicCapacity = binding.cubicCapacity.text.toString(),
                        acFitted = binding.acFittedSpinner.selectedItem.toString(),
                        audioFitted = binding.audioFittedSpinner.selectedItem.toString(),
                        videoFitted = binding.videoFittedSpinner.selectedItem.toString(),
                        height = binding.height.text.toString(),
                        length = binding.length.text.toString(),
                        width = binding.width.text.toString()
                    )

                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


        aovDataViewModel.aovViewModelError.observe(this) {
            if (pDialog.isShowing()) {
                pDialog.dismiss()
            }
            // Log.e("Duplicate Reason Errr", it.toString())
        }

        binding.bodyType.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                var st: String = s.toString()
                if (st != st.uppercase(Locale.getDefault())) {
                    st = st.uppercase(Locale.getDefault())
                    binding.bodyType.setText(st)
                    binding.bodyType.setSelection(binding.bodyType.length()) //fix reverse texting
                }
            }

            override fun afterTextChanged(s: Editable?) {
            }

        })
        binding.color.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                var st2: String = s.toString()
                if (st2 != st2.uppercase(Locale.getDefault())) {
                    st2 = st2.uppercase(Locale.getDefault())
                    binding.color.setText(st2)
                    binding.color.setSelection(binding.color.length()) //fix reverse texting
                }
            }

            override fun afterTextChanged(s: Editable?) {
            }

        })


        binding.btnSubmit.setOnClickListener {
            if (binding.bodyType.text.isEmpty()) {

                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERBODYTYPE, this.getString(
                            R.string.altVh_PlsEnterbodyType
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.seatingCapacity.text.isEmpty()) {

                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERSEATCAP, this.getString(
                            R.string.altVh_PlsEnterseatCap
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.standingCapacity.text.isEmpty()) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERSTANDCAP, this.getString(
                            R.string.altVh_PlsEnterstandCap
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.sleeperCapacity.text.isEmpty()) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSSLEEPERCAP, this.getString(
                            R.string.altVh_PlssleeperCap
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.noOfCylinders.text.isEmpty()) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERNOCYLND, this.getString(
                            R.string.altVh_PlsEnternoCylnd
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.unladenWeight.text.isEmpty()) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERUNLADENWGHT, this.getString(
                            R.string.altVh_PlsEnterUnladenWght
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.ladenWeight.text.isEmpty()) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERLADENWGHT, this.getString(
                            R.string.altVh_PlsEnterLadenWght
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.horsePower.text.isEmpty()) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERHORSEPOWER, this.getString(
                            R.string.altVh_PlsEnterHorsePower
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.fuelSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERFUEL, this.getString(
                            R.string.altVh_PlsEnterFuel
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.color.text.isEmpty()) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERCOLOR, this.getString(
                            R.string.altVh_PlsEnterColor
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.wheelbase.text.isEmpty()) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERWHLBASE, this.getString(
                            R.string.altVh_PlsEnterWhlbase
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.cubicCapacity.text.isEmpty()) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERCUBICCAP, this.getString(
                            R.string.altVh_PlsEnterCubicCap
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.acFittedSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERACFITTED, this.getString(
                            R.string.altVh_PlsEnterAcFitted
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.audioFittedSpinner.selectedItemPosition == 0) {

                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERAUDIOFITTED, this.getString(
                            R.string.altVh_PlsEnterAudioFitted
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.videoFittedSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERVIDEOFITTED, this.getString(
                            R.string.altVh_PlsEnterVideoFitted
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.height.text.isEmpty()) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERHEIGTHMM, this.getString(
                            R.string.altVh_PlsEnterHeigthmm
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.length.text.isEmpty()) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERLENGTHMM, this.getString(
                            R.string.altVh_PlsEnterLengthmm
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.width.text.isEmpty()) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.ALTVH_PLSENTERWIDTHMM, this.getString(
                            R.string.altVh_PlsEnterWidthmm
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (!isDataChanged()) {
            Toast.makeText(
                this,
                "Please modify at least one field before submitting",
                Toast.LENGTH_LONG
            ).show()
            return@setOnClickListener
        } else {

            seating_capacity = binding.seatingCapacity.text.toString()
            standing_capacity = binding.standingCapacity.text.toString()
            sleeper_capacity = binding.sleeperCapacity.text.toString()
            no_of_cylinders = binding.noOfCylinders.text.toString()
            unladen_weight = binding.unladenWeight.text.toString()
            laden_weight = binding.ladenWeight.text.toString()
            horse_power = binding.horsePower.text.toString()
            //   fuel_spinner=binding.fuelSpinner.selectedItem.toString()
            color = binding.color.text.toString()
            wheelbase = binding.wheelbase.text.toString()
            cubic_capacity = binding.cubicCapacity.text.toString()
            //   ac_fitted_spinner= binding.acFittedSpinner.text.toString()
            ac_fitted_spinner =
                binding.acFittedSpinner.selectedItem.toString().get(0).toString()
            audio_fitted_spinner =
                binding.audioFittedSpinner.selectedItem.toString().get(0).toString()
            video_fitted_spinner =
                binding.videoFittedSpinner.selectedItem.toString().get(0).toString()
            height = binding.height.text.toString()
            length = binding.length.text.toString()
            width = binding.width.text.toString()
            body_type = binding.bodyType.text.toString()


            binding.fuelSpinner.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(
                        adapterView: AdapterView<*>?,
                        view: View,
                        i: Int,
                        l: Long
                    ) {
                        fuel_spinner = binding.fuelSpinner.selectedItem.toString()
                    }

                    override fun onNothingSelected(adapterView: AdapterView<*>?) {}
                }
            binding.acFittedSpinner.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(
                        adapterView: AdapterView<*>?,
                        view: View,
                        i: Int,
                        l: Long
                    ) {
                        //  fuelCode=binding.acFittedSpinner.selectedItem.toString()
                        ac_fitted_spinner =
                            binding.acFittedSpinner.selectedItem.toString().get(0).toString()
                    }

                    override fun onNothingSelected(adapterView: AdapterView<*>?) {}
                }
            binding.audioFittedSpinner.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(
                        adapterView: AdapterView<*>?,
                        view: View,
                        i: Int,
                        l: Long
                    ) {
                        audio_fitted_spinner =
                            binding.audioFittedSpinner.selectedItem.toString().get(0).toString()
                    }

                    override fun onNothingSelected(adapterView: AdapterView<*>?) {}
                }

            binding.videoFittedSpinner.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(
                        adapterView: AdapterView<*>?,
                        view: View,
                        i: Int,
                        l: Long
                    ) {
                        video_fitted_spinner =
                            binding.videoFittedSpinner.selectedItem.toString().get(0).toString()
                    }

                    override fun onNothingSelected(adapterView: AdapterView<*>?) {}
                }

            try {
                val saveToDraft = AOVSaveToDraftRequest(
                    ac_fitted_spinner.toString(),
                    "",
                    audio_fitted_spinner.toString(),
                    body_type,
                    rcdetails.rc_chasi_no.toString(),
                    color,
                    cubic_capacity.toDouble(),
                    rcdetails.rc_eng_no.toString(),
                    fitupto,
                    floorArea.toDouble(),
                    fuelCode.toDouble(),
                    gcw.toDouble(),
                    height.toDouble(),
                    horse_power.toDouble(),
                    laden_weight.toDouble(),
                    length.toDouble(),
                    no_of_cylinders.toDouble(),
                    off_code.toInt(),
                    opdt,
                    rcdetails.rc_regn_no.toString(),
                    seating_capacity.toDouble(),
                    sleeper_capacity.toDouble(),
                    standing_capacity.toDouble(),
                    rcdetails.state_cd.toString(),
                    unladen_weight.toDouble().toInt(),
                    vchCat,
                    vchClass.toInt(),
                    video_fitted_spinner,
                    wheelbase.toDouble(),
                    width.toDouble()
                )
                pDialog.show()
                aovSaveToDraftViewModel.aovSaveToDraft(saveToDraft)

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        }


        aovSaveToDraftViewModel.aovSavetoDraftSuccess.observe(this) {

            pDialog.dismiss()
            if (it.apiMessage?.statusCode == 200) {
                val intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.ALTERATION_CODE)
                intent.putExtra(VContant.ALTERATION_CODE, it.data)
                intent.putExtra(VContant.APP_NO, it.data?.applNo)
                intent.putExtra("state_code", rcdetails.state_cd)
                intent.putExtra("rc_number", rc_number)
                intent.putExtra(VContant.PURPOSE_CODE, VContant.ALTERATION_PURPOSE_CODE)
                intent.putExtra("off_code", off_code)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finish()
            } else {
                showErrorMsg(it.apiMessage?.developerMessage)
            }
        }

        aovSaveToDraftViewModel.aovSavetoDraftError.observe(this)
        {
            pDialog.dismiss()
        }
    }

    private fun isDataChanged(): Boolean {

        val newData = AOVOriginalData(
            bodyType = binding.bodyType.text.toString(),
            seatingCapacity = binding.seatingCapacity.text.toString(),
            standingCapacity = binding.standingCapacity.text.toString(),
            sleeperCapacity = binding.sleeperCapacity.text.toString(),
            noOfCylinders = binding.noOfCylinders.text.toString(),
            unladenWeight = binding.unladenWeight.text.toString(),
            ladenWeight = binding.ladenWeight.text.toString(),
            horsePower = binding.horsePower.text.toString(),
            fuel = binding.fuelSpinner.selectedItem.toString(),
            color = binding.color.text.toString(),
            wheelbase = binding.wheelbase.text.toString(),
            cubicCapacity = binding.cubicCapacity.text.toString(),
            acFitted = binding.acFittedSpinner.selectedItem.toString(),
            audioFitted = binding.audioFittedSpinner.selectedItem.toString(),
            videoFitted = binding.videoFittedSpinner.selectedItem.toString(),
            height = binding.height.text.toString(),
            length = binding.length.text.toString(),
            width = binding.width.text.toString()
        )

        return originalData != newData
    }


    private fun checkIfNull(toString: String): String {
        if (toString.equals("null") || toString.equals("nul")) {
            return ""
        } else {
            return toString
        }
    }

    private fun checkIfNullForAlte(toString: String): String {
        if (toString.equals("null") || toString.equals("nul") || DashUtils.is_Null(toString)) {
            return "0"
        } else {
            return toString
        }
    }

    private fun checkIfNullInt(toString: String): String {
        if (toString.equals("null") || toString.equals("nul")) {
            return "0"
        } else {
            return toString
        }
    }

    private fun selectYesNo(toString: String): Int {

        val yesNoCode: ArrayList<String> = ArrayList()
        yesNoCode.add(0, "Y")
        yesNoCode.add(1, "N")

        var selectedItem: Int = 0
        var i = 0

        for (item in yesNoCode) {
            i++
            if (item.equals(toString)) {
                selectedItem = i
            }
        }
        return selectedItem

    }

    private fun fetchFuelPosition(vmFuel: List<VmFuel>, fuel: Int?): Int {
        var selectedItem: Int = 0
        var i = 0

        for (item in vmFuel) {
            i++
            vCode.add(item.code)
            vDesc.add(item.descr)
            if (item.code.equals(fuel)) {
                selectedItem = i
                fuelCode = item.code.toString()

            }
        }
        return selectedItem

    }

    private fun showErrorMsg(it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView
        cancle.visibility = View.GONE
        ok_button.text = "Ok"

        ok_button.background = ContextCompat.getDrawable(this, R.drawable.shape_red)
        ok_button.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = it

        ok_button.setOnClickListener {
            d.dismiss()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


}
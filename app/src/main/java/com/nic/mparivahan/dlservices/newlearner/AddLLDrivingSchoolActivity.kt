package com.nic.mparivahan.dlservices.newlearner

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.ProgressDialog
import android.content.SharedPreferences
import android.graphics.Color
import android.os.Bundle
import android.text.format.DateFormat
import android.view.KeyEvent
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.NewDlScreen.Adapter.AddedDrivingSchoolDetailsAdapter
import com.nic.mparivahan.NewDlScreen.Modal.CheckCovs
import com.nic.mparivahan.NewDlScreen.Modal.DrivingSchoolDetRequestModal
import com.nic.mparivahan.NewDlScreen.Modal.LLDetailsResultModal
import com.nic.mparivahan.NewDlScreen.Modal.StateWiseDrivingSchoolList
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityDlDrivingSchoolBinding
import com.nic.mparivahan.dlservices.newlearner.Adapter.AddedLLDrivingSchoolDetailsAdapter
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.NewDlRepository
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.NewDlViewModal
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service.NewDLService
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service.NewDlFactory
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.DrivingSchoolMasterModal
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.LearnerLicenceClasDatasModal
import com.nic.mparivahan.dlservices.ui.newlearner.Repository.NewLLRepository
import com.nic.mparivahan.dlservices.ui.newlearner.Repository.NewLearnerLicenceViewModal
import com.nic.mparivahan.dlservices.ui.newlearner.Service.NewLLServices
import com.nic.mparivahan.dlservices.ui.newlearner.Service.NewLlServiceFactory
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.StringPickerDialog
import java.lang.reflect.Type
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList

class AddLLDrivingSchoolActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDlDrivingSchoolBinding
    lateinit var pDialog: ProgressDialog
    private lateinit var viewModal: NewLearnerLicenceViewModal
    private lateinit var service: NewLLServices
    private var checkedCovs: ArrayList<LearnerLicenceClasDatasModal> = ArrayList()
    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession: SarthiSession
    private var dSchoolList: ArrayList<DrivingSchoolMasterModal> = ArrayList()
    private var clickedTrainingDate: Int = 0
    private var addedDSchoolData: ArrayList<DrivingSchoolDetRequestModal> = ArrayList()
    private lateinit var addedDSchoolAdapter: AddedLLDrivingSchoolDetailsAdapter
    var cal = Calendar.getInstance()
    private var editedPos = -1
    private var fromEdit: Boolean = false
    private lateinit var pref: SharedPreferences
    private var stateCd = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDlDrivingSchoolBinding.inflate(layoutInflater)
        setContentView(binding.root)
        pref = getSharedPreferences(MultiServiceConstants.AddLLVehicleClass, MODE_PRIVATE)
        LanguageChange.addLLSchoolDetails(this, binding)
        initUI()
        getIntentData()

        getDrivingSchool()

        viewModal.drivingSchoolModal.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

                if (it.statusDesc.equals(MultiServiceConstants.Success, true)) {
                    dSchoolList = it.drivingSchoolMasterList!!
                }
            } catch (e: Exception) {
                if (pDialog.isShowing)
                    pDialog.dismiss()
            }
        }

        viewModal.errorM.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
        }
    }

    private fun getDrivingSchool() {
        try {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            pDialog.show()
            viewModal.getDrivingSchoolData(stateCd)
        } catch (e: Exception) {
            e.printStackTrace()
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
        }
    }

    private fun getIntentData() {
        if (intent.hasExtra(MultiServiceConstants.stateCd))
            stateCd = intent.getStringExtra(MultiServiceConstants.stateCd)!!

        if (intent.hasExtra(MultiServiceConstants.selectedVehicleClassId))
            checkedCovs = intent.getParcelableArrayListExtra(MultiServiceConstants.selectedVehicleClassId)!!

        val connectionsJSONString =
            pref.getString(MultiServiceConstants.addedDSchoolDetails, null)
        if (Utility.isNotNullEmpty(connectionsJSONString)) {
            val type: Type = object : TypeToken<List<DrivingSchoolDetRequestModal?>?>() {}.type
            addedDSchoolData = Gson().fromJson(connectionsJSONString, type)
        }

        if (addedDSchoolData.size > 0) {
            setUpAddedDDetailsAdapter(addedDSchoolData)
        }

        if (checkedCovs.size > 0) {
            for (i in checkedCovs.indices) {
                for (j in addedDSchoolData.indices) {
                    if (checkedCovs[i].covCode == addedDSchoolData[j].covcd) {
                        checkedCovs.removeAt(i)
                    }
                }
                break
            }

        }
    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        binding.trainedToEt.isFocusable = false
        binding.trainedFromEt.isFocusable = false
        binding.certificateDateEt.isFocusable = false
        binding.enrollmentDateEt.isFocusable = false
        sarthiSession = SarthiSession(this@AddLLDrivingSchoolActivity)
        langSession = LanguageKeySession(this@AddLLDrivingSchoolActivity)
        pDialog = ProgressDialog(this@AddLLDrivingSchoolActivity)
        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )

        pDialog.setCancelable(true)
        pDialog.setCanceledOnTouchOutside(true)
        binding.mHeader.serviceLabel.text = sarthiSession.getName()
        service = NewLLServices.getInstance(this@AddLLDrivingSchoolActivity)

        viewModal = ViewModelProvider(
            this,
            NewLlServiceFactory(NewLLRepository(service))
        )[NewLearnerLicenceViewModal::class.java]

        binding.trainingVehicleSpinner.setOnClickListener {
            if (checkedCovs.size > 0) {
                val selectedCovName: ArrayList<String> = ArrayList()
                checkedCovs.forEach { selectedCovName.add(it.covName) }

                val stringPickerDialog = StringPickerDialog.newInstance(
                    langSession.getPrefsData(
                        LanguageConstants.select_class_vehicle,
                        getString(R.string.select_class_of_vehcile)
                    ),
                    selectedCovName
                )
                stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.DSchoolPicker)
                stringPickerDialog.setOnSelectedListener(object :
                    StringPickerDialog.OnSelectedListener {
                    override fun onSelect(`val`: String?, which: Int) {
                        val code = checkedCovs[which].covCode
                        binding.trainingVehicleSpinner.setText(`val`)
                        binding.trainingVehicleSpinner.contentDescription = code

                        if (binding.trainingVehicleSpinner.text.toString().equals(MultiServiceConstants.Select, true)) {
                            binding.secondHolderLl.visibility = View.GONE
                            binding.stateWiseDrivingSchoolRl.visibility = View.GONE
                        } else {
                            binding.secondHolderLl.visibility = View.VISIBLE
                            binding.stateWiseDrivingSchoolRl.visibility = View.VISIBLE
                        }
                        fromEdit = false
                    }
                })
            }

        }

        binding.stateWiseDrivingSchoolRl.setOnClickListener {
            if (binding.stateWiseDrivingSchoolCb.isChecked) {
                binding.stateWiseDrivingSchoolCb.isChecked = false
                binding.enrollmentDetailsLl.visibility = View.GONE
                binding.drivingSchoolRl.visibility = View.GONE
                binding.doubleBtnHolder.visibility = View.GONE
                binding.saveSingleBtn.visibility = View.GONE
            } else {
                binding.stateWiseDrivingSchoolCb.isChecked = true
                binding.enrollmentDetailsLl.visibility = View.VISIBLE
                binding.drivingSchoolRl.visibility = View.VISIBLE
                checkButtonEligible()
            }
        }
        binding.stateWiseDrivingSchoolCb.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                binding.enrollmentDetailsLl.visibility = View.VISIBLE
                binding.drivingSchoolRl.visibility = View.VISIBLE
                checkButtonEligible()
            } else {
                binding.enrollmentDetailsLl.visibility = View.GONE
                binding.drivingSchoolRl.visibility = View.GONE
                binding.doubleBtnHolder.visibility = View.GONE
                binding.saveSingleBtn.visibility = View.GONE
            }
        }

        binding.drivingSchoolSpinner.setOnClickListener {
            if (dSchoolList.size > 0) {
                val dSchoolNameList: ArrayList<String> = ArrayList()
                dSchoolList.forEach { dSchoolNameList.add(it.drivingSchoolName) }

                val stringPickerDialog = StringPickerDialog.newInstance(
                    langSession.getPrefsData(
                        LanguageConstants.select_d_school,
                        getString(R.string.select_d_school)
                    ),
                    dSchoolNameList
                )
                stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.DSchoolPicker)
                stringPickerDialog.setOnSelectedListener(object :
                    StringPickerDialog.OnSelectedListener {
                    override fun onSelect(`val`: String?, which: Int) {
                        val code = dSchoolList[which].drivingSchoolCode
                        binding.drivingSchoolSpinner.setText(`val`)
                        binding.drivingSchoolSpinner.contentDescription = code
                    }

                })
            }
        }

        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->


                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format(MultiServiceConstants.dd, cal.time) as String
                val month = DateFormat.format(MultiServiceConstants.MM, cal.time) as String
                val yearValue = DateFormat.format(MultiServiceConstants.yyyy, cal.time) as String

                when (clickedTrainingDate) {
                    0 -> binding.enrollmentDateEt.setText("$day-$month-$yearValue")
                    1 -> binding.certificateDateEt.setText("$day-$month-$yearValue")
                    2 -> binding.trainedFromEt.setText("$day-$month-$yearValue")
                    3 -> binding.trainedToEt.setText("$day-$month-$yearValue")
                }
            }

        binding.trainedToEt.setOnClickListener {
            clickedTrainingDate = 3
            callDateInit(dateSetListener)
        }
        binding.trainedFromEt.setOnClickListener {
            clickedTrainingDate = 2
            callDateInit(dateSetListener)
        }
        binding.certificateDateEt.setOnClickListener {
            clickedTrainingDate = 1
            callDateInit(dateSetListener)
        }
        binding.enrollmentDateEt.setOnClickListener {
            clickedTrainingDate = 0
            callDateInit(dateSetListener)
        }

        binding.saveSingleBtn.setOnClickListener {
            if (binding.drivingSchoolSpinner.text.toString().isEmpty()) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.select_d_school,
                        getString(R.string.select_d_school)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.enrollmentNoEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.enter_enrollement_no,
                        getString(R.string.enter_enrollment_no)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.enrollmentDateEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.enter_enrollement_date,
                        getString(R.string.enter_enrollment_date)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.certificateNoEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.enter_certificate_number,
                        getString(R.string.enter_certificate_number)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.certificateDateEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.enter_certificate_date,
                        getString(R.string.enter_certificate_date)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.trainedFromEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.enter_trained_from,
                        getString(R.string.enter_trained_from)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.trainedToEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.enter_trained_to,
                        getString(R.string.enter_trained_to)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (compareDatesBefore(
                    binding.certificateDateEt.text.toString(),
                    binding.enrollmentDateEt.text.toString()
                )
            ) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.enrollment_date_error,
                        getString(R.string.certificate_date_error)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (compareDatesBefore(
                    binding.trainedToEt.text.toString(),
                    binding.trainedFromEt.text.toString()
                )
            ) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.training_from_date_error,
                        getString(R.string.training_date_error)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val requestData = DrivingSchoolDetRequestModal(
                    binding.enrollmentDateEt.text.toString(),
                    binding.trainingVehicleSpinner.contentDescription.toString(),
                    binding.trainedToEt.text.toString(),
                    binding.certificateDateEt.text.toString(),
                    binding.certificateNoEt.text.toString(),
                    binding.enrollmentNoEt.text.toString(),
                    binding.drivingSchoolSpinner.contentDescription.toString(),
                    binding.trainedFromEt.text.toString(),
                    binding.trainingVehicleSpinner.text.toString(),
                    binding.drivingSchoolSpinner.text.toString()
                )
                if (binding.saveSingleBtn.text == langSession.getPrefsData(
                        LanguageConstants.BTN_UPDATE,
                        getString(R.string.update)
                    )
                ) {
                    binding.trainingVehicleSpinner.isClickable = true
                    addedDSchoolData[editedPos] = requestData
                    binding.saveSingleBtn.text = langSession.getPrefsData(
                        LanguageConstants.LABEL_SAVE,
                        getString(R.string.save)
                    )
                } else {
                    addedDSchoolData.add(requestData)
                }
                setUpAddedDDetailsAdapter(addedDSchoolData)
                binding.enrollmentDateEt.setText("")
                binding.trainedToEt.setText("")
                binding.trainedFromEt.setText("")
                binding.certificateNoEt.setText("")
                binding.certificateDateEt.setText("")
                binding.enrollmentNoEt.setText("")
                binding.trainingVehicleSpinner.setText("")
                binding.drivingSchoolSpinner.setText("")
                binding.stateWiseDrivingSchoolRl.visibility = View.GONE
                binding.stateWiseDrivingSchoolCb.isChecked = false

                if (binding.saveSingleBtn.text == langSession.getPrefsData(
                        LanguageConstants.LABEL_SAVE,
                        getString(R.string.save)
                    )
                ) {
                    for (i in checkedCovs.indices) {
                        if (checkedCovs[i].covCode == binding.trainingVehicleSpinner.contentDescription.toString()) {
                            checkedCovs.removeAt(i)
                            break
                        }
                    }
                }
            }
        }

        binding.saveBtn.setOnClickListener {
            if (binding.drivingSchoolSpinner.text.toString().isEmpty()) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.select_d_school,
                        getString(R.string.select_d_school)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.enrollmentNoEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.enter_enrollement_no,
                        getString(R.string.enter_enrollment_no)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.enrollmentDateEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.enter_enrollement_date,
                        getString(R.string.enter_enrollment_date)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.certificateNoEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.enter_certificate_number,
                        getString(R.string.enter_certificate_number)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.certificateDateEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.enter_certificate_date,
                        getString(R.string.enter_certificate_date)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.trainedFromEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.enter_trained_from,
                        getString(R.string.enter_trained_from)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.trainedToEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.enter_trained_to,
                        getString(R.string.enter_trained_to)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (compareDatesBefore(
                    binding.certificateDateEt.text.toString(),
                    binding.enrollmentDateEt.text.toString()
                )
            ) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.enrollment_date_error,
                        getString(R.string.certificate_date_error)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (compareDatesBefore(
                    binding.trainedToEt.text.toString(),
                    binding.trainedFromEt.text.toString()
                )
            ) {
                Toast.makeText(
                    this@AddLLDrivingSchoolActivity,
                    langSession.getPrefsData(
                        LanguageConstants.training_from_date_error,
                        getString(R.string.training_date_error)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val requestData = DrivingSchoolDetRequestModal(
                    binding.enrollmentDateEt.text.toString(),
                    binding.trainingVehicleSpinner.contentDescription.toString(),
                    binding.trainedToEt.text.toString(),
                    binding.certificateDateEt.text.toString(),
                    binding.certificateNoEt.text.toString(),
                    binding.enrollmentNoEt.text.toString(),
                    binding.drivingSchoolSpinner.contentDescription.toString(),
                    binding.trainedFromEt.text.toString(),
                    binding.trainingVehicleSpinner.text.toString(),
                    binding.drivingSchoolSpinner.text.toString()
                )
                addedDSchoolData.add(requestData)
                setUpAddedDDetailsAdapter(addedDSchoolData)
                binding.enrollmentDateEt.setText("")
                binding.trainedToEt.setText("")
                binding.trainedFromEt.setText("")
                binding.certificateNoEt.setText("")
                binding.certificateDateEt.setText("")
                binding.enrollmentNoEt.setText("")
                binding.trainingVehicleSpinner.setText("")
                binding.drivingSchoolSpinner.setText("")
                binding.stateWiseDrivingSchoolRl.visibility = View.GONE
                binding.stateWiseDrivingSchoolCb.isChecked = false

                for (i in checkedCovs.indices) {
                    if (checkedCovs[i].covCode == binding.trainingVehicleSpinner.contentDescription.toString()) {
                        checkedCovs.removeAt(i)
                        break
                    }
                }
            }
        }

        binding.backBtn.setOnClickListener {
            onBackPressedSave()
        }

        binding.mHeader.backIcon.setOnClickListener {
            onBackPressedSave()
        }
    }

    private fun checkButtonEligible() {
        if (!fromEdit) {
            if (checkedCovs.size > 1) {
                binding.doubleBtnHolder.visibility = View.VISIBLE
                binding.saveSingleBtn.visibility = View.GONE
            } else if (checkedCovs.size == 1) {
                binding.doubleBtnHolder.visibility = View.GONE
                binding.saveSingleBtn.visibility = View.VISIBLE
            } else {
                binding.secondHolderLl.visibility = View.GONE
            }
        } else {
            binding.saveSingleBtn.visibility = View.VISIBLE
        }
    }

    private fun setUpAddedDDetailsAdapter(addedDSchoolData: java.util.ArrayList<DrivingSchoolDetRequestModal>) {
        if (addedDSchoolData.size > 0) {
            addedDSchoolAdapter =
                AddedLLDrivingSchoolDetailsAdapter(this@AddLLDrivingSchoolActivity, addedDSchoolData, langSession)
            binding.addedLearningDataRv.layoutManager =
                LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
            binding.addedLearningDataRv.adapter = addedDSchoolAdapter
        }
    }

    private fun callDateInit(
        dateSetListener: DatePickerDialog.OnDateSetListener
    ) {
        val datePickerDialog = DatePickerDialog(
            this,
            dateSetListener,
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH),
            cal.get(Calendar.DAY_OF_MONTH)
        )

        datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
        datePickerDialog.show()
        datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
        datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)
    }

    fun compareDatesBefore(firstDate: String, secondDate: String): Boolean {
        return try {
            @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
            val date1 = sdf.parse(firstDate)
            val date2 = sdf.parse(secondDate)
            date1!!.before(date2)
        } catch (ex: ParseException) {
            ex.printStackTrace()
            false
        } catch (ex: java.lang.Exception) {
            ex.printStackTrace()
            false
        }
    }

    @SuppressLint("SetTextI18n")
    fun editAddedData(position: Int) {
        editedPos = position
        fromEdit = true
        if (addedDSchoolData.size > 0) {
            binding.secondHolderLl.visibility = View.VISIBLE
            binding.trainingVehicleSpinner.isClickable = false

            binding.enrollmentNoEt.setText(addedDSchoolData[position].enrollNo)
            binding.enrollmentDateEt.setText(addedDSchoolData[position].enrollDate)
            binding.certificateNoEt.setText(addedDSchoolData[position].certNo)
            binding.certificateDateEt.setText(addedDSchoolData[position].certDate)
            binding.trainedFromEt.setText(addedDSchoolData[position].trainFrom)
            binding.trainedToEt.setText(addedDSchoolData[position].trainTo)
            binding.trainingVehicleSpinner.setText(addedDSchoolData[position].vehicleClassName)
            binding.drivingSchoolSpinner.setText(addedDSchoolData[position].drivingSchoolName)
            binding.drivingSchoolSpinner.contentDescription = addedDSchoolData[position].dschoolCode
            binding.trainingVehicleSpinner.contentDescription = addedDSchoolData[position].covcd
            binding.saveBtn.visibility = View.GONE
            binding.saveSingleBtn.visibility = View.VISIBLE
            binding.saveSingleBtn.text =
                langSession.getPrefsData(LanguageConstants.BTN_UPDATE, getString(R.string.update))
            binding.stateWiseDrivingSchoolRl.visibility = View.VISIBLE
            binding.stateWiseDrivingSchoolCb.isChecked = true
        }
    }

    private fun onBackPressedSave() {
        val editor = pref.edit()
        val gson = Gson()
        val addedArray = gson.toJson(addedDSchoolData)
        editor.putString(MultiServiceConstants.addedDSchoolDetails, addedArray)
        editor.apply()
        onBackPressed()
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            onBackPressedSave()
            return true
        }
        return super.onKeyDown(keyCode, event)
    }


    override fun onKeyUp(keyCode: Int, event: KeyEvent?): Boolean {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            onBackPressedSave()
            return true
        }
        return super.onKeyDown(keyCode, event)
    }
}
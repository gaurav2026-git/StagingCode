package com.nic.mparivahan.AbtCntctTerms

import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import android.text.Editable
import android.text.InputFilter
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityComplaintBinding
import com.nic.mparivahan.AbtCntctTerms.ComplaintActivity
import com.nic.mparivahan.Conts.LanguageChange.Companion.complain
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Session.LanguageKeySession


private var subject = "Complaint"
private var complaintType = "search"
private const val CODE_IMAGE_GALLERY = 1
var status = 0
private var fileName: String = ""
private lateinit var binding: ActivityComplaintBinding
private var doneCharacters = 0
private var imageUri: Uri? = null
private lateinit var sessionManager: UserSessionManager
private lateinit var session: LanguageKeySession


class ComplaintActivity : AppCompatActivity()
{
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        binding = ActivityComplaintBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSpinners()
        session = LanguageKeySession(this@ComplaintActivity)
        complain(this@ComplaintActivity, binding)

        sessionManager = UserSessionManager(this)
        binding.btnRaiseComplaint.setOnClickListener {
            if (checkSpinner()) {
                if (checkFields())
                {
                    sendEmail()
                }
            }

        }

        binding.btnAttach.setOnClickListener {
            startActivityForResult(
                    Intent().setAction(Intent.ACTION_GET_CONTENT).setType("image/*"),
                    CODE_IMAGE_GALLERY
            )
        }

        binding.mvvHeader.mvvmBack.setOnClickListener {
            finish()
        }

        binding.etRemarks.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                doneCharacters = s.toString().length


                when {
                    doneCharacters in 221..270 -> {
                        binding.tvDescriptionLetterCounter.setTextColor(Color.parseColor("#ff931f"))
                    }
                    doneCharacters > 270 -> {
                        binding.tvDescriptionLetterCounter.setTextColor(Color.parseColor("#ff0000"))
                    }
                    doneCharacters < 30 -> {
                        binding.tvDescriptionLetterCounter.setTextColor(Color.parseColor("#ff0000"))
                    }
                    doneCharacters <= 220 -> {
                        binding.tvDescriptionLetterCounter.setTextColor(Color.parseColor("#16cc4d"))
                    }
                }

                binding.tvDescriptionLetterCounter.text = "$doneCharacters/300"
            }

            override fun afterTextChanged(s: Editable?) {
            }

        })


    }

    private fun setSpinners() {

        val subtypeAdapter: ArrayAdapter<String> = ArrayAdapter<String>(
                this@ComplaintActivity,
                R.layout.custom_spinner_complaints,
                resources.getStringArray(R.array.complaints_type)
        )
        binding.spinnerComplaintType.adapter = subtypeAdapter
        binding.spinnerComplaintType.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener,
                        AdapterView.OnItemClickListener {
                    override fun onItemSelected(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
                        (p0?.getChildAt(0) as TextView).setTextColor(Color.WHITE)
                        binding.etVehicleNumber.text = null
                        binding.etRemarks.text = null
                        binding.etApplicationNumber.text = null
                        when (p2) {
                            1 -> {
                                complaintType = "search"
                                binding.spinnerSubComplaint.visibility = View.VISIBLE
                                val subtypeAdapter: ArrayAdapter<String> = ArrayAdapter<String>(
                                        this@ComplaintActivity,
                                        R.layout.custom_spinner_complaints,
                                        resources.getStringArray(R.array.search_complaint)
                                )
                                binding.spinnerSubComplaint.adapter = subtypeAdapter
                            }
                            2 -> {
                                complaintType = "virtual"
                                binding.spinnerSubComplaint.visibility = View.VISIBLE
                                val subtypeAdapter: ArrayAdapter<String> = ArrayAdapter<String>(
                                        this@ComplaintActivity,
                                        R.layout.custom_spinner_complaints,
                                        resources.getStringArray(R.array.virtual_complaint)
                                )
                                binding.spinnerSubComplaint.adapter = subtypeAdapter
                            }

                            3 -> {
                                complaintType = "transport"
                                binding.spinnerSubComplaint.visibility = View.VISIBLE
                                val subtypeAdapter: ArrayAdapter<String> = ArrayAdapter<String>(
                                        this@ComplaintActivity,
                                        R.layout.custom_spinner_complaints,
                                        resources.getStringArray(R.array.transport_service_complaint)
                                )
                                binding.spinnerSubComplaint.adapter = subtypeAdapter
                            }

                            else -> {
                                complaintType = "Select"
                                binding.spinnerSubComplaint.visibility = View.VISIBLE
                                val subtypeAdapter: ArrayAdapter<String> = ArrayAdapter<String>(
                                        this@ComplaintActivity,
                                        R.layout.custom_spinner_complaints,
                                        resources.getStringArray(R.array.select)
                                )
                                binding.spinnerSubComplaint.adapter = subtypeAdapter

                            }
                        }
                    }

                    override fun onNothingSelected(p0: AdapterView<*>?) {

                    }

                    override fun onItemClick(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {

                    }

                }

        binding.spinnerSubSubComplaint.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener,
                        AdapterView.OnItemClickListener {
                    override fun onItemSelected(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
                        (p0?.getChildAt(0) as TextView).setTextColor(Color.WHITE)

                        binding.etVehicleNumber.text = null
                        binding.etRemarks.text = null
                        binding.etApplicationNumber.text = null

                    }

                    override fun onNothingSelected(p0: AdapterView<*>?) {
                    }

                    override fun onItemClick(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
                    }
                }

        binding.spinnerSubComplaint.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener, AdapterView.OnItemClickListener {
                    override fun onItemSelected(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
                        (p0?.getChildAt(0) as TextView).setTextColor(Color.WHITE)
                        binding.etVehicleNumber.text = null
                        binding.etRemarks.text = null
                        binding.etApplicationNumber.text = null

                        if (complaintType.equals("transport", true)) {
                            binding.applicationNumberLayout.visibility = View.VISIBLE
                            binding.vehicleNumberLayout.visibility = View.VISIBLE
                            binding.btnRaiseComplaint.visibility = View.VISIBLE
                            binding.spinnerSubSubComplaint.visibility = View.VISIBLE

                            when (p2) {
                                0 -> {
                                    binding.etVehicleNumber.filters = arrayOf<InputFilter>(
                                            InputFilter.LengthFilter(
                                                    10
                                            )
                                    )
                                    binding.vehicleNumberLayout.hint = session.getPrefsData(
                                        LanguageConstants.ENTER_VEHICLE_NO, "Enter Vehicle No.")


                                    binding.spinnerSubSubComplaint.visibility = View.VISIBLE
                                    val subtypeAdapter: ArrayAdapter<String> = ArrayAdapter<String>(
                                        this@ComplaintActivity,
                                        R.layout.custom_spinner_complaints,
                                        resources.getStringArray(R.array.vehicle_related)
                                    )

                                    binding.applicationNumberLayout.hint =
                                        session.getPrefsData(
                                            LanguageConstants.lbl_vahan_enter_application_number,"Enter Application No.")

                                    binding.spinnerSubSubComplaint.adapter = subtypeAdapter
                                }
                                1 -> {
                                    status = 1
                                    binding.etVehicleNumber.filters = arrayOf<InputFilter>(
                                            InputFilter.LengthFilter(
                                                    10
                                            )
                                    )
                                    binding.vehicleNumberLayout.hint = session.getPrefsData(
                                        LanguageConstants.ENTER_VEHICLE_NO, "Enter Vehicle No.")

                                    binding.spinnerSubSubComplaint.visibility = View.VISIBLE
                                    binding.spinnerSubSubComplaint.visibility = View.VISIBLE
                                    val subtypeAdapter: ArrayAdapter<String> = ArrayAdapter<String>(
                                            this@ComplaintActivity,
                                            R.layout.custom_spinner_complaints,
                                            resources.getStringArray(R.array.vehicle_related)
                                    )

                                    binding.applicationNumberLayout.hint =
                                        session.getPrefsData(
                                            LanguageConstants.lbl_vahan_enter_application_number,"Enter Application No.")


                                    binding.spinnerSubSubComplaint.adapter = subtypeAdapter
                                }
                                2 -> {
                                    binding.etVehicleNumber.filters = arrayOf<InputFilter>(
                                            InputFilter.LengthFilter(
                                                    18
                                            )
                                    )
                                    binding.vehicleNumberLayout.hint =
                                        session.getPrefsData(
                                            LanguageConstants.label_challan_enter_dl_no,"Enter Driving Licence No.")

                                    status = 2
                                    binding.applicationNumberLayout.hint =
                                        session.getPrefsData(
                                            LanguageConstants.lbl_vahan_enter_application_number,"Enter Application No.")

                                    binding.spinnerSubSubComplaint.visibility = View.VISIBLE
                                    val subtypeAdapter: ArrayAdapter<String> = ArrayAdapter<String>(
                                            this@ComplaintActivity,
                                            R.layout.custom_spinner_complaints,
                                            resources.getStringArray(R.array.driving_licences)
                                    )


                                    binding.spinnerSubSubComplaint.adapter = subtypeAdapter
                                }
                                else -> {
                                    binding.etVehicleNumber.filters = arrayOf<InputFilter>(
                                            InputFilter.LengthFilter(
                                                    18
                                            )
                                    )
                                    binding.vehicleNumberLayout.hint =
                                        session.getPrefsData(
                                            LanguageConstants.veh_or_dl,"Enter Vehicle No. or Driving Licence No.")


                                    status = 2
                                    binding.applicationNumberLayout.hint = session.getPrefsData(
                                        LanguageConstants.enter_challan_number,"Enter Challan No.")
                                    binding.spinnerSubSubComplaint.visibility = View.VISIBLE
                                    val subtypeAdapter: ArrayAdapter<String> = ArrayAdapter<String>(
                                            this@ComplaintActivity,
                                            R.layout.custom_spinner_complaints,
                                            resources.getStringArray(R.array.challan_related)
                                    )
                                    binding.spinnerSubSubComplaint.adapter = subtypeAdapter


                                }
                            }
                        } else {
                            binding.vehicleNumberLayout.visibility = View.VISIBLE
                            binding.btnRaiseComplaint.visibility = View.VISIBLE
                            binding.applicationNumberLayout.visibility = View.GONE
                            binding.spinnerSubSubComplaint.visibility = View.GONE
                            if (complaintType.equals("Search", true)) {
                                when (p2) {
                                    2 -> {
                                        binding.etVehicleNumber.filters = arrayOf<InputFilter>(
                                                InputFilter.LengthFilter(
                                                        18
                                                )
                                        )
                                        status = 1
                                        binding.vehicleNumberLayout.hint =
                                            session.getPrefsData(
                                                LanguageConstants.label_challan_enter_dl_no,"Enter Driving Licence No.")

                                    }
                                    else -> {
                                        status = 0
                                        binding.etVehicleNumber.filters = arrayOf<InputFilter>(
                                                InputFilter.LengthFilter(
                                                        10
                                                )
                                        )
                                        binding.vehicleNumberLayout.hint = session.getPrefsData(
                                            LanguageConstants.ENTER_VEHICLE_NO, "Enter Vehicle No.")

                                    }
                                }
                            } else {
                                when (p2) {
                                    2 -> {
                                        binding.etVehicleNumber.filters = arrayOf<InputFilter>(
                                                InputFilter.LengthFilter(
                                                        18
                                                )
                                        )
                                        status = 1
                                        binding.vehicleNumberLayout.hint =
                                            session.getPrefsData(
                                                LanguageConstants.label_challan_enter_dl_no,"Enter Driving Licence No.")

                                    }
                                    else -> {
                                        binding.etVehicleNumber.filters = arrayOf<InputFilter>(
                                                InputFilter.LengthFilter(
                                                        10
                                                )
                                        )
                                        status = 0
                                        binding.vehicleNumberLayout.hint = session.getPrefsData(
                                            LanguageConstants.ENTER_VEHICLE_NO, "Enter Vehicle No.")

                                    }
                                }
                            }


                        }
                    }

                    override fun onNothingSelected(p0: AdapterView<*>?) {

                    }

                    override fun onItemClick(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {

                    }

                }

    }

    private fun makeSubject(): String {
        subject = when {
            complaintType.equals("search", true) -> {
                "NextGen- ${getString(R.string.app_version2)} | ${binding.spinnerComplaintType.selectedItem} | ${binding.spinnerSubComplaint.selectedItem} | ${binding.etVehicleNumber.text}"
            }
            complaintType.equals("virtual", true) -> {
                "NextGen-${getString(R.string.app_version2)} | ${binding.spinnerSubComplaint.selectedItem} | ${binding.etVehicleNumber.text}"
            }
            else -> {
                if (binding.etApplicationNumber.text.isNullOrEmpty()) {
                    "NextGen-${getString(R.string.app_version2)} | ${binding.spinnerSubSubComplaint.selectedItem} | ${binding.etVehicleNumber.text} "

                } else {
                    "NextGen-${getString(R.string.app_version2)} | ${binding.spinnerSubSubComplaint.selectedItem} | ${binding.etVehicleNumber.text} | ${binding.etApplicationNumber.text}"

                }
            }
        }
        return subject
    }

    private fun checkSpinner(): Boolean {
        if (binding.spinnerComplaintType.selectedItemPosition == 0)
        {
            Toast.makeText(this, session.getPrefsData(LanguageConstants.select_comp_type,
                "Please select the complaint type."), Toast.LENGTH_SHORT).show()
            return false
        }
        else if (binding.spinnerSubComplaint.selectedItemPosition == 0)
        {
            Toast.makeText(this, session.getPrefsData(LanguageConstants.select_sub_comp_type,
                "Please select the sub complaint type."), Toast.LENGTH_SHORT).show()
            return false
        }
        else if (binding.spinnerSubSubComplaint.isVisible && binding.spinnerSubSubComplaint.selectedItemPosition==0)
        {
            Toast.makeText(this, session.getPrefsData(LanguageConstants.select_service,
                "Please select the service."), Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun getFileName(uri: Uri): String? {
        var result: String? = null
        if (uri.scheme == "content") {
            val cursor = contentResolver.query(uri, null, null, null, null)
            try {
                if (cursor != null && cursor.moveToFirst()) {
                    result = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME))
                }
            } finally {
                cursor!!.close()
            }
        }
        if (result == null) {
            result = uri.path
            val cut = result!!.lastIndexOf('/')
            if (cut != -1) {
                result = result.substring(cut + 1)
            }
        }
        return result
    }


    private fun sendEmail() {

        var subject = makeSubject()

        val intent = Intent(Intent.ACTION_SEND)
        intent.data = Uri.parse("mailto:") // only email apps should handle this
        if (imageUri != null) {
            intent.putExtra(Intent.EXTRA_STREAM, imageUri)
        }
        intent.putExtra(Intent.EXTRA_EMAIL, arrayOf("helpdesk-mparivahan@gov.in"))
        intent.putExtra(Intent.EXTRA_SUBJECT, subject)
        intent.putExtra(
                Intent.EXTRA_TEXT,
                "Dear Team,\n \n \n \n${binding.etRemarks.text.toString()} \n \n \n \n Thanks and regards \n" +
                        "${sessionManager.getName()} \n${sessionManager.getMobileNo()}"
        )
        intent.type = "message/rfc822"
        startActivity(Intent.createChooser(intent, ""))

    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
     //   Log.e("imageGallery Uri--", "$requestCode   $resultCode")

        if (requestCode == CODE_IMAGE_GALLERY && resultCode == RESULT_OK)
        {
            imageUri = data!!.data!!
            fileName = getFileName(imageUri!!)!!
            Log.e("imageGallery Uri", "$imageUri   $fileName")
            binding.tvFileName.text = fileName
            Toast.makeText(this, "File uploaded successfully.", Toast.LENGTH_SHORT).show()
        }

    }

    private fun checkFields(): Boolean {


        var status = false




        if (binding.vehicleNumberLayout.hint!!.equals(session.getPrefsData(
                LanguageConstants.ENTER_VEHICLE_NO, "Enter Vehicle No."))) {
            if (checkVehicleNumber(binding.etVehicleNumber.text.toString())) {
                status = true
            } else {
                status = false
                binding.etVehicleNumber.error = "Please enter a valid Vehicle No."
                Toast.makeText(
                        this, session.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_RC_VALIDATION,
                        "Please enter Vehicle No. minimum 4 & maximum 10 characters with no special character"),
                        Toast.LENGTH_SHORT
                ).show()


            }
        } else if (binding.vehicleNumberLayout.hint!!.equals(session.getPrefsData(
                LanguageConstants.label_challan_enter_dl_no,"Enter Driving Licence No."))) {
            if (isRCCheck(binding.etVehicleNumber.text.toString())) {
                status = true
            } else {
                binding.etVehicleNumber.error = session.getPrefsData(
                    LanguageConstants.label_challan_enter_dl_no,"Enter Driving Licence No.")

                status = false

                Toast.makeText(
                        this,
                    session.getPrefsData(LanguageConstants.DL_VALID_MSG,
                        "Please enter minimum 10 & maximum 18 characters.Only hyphen(-), forward slash(/) & space is allowed"),
                        Toast.LENGTH_SHORT
                ).show()

            }

        } else {
            if (isRCCheck(binding.etVehicleNumber.text.toString()) || checkVehicleNumber(binding.etVehicleNumber.text.toString())) {
                status = true
            } else {
                status = false
                binding.etVehicleNumber.error =   session.getPrefsData(
                    LanguageConstants.veh_or_dl,"Enter Vehicle No. or Driving Licence No.")

                Toast.makeText(
                        this,
                    session.getPrefsData(
                        LanguageConstants.veh_or_dl,"Enter Vehicle No. or Driving Licence No."),

                        Toast.LENGTH_SHORT
                ).show()
            }

        }

        if (binding.etRemarks.text.isNullOrEmpty()) {
            binding.etRemarks.error = session.getPrefsData(LanguageConstants.give_details,
                "Please give a description of your complaint")
            status = false

        } else {
            if (binding.etRemarks.text!!.length < 30) {

                binding.etRemarks.error = session.getPrefsData(LanguageConstants.min_30_words,
                    "Please write minimum 30 characters.")

                status = false

            }
        }

        return status
    }

    private fun checkVehicleNumber(value: CharSequence): Boolean {
        if (value.isEmpty() || value.length < 4) {

        } else if (!value.matches("[a-zA-Z0-9]*".toRegex())) {
            // etSearchRC.requestFocus()

        } else if (value.length >= 4) {
            if (!value.matches("^[0-9]*$".toRegex()) && !value.matches("[a-zA-Z]+".toRegex())) {
                return true
            } else {

            }
        }
        return false
    }


    private fun isValidEmail(target: CharSequence?): Boolean {
        return UtilityUserAccout.isValidString(target.toString())
    }

    private fun allowOnlyoneHypen(str: String): Boolean {
        var nDashes = 0
        for (i in 0 until str.length) {
            if (str.get(i) == '-') nDashes++
        }
        return nDashes <= 4
    }


    fun getOccuringChar(str: String): Boolean {
        val count = IntArray(256)
        val len = str.length
        for (i in 0 until len) count[str[i].toInt()]++
        val ch = CharArray(str.length)
        for (i in 0 until len) {
            ch[i] = str[i]
            var find = 0
            for (j in 0..i) {

                if (str[i] == ch[j]) find++
            }
            if (find > 12) {
                Toast.makeText(
                    this,
                    session.getPrefsData(LanguageConstants.DL_VALID_MSG,
                        "Please enter minimum 10 & maximum 18 characters.Only hyphen(-), forward slash(/) & space is allowed"),
                    Toast.LENGTH_SHORT
                ).show()

                return true
            }
        }
        return false
    }

    private fun isRCCheck(target: CharSequence): Boolean {
//        val patter = Regex("^[A-Z]{2}[ -][0-9]{1,2}(?: [A-Z])?(?: [A-Z]*)? [0-9]{4}\$")
//        return patter.containsMatchIn(target.toString())

        var status = false
        var value = target
        if (value.length < 10) {
        } else if (value.toString().length >= 10) {
            if (allowOnlyoneHypen(value.trim { it <= ' ' } as String)) {

                if (!getOccuringChar(
                                value.trim { it <= ' ' } as String)
                ) {
                    if (value.substring(2, 3).contains("-") || value.substring(2, 3)
                                    .contains(" ")
                    ) {
                        val d_number1 = value.replaceFirst("-".toRegex(), "")
                        value = d_number1.replaceFirst(" ".toRegex(), "")
                    } else {
                        value = value
                        return true

                    }


                }
            }
        }
        return false

    }


}
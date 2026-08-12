package com.nic.mparivahan.bullChallan

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.bulkChallan.FeeVerifyPayment
import com.nic.mparivahan.bulkChallan.FeetPayment
import com.nic.mparivahan.bulkChallan.models.MultipleChallan
import com.nic.mparivahan.bulkChallan.models.VerifyPaymentRequest
import com.nic.mparivahan.bulkChallan.models.bulkstate
import com.nic.mparivahan.bulkChallan.wrap.BulkModel
import com.nic.mparivahan.bulkChallan.wrap.bulkSecurity
import com.nic.mparivahan.bulkChallan.wrap.bulkinterface
import com.nic.mparivahan.bulkChallan.wrap.bulkrepo
import com.nic.mparivahan.bullChallan.models.IniPaymentReq
import com.nic.mparivahan.bullChallan.models.Result
import com.nic.mparivahan.databinding.ActivitySearchNumberBinding
import org.json.JSONObject
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class SearchNumber : AppCompatActivity(), BuldAdapter.VerifyPayment {

    private var challanItemsList: List<MultipleChallan>? = null
    private var verifyItemsList: List<MultipleChallan>? = null
    private lateinit var filteredStates: ArrayList<bulkstate>

    private lateinit var binding: ActivitySearchNumberBinding
    private lateinit var mContext: Context

    private lateinit var mbulkinterface: bulkinterface
    private lateinit var mbulkModel: BulkModel

    private var originalList = ArrayList<Result>()
    private lateinit var buldAdapter: BuldAdapter

    lateinit var pDialog: ProgressDialog
    private lateinit var statesList: ArrayList<bulkstate>

    private var selectedStateCode = "00"
    private var selectedDept = "Select Department"
    var MobileNo = ""
    var naming = ""
    var address = "NA"
    var totalAmount = ""
    var verifyStateCode = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySearchNumberBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@SearchNumber

        LanguageChange.searchNoScreen(mContext, binding)

        var languageSession = LanguageKeySession(this@SearchNumber)
        binding.headerAccDash.serviceLabel.text = languageSession.getPrefsData(
            LanguageConstants.fleet_payment,
            "Fleet Payment"
        )

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")

        mbulkinterface = bulkinterface.mInterface(this)
        mbulkModel = ViewModelProvider(
            this,
            bulkSecurity(bulkrepo(mbulkinterface))
        )[BulkModel::class.java]

        mbulkModel.mmbullkchallan.observe(this) {
            pDialog.dismiss()
            try {
                if (it.statusCode == "MPR001") {

                    binding.llMobile.visibility = View.GONE
                    originalList = ArrayList(it.result)

                    naming = it.result[0].accusedName

                    buldAdapter = BuldAdapter(
                        mList = ArrayList(originalList),
                        mContext = mContext,
                        onAmountChanged = { amount ->
                            totalAmount = amount.toString()
                            binding.txtAmount.text = "Total amount : ₹ $amount"
                        },
                        itemListener = this
                    )

                    binding.multiChallan.layoutManager = LinearLayoutManager(this)
                    binding.multiChallan.adapter = buldAdapter

                    binding.frameDept.visibility = View.VISIBLE
                    binding.frameState.visibility = View.VISIBLE
                    binding.llPayment.visibility = View.VISIBLE
                    binding.multiChallan.visibility = View.VISIBLE

                    setSpinner()
                    applyFilters()
                } else {
                    //binding.evTmsId.text.clear()
                    binding.multiChallan.visibility = View.GONE
                    binding.llMobile.visibility = View.VISIBLE
                    binding.frameDept.visibility = View.GONE
                    binding.frameState.visibility = View.GONE
                    binding.llPayment.visibility = View.GONE

                    Toast.makeText(this@SearchNumber, it.statusDesc, Toast.LENGTH_LONG).show()
                }

            } catch (e: Exception) {
                //binding.evTmsId.text.clear()
                binding.multiChallan.visibility = View.GONE
                binding.llMobile.visibility = View.VISIBLE
                binding.frameDept.visibility = View.GONE
                binding.frameState.visibility = View.GONE
                binding.llPayment.visibility = View.GONE
                Toast.makeText(
                    this@SearchNumber,
                    "Service is temporary unavailable",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        mbulkModel.mError.observe(this) {
            Toast.makeText(this@SearchNumber, "Service is temporary unavailable", Toast.LENGTH_LONG)
                .show()
            pDialog.dismiss()
            //binding.evTmsId.text.clear()
            binding.multiChallan.visibility = View.GONE
            binding.llMobile.visibility = View.VISIBLE
            binding.frameDept.visibility = View.GONE
            binding.frameState.visibility = View.GONE
            binding.llPayment.visibility = View.GONE
        }

        mbulkModel.mIniApiResponse.observe(this) {
            Log.d("mIniApiResponse", it.toString())
            pDialog.dismiss()
            try {
                if (it.statusCode == "EPAY001") {
                    val intent =
                        Intent(
                            this@SearchNumber,
                            FeetPayment::class.java
                        )
                    intent.putExtra(EchallanConstant.REQUEST_URL, it.vurl)
                    intent.putExtra(EchallanConstant.REQUEST_DATA, it.encData)
                    intent.putParcelableArrayListExtra(
                        EchallanConstant.SELECTED_DATA,
                        ArrayList(challanItemsList)
                    )
                    intent.putExtra(EchallanConstant.TYPE, "MMOBILE")
                    intent.putExtra(EchallanConstant.PAYMENTTYPE, it.type)
                    intent.putExtra("selectedStateCode", selectedStateCode)
                    intent.putExtra("operation", "payment")

                    startActivity(intent)
                } else {
                    pop_up_msg(it.statusDesc)
                }
            } catch (e: Exception) {
                pop_up_msg("Service is temporary unavailable")
            }
        }

        mbulkModel.mError.observe(this) {
            pDialog.dismiss()
            pop_up_msg("Service is temporary unavailable")
        }


        val departmentList = arrayListOf(
            "Select Department",
            "Transport",
            "Traffic"
        )
        val deptAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            departmentList // Fixed here
        )
        deptAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spnDept.adapter = deptAdapter

        binding.ivSearch.setOnClickListener {
            if (binding.evTmsId.text.length < 10) {
                Toast.makeText(
                    this@SearchNumber,
                    "Please enter 10 digit Mobile No.",
                    Toast.LENGTH_LONG
                ).show()
            } else {
                pDialog.show()
                MobileNo = binding.evTmsId.text.toString()
                mbulkModel.getChallanListForAllDemo(
                    this@SearchNumber,
                    "MMOBILE",
                    binding.evTmsId.text.toString(),
                    0,
                    "",
                    ""
                )
            }
        }

        binding.spnState.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {

                selectedStateCode = filteredStates[position].code
                applyFilters()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        binding.spnDept.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                selectedDept = departmentList[position]
                applyFilters()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        binding.bottomButton.setOnClickListener {

            if (originalList.isNullOrEmpty()) {
                pop_up_msg("Please select at least one challan record.")
            } else {
                pDialog.show()
                var cons = "Y"
                val selectedList = originalList.filter { it.isSelected }
                challanItemsList = selectedList.map { item ->
                    MultipleChallan(
                        regnNo = item.challanDocNo,
                        stateCd = item.stateCd,
                        challanNo = item.challanNo,
                        regnDt = formatDate(item.challanDate),
                        offCode = item.offCd,
                        amount = item.amount.toString(),
                        deptType = if (selectedDept.equals(
                                "Transport",
                                ignoreCase = true
                            )
                        ) "0" else "1",
                    )
                }
                val did = Settings.Secure.getString(this@SearchNumber.contentResolver, Settings.Secure.ANDROID_ID)
                val UserSessionManager = UserSessionManager(this@SearchNumber)
                var mid = UserSessionManager.getMobileNo()
                var tid = UserSessionManager.getCitizenToken()
                var recId = UserSessionManager.getID().toLong()

                val requestPayload = IniPaymentReq(
                    address = address,
                    contested = cons,
                    deptType = challanItemsList!![0].deptType,
                    grandTotal = totalAmount,
                    mobileNumber = MobileNo,
                    multipleChallanList = challanItemsList!!,
                    ownerName = naming,
                    /*stateCd = selectedStateCode*/
                    stateCd = challanItemsList!![0].stateCd,
                    did = did,
                    mid = mid,
                    tid = tid,
                    recordId = recId.toString()
                )

                val jsonLog = Gson().toJson(requestPayload)
                Log.d("API_PAYLOAD", jsonLog)
                mbulkModel.initiatePayment(mContext, requestPayload)
            }
        }

        mbulkModel.mVerifyPaymentResponse.observe(this) {

            Log.d("mVerifyPaymentResponse", it.toString())

            pDialog.dismiss()

            if (it.statusCode == "EVPAY001") {
                val intent = Intent(mContext, FeeVerifyPayment::class.java)

                intent.putExtra(EchallanConstant.REQUEST_URL, it.vurl)
                intent.putExtra(EchallanConstant.REQUEST_DATA, it.encData)
                intent.putParcelableArrayListExtra(
                    EchallanConstant.SELECTED_DATA,
                    ArrayList(verifyItemsList)
                )
                intent.putExtra(EchallanConstant.TYPE, "MMOBILE")
                intent.putExtra(EchallanConstant.PAYMENTTYPE, it.type)
                intent.putExtra(EchallanConstant.PGI_URL, it.pgi_url)
                intent.putExtra("selectedStateCode", verifyStateCode)
                intent.putExtra("operation", "verify")

                startActivity(intent)
            } else {
                pop_up_msg(it.statusDesc)
            }
        }

        mbulkModel.mVerify.observe(this) {
            pDialog.dismiss()
            Toast.makeText(
                mContext,
                "Service is temporary unavailable",
                Toast.LENGTH_LONG
            ).show()
        }

    }


    private fun applyFilters() {

        if (!::buldAdapter.isInitialized) return

        buldAdapter.clearSelections()

        val filteredList = originalList.filter { item ->

            val stateMatch =
                selectedStateCode == "00" || item.stateCd.equals(selectedStateCode, true)

            val deptMatch =
                selectedDept == "Select Department" || item.trafficPolice.equals(selectedDept, true)

            stateMatch && deptMatch
        }

        buldAdapter.updateList(filteredList)
    }

    fun formatDate(dateTime: String): String {
        val inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")
        val outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

        val date = LocalDateTime.parse(dateTime, inputFormatter)
        return date.format(outputFormatter)
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(mContext)
        if (d?.isShowing!!) {
            d?.dismiss()
        }
        d?.setContentView(R.layout.msg_dialog)
        d?.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d?.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d?.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message
        ok_button.setOnClickListener {
            d?.dismiss()
        }
        d?.show()
    }


    fun setSpinner() {
        statesList = arrayListOf(
            bulkstate("Select State", "00"),
            bulkstate("Andhra Pradesh", "AP"),
            bulkstate("Arunachal Pradesh", "AR"),
            bulkstate("Assam", "AS"),
            bulkstate("Bihar", "BR"),
            bulkstate("Chhattisgarh", "CG"),
            bulkstate("Delhi", "DL"),
            bulkstate("Goa", "GA"),
            bulkstate("Gujarat", "GJ"),
            bulkstate("Haryana", "HR"),
            bulkstate("Himachal Pradesh", "HP"),
            bulkstate("Jharkhand", "JH"),
            bulkstate("Jammu Kashmir", "JK"),
            bulkstate("Karnataka", "KA"),
            bulkstate("Kerala", "KL"),
            bulkstate("Madhya Pradesh", "MP"),
            bulkstate("Maharashtra", "MH"),
            bulkstate("Manipur", "MN"),
            bulkstate("Meghalaya", "ML"),
            bulkstate("Mizoram", "MZ"),
            bulkstate("Nagaland", "NL"),
            bulkstate("Odisha", "OD"),
            bulkstate("Punjab", "PB"),
            bulkstate("Rajasthan", "RJ"),
            bulkstate("Sikkim", "SK"),
            bulkstate("Tamil Nadu", "TN"),
            bulkstate("Telangana", "TS"),
            bulkstate("Tripura", "TR"),
            bulkstate("Uttar Pradesh", "UP"),
            bulkstate("Uttarakhand", "UK"),
            bulkstate("West Bengal", "WB")

        )

        filteredStates = ArrayList()
        filteredStates.clear()
        filteredStates.add(bulkstate("Select State", "00"))

        /*
                // This is also correct
                for (state in statesList) {
                    for (item in originalList) {
                        if (state.code == item.stateCd) {
                            filteredStates.add(state)
                            break
                        }
                    }
                }
        */

        val availableStateCodes = originalList
            .map { it.stateCd }
            .toSet()

        filteredStates.addAll(
            statesList.filter { t ->
                t.code in availableStateCodes
            }
        )

        val stateAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            filteredStates
        )

        stateAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spnState.adapter = stateAdapter

    }

    override fun verify(pos: Int, item: Result) {
        verifyStateCode = item.stateCd

        pDialog.show()
        var vahanPgi = ""

        val did = Settings.Secure.getString(this@SearchNumber.contentResolver, Settings.Secure.ANDROID_ID)
        val UserSessionManager = UserSessionManager(this@SearchNumber)
        var mid = UserSessionManager.getMobileNo()
        var tid = UserSessionManager.getCitizenToken()
        var recId = UserSessionManager.getID().toLong()

        verifyItemsList = listOf(
            MultipleChallan(
                regnNo = item.challanDocNo,
                stateCd = item.stateCd,
                challanNo = item.challanNo,
                regnDt = formatDate(item.challanDate),
                offCode = item.offCd,
                amount = item.amount.toString(),
                deptType = if (selectedDept.equals(
                        "Transport",
                        ignoreCase = true
                    )
                ) "0" else "1",
            )
        )

        /*        var challanNo = "TR102474180226353276"
                var regnNo = "UP14HB0911"
                var stateCd = "TR"
                var challanAmount= "500"
                var offCode =  "59"
                var deptType=  0
                var verifyApiName = ""
                var dp_Cd = ""

                val mVerifyPaymentRequest = VerifyPaymentRequest(
                    challanAmount = challanAmount,
                    challanNo = challanNo,
                    deptType = deptType,
                    dp_Cd = dp_Cd,
                    offCode = offCode,
                    regnNo = regnNo,
                    stateCd = stateCd,
                    verifyApiName = verifyApiName
                )*/

        val mVerifyPaymentRequest = VerifyPaymentRequest(
            challanAmount = item.amount.toString(),
            challanNo = item.challanNo,
            deptType = verifyItemsList!![0].deptType.toInt(),
            dp_Cd = item.stateCd,
            offCode = item.offCd,
            regnNo = item.challanDocNo,
            stateCd = item.stateCd,
            verifyApiName = vahanPgi,
            did = did,
            mid = mid,
            tid = tid,
            recordId = recId.toString()
        )

        val jsonLog = Gson().toJson(mVerifyPaymentRequest)
        Log.d("API_PAYLOAD", jsonLog)
        mbulkModel.verifyPayment(mVerifyPaymentRequest)
    }
}

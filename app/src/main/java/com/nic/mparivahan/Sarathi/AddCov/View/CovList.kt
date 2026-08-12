package com.nic.mparivahan.Sarathi.AddCov.View

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Sarathi.AddCov.AddCovFactory
import com.nic.mparivahan.Sarathi.AddCov.AddCovInterface
import com.nic.mparivahan.Sarathi.AddCov.AddCovModel
import com.nic.mparivahan.Sarathi.AddCov.AddCovRepo
import com.nic.mparivahan.Sarathi.AddCov.PojoClass.ApplStatusDetails
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityCovListBinding

class CovList : AppCompatActivity(), CompoundButton.OnCheckedChangeListener {

    var reqTrans: ArrayList<String> = ArrayList()
    private var selectedServiceId: ArrayList<String> = ArrayList()
    private var selectedServiceClass: ArrayList<String> = ArrayList()
    private lateinit var binding: ActivityCovListBinding
    lateinit var mApplStatusDetails: ApplStatusDetails

    private lateinit var mAddCovModel: AddCovModel
    private lateinit var mAddCovInterface: AddCovInterface

    lateinit var newdob: String
    lateinit var app: String
    lateinit var sahi_session: SarthiSession
    lateinit var session: LanguageKeySession
    private lateinit var dialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCovListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initView()
        LanguageChange.addCovList(this, binding)
        binding.mHeader.serviceLabel.text = sahi_session.getName()
        binding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        if (intent != null) {
            newdob = intent.getStringExtra("newdob").toString()
            app = intent.getStringExtra("app_number").toString()
            mApplStatusDetails = intent.getSerializableExtra("ApplStatusDetails") as ApplStatusDetails

            try {
                if (mApplStatusDetails.selectedCovs.isNullOrEmpty()) {
                    binding.selectedCovs.text = "NA"
                } else {
                    binding.selectedCovs.text = mApplStatusDetails.selectedCovs
                }

            } catch (e: Exception) {
                binding.selectedCovs.text = "NA"
            }
        }

        binding.cancelTv.setOnClickListener {
            finish()
        }

        setUpDynamicLearnerClass(mApplStatusDetails.Eligiblecovs_EnableMode)

        binding.nextTv.setOnClickListener {
            if (selectedServiceClass.isNullOrEmpty() || selectedServiceClass.size < 1) {
                Toast.makeText(this@CovList, "Please Select Vehicle Class", Toast.LENGTH_LONG)
                    .show()
            } else {
                dialog.show()
                mAddCovModel.dataRequestSubmit(this@CovList,
                    app,
                    newdob,
                    sahi_session.getStateCode(),
                    selectedServiceClass
                )
            }
        }

        mAddCovModel.submitReq.observe(this, Observer {
            dialog.dismiss()
            try {
                if (it.status_code == "01") {
                    pop_up_msg(it.status_desc)
                } else {
                    Toast.makeText(this@CovList, it.status_desc, Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this,
                    "Service temporarily unavailable, Please try again later.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })

        mAddCovModel.error.observe(this, Observer {
            dialog.dismiss()
            Toast.makeText(
                this,
                "Service temporarily unavailable, Please try again later.",
                Toast.LENGTH_SHORT
            ).show()

        })

        binding.cancelTv.setOnClickListener {
            finish()
        }
    }

    private fun initView() {
        sahi_session = SarthiSession(this@CovList)
        session = LanguageKeySession(this@CovList)

        dialog = ProgressDialog(this)
        dialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )

        mAddCovInterface = AddCovInterface.getInstance(this@CovList)

        mAddCovModel = ViewModelProvider(
            this,
            AddCovFactory(AddCovRepo(mAddCovInterface))
        )[AddCovModel::class.java]


    }


    private fun setUpDynamicLearnerClass(serviceClass: ArrayList<String>) {
        for (i in serviceClass.indices) {
            val linearLayout = LinearLayout(this@CovList)
            linearLayout.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            linearLayout.orientation = LinearLayout.VERTICAL
            val checkBox = CheckBox(this)
            checkBox.setOnCheckedChangeListener(this)

            checkBox.text = serviceClass[i]
            linearLayout.addView(checkBox)
            binding.selectLearnerClassLl.addView(linearLayout)
        }
    }

    override fun onCheckedChanged(buttonView: CompoundButton?, isChecked: Boolean) {
        if (selectedServiceId.contains(buttonView!!.text.toString())) {
            selectedServiceId.remove(buttonView.text.toString())
            val dataObject = buttonView.text.toString()
            selectedServiceClass.remove(buttonView.text.toString())
        } else {
            selectedServiceId.add(buttonView!!.text.toString())

            selectedServiceClass.add(buttonView.text.toString())
        }

        if (selectedServiceClass.size > 0) {
            binding.selectedVehicleClassTv.visibility = View.VISIBLE
            binding.selectedVehicleClassLl.visibility = View.VISIBLE
            setTrainingVehicleClassSpinner()
            setSelectedData()
        } else {
            binding.selectedVehicleClassLl.visibility = View.GONE
            binding.selectedVehicleClassTv.visibility = View.GONE
        }
    }

    private fun setSelectedData() {

        binding.selectedVehicleClassLl.removeAllViews()

        for (i in selectedServiceClass.indices) {

            val linearLayout = LinearLayout(this@CovList)

            linearLayout.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            linearLayout.orientation = LinearLayout.VERTICAL
            val textView = TextView(this)

            textView.setPadding(16, 5, 16, 5)
            textView.setTextColor(getColor(R.color.black))
            textView.textSize = 16F
            textView.text = selectedServiceClass[i]
            linearLayout.addView(textView)
            binding.selectedVehicleClassLl.addView(linearLayout)
        }
    }

    private fun setTrainingVehicleClassSpinner() {
        val covNameArray = ArrayList<String>()
        covNameArray.add(0, "Select")
        for (i in selectedServiceClass.indices) {
            covNameArray.addAll(listOf(selectedServiceClass[i]))
        }

        val arrayAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, covNameArray)
        arrayAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        binding.trainingVehicleSpinner.adapter = arrayAdapter
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, "OK")

        ok_button.setOnClickListener {
            d.dismiss()
            val intent = Intent(this, DashBoard::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()

        }
        d.show()
    }

}


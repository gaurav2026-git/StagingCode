package com.nic.mparivahan.VahanServices.FancyServices

import android.app.Dialog
import android.app.ProgressDialog
import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Environment
import android.os.StrictMode
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.widget.NestedScrollView
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Conts.LanguageChange.Companion.fancy_fee_receipt
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.FancyServices.FancyFeesRepository.FancyFeesFactory
import com.nic.mparivahan.VahanServices.FancyServices.FancyFeesRepository.FancyFeesRepository
import com.nic.mparivahan.VahanServices.FancyServices.FancyFeesRepository.FancyFeesServices
import com.nic.mparivahan.VahanServices.FancyServices.FancyFeesViewModel.FancyFeesViewModel
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanStateAdapter
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModle
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModleSubList
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewFactory
import com.nic.mparivahan.databinding.ActivityAvailableFancyNumberStatusBinding
import com.nic.mparivahan.databinding.ActivityFancyFeeReceiptBinding
import java.io.File
import java.lang.reflect.Method
import java.util.ArrayList

class FancyFeeReceipt : AppCompatActivity() {
    lateinit var binding: ActivityFancyFeeReceiptBinding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var pDialog: ProgressDialog
    lateinit var back_image: ImageView
    lateinit var stateCode:String
    lateinit var receiptViewModle: FancyFeesViewModel
    lateinit var retrofitServiceFees : FancyFeesServices
    lateinit var langSession: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFancyFeeReceiptBinding.inflate(layoutInflater)
        setContentView(binding.root)
        retrofitService = VahanProService.getInstance(this)
        back_image = findViewById(R.id.mvvm_back)
        fancy_fee_receipt(this,binding)
        binding.topHolder.vahanServiceLable.text=intent.getStringExtra("ServiceName")
        langSession = LanguageKeySession(this)

        pDialog = ProgressDialog(this)
        pDialog.setMessage(langSession.getPrefsData(
            LanguageConstants.label_challan_please_wait, this.getString(
                R.string.loading_msg
            )
        ))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel =
            ViewModelProvider(this, VahanViewFactory(VahanProRespository(retrofitService))).get(
                VahanProViewModle::class.java
            )
        retrofitServiceFees = FancyFeesServices.getInstance(this)

        receiptViewModle =
            ViewModelProvider(this, FancyFeesFactory(FancyFeesRepository(retrofitServiceFees))).get(
                FancyFeesViewModel::class.java
            )

        initUI()
        back_image.setOnClickListener(View.OnClickListener {

            finish()
        })

        try
        {
            pDialog.show()
            viewModel.getStateMaster(this)
        }
        catch (e: Exception)
        {

        }

        viewModel.StateMaster_Error.observe(this, Observer{
            pDialog.dismiss()
        })

        viewModel.StateMaster.observe(this, Observer {
            pDialog.dismiss()
            //Log.e("got state", it.toString())
            try {
                var state = VahanStateModleSubList()
                state.clear()
                state.add("Select State")
                state.add("Select State")
                state.add("Select State")
                state.add("Select State")
                val state_list: VahanStateModle = it
                state_list.add(0, state)
                val adapter = VahanStateAdapter(this, state_list)
                binding.stateSpinner.adapter = adapter
                try {
                    // pDialog.show()
                    //  viewModel.getHptDetails(rc_number)
                } catch (e: Exception) {
                    e.printStackTrace()
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }

        })


        // on click  select spinner -- >
        binding.stateSpinner?.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onNothingSelected(parent: AdapterView<*>?) {

                }

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    if (binding.stateSpinner.selectedItemPosition == 0)
                    {

                    }
                    else
                    {
                        var array: ArrayList<Any?>
                        array=binding.stateSpinner.selectedItem as ArrayList<Any?>
                        stateCode=array[0] as String
                    }

                }

            }

        receiptViewModle.vahanPrinReceipt.observe(this) {
            try
            {
                pDialog.dismiss()
                if(!DashUtils.is_Null(it))
                {
                    callApplicationStatusAPI(it.trim())
                }
                else
                {
                    showErrorMsg("Unable to download the receipt")

                }

            } catch (error: Exception)
            {

            }

        }

        receiptViewModle.vahanPrinReceiptError.observe(this) {
            pDialog.dismiss()

            if(it.equals("Error",true))
            {
                showErrorMsg("Unable to download the receipt")
            }
            else
            {
                showErrorMsg(it)

            }
        }
    }
    private fun initUI() {

        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }
        binding.btnSubmit.setOnClickListener(View.OnClickListener {
            var array:ArrayList<Any?>
            array=binding.stateSpinner.selectedItem as ArrayList<Any?>
           // Log.e("stateInfo2", array[0] as String)
            stateCode=array[0] as String
            if (validateData())
            {
                pDialog.show()
                receiptViewModle.validateReceipt(stateCode,binding.txtRcptnumber.text.toString())
            }
        }

        )

    }
    private fun validateData(): Boolean {
        return when {
            binding.stateSpinner.selectedItemPosition == 0 -> {
                Toast.makeText(this, langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_SEL_STATE, this.getString(
                        R.string.please_selecr_State
                    )), Toast.LENGTH_SHORT).show()
                false
            }
            binding.txtRcptnumber.text.toString().length<4 ->
            {
                binding.txtRcptnumber.error =langSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_VALID_RECPT_NO, this.getString(
                        R.string.please_enter_valid_recpt_no
                    ))
                binding.txtRcptnumber.requestFocus()
                pDialog.dismiss()
                false
            }

            else -> true
        }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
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
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK, this.getString(
                R.string.ok_txt
            )
        )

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
    private fun callApplicationStatusAPI(pfileName:String)
    {
     //   Log.e("callentered","entered tp call")
        if (Build.VERSION.SDK_INT >= 24)
        {
            try
            {
                val m: Method = StrictMode::class.java.getMethod("disableDeathOnFileUriExposure")
                m.invoke(null)
            }
            catch (e: java.lang.Exception)
            {
                e.printStackTrace()
            }
        }
        if(true)
        {
         //   Log.e("pdftest","entered tp pdf")
            var fileName = pfileName+ ".pdf"
            val file: File = File(
                Environment
                    .getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                ,"/" + fileName
            )
          /*  Log.e("tesfile2", Environment
                .getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                .toString() + "/" + fileName)
          */  try {
                val intent = Intent(Intent.ACTION_VIEW)
                // intent.setAction(ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
                intent.setDataAndType(Uri.fromFile(file), "application/pdf")
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent)
            }
        catch (e: ActivityNotFoundException)
        {

                Toast.makeText(this,langSession.getPrefsData(
                    LanguageConstants.PDF_NOT_FOUND, this.getString(
                        R.string.pdf_not_found
                    )
                ),Toast.LENGTH_LONG).show()
            }
            // writeResponseBodyToDisk(receiptViewModle)
        }
        else{

            Toast.makeText(this,langSession.getPrefsData(
                LanguageConstants.LABEL_WENT_WRONG, this.getString(
                    R.string.label_went_wrong
                )
            ),Toast.LENGTH_LONG).show()

        }

    }




}
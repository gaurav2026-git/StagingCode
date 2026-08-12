  package com.nic.mparivahan.Checkpost

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.download_checkpost_reciept
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptRepository.CheckpostTaxReceiptRepo
import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptServices.CheckpostTaxReceiptFactory
import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptServices.CheckpostTaxReceiptServices
import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptViewModel.CheckpostTaxReceiptViewModel
import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.DownloadCheckpostTaxReceiptList
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyNumberList
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyRepository.AvailableFancyNumberFactory
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyRepository.AvailableFancyRepository
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyService.AvailableFancyService
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyViewModel.AvailableFancyViewModel
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanStateAdapter
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModle
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModleSubList
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityDownloadCheckPostReceipt2Binding
import com.nic.mparivahan.databinding.ActivityDownloadCheckPostReceiptBinding
import java.util.ArrayList

class DownloadCheckPostReceipt2 : AppCompatActivity() {
    lateinit var binding:ActivityDownloadCheckPostReceipt2Binding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var pDialog: ProgressDialog
    var off_code: String? = "0"
    var isFaceless: Boolean = false
    lateinit var stateCode:String
    private lateinit var retrofitServicetax: CheckpostTaxReceiptServices
    private lateinit var viewModeltax: CheckpostTaxReceiptViewModel
    lateinit var langSession: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //   setContentView(R.layout.activity_download_check_post_receipt)
        binding= ActivityDownloadCheckPostReceipt2Binding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.applicationStatusHeader.vahanServiceLable.text="Download Checkpost Tax Receipt"
        retrofitService = VahanProService.getInstance(this)

        langSession = LanguageKeySession(this@DownloadCheckPostReceipt2)

        download_checkpost_reciept(this,binding)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        binding.applicationStatusHeader.mvvmBack.setOnClickListener(View.OnClickListener {

            finish()
        })

        viewModel =
            ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService))).get(
                VahanProViewModle::class.java
            )
        retrofitServicetax = CheckpostTaxReceiptServices.getInstance(this)
        viewModeltax = ViewModelProvider(
            this,
            CheckpostTaxReceiptFactory(CheckpostTaxReceiptRepo(retrofitServicetax))
        ).get(CheckpostTaxReceiptViewModel::class.java)

        try {
            pDialog.show()
            viewModel.getStateMaster(this)
        } catch (e: Exception) {

        }
        viewModel.StateMaster.observe(this, Observer {
            pDialog.dismiss()
            Log.e("got state", it.toString())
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
        viewModeltax.availableFancyNumberError.observe(this) {
            if(it.equals("SUCCESS")){
                //showErrorMsg(it)

                 var intent: Intent = Intent(this, DownloadCheckpostTaxReceiptList::class.java)
                 intent.putExtra("stateCode",stateCode)
                 intent.putExtra("regNo",binding.txtVehicleNo.text.toString())
                 startActivity(intent)
            }
            else{

                showErrorMsg(it)

            }

        }


        binding.idGetDetailsService.setOnClickListener(View.OnClickListener {

            if(binding.stateSpinner.selectedItemPosition==0) {
                Toast.makeText(this,langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_SEL_STATE, this.getString(
                        R.string.please_selecr_State
                    )
                ), Toast.LENGTH_LONG).show()
            }
            else if(binding.txtVehicleNo.text!!.length<2){
                Toast.makeText(this,langSession.getPrefsData(
                    LanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_VEHICLE_NO, this.getString(
                        R.string.please_enter_vehicle_no
                    )
                ), Toast.LENGTH_LONG).show()

            }
            else {

                var array: ArrayList<Any?>
                array = binding.stateSpinner.selectedItem as ArrayList<Any?>
                Log.e("stateInfo2", array[0] as String)
                stateCode = array[0] as String

                Log.e("statertoinfo", stateCode)
                viewModeltax.getAvailbleTaxReceipt(stateCode,binding.txtVehicleNo.text.toString())
            }
        })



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


}
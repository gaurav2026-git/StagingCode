package com.nic.mparivahan.VahanServices

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.download_forms_activity
import com.nic.mparivahan.NexGenCons.NapixCons.Companion.getNapixReceiptForm
import com.nic.mparivahan.PdfViewer.PdfViewActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.VahanModel.FormDetailsSuccessModel
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityDownloadFormsBinding

class DownloadFormsActivity : AppCompatActivity() {

    private lateinit var binding : ActivityDownloadFormsBinding

    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService :VahanProService
    lateinit var pDialog: ProgressDialog
    private var stateCd: String = ""
    private var offCd : String = ""
    private var rcNo : String = ""
    private var applNo: String = ""
    private lateinit var baseUrl: String
    private var purCd: Int = 0
    private var receiptNo: String = ""
    var checker  = ArrayList<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_download_forms)
        binding = ActivityDownloadFormsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        download_forms_activity(this,binding)

        retrofitService =  VahanProService.getInstance(this)
        baseUrl = getNapixReceiptForm()
        if (intent != null)
        {
            stateCd = intent.getStringExtra("state_code")!!
            offCd = intent.getStringExtra("off_code")!!
            rcNo = intent.getStringExtra("rc_number")!!
            applNo = intent.getStringExtra("appl_no")!!
        }
        initUI()

        binding.topHolder.mvvmBack.setOnClickListener {
            finish()
        }



        viewModel.getFormDataSuccessModel.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            binding.noResultTv.visibility = View.GONE
            purCd = it.pur_cd
            receiptNo = it.rcpt_no
            setData(it)
        }

        viewModel.getFormDataErrorModel.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            binding.noResultTv.visibility = View.VISIBLE

            popUpErrorSlotMsg(it)
        }
    }

    private fun setData(it: FormDetailsSuccessModel?) {
        if (it!!.renForm22)
        {
            checker.add(1)
            binding.form22Cv.visibility = View.VISIBLE
        }
        else
        {
            checker.add(2)
            binding.form22Cv.visibility = View.GONE
        }

        if (it.renderForm14)
        {
            checker.add(1)

            binding.form14Cv.visibility = View.VISIBLE
        }
        else
        {
            checker.add(2)
            binding.form14Cv.visibility = View.GONE
        }

        if (it.renForm26)
        {
            checker.add(1)

            binding.form26Cv.visibility = View.VISIBLE
        }
        else
        {
            checker.add(2)

            binding.form26Cv.visibility = View.GONE
        }

        if (it.renForm28)
        {
            checker.add(1)

            binding.form28Cv.visibility = View.VISIBLE
        }
        else
        {
            checker.add(2)

            binding.form28Cv.visibility = View.GONE
        }

        if (it.renForm29)
        {
            checker.add(1)

            binding.form29Cv.visibility = View.VISIBLE
        }
        else
        {
            checker.add(2)

            binding.form29Cv.visibility = View.GONE
        }

        if (it.renForm30){
            checker.add(1)

            binding.form30Cv.visibility = View.VISIBLE
        }else {
            checker.add(2)

            binding.form30Cv.visibility = View.GONE
        }

        if (it.renForm31)
        {
            checker.add(1)

            binding.form31Cv.visibility = View.VISIBLE
        }else {
            checker.add(2)

            binding.form31Cv.visibility = View.GONE
        }

        if (it.renForm32){
            checker.add(1)

            binding.form32Cv.visibility = View.VISIBLE
        }else {
            checker.add(2)

            binding.form32Cv.visibility = View.GONE
        }

        if (it.renForm33){
            checker.add(1)

            binding.form33Cv.visibility = View.VISIBLE
        }else {
            checker.add(2)

            binding.form33Cv.visibility = View.GONE
        }

        if (it.renForm34){
            checker.add(1)

            binding.form34Cv.visibility = View.VISIBLE
        }else {
            checker.add(2)

            binding.form34Cv.visibility = View.GONE
        }

        if (it.renForm35){
            checker.add(1)

            binding.form35Cv.visibility = View.VISIBLE
        }else {
            checker.add(2)

            binding.form35Cv.visibility = View.GONE
        }

        if (it.renForm36){
            checker.add(1)
            binding.form36Cv.visibility = View.VISIBLE
        }
        else
        {
            checker.add(2)
            binding.form36Cv.visibility = View.GONE
        }
        try
        {
            if(checker.size>0)
            {
                if(!checker.contains(1))
                {
                    binding.noResultTv.visibility = View.VISIBLE
                }
            }
        }
        catch (e:Exception)
        {

        }
    }

    private fun initUI() {
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService))).get(VahanProViewModle::class.java)
        binding.form22Cv.visibility = View.GONE
        binding.form14Cv.visibility = View.GONE
        binding.form26Cv.visibility = View.GONE
        binding.form28Cv.visibility = View.GONE
        binding.form29Cv.visibility = View.GONE
        binding.form30Cv.visibility = View.GONE
        binding.form31Cv.visibility = View.GONE
        binding.form32Cv.visibility = View.GONE
        binding.form33Cv.visibility = View.GONE
        binding.form34Cv.visibility = View.GONE
        binding.form35Cv.visibility = View.GONE
        binding.form36Cv.visibility = View.GONE

        getFormsDetails()

        binding.form22Cv.setOnClickListener {
            val receiptUrl = baseUrl+ "getform_22_Fitness/"
            val appendedUrl = "$receiptUrl$offCd/$rcNo/$applNo/$purCd/$receiptNo/$stateCd"
            createViewDownload(appendedUrl, "Form22", applNo)
        }
        binding.form14Cv.setOnClickListener {
            val receiptUrl = baseUrl + "getForm14Data/"
            val appendedUrl = "$receiptUrl$offCd/$rcNo/$applNo/$purCd/$receiptNo/$stateCd"
            createViewDownload(appendedUrl, "Form14", applNo)
        }
        binding.form26Cv.setOnClickListener {
            val receiptUrl = baseUrl + "getForm26DRCReports/"
            val appendedUrl = "$receiptUrl$offCd/$rcNo/$applNo/$purCd/$receiptNo/$stateCd"
            createViewDownload(appendedUrl, "Form26", applNo)
        }
        binding.form28Cv.setOnClickListener {
            val receiptUrl = baseUrl + "getForm28NOCReport/"
            val appendedUrl = "$receiptUrl$offCd/$rcNo/$applNo/$purCd/$receiptNo/$stateCd"
            createViewDownload(appendedUrl, "Form28", applNo)
        }
        binding.form29Cv.setOnClickListener {
            val receiptUrl = baseUrl + "getFormTO29Report/"
            val appendedUrl = "$receiptUrl$offCd/$rcNo/$applNo/$purCd/$receiptNo/$stateCd"
            createViewDownload(appendedUrl, "Form29", applNo)
        }
        binding.form30Cv.setOnClickListener {
            val receiptUrl = baseUrl + "getFormTO30Report/"
            val appendedUrl = "$receiptUrl$offCd/$rcNo/$applNo/$purCd/$receiptNo/$stateCd"
            createViewDownload(appendedUrl, "Form30", applNo)
        }
        binding.form31Cv.setOnClickListener {
            val receiptUrl = baseUrl + "getFormTO31Report/"
            val appendedUrl = "$receiptUrl$offCd/$rcNo/$applNo/$purCd/$receiptNo/$stateCd"
            createViewDownload(appendedUrl, "Form31", applNo)
        }
        binding.form32Cv.setOnClickListener {
            val receiptUrl = baseUrl + "getform_32_TO_Report/"
            val appendedUrl = "$receiptUrl$offCd/$rcNo/$applNo/$purCd/$receiptNo/$stateCd"
            createViewDownload(appendedUrl, "Form32", applNo)
        }
        binding.form33Cv.setOnClickListener {
            val receiptUrl = baseUrl + "getFormCA33Report/"
            val appendedUrl = "$receiptUrl$offCd/$rcNo/$applNo/$purCd/$receiptNo/$stateCd"
            createViewDownload(appendedUrl, "Form33", applNo)
        }
        binding.form34Cv.setOnClickListener {
            val receiptUrl = baseUrl + "getForm34HPAReport/"
            val appendedUrl = "$receiptUrl$offCd/$rcNo/$applNo/$purCd/$receiptNo/$stateCd"
            createViewDownload(appendedUrl, "Form34", applNo)
        }
        binding.form35Cv.setOnClickListener {
            val receiptUrl = baseUrl + "getForm35HPTReport/"
            val appendedUrl = "$receiptUrl$offCd/$rcNo/$applNo/$purCd/$receiptNo/$stateCd"
            createViewDownload(appendedUrl, "Form35", applNo)
        }

        binding.form36Cv.setOnClickListener {
            val receiptUrl = baseUrl + "getForm36HPAReport/"
            val appendedUrl = "$receiptUrl$offCd/$rcNo/$applNo/$purCd/$receiptNo/$stateCd"
            createViewDownload(appendedUrl, "Form36", applNo)
        }
    }

    private fun createViewDownload(appendedUrl: String, formType: String, applNumber: String) {

        val intent = Intent(this, PdfViewActivity::class.java)
        intent.putExtra("url", appendedUrl)
        intent.putExtra("formType", formType)
        intent.putExtra("applNo", applNumber)
        startActivity(intent)

    }

    private fun getFormsDetails()
    {
        try
        {
            pDialog.show()
            viewModel.getFormDetails(this,stateCd, offCd, applNo, rcNo)
        }
        catch (e : Exception)
        {
            e.printStackTrace()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun popUpErrorSlotMsg(it: String?) {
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
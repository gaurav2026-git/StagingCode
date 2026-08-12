 package com.nic.mparivahan.Tax

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.AdapterView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageChange.Companion.pay_tax_activity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.Tax.Adapter.TaxCons.TaxConstant
import com.nic.mparivahan.Tax.Adapter.TaxCons.TaxConstant.Companion.getPurCode
import com.nic.mparivahan.Tax.Adapter.TaxCons.TaxConstant.Companion.getTaxMode
import com.nic.mparivahan.Tax.Adapter.TaxCons.TaxConstant.Companion.valTaxPeriodMessage
import com.nic.mparivahan.Tax.Adapter.TaxCons.TaxConstant.Companion.validateTaxMode
import com.nic.mparivahan.Tax.Adapter.TaxCons.TaxConstant.Companion.validateTaxPeriod
import com.nic.mparivahan.Tax.Adapter.TaxDetailsAdapter
import com.nic.mparivahan.Tax.Adapter.TaxModle.BeforePaymentRequestItem
import com.nic.mparivahan.Tax.Adapter.TaxModle.TaxBreakup
import com.nic.mparivahan.Tax.Adapter.TaxModle.TaxCalculateModle
import com.nic.mparivahan.Tax.Adapter.TaxSpinerTimePeriodAdapter
import com.nic.mparivahan.Tax.Model.*
import com.nic.mparivahan.Tax.ViewModel.PaytaxViewModel
import com.nic.mparivahan.Tax.payment.TaxPaymentActivity
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.TaxOwnerConvertRcDetails
import com.nic.mparivahan.VahanServices.VahanLog.SaveVahanlog
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.OwnerDetailPuccPermit
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityTaxCalculateBinding
import kotlinx.coroutines.flow.emptyFlow
import java.lang.reflect.Type

 class PayTaxActivity : AppCompatActivity(), View.OnClickListener,TaxDetailsAdapter.ApplDocListItemListener
{
    private lateinit var binding: ActivityTaxCalculateBinding
    private lateinit var viewModel: PaytaxViewModel
    private lateinit var retrofitService: PaytaxService
    lateinit var tax_mode: String
    lateinit var state_cd: String
    lateinit var regn_no: String
     var chassis_no: String = ""
    lateinit var taxpurdesc: TaxDataFormat
     var taxmodel: TaxModel? = null
    var pur_cd: Int = 0
    lateinit var vahanViewModle: VahanProViewModle
    lateinit var vahanService: VahanProService
    lateinit var rcDetails: NrvDetails
    lateinit var owmnerDetails: TaxOwnerDetailsPuccPermit
    var totalAmount: Double? = 0.0
    var totalPaybaleInterest: Double = 0.0
    var totalPaybalePenalty: Double = 0.0
    var totalPaybaleRebate: Double = 0.0
    var totalPaybaleSurcharge: Double = 0.0
    var totalPaybaleTax: Double = 0.0
    var totalPaybaleTax1: Double = 0.0
    var totalPaybaleTax2: Double = 0.0
    var vtTaxFinalFine: Double = 0.0
    var vtTaxFinalTax: Double = 0.0
    var taxCalModeItem:ArrayList<TaxCalModleItem> = ArrayList<TaxCalModleItem>()
    lateinit var taxDetailsAdapter:TaxDetailsAdapter
    var taxBreakUpDetails: CalculateTaxResponse? = null
    lateinit var langSession: LanguageKeySession
    var calculatetaxStatus:Boolean = false
    lateinit var off_code: String
    var isFaceless: Boolean = false
    var serviceSelection_HashMap: HashMap<String, String> = HashMap()
    lateinit var rcdetails: NrvDetails
    var ownerDetails: OwnerDetailPuccPermit?=null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTaxCalculateBinding.inflate(layoutInflater)
        setContentView(binding.root)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        pay_tax_activity(this,binding)

        try
        {
            state_cd = intent.getStringExtra("State").toString()
            regn_no = intent.getStringExtra("RC").toString()
            chassis_no = intent.getStringExtra("chassis_no").toString()
            off_code         =     intent.getStringExtra("off_code").toString()
            isFaceless       =     intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
            serviceSelection_HashMap = (intent.getSerializableExtra("map") as HashMap<String, String>?)!!
            rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
            ownerDetails = intent.getSerializableExtra("Rcfulldetails") as OwnerDetailPuccPermit
            state_cd    = rcdetails.state_cd.toString()
            chassis_no = rcdetails.rc_chasi_no?.substring(rcdetails.rc_chasi_no?.length!!.minus(5),
                rcdetails.rc_chasi_no?.length!!
            ).toString()
        }
        catch (e:Exception)
        {
            e.printStackTrace()
        }
        retrofitService = PaytaxService.getInstance(this)
        vahanService = VahanProService.getInstance(this)
        viewModel = ViewModelProvider(this, MyViewModelFactory(PayTaxRepoitory(retrofitService))).get(PaytaxViewModel::class.java)
        vahanViewModle = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(vahanService))).get(VahanProViewModle::class.java)
        langSession = LanguageKeySession(this)
        init()
    }

    fun init()
    {
        var session = VahanSession(this)
        binding.vahanServiceLable.text =  VContant.displayServiceName(this, session)
        vahancapi(state_cd, regn_no, chassis_no)
        binding.viewVehicleDetail.setPaintFlags(binding.viewVehicleDetail.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)
        binding.payYourTax.setText(langSession.getPrefsData(LanguageConstants.OWNER_CURRENT_TAX_DETAILS, this.getString(
                R.string.owner_current_tax_details
            )))
        binding.calculatetax.setOnClickListener(this)
        binding.selecttaxmode.setOnClickListener(this)
        binding.nexgenarrow.setOnClickListener(this)
        binding.viewVehicleDetail.setOnClickListener(this)
        binding.vehicleno.text = regn_no
        binding.finalamount.visibility = View.GONE
        binding.tvfinalamount.visibility = View.GONE
        val nLayoutManager: RecyclerView.LayoutManager = LinearLayoutManager(this)
        binding.rvcalculatetax.layoutManager = nLayoutManager
        binding.rvcalculatetax.isNestedScrollingEnabled = false
        if(!calculatetaxStatus)
        {
            binding.resetButton.isEnabled = false
            binding.resetButton.alpha = .5f
        }

        binding.resetButton.setOnClickListener(View.OnClickListener {
            var intent = Intent(this, PayTaxActivity::class.java)
            intent.putExtra("RC", regn_no)
            intent.putExtra("State", state_cd)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra("off_code", off_code)
            intent.putExtra("chassis_no", chassis_no)
            intent.putExtra("Rcfulldetails", ownerDetails)
            intent?.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent.putExtra(VContant.NEXGEN_addahar_address, "NA")
            startActivity(intent)
            finish()
        })

        binding.purposeSpinner?.onItemSelectedListener = object : AdapterView.OnItemSelectedListener
        {
            override fun onNothingSelected(parent: AdapterView<*>?)
            {

            }
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, pos: Int, id: Long)
            {
                var itemPostion:Int =  binding.purposeSpinner.selectedItem as Int
                if(itemPostion== taxCalModeItem[0].timePeriod)
                {

                }
                else
                {
                    for(item in taxCalModeItem.indices)
                    {
                        var itemPostion:Int =  binding.purposeSpinner.selectedItem as Int
                        var taxCal:TaxCalModleItem = taxCalModeItem[item].copy(timePeriod = itemPostion)
                        taxCalModeItem.set(item,taxCal)
                    }
                    taxDetailsAdapter.notifyDataSetChanged()
                }
            }
        }
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.nexgenarrow -> {
                onBackPressed()
            }

            R.id.view_vehicle_detail -> {
                vehicledetails()
            }

            R.id.calculatetax -> {
                if (binding.selecttaxmode.text.toString().isNullOrBlank())
                {
                    return
                }
                if (!calculatetaxStatus)
                {
                    if(validateTaxMode(taxCalModeItem))
                    {
                        if(validateTaxPeriod(taxCalModeItem))
                        {
                            confirmDiloge(this,langSession.getPrefsData(LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_CALCUALTE, this.getString(
                                    R.string.are_you_sure_you_want_to_calcualte
                                )))
                        }
                        else
                        {
                            Toast.makeText(this,valTaxPeriodMessage(taxCalModeItem,this),Toast.LENGTH_SHORT).show()
                        }
                    }
                    else
                    {
                        Toast.makeText(this,langSession.getPrefsData(LanguageConstants.PLEASE_SELECT_TAX_MODE, this.getString(
                                R.string.plz_select_taxmodevalue
                            )),Toast.LENGTH_SHORT).show()
                    }
                }
                else
                {
                    paymentCofirm(this,langSession.getPrefsData(
                        LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_MAKE_PAYMENT, this.getString(
                            R.string.are_you_sure_you_want_to_make_payment
                        )
                    ))
                }
            }

        }
    }

    private fun vahancapi(state_cd: String, regn_no: String, chassis_no: String)
    {
        binding.progress.visibility = View.VISIBLE
        viewModel.getvahancapi(state_cd, regn_no, chassis_no)
        viewModel.vahanresponse.observe(this) {
            try
            {
                taxpurdesc = it
                if(ownerDetails!=null)
                {
                    getRcDetails(ownerDetails)
                }
                else
                {
                    binding.progress.visibility = View.GONE
                    pop_up_msg(this, langSession.getPrefsData(
                        LanguageConstants.PLEASE_TRY_AFTER_SOME_TIME, this.getString(
                            R.string.please_try_after_some_time
                        )
                    ))

                }
                pur_cd = taxpurdesc.pur_cd!!.toInt()
                binding.selecttaxmode.setText(it.listTaxModes!!.get(0).descr)
                binding.selectvehicleclass.setText(it.vh_class.toString())
            }
            catch (error: Exception)
            {
                error.printStackTrace()
                binding.progress.visibility = View.GONE
                pop_up_msg(this, langSession.getPrefsData(
                    LanguageConstants.PLEASE_TRY_AFTER_SOME_TIME, this.getString(
                        R.string.please_try_after_some_time
                    )
                ))
            }
        }
        viewModel.errorMessage.observe(this) {
            binding.progress.visibility = View.GONE

            if(it.equals("Error",true))
            {
                pop_up_msg(this, langSession.getPrefsData(
                    LanguageConstants.PLEASE_TRY_AFTER_SOME_TIME, this.getString(
                        R.string.please_try_after_some_time
                    )
                ))
            }
            else
            {
                pop_up_msg(this, it.toString())
            }
        }
    }

    private fun taxModeListener(taxCalModeItem:ArrayList<TaxCalModleItem>)
    {
        binding.progress.visibility = View.VISIBLE
        viewModel.gettaxModeListener(state_cd, regn_no,getTaxMode(taxCalModeItem),getPurCode(taxCalModeItem), binding.purposeSpinner.selectedItem.toString())
        viewModel.vahanresponsetaxMode.observe(this)
        {
            try
            {
                if (it != null)
                {
                    taxBreakUpDetails = it
                    calcuation(taxCalModeItem,it)
                }
                binding.progress.visibility = View.GONE
            }
            catch (error: Exception)
            {
                error.printStackTrace()
                binding.progress.visibility = View.GONE
                pop_up_msg(this, langSession.getPrefsData(
                    LanguageConstants.PLEASE_TRY_AFTER_SOME_TIME, this.getString(
                        R.string.please_try_after_some_time
                    )
                ))
            }
        }
        viewModel.errorMessagetaxMode.observe(this) {

            binding.progress.visibility = View.GONE
            if (it != null) {
                if (it != "")
                {
                    if(it.toString().equals("Error"))
                    {
                        pop_up_msg(this,langSession.getPrefsData(
                            LanguageConstants.UNABLE_TO_CALCULATE_THE_TAX, this.getString(
                                R.string.unable_to_calculate_the_tax
                            )
                        ))
                    }
                    else
                    {
                        pop_up_msg(this, it)
                    }
                    nodata()
                }
            }

        }
    }


    private fun beforepayment(taxBreakUpDetails: CalculateTaxResponse)
    {
        binding.progress.visibility = View.VISIBLE
        viewModel.postbeforepaymentone(taxBreakUpDetails)
        viewModel.beforepaymentresponse.observe(this) {
            try
            {
                binding.progress.visibility = View.GONE
                startFeeActivity(it.returnUrl)
            }
            catch (error: Exception)
            {
                error.printStackTrace()
                binding.progress.visibility = View.GONE
                pop_up_msg(this, langSession.getPrefsData(
                    LanguageConstants.PLEASE_TRY_AFTER_SOME_TIME, this.getString(
                        R.string.please_try_after_some_time
                    )
                ))
            }
        }

        viewModel.errorMessagebp.observe(this) {
            try
            {
                binding.progress.visibility = View.GONE
                if(it.equals("Error",true))
           {
               pop_up_msg(this,langSession.getPrefsData(
                   LanguageConstants.UNABLE_TO_CALCULATE_THE_TAX, this.getString(
                       R.string.unable_to_calculate_the_tax
                   )
               ))

           }
                else
           {
               pop_up_msg(this, it.toString())
           }
            }
            catch (error: Exception)
            {
                error.printStackTrace()
                binding.progress.visibility = View.GONE
                pop_up_msg(this, langSession.getPrefsData(
                    LanguageConstants.PLEASE_TRY_AFTER_SOME_TIME, this.getString(
                        R.string.please_try_after_some_time
                    )
                ))
            }
        }
    }


    fun pop_up_msg(context: Context?, message: String?) {

        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView
        txt_dialog.text = message

        var langSession = LanguageKeySession(context)
        parivahan.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }
        d.show()

    }

    private fun startFeeActivity(url: String)
    {
        try
        {
            try
                {
                    SaveVahanlog.SaveVahanLogService(this, rcDetails, isFaceless, " ", VContant.Tax_PURPOSE_CODE, regn_no.substring(0, 4))
                }
                catch (e:Exception)
                {
                    e.printStackTrace()
                }

            val intent = Intent(this, TaxPaymentActivity::class.java)
            intent.putExtra("url", url)
            intent.putExtra("RcDetails", rcDetails)
            startActivity(intent)
            finish()
        }
        catch (e: Exception)
        {

        }
    }

    private fun vehicledetails()
    {
        try
        {
            if (rcDetails == null)
            {
                return
            }
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", regn_no)
            intent.putExtra("RcDetails", rcDetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, false);
            intent?.putExtra(VContant.NEXGEN_addahar_name, "NA");
            intent?.putExtra(VContant.NEXGEN_addahar_address, "NA");
            startActivity(intent)
        }
        catch (e: Exception)
        {
            pop_up_msg(this, langSession.getPrefsData(
                LanguageConstants.PLEASE_TRY_AFTER_SOME_TIME, this.getString(
                    R.string.please_try_after_some_time
                )
            ))
        }

    }

    private fun nodata()
    {
        binding.calculatetax.text = langSession.getPrefsData(
            LanguageConstants.BTN_CALCULATE_TAX, this.getString(
                R.string.calculate_tax
            )
        )
        binding.finalamount.visibility = View.GONE
        binding.tvfinalamount.visibility = View.GONE
        viewModel.errorMessagetaxMode.postValue(null)
        viewModel.ResponsetaxMode.postValue(null)
    }
    private fun calcuation(taxCalModeItem:ArrayList<TaxCalModleItem>,it:CalculateTaxResponse)
    {
        if(taxCalModeItem.size>0)
        {
            for(item in taxCalModeItem.indices)
            {
                var purCode = taxCalModeItem.get(item).pur_CD

                for(i in it.taxGroupDetails.indices)
                {
                    var purGet = it.taxGroupDetails.get(i).pur_CD.toString()

                    if(purCode.equals(purGet,true))
                    {
                        var amount1:Double = it.taxGroupDetails.get(i).amount1
                        var penalty:Double = it.taxGroupDetails.get(i).penalty
                        var fine:Double = it.taxGroupDetails.get(i).fine
                        var tax_AMOUNT:Double = it.taxGroupDetails.get(i).amount
                        var surcharge:Double = it.taxGroupDetails.get(i).surcharge
                        var rebate:Double = it.taxGroupDetails.get(i).rebate
                        var interest:Double = it.taxGroupDetails.get(i).interest
                        var gamount:Double = it.taxGroupDetails.get(i).gamount
                        var tax_UPTO:String = it.taxGroupDetails.get(i).tax_UPTO
                        var tax_FROM:String = it.taxGroupDetails.get(i).tax_FROM
                        var taxItem :TaxCalModleItem = taxCalModeItem.get(item).copy(amount = tax_AMOUNT, status = true, amount1=amount1, penalty = penalty, fine =fine, surcharge = surcharge,
                        rebate = rebate, interest = interest, gamount = gamount, tax_UPTO = tax_UPTO, tax_FROM = tax_FROM)
                        taxCalModeItem.set(item,taxItem)
                        taxDetailsAdapter.notifyItemChanged(item)
                        break
                    }
                }
            }
        }

        binding.finalamount.setText(it.finalTaxAmount.toString())
        binding.finalamount.visibility = View.VISIBLE
        binding.tvfinalamount.visibility = View.VISIBLE
        binding.rvcalculatetax.visibility = View.VISIBLE

        binding.usercharge.visibility = View.VISIBLE
        binding.userchargetv.visibility = View.VISIBLE
        binding.totalTransactionChrg.visibility = View.VISIBLE
        binding.totalTransactionChrgtv.visibility = View.VISIBLE

        binding.userchargetv.setText(it.userChrg.toString())
        binding.totalTransactionChrgtv.setText(it.totalTransactionChrg.toString())
        binding.purposeSpinner.isEnabled = false
        calculatetaxStatus = true
        binding.resetButton.isEnabled = true
        binding.resetButton.alpha = 1f


        var session = VahanSession(this)
        if (session.getCode().equals(VContant.PAY_TAX_ASS_CODE, true))
        {
            binding.calculatetax.visibility = View.GONE
        }
        else
        {
            binding.calculatetax.text = langSession.getPrefsData(
                LanguageConstants.BTN_PAY_NOW, this.getString(
                    R.string.pay_now
                )
            )        }

    }


    fun initRecycle(taxpurdesc: TaxDataFormat)
    {
        try
        {
            if(taxpurdesc.taxPurCdDesc!!.size>0)
            {
                val timePeriodAdapter = TaxSpinerTimePeriodAdapter(this,TaxConstant.timePeriodlist())
                binding.purposeSpinner.adapter = timePeriodAdapter
                binding.taxCalculateRecycleview.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
                taxCalModeItem = getDataForCalculateAdapter(taxpurdesc)
                taxDetailsAdapter = TaxDetailsAdapter(taxCalModeItem,this,this)
                binding.taxCalculateRecycleview.adapter = taxDetailsAdapter
            }
        }
        catch (e:Exception)
        {
         e.printStackTrace()
        }
    }

    fun getDataForCalculateAdapter(taxpurdesc: TaxDataFormat):ArrayList<TaxCalModleItem>
    {
        var taxCalList: ArrayList<TaxCalModleItem>? = ArrayList<TaxCalModleItem>()
        for(item in taxpurdesc.taxPurCdDesc!!.indices)
        {
            if(taxpurdesc.taxPurCdDesc[item].Pur_code.equals("81"))
            {
                var  listTaxModes =  ArrayList<TaxModes>()
                listTaxModes.add(TaxModes("YEARLY","Y"))

                var timePeriod:String = binding.purposeSpinner.selectedItem.toString()
                var taxCalModle = TaxCalModleItem(0.0,0.0,0.0,false,0.0,0.0,0.0,0.0,0.0,0.0,"",taxpurdesc.taxPurCdDesc[item].descr,"0","",listTaxModes,taxpurdesc.taxPurCdDesc[item].Pur_code,timePeriod.toInt())
                taxCalList?.add(taxCalModle)
            }
            else
            {
                var timePeriod:String = binding.purposeSpinner.selectedItem.toString()
                var taxCalModle = TaxCalModleItem(0.0,0.0,0.0,false,0.0,0.0,0.0,0.0,0.0,0.0,"",taxpurdesc.taxPurCdDesc[item].descr,"0","",taxpurdesc.taxPurCdDesc[item].listTaxModes,taxpurdesc.taxPurCdDesc[item].Pur_code,timePeriod.toInt())
                taxCalList?.add(taxCalModle)
            }
        }
        return taxCalList!!
    }


    //for taxMode-->
    override fun onTaxModeUpdate(pos: Int,taxMode:String)
    {
        var item :TaxCalModleItem = taxCalModeItem.get(pos).copy(tax_MODE = taxMode)
        taxCalModeItem.set(pos,item)
        taxDetailsAdapter.notifyItemChanged(pos)

    }

    // for Time Period-->
    override fun onTimePeriodUpdate(pos: Int, timePersion: String)
    {

    }


    fun confirmDiloge(context: Context, message: String?)
    {
        val d = Dialog(context)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView
        var langSession = LanguageKeySession(context)
        tv_title.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))
        cancle.text = langSession.getPrefsData(LanguageConstants.VAHAN_BTN_CANCEL, context.getString(R.string.cancel))
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            taxModeListener(taxCalModeItem)
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    fun paymentCofirm(context: Context, message: String?)
    {
        val d = Dialog(context)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView
        txt_dialog.text = message

        var langSession = LanguageKeySession(context)
        tv_title.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))
        cancle.text = langSession.getPrefsData(LanguageConstants.VAHAN_BTN_CANCEL, context.getString(R.string.cancel))
        ok_button.setOnClickListener {
            d.dismiss()
            taxBreakUpDetails?.let { beforepayment(it) }
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    fun getRcDetails(it:OwnerDetailPuccPermit?)
    {
        try
        {
            binding.parentLinear.visibility = View.VISIBLE
          //  owmnerDetails = it
            rcDetails = TaxOwnerConvertRcDetails(it!!)
            binding.ownerName.setText(it.owner_name)
            binding.selectvehicleclass.setText(it.vh_class_desc.toString())

            if(it.latesttaxdetails != null)
            {
                binding.selecttaxupto.text = it.latesttaxdetails!!.tax_upto.toString()
                binding.selectreceiptDate.setText(it.latesttaxdetails!!.rcpt_dt.toString())

            }
            else
            {
                binding.selecttaxupto.text = "--"
                binding.selectreceiptDate.setText("--")

            }
            binding.progress.visibility = View.GONE

            if(!DashUtils.is_Null(it.permitDetailDto?.permitType))
            {
                binding.perType.text = it.permitDetailDto?.permitType
            }
            else
            {
                binding.permitTypeLinear.visibility = View.INVISIBLE
            }
            if(!DashUtils.is_Null(it.latesttaxdetails?.tax_from.toString()))
            {
                binding.tFrom.text = it.latesttaxdetails?.tax_from.toString()
            }
            else
            {
                binding.tFrom.text = "--"
            }
            if(!DashUtils.is_Null(it.latesttaxdetails?.tax_amt.toString()))
            {
                binding.currentTaxAmount.text = it.latesttaxdetails?.tax_amt.toString()
            }
            else
            {
                binding.currentTaxAmount.text = "--"
            }
            initRecycle(taxpurdesc)
        }
        catch (error: Exception)
        {
            error.printStackTrace()
            binding.progress.visibility = View.GONE
            pop_up_msg(this, langSession.getPrefsData(
                LanguageConstants.PLEASE_TRY_AFTER_SOME_TIME, this.getString(
                    R.string.please_try_after_some_time
                )
            ))
        }

    }


}



package com.nic.mparivahan.VahanServices.RenewalOfPermit

import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Paint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import android.view.View
import android.view.View.VISIBLE
import android.widget.AdapterView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_renewal_of_permit1
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicateFitnessService
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessReprositry.VahanDupFitnessRespository
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFactoryFitnessCertificate
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle.VahanFitessViewModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.PermitAdapter.TemPermitPeriodModeAdapter
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataModel.RPDataModel
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataRepository.RPDataRepository
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataServices.RPDataFactoryService
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataServices.RPDataService
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataViewModel.RPDataViewModel
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.getPeriodString
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.ActivityRenewalOfPermitMainScreenBinding

class RenewalOfPermitMainScreen : AppCompatActivity() {
    lateinit var binding: ActivityRenewalOfPermitMainScreenBinding
    lateinit var rpDataViewModel: RPDataViewModel
    lateinit var rpDataService: RPDataService
    lateinit var pDialog: ProgressDialog
    lateinit var fitnessDraftViewModle: VahanFitessViewModle
    lateinit var fitnessService: DuplicateFitnessService
    lateinit var pmtNo:String
    lateinit var validFrom:String
    lateinit var validUpto:String
    lateinit var permitType:String
     lateinit var permitCategory:String
    lateinit var yearlyMode:String
    lateinit var period:String
     lateinit var servicesType:String
    lateinit var natureOfGOods:String
    lateinit var goods:String
    lateinit var office:String
    lateinit var languageKeySession: LanguageKeySession
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false
    var rpModel:RPDataModel? = null

    override fun onBackPressed()
    {
        VUtility.exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )

    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN)
        {
            if (keyCode == KeyEvent.KEYCODE_BACK)
            {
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
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_renewal_of_permit_main_screen)
        binding= ActivityRenewalOfPermitMainScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        rpDataService=RPDataService.getInstance(this)
        fitnessService = DuplicateFitnessService.getInstance(this)
        languageKeySession = LanguageKeySession(this)

        vahan_renewal_of_permit1(this,binding)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageKeySession.getPrefsData(
            LanguageConstants.label_challan_please_wait, this.getString(
                R.string.loading_msg
            )
        ))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        off_code         =     intent.getStringExtra("off_code").toString()
        isFaceless       =     intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name      =     intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address   =     intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number        =     intent.getStringExtra("RC").toString()
        rcdetails        =     intent.getSerializableExtra("RcDetails") as NrvDetails
        binding.goodDetail.visibility= VISIBLE
        binding.topHolder.mvvmBack.setOnClickListener(View.OnClickListener {
            VUtility.exitAppPopUp(
                this, languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE, this.getString(
                        R.string.are_you_sure_you_want_to_leave
                    )
                )
            )

        })
        languageKeySession = LanguageKeySession(this)
        binding.vehicleNumberTv.text = languageKeySession.getPrefsData(LanguageConstants.VEHICLE_NO2, "Vehicle No.:")+" "+rc_number
        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        binding.vehicleView.setPaintFlags(binding.vehicleView.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)
        binding.vehicleView.setOnClickListener(View.OnClickListener {

            var intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        })

        rpDataViewModel = ViewModelProvider(this,RPDataFactoryService(
            RPDataRepository(rpDataService)
        )).get(RPDataViewModel::class.java)

        fitnessDraftViewModle = ViewModelProvider(this, VahanFactoryFitnessCertificate(
            VahanDupFitnessRespository(fitnessService)
        )
        ).get(VahanFitessViewModle::class.java)

        try
        {
            pDialog.show()
            fitnessDraftViewModle.getTempPermitDetails(this,rc_number,rcdetails.state_cd,rcdetails.rc_off_cd.toString())
            rpDataViewModel.getRPData(rc_number,rcdetails.state_cd.toString(),rcdetails.rc_off_cd.toString())
        }
        catch (e: Exception)
        {
            e.printStackTrace()
        }


        fitnessDraftViewModle.tempDetailsLiveData.observe(this) {
            Log.e("tempRenew223", "entered in temp")
            try
            {
                pDialog.dismiss()
                if(it.apiMessage?.statusCode==200)
                {
                    var natureOfGoods = it.data?.natureOfGoods
                    natureOfGoods?.add(0,"Select Nature of Goods")
                    var natureAdapter = TemPermitPeriodModeAdapter(this, natureOfGoods)
                    binding.natureGoodSpinner.adapter = natureAdapter

                    if(it.data?.goodsType==null)
                    {
                        var Goods = ArrayList<String>()
                        Goods?.add(0,"Select Goods")
                        var goodsAdapter = TemPermitPeriodModeAdapter(this, Goods)
                        binding.goodsSpinner.adapter = goodsAdapter
                    }
                    else
                    {
                        var Goods = it.data?.goodsType as kotlin.collections.ArrayList<String>
                        Goods?.add(0,"Select Goods")
                        var goodsAdapter = TemPermitPeriodModeAdapter(this, Goods)
                        binding.goodsSpinner.adapter = goodsAdapter
                    }
                }
                else
                {

                }
            }
            catch (e: Exception)
            {
                e.printStackTrace()
            }
        }
        fitnessDraftViewModle.tempDetailsLiveDataError.observe(this) {

            pDialog.dismiss()
        }


        rpDataViewModel.rpDataViewModelSuceess.observe(this) {
            try
            {
                pDialog.dismiss()
                if (it.apiMessage?.statusCode == 200)
                {
                    rpModel = it
                    pmtNo = it.data?.pmtNo.toString()
                    validFrom= it.data?.validFrom.toString()
                    validUpto= it.data?.validUpto.toString()
                    permitType=it.data?.pmtType.toString()
                    permitCategory=it.data?.pmtCatg.toString()
                    yearlyMode= it.data?.periodMode.toString()
                    period= it.data?.period.toString()
                    office= it.data?.allotmentOffice.toString()
                    servicesType=it.data?.serviceType.toString()
                    binding.permitNo.setText(it.data?.pmtNo)
                    binding.permitValidFrom.setText(it.data?.validFrom)
                    binding.permitValidUpto.setText(it.data?.validUpto)

                    binding.periodEnter.setText(it.data?.period.toString())

                    var permiType = ArrayList<String>()
                    permiType?.add(0, it.data?.permitTypeDescr.toString())
                    var permitTypeAdapter = TemPermitPeriodModeAdapter(this, permiType)
                    binding.permitTypeSpinner.adapter = permitTypeAdapter

                    var permiCatg = ArrayList<String>()
                    permiCatg?.add(0, it.data?.permitCatgDescr.toString())
                    var permiCatgAdapter = TemPermitPeriodModeAdapter(this, permiCatg)
                    binding.permitCategorySpinner.adapter = permiCatgAdapter


                    var yearlyMode = ArrayList<String>()
                    yearlyMode?.add(0, getPeriodString(it.data?.periodMode.toString()))
                    var yearlyModeAdapter = TemPermitPeriodModeAdapter(this, yearlyMode)
                    binding.yearlyModeSpinner.adapter = yearlyModeAdapter


                    binding.periodEnter.setText(it.data?.period.toString())
                    var allotmentOffice = ArrayList<String>()
                    allotmentOffice?.add(0, it.data?.allotmentOffice.toString())
                    var allotmentOfficeAdapter = TemPermitPeriodModeAdapter(this, allotmentOffice)
                    binding.allotmentOfficeTxtSpinner.adapter = allotmentOfficeAdapter

                       var servicesType = ArrayList<String>()
                    servicesType?.add(0, it.data?.serviceTypeDescr.toString())
                    var servicesTypeAdapter = TemPermitPeriodModeAdapter(this, servicesType)
                  binding.servicesTypeSpinner.adapter = servicesTypeAdapter
                }
                else
                {
                    VContant.validate_close(this,it.apiMessage?.message)
                    binding.idNextService.isEnabled = false
                    binding.reset.isEnabled = false
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


        rpDataViewModel.rpDataViewModelError.observe(this) {

            pDialog.dismiss()
        }
        binding.natureGoodSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                )
                {
                    natureOfGOods = binding.natureGoodSpinner.selectedItem.toString()
                    if(binding.natureGoodSpinner.selectedItemPosition==0)
                    {

                    }
                    else
                    {
                        pDialog.show()
                        fitnessDraftViewModle.forGoodsType(this@RenewalOfPermitMainScreen,binding.natureGoodSpinner.selectedItem.toString(),rcdetails.state_cd.toString())
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }
        binding.goodsSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                )
                {
                    goods = binding.goodsSpinner.selectedItem.toString()
                    if (goods.equals("other",ignoreCase = true))
                    {
                        binding.goodDetail.visibility = View.VISIBLE
                    }
                    else
                    {
                        binding.goodDetail.visibility = View.GONE
                    }
                }
                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }

        binding.allotmentOfficeTxtSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                )
                {
                    office= binding.allotmentOfficeTxtSpinner.selectedItem.toString()
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }


        fitnessDraftViewModle.goodsTypeLiveData.observe(this)
        {
            pDialog.dismiss()
            if(it.apiMessage.statusCode==200)
            {
                var Goods = it.data?.goodsType as kotlin.collections.ArrayList<String>
                Goods?.add(0,"Select Goods")
                var goodsAdapter = TemPermitPeriodModeAdapter(this, Goods)
                binding.goodsSpinner.adapter = goodsAdapter
            }
            else
            {

            }
        }

        binding.idNextService.setOnClickListener {
            if(binding.natureGoodSpinner.selectedItemPosition == 0)
            {

                Toast.makeText(this,languageKeySession.getPrefsData(
                    LanguageConstants.PLEASE_SELECT_NATURE_OF_GOODS, this.getString(
                        R.string.please_select_nature_of_goods
                    )
                ), Toast.LENGTH_SHORT).show()
             }
            else if(binding.goodsSpinner.selectedItemPosition == 0)
            {

                Toast.makeText(this,languageKeySession.getPrefsData(
                    LanguageConstants.PLEASE_SELECT_NATURE_OF_GOODS, this.getString(
                        R.string.please_select_nature_of_goods
                    )
                ), Toast.LENGTH_SHORT).show()
            }
             else if(binding.goodsSpinner.selectedItem.toString().equals("other",true) && binding.goodDetail.length()<3)
            {

                Toast.makeText(this,languageKeySession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_GOODS_DETAILS, this.getString(
                        R.string.please_enter_goods_details
                    )
                ), Toast.LENGTH_SHORT).show()
             }
            else
             {
                try
                {
                    if(pmtNo.isNullOrBlank())
                    {

                    }
                    else
                    {
                        natureOfGOods = binding.natureGoodSpinner.selectedItem.toString()
                        goods = binding.goodsSpinner.selectedItem.toString()
                        var intent = Intent(this, RenewalOfPermitAcitivty::class.java)
                        intent.putExtra("permitNo",pmtNo)
                        intent.putExtra("permitValidFrom",validFrom)
                        intent.putExtra("permitValidUpto",validUpto)
                        intent.putExtra("permitType",permitType)
                        intent.putExtra("permitCategory",permitCategory)
                        intent.putExtra("yearlyMode",yearlyMode)
                        intent.putExtra("period",period)
                        intent.putExtra("allotOffice",office)
                        intent.putExtra("serviceType",servicesType)
                        intent.putExtra("natureOfGoods",natureOfGOods)
                        intent.putExtra("goods",goods)
                        intent.putExtra("region",rpModel?.data?.vmRegionDetailsDto)
                        intent.putExtra("RcDetails", rcdetails)
                        intent.putExtra("RC", rc_number)
                        intent.putExtra("RcDetails", rcdetails)
                        intent.putExtra("off_code", off_code)
                        intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                        intent.putExtra(VContant.NEXGEN_addahar_name, "NA")
                        intent.putExtra(VContant.NEXGEN_addahar_address, "NA")

                        if(goods.equals("other",true))
                        {
                            intent.putExtra("otherGoods",binding.goodDetail.text.toString())

                        }
                        else
                        {
                            intent.putExtra("otherGoods"," ")
                        }
                        intent.putExtra("regNo",rcdetails.rc_regn_no)
                        startActivity(intent)
                    }

                }
                catch (e:Exception)
                {

                }
             }
        }
    }
}
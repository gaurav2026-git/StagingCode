package com.nic.mparivahan.VahanServices.RenewalOfPermit

import android.annotation.SuppressLint
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Paint
import android.os.Build
import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_renewal_of_permit2
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPAdapter.RegioAdapter
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataModel.VmRegionDetailsDto
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftModel.RPSaveToDraftModel
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftRepository.RPSaveToDraftRepository
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftService.RPSaveToDraftFactoryService
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftService.RPSaveToDraftService
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftViewModel.RPSaveToDraftViewModel
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.RC_PERMIT_RENEWAL_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.validate
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility.Companion.exitAppPopUp
import com.nic.mparivahan.VahanServices.VahanView.VahanCommonConfirmationScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.ActivityRenewalOfPermitBinding

class RenewalOfPermitAcitivty : AppCompatActivity(), RegionInterface {
    lateinit var binding: ActivityRenewalOfPermitBinding
    lateinit var rpSaveToDraftViewModel: RPSaveToDraftViewModel
    lateinit var rpsavetodraftService: RPSaveToDraftService
    lateinit var pDialog: ProgressDialog
    lateinit var permitNo: String
    lateinit var permitValidFrom: String
    lateinit var permitValidUpto: String
    lateinit var period: String
    lateinit var allotmentOffice: String
    lateinit var permitType: String
    lateinit var permitCategory: String
    lateinit var servicesType: String
    lateinit var yearlyMode: String
    lateinit var natureOfGOods: String
    lateinit var goods: String
    lateinit var otherGoods: String
    lateinit var regNo: String
    lateinit var languageKeySession: LanguageKeySession
    lateinit var reginAdapter: RegioAdapter
    var region: com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataModel.VmRegionDetailsDto? =
        null
    var reginHashArray: ArrayList<HashMap<String, String>> = ArrayList<HashMap<String, String>>()
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false
    var regin_code: String = ""

    override fun onBackPressed() {
        //super.onBackPressed()
        exitAppPopUp(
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
                exitAppPopUp(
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
        binding = ActivityRenewalOfPermitBinding.inflate(layoutInflater)
        setContentView(binding.root)
        rpsavetodraftService = RPSaveToDraftService.getInstance(this)
        vahan_renewal_of_permit2(this, binding)
        pDialog = ProgressDialog(this)
        languageKeySession = LanguageKeySession(this)

        pDialog.setMessage(
            languageKeySession.getPrefsData(
                LanguageConstants.label_challan_please_wait, this.getString(
                    R.string.loading_msg
                )
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        permitNo = intent.getStringExtra("permitNo")!!
        permitValidFrom = intent.getStringExtra("permitValidFrom")!!
        permitValidUpto = intent.getStringExtra("permitValidUpto")!!
        permitType = intent.getStringExtra("permitType")!!
        permitCategory = intent.getStringExtra("permitCategory")!!
        yearlyMode = intent.getStringExtra("yearlyMode")!!
        period = intent.getStringExtra("period")!!
        allotmentOffice = intent.getStringExtra("allotOffice")!!
        servicesType = intent.getStringExtra("serviceType")!!
        natureOfGOods = intent.getStringExtra("natureOfGoods")!!
        goods = intent.getStringExtra("goods")!!
        otherGoods = intent.getStringExtra("otherGoods")!!
        regNo = intent.getStringExtra("regNo")!!
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()

        region =
            intent.getSerializableExtra("region") as com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataModel.VmRegionDetailsDto
        binding.reginRecycle.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        try {
            if (region!!.region != null) {
                if (region!!.region?.size!! > 0) {
                    regionList(region!!, binding)
                } else {
                    binding.areaDetailsLayout.visibility = View.GONE
                    binding.areaSelectedDetails.visibility = View.GONE
                }
            } else {
                binding.areaDetailsLayout.visibility = View.GONE
                binding.areaSelectedDetails.visibility = View.GONE
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        rpSaveToDraftViewModel = ViewModelProvider(
            this, RPSaveToDraftFactoryService(
                RPSaveToDraftRepository(rpsavetodraftService)
            )
        )[RPSaveToDraftViewModel::class.java]



        binding.topHolder.mvvmBack.setOnClickListener {
            exitAppPopUp(
                this, languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE, this.getString(
                        R.string.are_you_sure_you_want_to_leave
                    )
                )
            )
        }

        binding.vehicleNumberTv.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        ) + " " + rc_number
        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        binding.vehicleView.paintFlags = binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        binding.vehicleView.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        }
        binding.idNextService.setOnClickListener {

            if (reginHashArray.size > 0 && binding.areaSelected.text.toString().length < 2) {

                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.PLEASE_SELECT_THE_AREA, this.getString(
                            R.string.please_select_the_area
                        )
                    ), Toast.LENGTH_SHORT
                ).show()
            } else {
                try {
                    pDialog.show()
                    val rpSaveoDraftData = RPSaveToDraftModel(
                        "",
                        permitValidFrom,
                        permitValidUpto,
                        "",
                        rcdetails.rc_chasi_no?.substring(rcdetails.rc_chasi_no?.length!!.minus(5))
                            .toString(),
                        1,
                        goods,
                        "",
                        binding.purposeOfJourney.text.toString(),
                        off_code.toInt(),
                        Contstant.getCurrenTime(),
                        binding.enterParking.text.toString(),
                        permitCategory.toInt(),
                        permitNo,
                        permitType.toInt(),
                        arrayListOf(RC_PERMIT_RENEWAL_PURPOSE_CODE.toInt()),
                        "",
                        regin_code,
                        regNo,
                        "",
                        "",
                        servicesType,
                        rcdetails.state_cd.toString(),
                        permitValidFrom,
                        permitValidUpto,
                    )
                    rpSaveToDraftViewModel.rpSaveToDraft(rpSaveoDraftData)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
            rpSaveToDraftViewModel.rpSavetoDraftSuccess.observe(this)
            {
                pDialog.dismiss()
                if (it.apiMessage.statusCode == 200) {
                    val intent = Intent(this, VahanCommonConfirmationScreen::class.java)
                    intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.PERMIT_RENEWAL_CODE)
                    intent.putExtra(VContant.PERMIT_RENEWAL_CODE, it.data)
                    intent.putExtra(VContant.APP_NO, it.data.applNo)
                    intent.putExtra("state_code", rcdetails?.state_cd)
                    intent.putExtra("rc_number", rc_number)
                    intent.putExtra(VContant.PURPOSE_CODE, VContant.RC_PERMIT_RENEWAL_PURPOSE_CODE)
                    intent.putExtra("off_code", off_code)
                    intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                    intent.putExtra("RC", rc_number)
                    intent.putExtra("RcDetails", rcdetails)
                    intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                    intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                    startActivity(intent)
                    finishAffinity()
                } else {
                    validate(this, it.apiMessage.developerMessage.toString())
                }
            }

        }


        binding.reset.setOnClickListener {
            binding.enterParking.setText("")
            binding.purposeOfJourney.setText("")

        }
    }

    fun regionList(region: VmRegionDetailsDto, binding: ActivityRenewalOfPermitBinding) {
        if (region != null) {
            reginHashArray.clear()
            val regionList: ArrayList<String> = region.region as ArrayList<String>
            val regionCdList: ArrayList<Int> = region.regionCd as ArrayList<Int>
            if (regionList != null) {
                for (item in regionList.indices) {
                    val rhash = HashMap<String, String>()
                    rhash.clear()
                    rhash.put("Regin", regionList[item])
                    rhash.put("ReginCd", regionCdList[item].toString())
                    rhash.put("Status", "0")

                    reginHashArray.add(rhash)
                }
                if (regionList.size > 0) {
                    reginAdapter = RegioAdapter(reginHashArray, this)
                    binding.reginRecycle.adapter = reginAdapter
                } else {
                    binding.reginRecycle.visibility = View.GONE
                }
            } else {
                binding.areaDetailsLayout.visibility = View.GONE
            }
        } else {
            binding.areaDetailsLayout.visibility = View.GONE

        }

    }

    override fun update(position: Int, status: Int) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                reginHashArray[position].replace("Status", status.toString())
            } else {
                reginHashArray[position].put("Status", status.toString())
            }
            reginAdapter.notifyDataSetChanged()
            areaSelected(reginHashArray)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    @SuppressLint("SetTextI18n")
    fun areaSelected(reginList: ArrayList<HashMap<String, String>>) {
        var totalnumber = 0
        var regin_name = ""
        for (item in reginList.indices) {
            if (reginList[item].get("Status").equals("1")) {
                totalnumber++
                regin_name = regin_name + "\n" + " " + reginList[item].get("Regin")
                regin_code = reginList[item].get("ReginCd") + "," + regin_code
            }

        }
        if (totalnumber > 0) {
            binding.seclectedArea.text = "Total number of selected area : $totalnumber \n$regin_name"
        } else {
            binding.seclectedArea.text = ""
        }
    }
}
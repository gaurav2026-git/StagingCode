package com.nic.mparivahan.VahanServices.VahanView

import android.annotation.SuppressLint
import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_details_for_rc_particulara
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.FeesDetailsScreen
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanMandalAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.TalukaDtoResponseModal
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.RcPartucalarLayoutBinding

class VahanDetailsForRcParticulara : AppCompatActivity() {
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var binding: RcPartucalarLayoutBinding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var pDialog: ProgressDialog
    var off_code: String? = "0"
    var isFaceless: Boolean = false
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    lateinit var finalOffCodeValue: String

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.rc_partucalar_layout)
        binding = RcPartucalarLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_details_for_rc_particulara(this, binding)
        retrofitService = VahanProService.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitService))
        )[VahanProViewModle::class.java]
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        binding.vehicleNumber.text = "Vehicle Details"
        binding.topHolder.vahanServiceLable.text =
            LanguageChange.changeMultiLang(this, "RC Particulars against Fee")

        try {
            pDialog.show()
            viewModel.getTalukaForAp(
                this,
                VContant.RCPARTICULAR_PURPOSE_CODE,
                rc_number,
                rcdetails.state_cd!!
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
        if (rcdetails != null) {
            try {
                off_code = rcdetails.rc_off_cd.toString()
                fillData(rc_number, rcdetails)
                setPermitData()
                if (aadhar_name.equals("NA") && aadhar_address.equals("NA")) {
                    binding.demogrphicDetails.visibility = View.GONE
                } else if (aadhar_name.equals("NA") && !aadhar_address.equals("NA")) {
                    binding.ownerNameTextview.visibility = View.GONE
                    binding.txtKycOwnerName.visibility = View.GONE
                    binding.txtCurrentAdd.text = aadhar_address
                } else {
                    binding.txtKycOwnerName.text = aadhar_name
                    binding.txtCurrentAdd.text = aadhar_address
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
        setClickListner()
        binding.nextButton.setOnClickListener {
            if (binding.mandalLl.visibility == View.VISIBLE && binding.mandalSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    "Please select the mandal name",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                finalOffCodeValue = off_code.toString()
                if (binding.mandalLl.visibility == View.VISIBLE && binding.mandalSpinner.selectedItemPosition > 0) {
                    val mandalOffCd = binding.mandalSpinner.selectedItem as TalukaDtoResponseModal
                    finalOffCodeValue = mandalOffCd.offCd.toString()
                }
                intent = Intent(this, FeesDetailsScreen::class.java)
                intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.RCPARTICULAR_CODE)
                intent.putExtra(VContant.PURPOSE_CODE, VContant.RCPARTICULAR_PURPOSE_CODE)
                intent.putExtra("state_code", rcdetails.state_cd)
                intent?.putExtra("rc_number", rc_number)
                intent?.putExtra("RC", rc_number)
                intent?.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.SERVICE_NAME, "RC Particulars against Fee")
                intent?.putExtra("off_code", finalOffCodeValue)
                intent?.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
                intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
                intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
                startActivity(intent)
                finish()
            }
        }

        binding.topHolder.mvvmBack.setOnClickListener {
            finish()
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }

        viewModel.talukaResponseSucess.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            try {
                if (it.apiMessage.statusCode == 200) {
                    if (it.data.talukaEnabel) {
                        binding.mandalLl.visibility = View.VISIBLE
                        if (it.data.tmTalukDto.size > 0) {
                            val list = it.data.tmTalukDto
                            val selectItem =
                                TalukaDtoResponseModal(0, 0, "", "Select Mandal Name", 0, 0)
                            list.add(0, selectItem)
                            val adapter = VahanMandalAdapter(this, list)
                            binding.mandalSpinner.adapter = adapter
                        }
                    } else {
                        binding.mandalLl.visibility = View.GONE
                    }
                } else {
                    binding.mandalLl.visibility = View.GONE
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModel.talukaResponseFail.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            binding.mandalLl.visibility = View.GONE
        }

    }

    private fun setClickListner() {

        binding.ownerDetails.setOnClickListener {

            if (binding.layoutOwnerDetails.visibility == View.VISIBLE) {
                binding.layoutOwnerDetails.visibility = View.GONE
                binding.downArrowownerDetails.setImageResource(R.drawable.ic_arrow_down)
            } else {
                binding.layoutOwnerDetails.visibility = View.VISIBLE
                binding.downArrowownerDetails.setImageResource(R.drawable.ic_arrow_up)
            }
            binding.layoutVehicleDetails.visibility = View.GONE
            binding.downArrowVehicleDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutPermitDetails.visibility = View.GONE
            binding.downArrowPermitDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutPuccDetails.visibility = View.GONE
            binding.downArrowPuccDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutInsuranceDetails.visibility = View.GONE
            binding.downArrowInsurance.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutFinancerDetails.visibility = View.GONE
            binding.downArrowFinancerDetails.setImageResource(R.drawable.ic_arrow_down)
        }

        binding.vehicleDetailsCv.setOnClickListener {
            if (binding.layoutVehicleDetails.visibility == View.VISIBLE) {
                binding.layoutVehicleDetails.visibility = View.GONE
                binding.downArrowVehicleDetails.setImageResource(R.drawable.ic_arrow_down)
            } else {
                binding.layoutVehicleDetails.visibility = View.VISIBLE
                binding.downArrowVehicleDetails.setImageResource(R.drawable.ic_arrow_up)
            }
            binding.layoutOwnerDetails.visibility = View.GONE
            binding.downArrowownerDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutPermitDetails.visibility = View.GONE
            binding.downArrowPermitDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutPuccDetails.visibility = View.GONE
            binding.downArrowPuccDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutInsuranceDetails.visibility = View.GONE
            binding.downArrowInsurance.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutFinancerDetails.visibility = View.GONE
            binding.downArrowFinancerDetails.setImageResource(R.drawable.ic_arrow_down)
        }

        binding.permitDetailsCv.setOnClickListener {
            if (binding.layoutPermitDetails.visibility == View.VISIBLE) {
                binding.layoutPermitDetails.visibility = View.GONE
                binding.downArrowPermitDetails.setImageResource(R.drawable.ic_arrow_down)
            } else {
                binding.layoutPermitDetails.visibility = View.VISIBLE
                binding.downArrowPermitDetails.setImageResource(R.drawable.ic_arrow_up)
            }
            binding.layoutOwnerDetails.visibility = View.GONE
            binding.downArrowownerDetails.setImageResource(R.drawable.ic_arrow_down)

            binding.layoutVehicleDetails.visibility = View.GONE
            binding.downArrowVehicleDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutPuccDetails.visibility = View.GONE
            binding.downArrowPuccDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutInsuranceDetails.visibility = View.GONE
            binding.downArrowInsurance.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutFinancerDetails.visibility = View.GONE
            binding.downArrowFinancerDetails.setImageResource(R.drawable.ic_arrow_down)
        }

        binding.puccDetailsCv.setOnClickListener {
            if (binding.layoutPuccDetails.visibility == View.VISIBLE) {
                binding.layoutPuccDetails.visibility = View.GONE
                binding.downArrowPuccDetails.setImageResource(R.drawable.ic_arrow_down)
            } else {
                binding.layoutPuccDetails.visibility = View.VISIBLE
                binding.downArrowPuccDetails.setImageResource(R.drawable.ic_arrow_up)
            }
            binding.layoutOwnerDetails.visibility = View.GONE
            binding.downArrowownerDetails.setImageResource(R.drawable.ic_arrow_down)

            binding.layoutVehicleDetails.visibility = View.GONE
            binding.downArrowVehicleDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutPermitDetails.visibility = View.GONE
            binding.downArrowPermitDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutInsuranceDetails.visibility = View.GONE
            binding.downArrowInsurance.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutFinancerDetails.visibility = View.GONE
            binding.downArrowFinancerDetails.setImageResource(R.drawable.ic_arrow_down)
        }

        binding.insuranceDetailsCv.setOnClickListener {
            if (binding.layoutInsuranceDetails.visibility == View.VISIBLE) {
                binding.layoutInsuranceDetails.visibility = View.GONE
                binding.downArrowInsurance.setImageResource(R.drawable.ic_arrow_down)
            } else {
                binding.layoutInsuranceDetails.visibility = View.VISIBLE
                binding.downArrowInsurance.setImageResource(R.drawable.ic_arrow_up)
            }
            binding.layoutOwnerDetails.visibility = View.GONE
            binding.downArrowownerDetails.setImageResource(R.drawable.ic_arrow_down)

            binding.layoutVehicleDetails.visibility = View.GONE
            binding.downArrowVehicleDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutPermitDetails.visibility = View.GONE
            binding.downArrowPermitDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutPuccDetails.visibility = View.GONE
            binding.downArrowPuccDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutFinancerDetails.visibility = View.GONE
            binding.downArrowFinancerDetails.setImageResource(R.drawable.ic_arrow_down)
        }

        binding.financierDetailsCv.setOnClickListener {
            if (binding.layoutFinancerDetails.visibility == View.VISIBLE) {
                binding.layoutFinancerDetails.visibility = View.GONE
                binding.downArrowFinancerDetails.setImageResource(R.drawable.ic_arrow_down)
            } else {
                binding.layoutFinancerDetails.visibility = View.VISIBLE
                binding.downArrowFinancerDetails.setImageResource(R.drawable.ic_arrow_up)
            }

            binding.layoutOwnerDetails.visibility = View.GONE
            binding.downArrowownerDetails.setImageResource(R.drawable.ic_arrow_down)

            binding.layoutVehicleDetails.visibility = View.GONE
            binding.downArrowVehicleDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutPermitDetails.visibility = View.GONE
            binding.downArrowPermitDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutPuccDetails.visibility = View.GONE
            binding.downArrowPuccDetails.setImageResource(R.drawable.ic_arrow_down)
            binding.layoutInsuranceDetails.visibility = View.GONE
            binding.downArrowInsurance.setImageResource(R.drawable.ic_arrow_down)
        }
    }

    @SuppressLint("SetTextI18n")
    private fun fillData(rcNumber: String, rcdetails: NrvDetails) {

        if (!rcdetails.rc_owner_name.isNullOrEmpty()) {
            binding.ownerNameTxt.text = rcdetails.rc_owner_name?.toString()
        } else {
            binding.ownerNameTxt.text = "NA"
        }

        if (!rcdetails.rc_f_name.isNullOrEmpty()) {
            binding.txtRelation.text = rcdetails.rc_f_name?.toString()
        } else {
            binding.txtRelation.text = "NA"
        }
        if (!rcdetails.rc_regn_no.isNullOrEmpty()) {
            binding.vehicleNoEt.text = rcdetails.rc_vh_class_desc?.toString()

        } else {
            binding.vehicleNoEt.text = "NA"

        }

        if (!rcdetails.rc_vch_catg_desc.isNullOrEmpty()) {
            binding.vehicleCatEt.text = rcdetails.rc_vch_catg_desc.toString()

        } else {
            binding.vehicleCatEt.text = "NA"

        }

        if (!rcdetails.rc_maker_desc.isNullOrEmpty()) {
            binding.makerCatEt.text = rcdetails.rc_maker_desc.toString()

        } else {
            binding.makerCatEt.text = "NA"

        }

        if (!rcdetails.rc_maker_model.isNullOrEmpty()) {
            binding.makerModelEt.text = rcdetails.rc_maker_model.toString()

        } else {
            binding.makerModelEt.text = "NA"

        }

        if (!rcdetails.rc_regn_dt.isNullOrEmpty()) {
            binding.registrationDateEt.text = rcdetails.rc_regn_dt.toString()

        } else {
            binding.registrationDateEt.text = "NA"

        }

        if (!rcdetails.rc_fuel_desc.isNullOrEmpty()) {
            binding.fuelTypeEt.text = rcdetails.rc_fuel_desc.toString()

        } else {
            binding.fuelTypeEt.text = "NA"

        }

        if (!rcdetails.rc_norms_desc.isNullOrEmpty()) {
            binding.normsDescEt.text = rcdetails.rc_norms_desc.toString()

        } else {
            binding.normsDescEt.text = "NA"

        }

        if (!DashUtils.is_Null(rcdetails.rc_tax_upto.toString())) {
            binding.vehicleTaxValidEt.text = rcdetails.rc_tax_upto.toString()

        } else {
            binding.vehicleTaxValidEt.text = "NA"


        }


        if (!DashUtils.is_Null(rcdetails.rc_permit_no.toString())) {
            binding.permitNoEt.text = rcdetails.rc_permit_no.toString()
        } else {
            binding.permitNoEt.text = "NA"

        }


        if (!DashUtils.is_Null(rcdetails.rc_permit_issue_dt.toString())) {
            binding.permitIssueDateEt.text = rcdetails.rc_permit_issue_dt.toString()

        } else {
            binding.permitIssueDateEt.text = "NA"

        }

        if (!DashUtils.is_Null(rcdetails.rc_permit_type.toString())) {
            binding.permitTypeEt.text = rcdetails.rc_permit_type.toString()

        } else {
            binding.permitTypeEt.text = "NA"

        }

        if (!DashUtils.is_Null(rcdetails.rc_permit_valid_from.toString())) {
            binding.permitValidFromEt.text = rcdetails.rc_permit_valid_from.toString()

        } else {
            binding.permitValidFromEt.text = "NA"

        }

        if (!DashUtils.is_Null(rcdetails.rc_permit_valid_upto.toString())) {
            binding.permitValidEt.text = rcdetails.rc_permit_valid_upto.toString()

        } else {
            binding.permitValidEt.text = "NA"
        }
        if (!DashUtils.is_Null(rcdetails.rc_np_no.toString())) {
            binding.nationalPermitNoEt.text = rcdetails.rc_np_no.toString()

        } else {
            binding.nationalPermitNoEt.text = "NA"

        }

        if (!rcdetails.rc_np_issued_by.isNullOrEmpty()) {
            binding.nationalPermitIssuedByEt.text = rcdetails.rc_np_issued_by.toString()

        } else {
            binding.nationalPermitIssuedByEt.text = "NA"

        }

        if (!rcdetails.rc_np_upto.isNullOrEmpty()) {
            binding.nationalPermitUptoEt.text = rcdetails.rc_np_upto.toString()

        } else {
            binding.nationalPermitUptoEt.text = "NA"

        }

        if (!DashUtils.is_Null(rcdetails.rc_pucc_no.toString())) {
            binding.puccNoEt.text = rcdetails.rc_pucc_no.toString()

        } else {
            binding.puccNoEt.text = "NA"

        }

        if (!DashUtils.is_Null(rcdetails.rc_pucc_upto.toString())) {
            binding.puccValidUptoEt.text = rcdetails.rc_pucc_upto.toString()

        } else {
            binding.puccValidUptoEt.text = "NA"

        }

        if (!DashUtils.is_Null(rcdetails.rc_insurance_policy_no)) {
            binding.insurancePolicyNoEt.text = rcdetails.rc_insurance_policy_no?.toString()

        } else {
            binding.insurancePolicyNoEt.text = "NA"

        }

        if (!DashUtils.is_Null(rcdetails.rc_insurance_comp)) {
            binding.insuranceCompanyEt.text = rcdetails.rc_insurance_comp?.toString()

        } else {
            binding.insuranceCompanyEt.text = "NA"

        }

        if (!DashUtils.is_Null(rcdetails.rc_insurance_upto)) {
            binding.insuranceValidUptoEt.text = rcdetails.rc_insurance_upto?.toString()

        } else {
            binding.insuranceValidUptoEt.text = "NA"

        }

        if (!DashUtils.is_Null(rcdetails.rc_financer)) {
            binding.financierNameEt.text = rcdetails.rc_financer?.toString()

        } else {
            binding.financierNameEt.text = "NA"

        }

        if (!DashUtils.is_Null(rcdetails.rc_fit_upto)) {
            binding.fitnessValidUptoEt.text = rcdetails.rc_fit_upto?.toString()

        } else {
            binding.fitnessValidUptoEt.text = "NA"

        }
    }

    private fun String.toEditable(): Editable = Editable.Factory.getInstance().newEditable(this)


    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }


    @SuppressLint("SetTextI18n")
    fun setPermitData() {

        if (rcdetails.rc_permit_no.isNullOrEmpty() && rcdetails.rc_permit_issue_dt.isNullOrEmpty() && rcdetails.rc_permit_type.isNullOrEmpty() &&
            rcdetails.rc_permit_valid_from.isNullOrEmpty() && rcdetails.rc_permit_valid_upto.isNullOrEmpty() && rcdetails.rc_np_no.isNullOrEmpty()
            && rcdetails.rc_np_issued_by.isNullOrEmpty() && rcdetails.rc_np_upto.isNullOrEmpty()
        ) {
            binding.perminContant.visibility = View.GONE
        } else {

            if (!rcdetails.rc_permit_no.isNullOrEmpty()) {
                binding.permitNoEt.text = rcdetails.rc_permit_no.toString()
            } else {
                binding.permitNoEt.text = "NA"

            }

            if (!rcdetails.rc_permit_issue_dt.isNullOrEmpty()) {
                binding.permitIssueDateEt.text = rcdetails.rc_permit_issue_dt.toString()

            } else {
                binding.permitIssueDateEt.text = "NA"

            }

            if (!rcdetails.rc_permit_type.isNullOrEmpty()) {
                binding.permitTypeEt.text = rcdetails.rc_permit_type.toString()

            } else {
                binding.permitTypeEt.text = "NA"

            }

            if (!rcdetails.rc_permit_valid_from.isNullOrEmpty()) {
                binding.permitValidFromEt.text = rcdetails.rc_permit_valid_from.toString()

            } else {
                binding.permitValidFromEt.text = "NA"

            }

            if (!rcdetails.rc_permit_valid_upto.isNullOrEmpty()) {
                binding.permitValidEt.text = rcdetails.rc_permit_valid_upto.toString()

            } else {
                binding.permitValidEt.text = "NA"

            }

            if (!rcdetails.rc_np_no.isNullOrEmpty()) {
                binding.nationalPermitNoEt.text = rcdetails.rc_np_no.toString()

            } else {
                binding.nationalPermitNoEt.text = "NA"

            }

            if (!rcdetails.rc_np_issued_by.isNullOrEmpty()) {
                binding.nationalPermitIssuedByEt.text = rcdetails.rc_np_issued_by.toString()

            } else {
                binding.nationalPermitIssuedByEt.text = "NA"

            }

            if (!rcdetails.rc_np_upto.isNullOrEmpty()) {
                binding.nationalPermitUptoEt.text = rcdetails.rc_np_upto.toString()

            } else {
                binding.nationalPermitUptoEt.text = "NA"

            }
        }
    }
}
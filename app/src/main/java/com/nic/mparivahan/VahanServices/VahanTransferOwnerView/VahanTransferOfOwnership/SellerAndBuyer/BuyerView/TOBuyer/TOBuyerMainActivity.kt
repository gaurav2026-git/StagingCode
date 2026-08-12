package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer

import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanEkyc.AadharModle.DoAadhaarResponse
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanMandalAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.TalukaDtoResponseModal
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer.TOBuyerApplication.TOBuyerModel.TOFetchApplicationDetails
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.MultiServiceDraftTO
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerApplicationRepo.TOBuyerApplicationRepo
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerApplicationService.TOBuyerApplicationService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerApplicationService.TOBuyerFactoryService
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerApplicationViewModel.TOBuyerApplicationViewModel
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOStorage.TOBuyerSharedPrefernces
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityTobuyerMainBinding
import androidx.core.view.isVisible

class TOBuyerMainActivity : AppCompatActivity() {
    lateinit var binding: ActivityTobuyerMainBinding

    lateinit var viewModelPurposeTO: TOBuyerApplicationViewModel
    lateinit var retrofitServicePurposeTO: TOBuyerApplicationService
    lateinit var rcdetails: NrvDetails

    var isFaceless: Boolean = false
    lateinit var rc_number: String
    lateinit var off_code: String
    lateinit var chasis_no: String
    lateinit var chasis_no5: String
    lateinit var reg_no: String
    lateinit var office_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    lateinit var languageSession: LanguageKeySession
    lateinit var pDialog: ProgressDialog
    lateinit var applNo: String
    var ToBuyerObject: TOFetchApplicationDetails? = null
    var getAddharrdetails: DoAadhaarResponse? = null
    var multiServiceList: ArrayList<String>? = ArrayList<String>()
    var multiServiceobj: MultiServiceDraftTO? = null
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService

    override fun onBackPressed() {
        VUtility.exitAppPopUp(
            this, languageSession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE, this.getString(
                    R.string.are_you_sure_you_want_to_leave
                )
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTobuyerMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        // LanguageChange.vahanTransferofOwnerShip(this, binding)
        retrofitServicePurposeTO = TOBuyerApplicationService.getInstance(this)
        retrofitService = VahanProService.getInstance(this)
        languageSession = LanguageKeySession(this)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        multiServiceobj =
            intent.getSerializableExtra(VContant.MULTI_SERVICE_DRAFT_OBJ) as MultiServiceDraftTO
        multiServiceList =
            intent.getSerializableExtra(VContant.MULTI_SELECT_SERVICE_ARRAY) as ArrayList<String>?
        applNo = multiServiceobj?.applNo.toString()
        rc_number = rcdetails.rc_regn_no.toString()
        try {
            getAddharrdetails = intent.getSerializableExtra("AadhaarDetails") as DoAadhaarResponse?
            Log.e("getAddharrdetails-ToBuyerMain", getAddharrdetails.toString())

        } catch (e: Exception) {
            e.printStackTrace()
        }
        binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
            LanguageConstants.toBuyerHeader,
            "Transfer of Ownership" + "(Buyer)"
        ).toString()
        binding.topHolder.multiServiceLabel.visibility = View.VISIBLE
        binding.topHolder.multiServiceLabel.text = rc_number
        val strUnderLine = SpannableString(rc_number)
        strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)
        binding.topHolder.multiServiceLabel.text = strUnderLine
        binding.topHolder.multiServiceLabel.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        }
        languageSession = LanguageKeySession(this)
        val vahanSession = VahanSession(this)
        if (vahanSession.getAppoinmentStatus()) {
            binding.rcInd.parentLayout.weightSum = 3f
        }
        VContant.setVisbility(isFaceless, binding.rcInd.appMent)

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            languageSession.getPrefsData(
                LanguageConstants.label_challan_please_wait, this.getString(
                    R.string.loading_msg
                )
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModelPurposeTO = ViewModelProvider(
            this,
            TOBuyerFactoryService(TOBuyerApplicationRepo(retrofitServicePurposeTO))
        ).get(
            TOBuyerApplicationViewModel::class.java
        )
        viewModel =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(retrofitService))
            )[VahanProViewModle::class.java]
        try {
            viewModelPurposeTO.getAppDetails(applNo, false, "", "")
            viewModel.getTalukaForAp(
                this,
                VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE,
                rc_number,
                rcdetails.state_cd!!
            )
        } catch (e: Exception) {
            // Log.e("whatsWrong",e.printStackTrace().toString())
        }

        binding.topHolder.mvvmBack.setOnClickListener {
            VUtility.exitAppPopUp(
                this, languageSession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE, this.getString(
                        R.string.are_you_sure_you_want_to_leave
                    )
                )
            )
        }

        //Mandal Details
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

        viewModelPurposeTO.getApplicantDetailSuccess.observe(this) {

            try {
                ToBuyerObject = it
                binding.newOwnerPurpose.text =
                    checkIfNullForAlte(it.data?.transferOwnershipDto?.reason.toString())
                binding.ownershipType.text =
                    checkIfNullForAlte(it.data?.transferOwnershipDto?.ownerCodeDesc.toString())
                binding.newOwnerCategory.text =
                    checkIfNullForAlte(it.data?.transferOwnershipDto?.ownerCategoryDesc.toString())
                binding.newOwnerName.text =
                    checkIfNullForAlte(it.data?.transferOwnershipDto?.ownerName.toString())
                binding.fatherHusbandName.text =
                    checkIfNullForAlte(it.data?.transferOwnershipDto?.fatherName.toString())
                binding.saleAmount.text =
                    checkIfNullForAlte(it.data?.transferOwnershipDto?.saleAmmount.toString())
                binding.saleDate.text =
                    checkIfNullForAlte(it.data?.transferOwnershipDto?.saleDate.toString())
                binding.mobileNumber.text =
                    checkIfNullForAlte(it.data?.transferOwnershipDto?.mobileNo.toString())
                binding.panNumber.setText(checkIfNullForAlte(it.data?.transferOwnershipDto?.panNo.toString()))
                binding.emailId.setText(checkIfNullForAlte(it.data?.transferOwnershipDto?.emailId.toString()))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        binding.nextPage.setOnClickListener {

            if (binding.emailId.length() > 0 && !UtilityUserAccout.isValidString(binding.emailId.text.toString())) {
                val toast = Toast.makeText(
                    this, languageSession.getPrefsData(
                        LanguageConstants.LABLE_LOG_ENTR_VALID_EMAIL, this.getString(
                            R.string.label_log_entr_valid_email
                        )
                    ), Toast.LENGTH_LONG
                )
                toast.show()
            } else if (binding.mandalLl.isVisible && binding.mandalSpinner.selectedItemPosition == 0) {
                Toast.makeText(
                    this,
                    "Please select the mandal name",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                var finalOffCodeValue = rcdetails.rc_off_cd
                if (binding.mandalLl.isVisible && binding.mandalSpinner.selectedItemPosition > 0) {
                    val mandalOffCd = binding.mandalSpinner.selectedItem as TalukaDtoResponseModal
                    finalOffCodeValue = mandalOffCd.offCd.toString()
                }
                if (isFaceless) {
                    TOBuyerSharedPrefernces(this).saveOwnershipForBuyer(
                        binding,
                        applNo,
                        "A",
                        ToBuyerObject
                    )
                    val intent = Intent(this, AadhaarAddressTO::class.java)
                    intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, multiServiceList)
                    intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiServiceobj)
                    intent.putExtra("stateCd", rcdetails.state_cd)
                    //intent.putExtra("off_code", rcdetails.rc_off_cd)
                    intent.putExtra("off_code", finalOffCodeValue)
                    intent.putExtra(VContant.NEXGEN_isFACELESS, false)
                    intent.putExtra("RcDetails", rcdetails)
                    intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
                    intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
                    intent.putExtra("AadhaarDetails", getAddharrdetails)
                    startActivity(intent)
                } else {
                    TOBuyerSharedPrefernces(this).save_apply_for_transfer_of_ownership(
                        binding,
                        applNo,
                        "M",
                        ToBuyerObject
                    )
                    val intent = Intent(this, AddressDetailToBuyer::class.java)
                    intent.putExtra(VContant.MULTI_SELECT_SERVICE_ARRAY, multiServiceList)
                    intent.putExtra(VContant.MULTI_SERVICE_DRAFT_OBJ, multiServiceobj)
                    intent.putExtra("stateCd", rcdetails.state_cd)
                    //intent.putExtra("off_code", rcdetails.rc_off_cd)
                    intent.putExtra("off_code", finalOffCodeValue)
                    intent.putExtra(VContant.NEXGEN_isFACELESS, false)
                    intent.putExtra("RcDetails", rcdetails)
                    intent?.putExtra(VContant.NEXGEN_addahar_name, "NA");
                    intent?.putExtra(VContant.NEXGEN_addahar_address, "NA");
                    startActivity(intent)
                }
            }
        }

        binding.resetPage.setOnClickListener {
            binding.newOwnerName.text = ""
            binding.fatherHusbandName.text = ""
            binding.saleAmount.text = ""
            binding.panNumber.setText("")
            binding.emailId.setText("")
            binding.mobileNumber.text = ""
        }
    }

    private fun checkIfNullForAlte(toString: String): String {
        return if (toString.equals("null", true) || toString.equals(
                "null",
                true
            ) || DashUtils.is_Null(toString)
        ) {
            ""
        } else {
            toString
        }
    }

}
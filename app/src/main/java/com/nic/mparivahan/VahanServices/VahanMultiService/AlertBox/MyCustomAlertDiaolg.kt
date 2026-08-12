package com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox

import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.util.Log
import android.view.ViewGroup
import android.view.Window
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.widget.AppCompatImageView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Tax.PayTaxActivity
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.VahanAlterationOfVehicle
import com.nic.mparivahan.VahanServices.CompoundingFee.CompoundingFeeActivity
import com.nic.mparivahan.VahanServices.DMS.DmsModle.NonUploaded
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MiscellaneousFeePayment
import com.nic.mparivahan.VahanServices.Nominee.NomineeActivity
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAuthorizationPermit
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RenewalOfPermitMainScreen
import com.nic.mparivahan.VahanServices.SpecialPermit.SPermitBasicDetailActivity
import com.nic.mparivahan.VahanServices.TransferOfPermit.TransferOfPermit
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanMultiService.VahanMultiSelectionScreen
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.HypothecationAdditionActivity
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.HypothecationContinuationActivity
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.HypothecationTerminationActivity
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.RCReleaseActivity
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.TemporaryPermitActivity
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanDuplicateFitnessActivity
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanDuplicatePermitActivity
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanDuplicateRcActivity
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanNocActivity
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanRcCancellationActivity
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanRcSurrenderActivity
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.TOMultiSelectionScreen
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.VahanTransferOfOwnerShipActivity
import com.nic.mparivahan.VahanServices.VahanView.VahanChangeOfAddress
import com.nic.mparivahan.VahanServices.VahanView.VahanDetailsForRcParticulara
import com.nic.mparivahan.VahanServices.VahanView.VahanRegistrationofR
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.VahanUpdateMobiActivity


// class variable
class MyCustomAlertDiaolg {
    companion object {
        fun myCustomAlert(context: Context, list: ArrayList<String>?) {
            var dialog = Dialog(context);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setContentView(R.layout.activity_my_custom_alert_diaolg)
            dialog.getWindow()?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            var dialogButton = dialog.findViewById<AppCompatImageView>(R.id.btnClose)
            var recycle_servie = dialog.findViewById<RecyclerView>(R.id.service_list)
            var rc_service = dialog.findViewById<TextView>(R.id.rc_service)
            var okButton = dialog.findViewById<LinearLayout>(R.id.okbuttondismiss)
            var okbuttontextview = dialog.findViewById<TextView>(R.id.okbuttontextview)

            var langSession = LanguageKeySession(context)
            rc_service.text = langSession.getPrefsData(
                LanguageConstants.rcServices,
                context.getString(R.string.rc_service)
            )

            okbuttontextview.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK,
                context.getString(R.string.ok_text)
            )

            var adapter = AlertDialogAdapter(context, list)
            recycle_servie.hasFixedSize()
            recycle_servie.layoutManager = LinearLayoutManager(context)
            recycle_servie.adapter = adapter
            dialogButton.setOnClickListener {
                dialog.dismiss()
            }
            okButton.setOnClickListener {
                dialog.dismiss()
            }
            dialog.show()
        }

        // Required document list -->
        fun showDocumentList(
            context: Context,
            list: ArrayList<NonUploaded>?,
            rcdetails: NrvDetails,
            serviceSelection_HashMap: HashMap<String, String>,
            isFaceless: Boolean,
            aadhaarName: String,
            aadhaarAddress: String,
            disPlayName: String
        ) {
            val dialog = Dialog(context);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setContentView(R.layout.viewdoclist)
            dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            dialog.window!!.setLayout(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            val recycle_servie = dialog.findViewById<RecyclerView>(R.id.service_list)
            val rc_service = dialog.findViewById<TextView>(R.id.rc_service)
            val closeButton = dialog.findViewById<LinearLayout>(R.id.closeButton)
            val okButton = dialog.findViewById<LinearLayout>(R.id.okbuttondismiss)
            val okbuttontextview = dialog.findViewById<TextView>(R.id.okbuttontextview)
            val closeTv = dialog.findViewById<TextView>(R.id.closetext)
            val service_name = dialog.findViewById<TextView>(R.id.service_name)
            val notes = dialog.findViewById<TextView>(R.id.notes)


            val langSession = LanguageKeySession(context)
            rc_service.text = langSession.getPrefsData(
                LanguageConstants.required_doc_list,
                context.getString(R.string.requiredDoclist)
            )

            okbuttontextview.text = langSession.getPrefsData(
                LanguageConstants.button_proceed,
                context.getString(R.string.proceed)
            )

            closeTv.text = langSession.getPrefsData(
                LanguageConstants.BTN_DL_SERV_CLOSE,
                context.getString(R.string.close)
            )

            notes
                .text = langSession.getPrefsData(
                LanguageConstants.docListNot_dsc,
                context.getString(R.string.docListNot_dsc)
            )


            service_name.text = disPlayName.toString()

            val adapter = AlertDocViewAdapter(context, list)
            recycle_servie.hasFixedSize()
            recycle_servie.layoutManager = LinearLayoutManager(context)
            recycle_servie.adapter = adapter
            closeButton.setOnClickListener {
                (context as Activity).finish()
                dialog.dismiss()
            }
            okButton.setOnClickListener {
                dialog.dismiss()
                redirect_services(
                    context,
                    serviceSelection_HashMap,
                    isFaceless,
                    rcdetails,
                    aadhaarName,
                    aadhaarAddress
                )
            }

            dialog.show()
        }

        fun showDocumentListTO(
            context: Context,
            list: ArrayList<NonUploaded>?,
            rcdetails: NrvDetails,
            serviceSelection_HashMap: HashMap<String, String>,
            isFaceless: Boolean,
            aadhaarName: String,
            aadhaarAddress: String,
            disPlayName: String
        ) {
            val dialog = Dialog(context);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setContentView(R.layout.viewdoclist)
            dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            dialog.window!!.setLayout(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            val recycle_servie = dialog.findViewById<RecyclerView>(R.id.service_list)
            val rc_service = dialog.findViewById<TextView>(R.id.rc_service)
            val closeButton = dialog.findViewById<LinearLayout>(R.id.closeButton)
            val okButton = dialog.findViewById<LinearLayout>(R.id.okbuttondismiss)
            val okbuttontextview = dialog.findViewById<TextView>(R.id.okbuttontextview)
            val service_name = dialog.findViewById<TextView>(R.id.service_name)
            val notes = dialog.findViewById<TextView>(R.id.notes)


            val langSession = LanguageKeySession(context)
            rc_service.text = langSession.getPrefsData(
                LanguageConstants.required_doc_list,
                context.getString(R.string.requiredDoclist)
            )

            okbuttontextview.text = langSession.getPrefsData(
                LanguageConstants.button_proceed,
                context.getString(R.string.proceed)
            )

            notes
                .text = langSession.getPrefsData(
                LanguageConstants.docListNot_dsc,
                context.getString(R.string.docListNot_dsc)
            )


            service_name.text = disPlayName.toString()

            val adapter = AlertDocViewAdapter(context, list)
            recycle_servie.hasFixedSize()
            recycle_servie.layoutManager = LinearLayoutManager(context)
            recycle_servie.adapter = adapter
            closeButton.setOnClickListener {
                (context as Activity).finish()
                dialog.dismiss()
            }
            okButton.setOnClickListener {
                dialog.dismiss()
                var intent: Intent? = null
                intent = Intent(context, TOMultiSelectionScreen::class.java)
                intent.putExtra("RC", rcdetails.rc_regn_no)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra("map", serviceSelection_HashMap)
                intent.putExtra("off_code", rcdetails.rc_off_cd)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhaarName)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhaarAddress)
                context.startActivity(intent)
            }
            dialog.show()
        }


        fun redirect_services(
            context: Context,
            serviceSelection_HashMap: HashMap<String, String>,
            isFaceless: Boolean, rcdetails: NrvDetails, aadhaarName: String, aadhaarAddress: String
        ) {
            Log.d("Service Selection Hash", serviceSelection_HashMap.toString())
            var intent: Intent? = null
            if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_RC)) {
                intent = Intent(context, VahanDuplicateRcActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.CHANGE_OF_ADDRESS)) {
                intent = Intent(context, VahanChangeOfAddress::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.HYPOTHICATION_TERMINATION)) {
                intent = Intent(context, HypothecationTerminationActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_CONTINUATION)) {
                intent = Intent(context, HypothecationContinuationActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_ADDITION)) {
                intent = Intent(context, HypothecationAdditionActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.RCPARTICULAR)) {
                intent = Intent(context, VahanDetailsForRcParticulara::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.NOC)) {
                intent = Intent(context, VahanNocActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_CONTINUATION)) {
                intent = Intent(context, HypothecationContinuationActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_FITNESS)) {
                intent = Intent(context, VahanDuplicateFitnessActivity::class.java)
            }

            if (serviceSelection_HashMap.containsKey(VContant.RC_CANCALATION)) {
                intent = Intent(context, VahanRcCancellationActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.RC_SURRENDER)) {
                intent = Intent(context, VahanRcSurrenderActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_PERMIT)) {
                intent = Intent(context, VahanDuplicatePermitActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.PAY_TAX)) {
                intent = Intent(context, PayTaxActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.PAY_TAXASS)) {
                intent = Intent(context, PayTaxActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.RC_RELEASE)) {
                intent = Intent(context, RCReleaseActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.Temp_Permit)) {
                intent = Intent(context, TemporaryPermitActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.TRANFER_OF_OWNERSHIP)) {
                intent = Intent(context, VahanTransferOfOwnerShipActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.NP_Permit)) {
                intent = Intent(context, RenewalOfNPAuthorizationPermit::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.PERMIT_RENEWAL)) {
                intent = Intent(context, RenewalOfPermitMainScreen::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.COMPOUND_FEE)) {
                intent = Intent(context, CompoundingFeeActivity::class.java)
            }

            if (serviceSelection_HashMap.containsKey(VContant.Nominee_Addition)) {
                intent = Intent(context, NomineeActivity::class.java)
            }

            if (serviceSelection_HashMap.containsKey(VContant.MISELL_PAYMENT)) {
                intent = Intent(context, MiscellaneousFeePayment::class.java)

            }
            if (serviceSelection_HashMap.containsKey(VContant.ALTERATION)) {
                intent = Intent(context, VahanAlterationOfVehicle::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.UPDATE_MOBILE)) {
                intent = Intent(context, VahanUpdateMobiActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.MULTI_SELECT_SERVICE)) {
                intent = Intent(context, VahanMultiSelectionScreen::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.SPEICAL_PERMIT)) {
                intent = Intent(context, SPermitBasicDetailActivity::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.RETENTION_REGISTRATION)) {
                intent = Intent(context, VahanRegistrationofR::class.java)
            }
            if (serviceSelection_HashMap.containsKey(VContant.TRANSFER_OF_PERMIT) || serviceSelection_HashMap.containsKey(
                    VContant.TRANSFER_OF_PERMIT_DEATH_CASE
                ) || serviceSelection_HashMap.containsKey(VContant.TRANSFER_OF_PERMIT_SURRENDER)
            ) {
                intent = Intent(context, TransferOfPermit::class.java)
            }
            intent?.putExtra("RC", rcdetails.rc_regn_no)
            intent?.putExtra("RcDetails", rcdetails)
            intent?.putExtra("map", serviceSelection_HashMap)
            intent?.putExtra("off_code", rcdetails.rc_off_cd)
            intent?.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent?.putExtra(VContant.NEXGEN_addahar_name, "NA")
            intent?.putExtra(VContant.NEXGEN_addahar_address, "NA")
            context.startActivity(intent)
        }

    }
}



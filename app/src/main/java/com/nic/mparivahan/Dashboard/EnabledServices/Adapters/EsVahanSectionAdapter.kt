package com.nic.mparivahan.Dashboard.EnabledServices.Adapters

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant
import com.nic.mparivahan.DLServicesAuth.View.DlServicesMainScreen
import com.nic.mparivahan.Dashboard.EnabledServices.EsActivity
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Dashboard.VehicleServiceHome
import com.nic.mparivahan.Dashboard.ui.DLServiceHome
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.PushNotification.NaxpToKenService
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.Tax.PayTaxActivity
import com.nic.mparivahan.VahanServices.DownloadAppoinForms.DownloadAppoinmentScreen
import com.nic.mparivahan.VahanServices.DownloadAppoinForms.DownloadFormHomeScreen
import com.nic.mparivahan.VahanServices.DownloadAppoinForms.DownloadNocHomeScreen
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DuplicateFitnessCertificateDownload
import com.nic.mparivahan.VahanServices.Nominee.NomineeActivity
import com.nic.mparivahan.VahanServices.Nominee.NomineeMainViewScreen
import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCCertificateDownload
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanApplication
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanVerifyPendingTransaction
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanWithdraw
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.DUPLICATE_FITNESS_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.DUPLICATE_PERMIT_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.RC_CACELLATION_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.RC_PERMIT_RENEWAL_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.RC_RELEASE_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.RC_SURRENDER_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.TRANFER_OF_OWNERSHIP_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.UPDATE_MOBILE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.UPDATE_MOBILE_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanPayment.V_PaymentReceipt
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerBuyerSelectionActivity
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.VahanTransferOfOwnerShipActivity
import com.nic.mparivahan.VahanServices.VahanView.VahanDownloadReceiptActivity
import com.nic.mparivahan.VahanServices.VahanView.VahanMainViewScreen
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.VahanUpdateMobiActivity
import com.nic.mparivahan.VahanServices.updateMobileNo.VahanUpdateMobileActivity
import kotlin.collections.ArrayList

class EsVahanSectionAdapter (private val mList: ArrayList<ArrayList<Enabledservice>>, private val mContext: Context, val State_code:String) :
        RecyclerView.Adapter<EsVahanSectionAdapter.ViewHolder>() {

    var count = "T"
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.vahan_section_item_main, parent, false)

        return ViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int)
    {
        val mModel = mList[position]
        if(mModel != null)
        {
            if(mModel?.size!!>0)
            {
                holder.es_sarathi_service_name.text = getHasValue(mModel.get(0).servSection, mContext)
                holder.recyclerView.setLayoutManager(GridLayoutManager(mContext,4))
                val esVahanAdapter = EsVahanAdapterHome(mModel!!, mContext,State_code.toString())
                holder.recyclerView.adapter = esVahanAdapter
            }
        }
    }

    override fun getItemCount(): Int
    {
            return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
    {
        val es_sarathi_service_name: TextView = itemView.findViewById(R.id.vehicle_title)
        val recyclerView : RecyclerView = itemView.findViewById(R.id.es_vahan_recyclerView)
    }

    fun getHasValue(i: Int, mContext: Context):String
    {
        var langSession = LanguageKeySession(mContext)
        var hasmap = HashMap<Int,String>()
        hasmap.put(0,langSession.getPrefsData(LanguageConstants.common_services, "Common Services").toString())
        hasmap.put(1,langSession.getPrefsData(LanguageConstants.common_services, "Common Services").toString())
        hasmap.put(2,langSession.getPrefsData(LanguageConstants.commercial_services, "Commercial Services").toString())
        hasmap.put(3,langSession.getPrefsData(LanguageConstants.others_vahan, "Others").toString())
        return hasmap.get(i).toString()
    }


}


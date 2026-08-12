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
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Checkpost.CheckPostReceiptStatus
import com.nic.mparivahan.Checkpost.DownloadCheckPostReceipt2
import com.nic.mparivahan.Conts.Contstant.Companion.Nexgendebug
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant
import com.nic.mparivahan.DLServicesAuth.View.DlServicesMainScreen
import com.nic.mparivahan.Dashboard.EnabledServices.EsActivity
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Dashboard.VehicleServiceHome
import com.nic.mparivahan.Dashboard.ui.DLServiceHome
import com.nic.mparivahan.Echallan.*
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.PushNotification.NaxpToKenService
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.DownloadAppoinForms.DownloadFormHomeScreen
import com.nic.mparivahan.VahanServices.FancyServices.*
import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCCertificateDownload
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanApplication
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanVerifyPendingTransaction
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanWithdraw
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanPayment.V_PaymentReceipt
import com.nic.mparivahan.VahanServices.VahanView.VahanDownloadReceiptActivity
import com.nic.mparivahan.VahanServices.VahanView.VahanMainViewScreen
import com.nic.mparivahan.VahanServices.updateMobileNo.VahanUpdateMobileActivity
import kotlin.collections.ArrayList

class OtherServicesAdapterHome(
    private val mList: List<Enabledservice>,
    private val mContext: Context,
    val State_code: String
) :
    RecyclerView.Adapter<OtherServicesAdapterHome.ViewHolder>() {

    var count = "T"
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.es_sarathi_adapter, parent, false)

        return ViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mModel = mList[position]
       // Log.e("Enable_Service --> ",mModel.servCode+" "+mModel.servName)
        holder.es_sarathi_service_name.text = LanguageChange.changeOtherMultiLang(mContext, mModel.servCode, mModel.servName)
        setIcon_of_Service(mModel.servCode, holder)

        holder.layout_es_sarathi.setOnClickListener(View.OnClickListener {

            redirect_to_Service(mModel.servCode, context = mContext,mModel.servName)
        })

    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val es_sarathi_service_name: TextView = itemView.findViewById(R.id.es_sarathi_service_name)
        val layout_es_sarathi: LinearLayout = itemView.findViewById(R.id.layout_es_sarathi)
        val es_image: ImageView = itemView.findViewById(R.id.es_image)
    }

    fun redirect_to_Service(service_code:String,context: Context,name:String)
    {
        if(service_code.equals("2002"))
        {
            var otherServiceViewMore = Intent(context, AvailableFancyNumberStatus::class.java)
            otherServiceViewMore.putExtra("ServiceName",name)
            context.startActivity(otherServiceViewMore)
        }
        if(service_code.equals("2003"))
        {
            var otherServiceViewMore = Intent(context, AuctionStatusActivity::class.java)
            otherServiceViewMore.putExtra("ServiceName",name)
            context. startActivity(otherServiceViewMore)
        }
        if(service_code.equals("2004"))
        {
            var otherServiceViewMore = Intent(context, FancyFeeReceipt::class.java)
            otherServiceViewMore.putExtra("ServiceName",name)
            context.startActivity(otherServiceViewMore)
        }
        if(service_code.equals("2005"))
        {
            var otherServiceViewMore = Intent(context, AllotmentLetterActivity::class.java)
            otherServiceViewMore.putExtra("ServiceName",name)
            context.startActivity(otherServiceViewMore)
        }
        if(service_code.equals("2001"))
        {
            var otherServiceViewMore = Intent(context, PUCCCertificateDownload::class.java)
            otherServiceViewMore.putExtra("ServiceName",name)
            context.startActivity(otherServiceViewMore)
        }

        if(service_code.equals("2007"))
        {
            var otherServiceViewMore = Intent(context, CheckPostReceiptStatus::class.java)
            otherServiceViewMore.putExtra("ServiceName",name)
            context.  startActivity(otherServiceViewMore)
        }
        if(service_code.equals("2008"))
        {
            var otherServiceViewMore = Intent(context, DownloadCheckPostReceipt2::class.java)
            otherServiceViewMore.putExtra("ServiceName",name)
            context.startActivity(otherServiceViewMore)
        }

        if(service_code.equals("2006"))
        {
            var otherServiceViewMore = Intent(context, RunningAuctionActivity::class.java)
            otherServiceViewMore.putExtra("ServiceName",name)
            context.startActivity(otherServiceViewMore)
        }

    }

    fun setIcon_of_Service(service_code: String, holder: OtherServicesAdapterHome.ViewHolder) {
        if (service_code.equals("111")) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_status))

        }
        if (service_code.equals("112")) {

            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_challan_paymnet))

        }
        if (service_code.equals("113")) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_verify))

        }
        if (service_code.equals("114")) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_challan_paymnet))

        }
        if (service_code.equals("115")) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.print_receipt))

        }
    }

}


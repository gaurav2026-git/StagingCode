package com.nic.mparivahan.Dashboard.EnabledServices.Adapters

import android.app.Activity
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
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageChange.Companion.changeVahanMultiLang
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant
import com.nic.mparivahan.DLServicesAuth.View.DlServicesMainScreen
import com.nic.mparivahan.Dashboard.EnabledServices.EsActivity
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Dashboard.VehicleServiceHome
import com.nic.mparivahan.Dashboard.ui.DLServiceHome
import com.nic.mparivahan.Dashboard.ui.Home.VehicleServiceSectionView
import com.nic.mparivahan.Dashboard.ui.VehicleServiceHomeNew
import com.nic.mparivahan.PushNotification.NaxpToKenService
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.DownloadAppoinForms.DownloadAppoinmentScreen
import com.nic.mparivahan.VahanServices.DownloadAppoinForms.DownloadFormHomeScreen
import com.nic.mparivahan.VahanServices.DownloadAppoinForms.DownloadNocHomeScreen
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DuplicateFitnessCertificateDownload
import com.nic.mparivahan.VahanServices.Nominee.NomineeMainViewScreen
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanApplication
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanVerifyPendingTransaction
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanWithdraw
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerBuyerSelectionActivity
import com.nic.mparivahan.VahanServices.VahanView.VahanDownloadReceiptActivity
import com.nic.mparivahan.VahanServices.VahanView.VahanMainViewScreen
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.VahanUpdateMobiActivity
import com.nic.mparivahan.VahanServices.updateMobileNo.VahanUpdateMobileActivity
import kotlin.collections.ArrayList

class EsVahanAdapter (private val mList: ArrayList<Enabledservice>, private val mContext: Context,var State_code:String) :
        RecyclerView.Adapter<EsVahanAdapter.ViewHolder>() {

    var count = "T"
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder
    {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.es_sarathi_adapter, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int)
    {
        var langSession = LanguageKeySession(mContext)
        val mModel = mList[position]
        holder.es_sarathi_service_name.text =  changeVahanMultiLang(mContext,mModel.servCode,mModel.servName)
        if(count == "T" && position == 3)
        {
            holder.es_sarathi_service_name.text = langSession.getPrefsData(LanguageConstants.LABEL_VIEW_MORE, "View More")
            mModel.servCode = "0"
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_view))
        }
        setIcon_of_Service(mModel.servCode,holder)
        holder.layout_es_sarathi.setOnClickListener(View.OnClickListener {

            if(position==3)
            {
                var viewmore = Intent(mContext, VehicleServiceSectionView::class.java)
                viewmore.putExtra("state_code",State_code)
                mContext.startActivity(viewmore)
            }
            else
            {
                redirect_to_Service(mModel.servCode,mContext,State_code)
            }

        })
    }



    override fun getItemCount(): Int {
        if(mList.size > 3)
        {
            count = "T"
            return 4
        }
        else
        {
            count = "F"
            return mList.size
        }
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
    {
        val es_sarathi_service_name: TextView = itemView.findViewById(R.id.es_sarathi_service_name)
        val layout_es_sarathi: LinearLayout = itemView.findViewById(R.id.layout_es_sarathi)
        val es_image: ImageView = itemView.findViewById(R.id.es_image)
    }


    fun redirect_to_Service(service_code:String,context: Context,service_name:String)
    {
        if(service_code.equals(VContant.DUPLICATE_RC_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.DUPLICATE_RC,VContant.DUPLICATE_RC_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)

        }
        else if(service_code.equals(VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.CHANGE_OF_ADDRESS,VContant.CHANGE_OF_ADDRESS_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.HYPOTHECATION_ADDITION,VContant.HYPOTHECATION_ADDITION_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.HYPOTHICATION_TERMINATION,VContant.HYPOTHICATION_TERMINATION_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)

        }
        else if(service_code.equals(VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.HYPOTHECATION_CONTINUATION,VContant.HYPOTHECATION_CONTINUATION_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.RCPARTICULAR_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.RCPARTICULAR,VContant.RCPARTICULAR_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)

        }
        else if(service_code.equals(VContant.NOC_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.NOC,VContant.NOC_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context. startActivity(intent)

        }
        else if(service_code.equals("901"))
        {
            try
            {
                val intent = Intent(mContext, VahanDownloadReceiptActivity::class.java)
                intent.putExtra("service_name",LanguageChange.changeVahanMultiLang(mContext, service_code, service_name))
                mContext.startActivity(intent)
            }
            catch (E:Exception)
            {
                E.printStackTrace()
            }

        }

        else if(service_code.equals("902"))
        {
            try
            {
                val intent = Intent(mContext, VahanVerifyPendingTransaction::class.java)
                mContext.startActivity(intent)

            }
            catch (E: Exception)
            {
                E.printStackTrace()
            }

        }

        else if(service_code.equals("903"))
        {
            try
            {
                val intent = Intent(mContext, DownloadFormHomeScreen::class.java)
                intent.putExtra("service_name",service_name)
                mContext.startActivity(intent)
            }
            catch (E: Exception)
            {
                E.printStackTrace()
            }

        }
        else if(service_code.equals("907"))
        {
            try
            {
                val intent = Intent(mContext, DownloadNocHomeScreen::class.java)
                intent.putExtra("service_name",service_name)
                mContext.startActivity(intent)
            }
            catch (E: Exception)
            {
                E.printStackTrace()
            }

        }
        else if (service_code.equals("910"))
        {
            try
            {
                val intent = Intent(mContext, DuplicateFitnessCertificateDownload::class.java)
                intent.putExtra("service_name",service_name)
                mContext.startActivity(intent)
            }
            catch (E: Exception)
            {
                E.printStackTrace()
            }

        }
        else if(service_code.equals("58") || service_code.equals("101"))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.PAY_TAX,VContant.PAY_TAX_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }

        else if(service_code.equals("906"))
        {
            //paytax Assesment
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.PAY_TAXASS,VContant.PAY_TAX_ASS_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals("102"))
        {
            try
            {
                NaxpToKenService.NapixToken(context)
            }
            catch (e:Exception)
            {

            }
            val intent = Intent(context, VahanWithdraw::class.java)
            context.startActivity(intent)
        }
        else if(service_code.equals("103"))
        {
            try
            {
                NaxpToKenService.NapixToken(context)
            }
            catch (e:Exception)
            {

            }
            val intent = Intent(context, VahanApplication::class.java)
            context.startActivity(intent)
        }

        else if(service_code.equals("104"))
        {
            try
            {
                NaxpToKenService.NapixToken(context)
            }
            catch (e:Exception)
            {

            }
            if(Contstant.Nexgendebug)
            {
                if(State_code.equals("GJ"))
                {
                    var intent  = Intent(context, VahanUpdateMobiActivity::class.java)
                    context.startActivity(intent)
                }
                else
                {
                    val intent = Intent(context, VahanUpdateMobiActivity::class.java)
                    context.startActivity(intent)
                }
            }
            else
            {
                val intent = Intent(context, VahanUpdateMobiActivity::class.java)
                context.startActivity(intent)
            }
        }
        else if(service_code.equals(VContant.RC_CACELLATION_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.RC_CANCALATION,VContant.RC_CANCELLATION_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.RC_SURRENDER_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.RC_SURRENDER,VContant.RC_SURRENDER_RC_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.RC_RELEASE_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.RC_RELEASE,VContant.RC_RELEASE_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.DUPLICATE_PERMIT_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.DUPLICATE_PERMIT,VContant.DUPLICATE_PERMIT_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.DUPLICATE_FITNESS_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.DUPLICATE_FITNESS,VContant.DUPLICATE_FITNESS_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.TempPermit_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.Temp_Permit,VContant.TEMPERMIT_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.RenewalNpAuthorization_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.NP_Permit,VContant.NP_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.TRANFER_OF_OWNERSHIP,VContant.TRANFER_OF_OWNERSHIP_CODE)
            var intent  = Intent(context, SellerBuyerSelectionActivity::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.RC_PERMIT_RENEWAL_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.PERMIT_RENEWAL,VContant.PERMIT_RENEWAL_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.VAHAN_COMPOUNDFEE_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.COMPOUND_FEE,VContant.COMPOUND_FEE_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }

        else if(service_code.equals(VContant.NOMINEE_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.Nominee_Addition,VContant.Nominee_CODE)
            var intent  = Intent(context, NomineeMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.MISELL_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.MISELL_PAYMENT,VContant.MISELL_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.ALTERATION_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.ALTERATION,VContant.ALTERATION_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if(service_code.equals("904"))
        {
            var intent  = Intent(context, DownloadAppoinmentScreen::class.java)
            intent.putExtra("service_name",service_name)
            context.startActivity(intent)
        }
        else if(service_code.equals(VContant.UPDATE_MOBILE_PURPOSE_CODE))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.UPDATE_MOBILE,VContant.UPDATE_MOBILE_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else if (service_code.equals("950"))
        {
            var vahanSession =  VahanSession(context)
            vahanSession.savePage(VContant.MULTI_SELECT_SERVICE,VContant.MULTI_SELECT_SERVICE_CODE)
            var intent  = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code",State_code)
            context.startActivity(intent)
        }
        else
        {

        }

/*
        if (context is Activity) {
            Log.e("Calling","Refresh the memory 1")
            context.finishAffinity()
        }
*/

    }

    fun setIcon_of_Service(service_code:String,holder: EsVahanAdapter.ViewHolder)
    {
        if(service_code.equals(VContant.DUPLICATE_RC_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.duplicate_rc))
        }
        if(service_code.equals(VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.mvvm_ic_addres))
        }
        if(service_code.equals(VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.addition))
        }
        if(service_code.equals(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.term))
        }
        if(service_code.equals(VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_con))
        }
        if(service_code.equals(VContant.RCPARTICULAR_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.rc_partucalar))
        }
        if(service_code.equals(VContant.NOC_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.duplicate_rc))
        }
        if(service_code.equals("58") || service_code.equals("101"))
        {
            //paytax
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.bill))
        }
        if(service_code.equals("102"))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.vahan_dispose))
        }
        if(service_code.equals("103"))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.vahan_app_status))
        }
        if(service_code.equals("104"))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.smartphone))
        }
        if(service_code.equals("901"))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.print_rece))
        }
        if(service_code.equals("902"))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.vahan_verify_payment))
        }
        if(service_code.equals("903"))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.downloadforms))
        }
        if(service_code.equals("904"))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ackslip))
        }
        else if(service_code.equals(VContant.RC_CACELLATION_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.rc_release))
        }
        else if(service_code.equals(VContant.RC_SURRENDER_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.rc_release))
        }
        else if(service_code.equals(VContant.RC_RELEASE_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.rc_release))
        }
        else if(service_code.equals(VContant.DUPLICATE_PERMIT_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.duplicatepermit))
        }
        else if(service_code.equals(VContant.DUPLICATE_FITNESS_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.duplicatefitness))
        }
        else if(service_code.equals(VContant.TempPermit_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.renewalpermit))
        }
        else if(service_code.equals(VContant.RenewalNpAuthorization_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.renewalpermit))
        }
        else if(service_code.equals(VContant.TRANFER_OF_OWNERSHIP_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.transferofowner))
        }
        else if(service_code.equals(VContant.RC_PERMIT_RENEWAL_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.permit_renewal))
        }
        else if(service_code.equals(VContant.VAHAN_COMPOUNDFEE_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.hand))
        }
        else if(service_code.equals(VContant.NOMINEE_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.nominee))
        }
        else if(service_code.equals(VContant.MISELL_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.hand))
        }
        else if(service_code.equals(VContant.ALTERATION_PURPOSE_CODE))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.altration))
        }
        else if(service_code.equals("906"))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.tax_assasment))
        }
        else if(service_code.equals("907"))
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.download_noc))
        }
    }



}


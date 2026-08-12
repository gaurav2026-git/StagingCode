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
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.PushNotification.NaxpToKenService
import com.nic.mparivahan.R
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
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.DUPLICATE_FITNESS_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.DUPLICATE_PERMIT_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.RC_CACELLATION_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.RC_PERMIT_RENEWAL_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.RC_RELEASE_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.RC_SURRENDER_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.TRANFER_OF_OWNERSHIP_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.UPDATE_MOBILE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.UPDATE_MOBILE_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerBuyerSelectionActivity
import com.nic.mparivahan.VahanServices.VahanView.VahanDownloadReceiptActivity
import com.nic.mparivahan.VahanServices.VahanView.VahanMainViewScreen
import com.nic.mparivahan.VahanServices.VehicleFitnessTestingActivity
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.VahanUpdateMobiActivity

class EsVahanAdapterHome(
    private val mList: ArrayList<Enabledservice>,
    private val mContext: Context,
    val State_code: String
) :
    RecyclerView.Adapter<EsVahanAdapterHome.ViewHolder>() {

    var count = "T"
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.es_sarathi_adapter, parent, false)

        return ViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mModel = mList[position]

        holder.es_sarathi_service_name.text =
            LanguageChange.changeVahanMultiLang(mContext, mModel.servCode, mModel.servName)
        setIcon_of_Service(mModel.servCode, holder)
        // Log.e("Service --","service_code - " +mModel.servCode+ " Name - "+mModel.servName+ "servOrder - " +mModel.servOrder+" servId - " +mModel.servId)

        holder.layout_es_sarathi.setOnClickListener(View.OnClickListener {
            redirect_to_Service(mModel.servCode, mContext, mModel.servName.toString())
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

    fun redirect_to_Service(service_code: String, context: Context, service_name: String) {
        Log.d("Service Code", service_code + " & " + service_name)
        if (service_code.equals(VContant.DUPLICATE_RC_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.DUPLICATE_RC, VContant.DUPLICATE_RC_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.CHANGE_OF_ADDRESS, VContant.CHANGE_OF_ADDRESS_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(
                VContant.HYPOTHECATION_ADDITION,
                VContant.HYPOTHECATION_ADDITION_CODE
            )
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(
                VContant.HYPOTHICATION_TERMINATION,
                VContant.HYPOTHICATION_TERMINATION_CODE
            )
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(
                VContant.HYPOTHECATION_CONTINUATION,
                VContant.HYPOTHECATION_CONTINUATION_CODE
            )
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.RCPARTICULAR_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.RCPARTICULAR, VContant.RCPARTICULAR_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.RETENTION_REGISTRATION_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(
                VContant.RETENTION_REGISTRATION,
                VContant.RETENTION_REGISTRATION_NUMBER_CODE
            )
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.NOC_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.NOC, VContant.NOC_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals("901")) {
            try {
                val intent = Intent(mContext, VahanDownloadReceiptActivity::class.java)
                intent.putExtra(
                    "service_name",
                    LanguageChange.changeVahanMultiLang(mContext, service_code, service_name)
                )
                mContext.startActivity(intent)
            } catch (E: Exception) {
                E.printStackTrace()
            }
        } else if (service_code.equals("902")) {
            try {
                val intent = Intent(mContext, VahanVerifyPendingTransaction::class.java)
                mContext.startActivity(intent)
            } catch (E: Exception) {
                E.printStackTrace()
            }

        } else if (service_code.equals("903")) {
            try {
                val intent = Intent(mContext, DownloadFormHomeScreen::class.java)
                intent.putExtra("service_name", service_name)
                mContext.startActivity(intent)
            } catch (E: Exception) {
                E.printStackTrace()
            }

        } else if (service_code.equals("907")) {
            try {
                val intent = Intent(mContext, DownloadNocHomeScreen::class.java)
                intent.putExtra("service_name", service_name)
                mContext.startActivity(intent)
            } catch (E: Exception) {
                E.printStackTrace()
            }

        } else if (service_code.equals("910")) {
            try {
                val intent = Intent(mContext, DuplicateFitnessCertificateDownload::class.java)
                intent.putExtra("service_name", service_name)
                mContext.startActivity(intent)
            } catch (E: Exception) {
                E.printStackTrace()
            }

        } else if (service_code.equals("58") || service_code.equals("101")) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.PAY_TAX, VContant.PAY_TAX_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals("906")) {
            //paytax Assesment
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.PAY_TAXASS, VContant.PAY_TAX_ASS_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals("102")) {
            try {
                NaxpToKenService.NapixToken(context)
            } catch (e: Exception) {
                e.printStackTrace()
            }
            val intent = Intent(context, VahanWithdraw::class.java)
            context.startActivity(intent)
        } else if (service_code.equals("103")) {
            try {
                NaxpToKenService.NapixToken(context)
            } catch (e: Exception) {
                e.printStackTrace()
            }
            val intent = Intent(context, VahanApplication::class.java)
            context.startActivity(intent)
        } else if (service_code.equals("104")) {
            try {
                NaxpToKenService.NapixToken(context)
            } catch (e: Exception) {
                e.printStackTrace()
            }
            if (Contstant.Nexgendebug) {
                if (State_code.equals("GJ")) {
                    val intent = Intent(context, VahanUpdateMobiActivity::class.java)
                    context.startActivity(intent)
                } else {
                    val intent = Intent(context, VahanUpdateMobiActivity::class.java)
                    context.startActivity(intent)
                }
            } else {
                val intent = Intent(context, VahanUpdateMobiActivity::class.java)
                context.startActivity(intent)
            }
        } else if (service_code.equals(RC_CACELLATION_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.RC_CANCALATION, VContant.RC_CANCELLATION_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(RC_SURRENDER_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.RC_SURRENDER, VContant.RC_SURRENDER_RC_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(RC_RELEASE_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.RC_RELEASE, VContant.RC_RELEASE_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(DUPLICATE_PERMIT_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.DUPLICATE_PERMIT, VContant.DUPLICATE_PERMIT_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(DUPLICATE_FITNESS_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.DUPLICATE_FITNESS, VContant.DUPLICATE_FITNESS_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.TempPermit_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.Temp_Permit, VContant.TEMPERMIT_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.RenewalNpAuthorization_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.NP_Permit, VContant.NP_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(TRANFER_OF_OWNERSHIP_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.TRANFER_OF_OWNERSHIP, VContant.TRANFER_OF_OWNERSHIP_CODE)
            val intent = Intent(context, SellerBuyerSelectionActivity::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(RC_PERMIT_RENEWAL_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.PERMIT_RENEWAL, VContant.PERMIT_RENEWAL_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.VAHAN_COMPOUNDFEE_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.COMPOUND_FEE, VContant.COMPOUND_FEE_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.NOMINEE_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.Nominee_Addition, VContant.Nominee_CODE)
            val intent = Intent(context, NomineeMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.MISELL_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.MISELL_PAYMENT, VContant.MISELL_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.ALTERATION_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.ALTERATION, VContant.ALTERATION_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals("904")) {
            val intent = Intent(context, DownloadAppoinmentScreen::class.java)
            intent.putExtra("service_name", service_name)
            context.startActivity(intent)
        } else if (service_code.equals(UPDATE_MOBILE_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(UPDATE_MOBILE, VContant.UPDATE_MOBILE_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals("950")) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.MULTI_SELECT_SERVICE, VContant.MULTI_SELECT_SERVICE_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.SPEICAL_PERMIT_PURPOSE_CODE)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.SPEICAL_PERMIT, VContant.SPEICAL_PERMIT_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.PERMIT_TRANSFER_PURPOSE_CODE, true)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.TRANSFER_OF_PERMIT, VContant.TRANSFER_PERMIT_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.PERMANENT_SURRENDER_PERMIT_PURPOSE_CODE, true)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(
                VContant.TRANSFER_OF_PERMIT,
                VContant.TRANSFER_PERMIT_SURRENDER_CODE
            )
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.PERMIT_TRANSFER_DEATH_PURPOSE_CODE, true)) {
            val vahanSession = VahanSession(context)
            vahanSession.savePage(VContant.TRANSFER_OF_PERMIT, VContant.TRANSFER_PERMIT_DEATH_CODE)
            val intent = Intent(context, VahanMainViewScreen::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        } else if (service_code.equals(VContant.VEHICLE_FITNESS_TESTING_PURPOSE_CODE, true)) {
            val intent = Intent(context, VehicleFitnessTestingActivity::class.java)
            intent.putExtra("state_code", State_code)
            context.startActivity(intent)
        }
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    fun setIcon_of_Service(service_code: String, holder: ViewHolder) {
        if (service_code.equals(VContant.DUPLICATE_RC_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.duplicate_rc))
        }
        if (service_code.equals(VContant.CHANGE_OF_ADDRESS_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.mvvm_ic_addres))
        }
        if (service_code.equals(VContant.HYPOTHECATION_ADDITION_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.addition))
        }
        if (service_code.equals(VContant.HYPOTHICATION_TERMINATION_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.term))
        }
        if (service_code.equals(VContant.HYPOTHECATION_CONTINUATION_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_con))
        }
        if (service_code.equals(VContant.RCPARTICULAR_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.rc_partucalar))
        }
        if (service_code.equals(VContant.NOC_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.duplicate_rc))
        }
        if (service_code.equals("58", true)) {
            //paytax
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.bill))
        }
        if (service_code.equals("102", true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.vahan_dispose))
        }
        if (service_code.equals("103", true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.vahan_app_status))
        }
        if (service_code.equals("104", true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.smartphone))
        }
        if (service_code.equals("901", true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.print_rece))
        }
        if (service_code.equals("902", true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.vahan_verify_payment))
        }
        if (service_code.equals("903", true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.downloadforms))
        }
        if (service_code.equals("904", true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ackslip))
        } else if (service_code.equals(RC_CACELLATION_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.rc_release))
        } else if (service_code.equals(RC_SURRENDER_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.rc_release))
        } else if (service_code.equals(RC_RELEASE_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.rc_release))
        } else if (service_code.equals(DUPLICATE_PERMIT_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.duplicatepermit))
        } else if (service_code.equals(DUPLICATE_FITNESS_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.duplicatefitness))
        } else if (service_code.equals(VContant.TempPermit_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.renewalpermit))
        } else if (service_code.equals(VContant.RenewalNpAuthorization_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.renewalpermit))
        } else if (service_code.equals(TRANFER_OF_OWNERSHIP_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.transferofowner))
        } else if (service_code.equals(RC_PERMIT_RENEWAL_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.permit_renewal))
        } else if (service_code.equals(VContant.VAHAN_COMPOUNDFEE_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.hand))
        } else if (service_code.equals(VContant.NOMINEE_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.nominee))
        } else if (service_code.equals(VContant.MISELL_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.hand))
        } else if (service_code.equals(VContant.ALTERATION_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.altration))
        } else if (service_code.equals("906", true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.tax_assasment))
        } else if (service_code.equals("907", true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.download_noc))
        }else if (service_code.equals(VContant.VEHICLE_FITNESS_TESTING_PURPOSE_CODE, true)) {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.vehicle_fitness))
        }
    }

}


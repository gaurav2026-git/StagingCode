package com.nic.mparivahan.VahanServices.VahanAdapter

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.health.connect.datatypes.units.Length
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.view.menu.MenuView
import androidx.appcompat.widget.AppCompatEditText
import androidx.appcompat.widget.AppCompatTextView
import androidx.appcompat.widget.LinearLayoutCompat
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.Interface.UpdateDashboardRc
import com.nic.mparivahan.Dashboard.ui.Home.HomeFragment
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.RC.Model.NrvDetails
import com.nic.mparivahan.RC.Model.RcModelsDet
import com.nic.mparivahan.RC.RcInterface.DeletMyRcRcDeletListner
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.RcUtils.RcUtilFields
import com.nic.mparivahan.RC.SharedRcScreen
import com.nic.mparivahan.RC.VirtualRcScreen
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.OnItemClickListener
import com.nic.mparivahan.VahanServices.VahanView.VahanGenerateOTPScreen
import com.nic.mparivahan.VahanServices.VahanView.VahanProcessWithAdhar
import okhttp3.MediaType
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class VahanVirtualRcAdapter(
    private var rc_details: ArrayList<Document>,
    private val context: Context, private val getNUmber: OnItemClickListener
) : RecyclerView.Adapter<VahanVirtualRcAdapter.ViewHolder>() {


    // create new views
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        var view = LayoutInflater.from(parent.context).inflate(R.layout.item_vehicle_service, parent, false)
        return ViewHolder(view)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        try {

            var languageKeySession = LanguageKeySession(context)

            holder.txtGoForAvailable.text=languageKeySession.getPrefsData(
                LanguageConstants.TITLE_DL_SERV_GO_AVAL,
                context.getString(R.string.go_for_available_services))

            var rc_numer: String = rc_details[position].rc
            holder.rc_number.text = rc_numer.toString()
            holder.vehicle_linear.setOnClickListener(View.OnClickListener
            {
                var chassiNumber: String = rc_details[position].nrvDetails?.rc_chasi_no.toString()
                if(!DashUtils.is_Null(chassiNumber))
                {
                    getNUmber.onClick(rc_numer, position,chassiNumber.substring(chassiNumber.length.minus(5),chassiNumber.length))
                }
                else
                {
                    chooseProcessDiloge(context,rc_numer,position)
                }
                //chooseProcessDiloge(context, rc_numer.toString())
            })


        } catch (error: Exception) {
            error.printStackTrace()
        }

    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return rc_details.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val rc_number: TextView = itemView.findViewById(R.id.rc_number)
        var progressBar: ProgressBar = itemView.findViewById(R.id.progress_bar)
        var vehicle_linear: LinearLayout = itemView.findViewById(R.id.vehicle_linear)
        val txtGoForAvailable: TextView = itemView.findViewById(R.id.txtGoForAvailable)

    }


    fun chooseProcessDiloge(context: Context, rc_number: String,position:Int)
    {
        val d = Dialog(context)
        d.setContentView(R.layout.vahan_chassi_no_diloge)
        d.setCanceledOnTouchOutside(true)
        d.setCancelable(true)
       // d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val vehicle_number = d.findViewById(R.id.vehicle_number) as AppCompatTextView
        val chassi_number = d.findViewById(R.id.chassi_number) as AppCompatEditText
        val okbuttondismiss = d.findViewById(R.id.okbuttondismiss) as LinearLayout
        val close = d.findViewById(R.id.close) as LinearLayoutCompat

        close.setOnClickListener(View.OnClickListener {
            d.dismiss()
        })


        vehicle_number.setText(rc_number)
        okbuttondismiss.setOnClickListener {

            if(chassi_number.text?.length!! < 5)
            {
               Toast.makeText(context,"Please enter the Chassi number",Toast.LENGTH_SHORT).show()
            }
            else
            {
                d.dismiss()
                getNUmber.onClick(rc_number, position,chassi_number.text.toString())
            }


        }

        d.show()
    }




}

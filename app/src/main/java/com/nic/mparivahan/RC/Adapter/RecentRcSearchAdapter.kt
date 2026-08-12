package com.nic.mparivahan.RC.Adapter

import android.content.Context
import android.os.Build
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.view.*
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dl.DlUtils.DlUtilFields
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.RcInterface.CellClickListener
import com.nic.mparivahan.RC.Model.RecentSearch
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Language.LanguageConst.LanguageKey


class RecentRcSearchAdapter(val context: Context, private val mList: ArrayList<RecentSearch>, private val cellClickListener: CellClickListener) : RecyclerView.Adapter<RecentRcSearchAdapter.ViewHolder>() {

    lateinit var session: LanguageKeySession

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.rc_recent_search, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val ItemsViewModel = mList[position]
        holder.txtNumber.text = ItemsViewModel.searchNumber
        holder.txtName.text =   DlUtilFields.getMasking(ItemsViewModel.searchUserName)


        try {
            getVehicleClassImgBase64(ItemsViewModel.driverImage.toString(),holder.imgOwnerName)

        }
        catch (e:Exception)
        {
            e.printStackTrace()
        }


        holder.itemView.setOnClickListener {
            cellClickListener.onCellClickListener(ItemsViewModel.searchNumber)
        }

        holder.option_menu.setOnClickListener {

            val popup = PopupMenu(context, holder.option_menu)
            popup.inflate(R.menu.recent_rc_menu)
			
			 /////Language Key Add
            val menuView : MenuItem = popup.menu.findItem(R.id.menu1)
            val menuDelete : MenuItem = popup.menu.findItem(R.id.menu2)

            session = LanguageKeySession(context)
            menuView.title = session.getPrefsData(LanguageConstants.LABEL_VIEW,"View")
            menuDelete.title = session.getPrefsData(LanguageConstants.delete,"Delete")
			
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                popup.gravity = Gravity.END
            }
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.menu1 -> {
                        cellClickListener.onCellClickListener(ItemsViewModel.searchNumber)
                    }

                    R.id.menu2 -> {

                        cellClickListener.onDeletRecentSearch(ItemsViewModel.searchNumber?.trim())

                    }
                }
                false
            }
            //displaying the popup
            //displaying the popup
            popup.show()


        }

    }

    override fun getItemCount(): Int {
        if(mList.size<5){
            return mList.size
        }else{
            return 5
        }
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val imgOwnerName: ImageView = itemView.findViewById(R.id.owner_image)
        val txtNumber: TextView = itemView.findViewById(R.id.txt_rc_number)
        val txtName: TextView = itemView.findViewById(R.id.txt_rc_name)
        val recentLayout: LinearLayout = itemView.findViewById(R.id.recent_rc_layout)
        val option_menu: ImageView = itemView.findViewById(R.id.option_menu)


    }

      fun getVehicleClassImgBase64(vehicleClass: String,imageView: ImageView)  {

          Log.e("Test",vehicleClass)

          if ((vehicleClass.contains("MCYL",true)) || (vehicleClass.contains("MOTOR CYCLE",true)) || (vehicleClass.contains("M-CYCLE",true)) || (vehicleClass.contains("SCOOTER",true)) || (vehicleClass.contains("MOPED",true)))
          {

              imageView.setImageResource(R.drawable.scooter)

          }

          else if (vehicleClass.contains("THREE WHEELER",true) || vehicleClass.contains("Three Wheeler",true) || vehicleClass.contains("e-Rickshaw",true)) {

              imageView.setImageResource(R.drawable.auto)

          }
            else if ((vehicleClass.contains("LMV",true)) || (vehicleClass.contains("MOTOR CAR",true)) || (vehicleClass.contains("MOTOR CAB",true))) {


              imageView.setImageResource(R.drawable.roundcar)

          }
            else if (vehicleClass.contains("BUS",true))
            {

              imageView.setImageResource(R.drawable.bus)

          }
            else if ((vehicleClass.contains("GOODS CARRIER",true)) || (vehicleClass.contains("HEAVY GOODS VEHICLE",true)))
            {

                imageView.setImageResource(R.drawable.truck)

            }
          else
          {

              imageView.setImageResource(R.drawable.roundcar)
          }
      }
}
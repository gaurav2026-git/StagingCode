package com.nic.mparivahan.Dl.Adapter

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Build
import android.util.Base64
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
import com.nic.mparivahan.Dl.DlInterface.RecentSearchInterface
import com.nic.mparivahan.Dl.DlUtils.DlUtilFields
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Adapter.RecentRcSearchAdapter
import com.nic.mparivahan.RC.Model.RecentSearch
import com.nic.mparivahan.RC.RcInterface.CellClickListener
import com.nic.mparivahan.RC.SharedRcScreen
import com.nic.mparivahan.RC.VirtualRcScreen
import de.hdodenhof.circleimageview.CircleImageView
import java.lang.Exception
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Language.LanguageConst.LanguageKey


class RecentDlAdapter(val context: Context, private val mList: ArrayList<RecentSearch>,
                      private val mRecentSearchInterface: RecentSearchInterface) :
    RecyclerView.Adapter<RecentDlAdapter.ViewHolder>() {

    lateinit var session: LanguageKeySession

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.recent_dl_search_item, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val ItemsViewModel = mList[position]
        holder.txtNumber.text = ItemsViewModel.searchNumber
        holder.txtName.text = DlUtilFields.getMasking(ItemsViewModel.searchUserName)

        if(ItemsViewModel.driverImage.isNullOrEmpty())
        {
            holder.imgOwnerName.setImageResource(R.drawable.calendar)

        }
        else
        {
            holder.imgOwnerName.setImageBitmap(decodeBase64Bitmap(ItemsViewModel.driverImage))

        }

        holder.itemView.setOnClickListener {
          //  mRecentSearchInterface.mRecentSearchInterface(ItemsViewModel.searchNumber)
        }



        holder.option_menu.setOnClickListener {

            val popup = PopupMenu(context, holder.option_menu)
            popup.inflate(R.menu.recent_dl_menu)
			
			 //Language Key Add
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
                        mRecentSearchInterface.mRecentSearchInterface(ItemsViewModel.searchNumber)
                    }

                    R.id.menu2 -> {

                        mRecentSearchInterface.OnDeletDLRecentSearch(ItemsViewModel.searchNumber)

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
        val imgOwnerName: CircleImageView = itemView.findViewById(R.id.owner_image)
        val txtNumber: TextView = itemView.findViewById(R.id.txt_rc_number)
        val txtName: TextView = itemView.findViewById(R.id.txt_rc_name)
        val recentLayout: LinearLayout = itemView.findViewById(R.id.recent_rc_layout)
        val option_menu: ImageView = itemView.findViewById(R.id.option_menu)

    }

    fun decodeBase64Bitmap(encodedImage: String?): Bitmap? {
        try {
            val decodedString = Base64.decode(encodedImage, Base64.DEFAULT)
            return BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }

}
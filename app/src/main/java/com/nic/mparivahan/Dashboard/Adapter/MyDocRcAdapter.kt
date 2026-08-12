package com.nic.mparivahan.Dashboard.Adapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Build
import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.NrvDetails
import com.nic.mparivahan.RC.RcInterface.DeletMyRcRcDeletListner
import com.nic.mparivahan.RC.SharedRcScreen
import com.nic.mparivahan.RC.VirtualRcScreen
import com.nic.mparivahan.Session.LanguageKeySession


class MyDocRcAdapter(
    private val rc_details: ArrayList<NrvDetails>,
    private val context: Context,
    private val deletMyRcRcDeletListner: DeletMyRcRcDeletListner
) : RecyclerView.Adapter<MyDocRcAdapter.ViewHolder>() {



    // create new views
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.my_doc_item, parent, false)
        return ViewHolder(view)
    }

    fun removeItem(position: Int)
    {
        rc_details.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position, rc_details.size)
    }


    // binds the list items to a view
    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, @SuppressLint("RecyclerView") position: Int) {
        try
        {
            var session = LanguageKeySession(context)

            val rc_numer = rc_details[position].rc_regn_no
            val owner_name_val = rc_details[position].rc_owner_name
            val address_val = rc_details[position].rc_present_address
            val issue_date_val = rc_details[position].rc_regn_dt
            val valid_date_val = rc_details[position].rc_fit_upto

            holder.rc_number.text = rc_numer
            holder.owner_name.text = owner_name_val
            holder.address.text = address_val

            holder.issue_date.text = session.getPrefsData(LanguageConstants.issue_date,"Issue Date")+" - " + issue_date_val
            holder.valid_upto.text = session.getPrefsData(LanguageConstants.LABEL_DL_SERV_VALID_UPTO,"Valid Upto")+" - " + valid_date_val


            holder.shareDoc.setOnClickListener {


            }


            holder.linear_parent.setOnClickListener {


            }


            holder.delet.setOnClickListener {


            }



            holder.update.setOnClickListener {


            }


            // for pop up menu -- >
            holder.option_menu.setOnClickListener {

                val popup = PopupMenu(context, holder.option_menu)
				
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    popup.gravity = Gravity.END
                }
                popup.inflate(R.menu.menu_item_option)

                val menuView : MenuItem = popup.menu.findItem(R.id.menu1)
                val menuShare : MenuItem = popup.menu.findItem(R.id.menu2)
                val menuRefresh : MenuItem = popup.menu.findItem(R.id.menu3)
                val menuDelete : MenuItem = popup.menu.findItem(R.id.menu4)

                menuView.title = session.getPrefsData(LanguageConstants.LABEL_VIEW,"View")
                menuShare.title = session.getPrefsData(LanguageConstants.LABEL_SHARE,"Share")
                menuRefresh.title = session.getPrefsData(LanguageConstants.refresh,"Refresh")
                menuDelete.title = session.getPrefsData(LanguageConstants.delete,"Delete")

                popup.setOnMenuItemClickListener { item ->
                    when (item.itemId) {
                        R.id.menu1 -> {
                            var intent = Intent(context, VirtualRcScreen::class.java)
                            intent.putExtra("RcNumber", rc_numer)
                            context.startActivity(intent)
                        }
                        R.id.menu2 -> {

                            if(CheckConnection.checkForInternet(context))
                            {
                                var intent = Intent(context, SharedRcScreen::class.java)
                                intent.putExtra("RcNumber", rc_numer)
                                context.startActivity(intent)
                            }
                            else
                            {
                                Toast.makeText(context,context.getString(R.string.kindly_check_your_internet_connection), Toast.LENGTH_SHORT).show()

                            }



                        }
                        R.id.menu3 -> {
                            deletMyRcRcDeletListner.onUpateListner(rc_numer, position)
                        }

                        R.id.menu4 -> {

                            deletMyRcRcDeletListner.onDeletListnerMyRc(rc_numer, position)

                        }
                    }
                    false
                }
                //displaying the popup
                //displaying the popup
                popup.show()


            }


        } catch (error: Exception) {

        }

    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return rc_details.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val shared_rc: TextView = itemView.findViewById(R.id.shared_rc)
        val update: ImageView = itemView.findViewById(R.id.update)
        val delet: ImageView = itemView.findViewById(R.id.delet)
        val rc_number: TextView = itemView.findViewById(R.id.rc_number)
        val owner_name: TextView = itemView.findViewById(R.id.owner_name)
        val address: TextView = itemView.findViewById(R.id.address)
        val issue_date: TextView = itemView.findViewById(R.id.issue_date)
        val valid_upto: TextView = itemView.findViewById(R.id.valid_upto)
        val linear_parent: LinearLayout = itemView.findViewById(R.id.linear_parent)
        val shareDoc: ImageView = itemView.findViewById(R.id.share_doc)
        val option_menu: ImageView = itemView.findViewById(R.id.option_menu)

    }
}

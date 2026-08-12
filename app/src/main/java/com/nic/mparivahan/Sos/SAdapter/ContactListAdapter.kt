package com.nic.mparivahan.Sos.SAdapter

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.Sos.AddContactScreen
import com.nic.mparivahan.Sos.SModle.MparSosContact


class ContactListAdapter(
    private var contactlist: ArrayList<MparSosContact>,
    var relationMasterHashMap: HashMap<Int, String>,
    private val addContact: AddContactScreen
) : RecyclerView.Adapter<ContactListAdapter.ViewHolder>() {


    // create new views
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        var view =
            LayoutInflater.from(parent.context).inflate(R.layout.contact_list_item, parent, false)

        return ViewHolder(view)
    }

    fun removeItem(position: Int) {
        contactlist.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position, contactlist.size)
    }

    fun getsize(): Int {
        return contactlist.size
    }

    // binds the list items to a view
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        try {

            if (contactlist[position].soscStatus.toString().equals("1")) {
                var name = contactlist[position].soscName
                var mobile_n = contactlist[position].soscMobile
                var counter = position + 1;
                holder.full_name.text = name.toString()
                holder.phone_number.text = mobile_n.toString()
                holder.relation_name.text = " " + "(" +
                        relationMasterHashMap.get(contactlist[position].soscRelation)
                            .toString() + ")"



                holder.delet.setOnClickListener(View.OnClickListener
                {
                    addContact.deletContact(position, contactlist[position].soscRecordId)
                })

                holder.update.setOnClickListener(View.OnClickListener {
                    addContact.editContactInfo(position, contactlist[position])
                })
            } else {

            }


        } catch (error: Exception) {
            Log.e("AdapterEoor", error.toString())
        }

    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return contactlist.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val update: ImageView = itemView.findViewById(R.id.update)
        val delet: ImageView = itemView.findViewById(R.id.delet)
        val full_name: TextView = itemView.findViewById(R.id.full_name)
        val phone_number: TextView = itemView.findViewById(R.id.phone_number)
        val relation_name: TextView = itemView.findViewById(R.id.relation_name)


    }
}

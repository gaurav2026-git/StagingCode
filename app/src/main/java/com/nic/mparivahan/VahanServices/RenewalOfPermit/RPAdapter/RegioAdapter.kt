package com.nic.mparivahan.VahanServices.RenewalOfPermit.RPAdapter

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.CompoundButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.Sos.AddContactScreen
import com.nic.mparivahan.Sos.SModle.MparSosContact
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.PassangerResultActivity
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.VaSplPassengerdto
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RenewalOfPermitAcitivty


class RegioAdapter(private var contactlist: ArrayList<HashMap<String,String>>, private val renewalPermit: RenewalOfPermitAcitivty) : RecyclerView.Adapter<RegioAdapter.ViewHolder>()
{
    // create new views
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder
    {
        var view = LayoutInflater.from(parent.context).inflate(R.layout.renewal_region_item, parent, false)
        return ViewHolder(view)
    }

    fun removeItem(position: Int)
    {
        contactlist.removeAt(position)

        notifyItemRemoved(position)
        notifyItemRangeChanged(position, contactlist.size)
    }

    fun getsize(): Int
    {
        return contactlist.size
    }

    // binds the list items to a view
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        try
        {
            Log.e("Status",contactlist[position].get("Status").toString())
                var region_name = contactlist[position].get("Regin")
                holder.regin_check.text = region_name.toString()

            holder.regin_check.setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener { buttonView, isChecked ->

                if(isChecked)
                {

                    renewalPermit.update(position,1)

                }
                else
                {
                    renewalPermit.update(position,0)

                }

            })




        }
        catch (error: Exception)
        {
            Log.e("AdapterError", error.toString())
        }

    }

    // return the number of the items in the list
    override fun getItemCount(): Int
    {
        return contactlist.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
    {
        val regin_check: CheckBox = itemView.findViewById(R.id.region_check)
    }
}

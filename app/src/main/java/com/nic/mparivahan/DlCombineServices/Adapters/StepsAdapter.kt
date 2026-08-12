package com.nic.mparivahan.DlCombineServices.Adapters

import android.annotation.SuppressLint
import android.content.Context
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession


class StepsAdapter(
    private val mList: ArrayList<String>, private val mContext: Context, private val serialNo: Int,
    private val widthPixels: Int, private val name: String
) :
    RecyclerView.Adapter<StepsAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.steps_layout, parent, false)

        return ViewHolder(view)
    }


    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val mModel = mList[position]

/*        when {
            serialNo == position -> {
                //holder.steps_image.setBackgroundResource(R.drawable.blacktwo)
                holder.steps_image.setBackgroundResource(R.drawable.black)
            }
            position < serialNo -> {
                //holder.steps_image.setBackgroundResource(R.drawable.black)
                holder.steps_image.setBackgroundResource(R.drawable.check)
            }
            else -> {
                holder.steps_image.setBackgroundResource(R.drawable.blacktwo)
            }
        }*/

        if(name ==  mModel){
            holder.steps_image.setBackgroundResource(R.drawable.blacktwo)
        }else if(position < serialNo-1){
            holder.steps_image.setBackgroundResource(R.drawable.check)
        }else{
            holder.steps_image.setBackgroundResource(R.drawable.black)
        }

        if(position == mList.size-1){
            holder.paymentView.visibility = View.GONE
        }else{
            holder.paymentView.visibility = View.VISIBLE
        }

        if(mList.size == 2){
            holder.paymentView.layoutParams = LinearLayout.LayoutParams((widthPixels/2) + 30, 6)

        }else if(mList.size == 3){
            holder.paymentView.layoutParams = LinearLayout.LayoutParams((widthPixels/4) - 60, 6)

        }else{
            holder.paymentView.layoutParams = LinearLayout.LayoutParams(80, 6)

        }

        try{
            holder.not_text.text = mModel
        }catch (e : Exception){
            e.printStackTrace()
        }

    }

    override fun getItemCount(): Int {

        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
    {
        val not_text: TextView = itemView.findViewById(R.id.steps_text)
        val steps_image: ImageView = itemView.findViewById(R.id.steps_image)
        val paymentView: View = itemView.findViewById(R.id.paymentView)
    }

}


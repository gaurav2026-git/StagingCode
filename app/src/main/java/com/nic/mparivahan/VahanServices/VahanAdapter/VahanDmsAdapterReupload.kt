package com.nic.mparivahan.VahanServices.VahanAdapter

import android.app.DatePickerDialog
import android.app.Dialog
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Echallan.Model.SearchChallanResultModel
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.DMS.DmsAdapters.VahanDmsProffAdapter
import com.nic.mparivahan.VahanServices.DMS.DmsModle.NonUploaded
import com.nic.mparivahan.VahanServices.DMS.DmsModle.SubcategoryMasterDataX
import kotlin.collections.ArrayList


class VahanDmsAdapterReupload(val context: Context, val itemListener: ApplDocListItemListener, val list:ArrayList<NonUploaded>?) :
    RecyclerView.Adapter<VahanDmsAdapterReupload.MyViewHolder>()
{

    var date: DatePickerDialog.OnDateSetListener? = null

    fun addList(list:ArrayList<NonUploaded>?) {
        this.list.apply {
            this?.clear()
            this!!.addAll(list!!)
            notifyDataSetChanged()
        }

    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder
    {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.vahan_non_upload_reupload, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int)
    {
        Log.e("calling1","calling3"+" "+position+list?.get(position)?.isAttached)

        var doc_name = list?.get(position)?.catName.toString()
        if(list?.get(position)?.mandatory?.equals("Y",true) == true)
        {
            holder.title.text = doc_name
            holder.mandatory_icon.visibility = View.VISIBLE
        }
        else
        {
            holder.title.text = doc_name
            holder.mandatory_icon.visibility = View.GONE


        }
        var sub_list =  list?.get(position)?.subcategoryMasterDataList

        val adapter = VahanDmsProffAdapter(context, sub_list)
        holder.proff_spinner.adapter = adapter

        var testval = holder.proff_spinner.selectedItem as SubcategoryMasterDataX
        Log.e("test",testval.sub_cat_id)

        if(list?.get(position)?.isAttached == true)
        {
            holder.menu_layout.visibility = View.GONE
            holder.upload_doc_img.visibility = View.VISIBLE
            holder.upload_image.visibility = View.GONE
            holder.update.visibility = View.VISIBLE
        }
        else
        {
            holder.menu_layout.visibility = View.VISIBLE
            holder.upload_doc_img.visibility = View.GONE
            holder.upload_image.visibility = View.GONE
            holder.update.visibility = View.GONE

        }

        holder.browseImage.setOnClickListener {
            itemListener.onBrowseDoc(position, testval.cat_id, testval.sub_cat_id)
        }

        holder.camera.setOnClickListener {
            itemListener.onCapturePhoto(position, testval.cat_id, testval.sub_cat_id)
        }

        holder.deleteImg.setOnClickListener {
            itemListener.onDelete(position)
        }

        holder.update.setOnClickListener {
           itemListener.onUpdateDoc(position)
        }


        holder.upload_doc_img.setOnClickListener(View.OnClickListener {


            if(list?.get(position)?.isAttached == true)
            {
                try
                {
                    showUplDocDiloge(context,list?.get(position)?.bitmap)
                }
                catch (e:Exception)
                {
                    e.printStackTrace()
                }
            }
        })


        // on click activity -- >
        holder.upload_image.setOnClickListener(View.OnClickListener {

            itemListener.onUploadDoc(position,testval.sub_cat_id,testval.cat_id,list?.get(position)?.bitmap)

        })
    }

    override fun getItemCount(): Int {
        return list?.size!!
    }

    class MyViewHolder(view: View) : RecyclerView.ViewHolder(view)
    {
        val title = view.findViewById<TextView>(R.id.title)
        val deleteImg = view.findViewById<ImageView>(R.id.delet_proff)
        val browseImage = view.findViewById<LinearLayout>(R.id.browser_button)
        val camera = view.findViewById<LinearLayout>(R.id.camera)
        val proff_spinner = view.findViewById<Spinner>(R.id.proff_spinner)
        val menu_layout = view.findViewById<LinearLayout>(R.id.menu_layout)
        val upload_image = view.findViewById<LinearLayout>(R.id.upload_image)
        val upload_doc_img = view.findViewById<LinearLayout>(R.id.upload_doc_img)
        val update = view.findViewById<LinearLayout>(R.id.update)
        val mandatory_icon = view.findViewById<TextView>(R.id.mandatory_icon)

    }
    interface ApplDocListItemListener
    {
        fun onUpdateDoc(pos: Int)
        fun onBrowseDoc(pos: Int, cat_id:String, sub_id:String)
        fun onCapturePhoto(pos: Int, cat_id:String,sub_id:String )
        fun onDelete(pos: Int)
        fun onUploadDoc(pos:Int,sub_id:String,cat_id:String,bitmap:Bitmap?)
    }

    fun showUplDocDiloge(context: Context?, bitmap: Bitmap?)
    {
        val d = Dialog(context!!)
        d.setContentView(R.layout.show_dms_doc)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val image_view = d.findViewById(R.id.images_upload) as ImageView
        image_view.setImageBitmap(bitmap);

        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }


}
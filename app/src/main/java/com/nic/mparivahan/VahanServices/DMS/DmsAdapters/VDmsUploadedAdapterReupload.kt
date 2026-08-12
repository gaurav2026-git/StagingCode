package com.nic.mparivahan.VahanServices.DMS.DmsAdapters

import android.app.Activity
import android.app.DatePickerDialog
import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.DMS.DmsModle.Uploaded
import com.nic.mparivahan.VahanServices.VahanView.VahanDmsReupload
import java.util.*


class VDmsUploadedAdapterReupload(val context: Context, val itemListener: VahanDmsReupload, val list:List<Uploaded>?) :
    RecyclerView.Adapter<VDmsUploadedAdapterReupload.MyViewHolder>() {

    var date: DatePickerDialog.OnDateSetListener? = null
    var myCalendar = Calendar.getInstance()


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.reupload_item, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int)
    {
        var doc_type = list?.get(position)?.catName.toString()
        holder.title.text = doc_type

        var doc_name = list?.get(position)?.subcategoryMasterData?.sub_cat_name
        holder.proff_spinner.text = doc_name

        holder.upload_doc_img.setOnClickListener(View.OnClickListener {
            itemListener.onViewDoc(list?.get(position)?.objectId.toString())

        })

        holder.view.setOnClickListener(View.OnClickListener {
            itemListener.onViewDoc(list?.get(position)?.objectId.toString())

        })


       holder.update.setOnClickListener(View.OnClickListener {

           conformDiloge(context,"Are you sure you want to update the Document?",list?.get(position)?.objectId.toString())

       })




    }

    override fun getItemCount(): Int {
        return list?.size!!
    }

    class MyViewHolder(view: View) : RecyclerView.ViewHolder(view)
    {
        val title = view.findViewById<TextView>(R.id.title)
        val proff_spinner = view.findViewById<TextView>(R.id.proff_spinner)
        val upload_doc_img = view.findViewById<ImageView>(R.id.upload_doc_img)
        val view = view.findViewById<LinearLayout>(R.id.view)
        val update = view.findViewById<LinearLayout>(R.id.update)

    }

    interface AppUploadeddoc
    {
        fun onViewDoc(doc_number:String)
        fun onUpdate(doc_number:String,code:Int)

    }

    fun conformDiloge(context: Context, message: String?,obj_id:String)
    {
        val d = Dialog(context)
        d.setContentView(R.layout.confirm_diloge_choose)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView

        txt_dialog.text = message
        ok_button.setOnClickListener {
            d.dismiss()

            conformGalleryCamera(context,"",obj_id)
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    fun conformGalleryCamera(context: Context, message: String?,obj_id:String)
    {
        val d = Dialog(context)
        d.setContentView(R.layout.confirm_gallery)
        d.setCanceledOnTouchOutside(true)
        d.setCancelable(true)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val ok_gallery = d.findViewById(R.id.galler) as LinearLayout
        val ok_camera = d.findViewById(R.id.camera) as LinearLayout

        ok_gallery.setOnClickListener {
            d.dismiss()
            itemListener.onUpdate(obj_id,1)
        }

        ok_camera.setOnClickListener {
            d.dismiss()
            itemListener.onUpdate(obj_id,2)


        }
        d.show()
    }



}
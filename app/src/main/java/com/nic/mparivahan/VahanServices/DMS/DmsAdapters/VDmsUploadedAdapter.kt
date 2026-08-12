package com.nic.mparivahan.VahanServices.DMS.DmsAdapters

import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Environment
import android.util.Base64
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.core.content.FileProvider
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DMS.DmsModle.Uploaded
import java.io.File
import java.io.FileOutputStream
import java.util.*


class VDmsUploadedAdapter(val context: Context, val itemListener: VDmsUploadedAdapter.AppUploadeddoc, val list:List<Uploaded>?) :
    RecyclerView.Adapter<VDmsUploadedAdapter.MyViewHolder>() {

    var date: DatePickerDialog.OnDateSetListener? = null
    var myCalendar = Calendar.getInstance()


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.uploaded_documents_dms, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int)
    {

        var languageKeySession = LanguageKeySession(context)
        holder.doc_type_title.text = languageKeySession.getPrefsData(
            LanguageConstants.Document_type_Text,
            " Document Type"
        )

        holder.doc_name_title.text = languageKeySession.getPrefsData(
            LanguageConstants.Document_Name_Text,
            "Document Name"
        )


        holder.view_title.text = languageKeySession.getPrefsData(
            LanguageConstants.LABEL_VIEW,
            "View"
        )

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

        val doc_type_title = view.findViewById<TextView>(R.id.doc_type_title)
        val doc_name_title = view.findViewById<TextView>(R.id.doc_name_title)
        val view_title = view.findViewById<TextView>(R.id.view_title)



    }

    interface AppUploadeddoc
    {
        fun onViewDoc(doc_number:String)
    }

}
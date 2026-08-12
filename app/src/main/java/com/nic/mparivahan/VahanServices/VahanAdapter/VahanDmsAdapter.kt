package com.nic.mparivahan.VahanServices.VahanAdapter

import android.app.DatePickerDialog
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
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
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Echallan.Model.SearchChallanResultModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DMS.DmsAdapters.VahanDmsProffAdapter
import com.nic.mparivahan.VahanServices.DMS.DmsModle.NonUploaded
import com.nic.mparivahan.VahanServices.DMS.DmsModle.SubcategoryMasterDataX
import java.io.File
import java.io.FileOutputStream
import java.util.*


class VahanDmsAdapter(val context: Context,val itemListener: ApplDocListItemListener, val list:ArrayList<NonUploaded>?) :
    RecyclerView.Adapter<VahanDmsAdapter.MyViewHolder>()
{

    var date: DatePickerDialog.OnDateSetListener? = null
    var languageKeySession = LanguageKeySession(context)


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder
    {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_vahan_dms_doc, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int)
    {

        val languageKeySession = LanguageKeySession(context)

        holder.edit_txt.text = languageKeySession.getPrefsData(LanguageConstants.LABEL_EDIT,"Edit")
        holder.preview.text = languageKeySession.getPrefsData(LanguageConstants.LABEL_PREVIEW,"Preview")

        holder.doc_type_title.text = languageKeySession.getPrefsData(
            LanguageConstants.Document_type_Text,
            "Document Type"
        )

        holder.doc_name_title.text = languageKeySession.getPrefsData(
            LanguageConstants.Document_Name_Text,
            "Document Name"
        )

        holder.capture.text = languageKeySession.getPrefsData(
            LanguageConstants.LABEL_CAPTURE,
            "Capture"
        )

        holder.gallery.text = languageKeySession.getPrefsData(
            LanguageConstants.LABEL_GALLERY,
            "Gallery"
        )
        val doc_name = list?.get(position)?.catName.toString()
        if(list?.get(position)?.mandatory?.equals("Y") == true)
        {
            holder.title.text = doc_name
            holder.mandatory_icon.visibility = View.VISIBLE
        }
        else
        {
            holder.title.text = doc_name
            holder.mandatory_icon.visibility = View.GONE


        }
        val sub_list =  list?.get(position)?.subcategoryMasterDataList

        val adapter = VahanDmsProffAdapter(context, sub_list)
        holder.proff_spinner.adapter = adapter

        val testval = holder.proff_spinner.selectedItem as SubcategoryMasterDataX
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

            if(list?.get(position)?.isAttached == true && list?.get(position)?.docType==0)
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
           else if(list?.get(position)?.isAttached == true && list?.get(position)?.docType==1)
            {
                try {
                    openPDF(list?.get(position)?.file_name.toString(),list?.get(position)?.docBase64.toString())

                }
                catch (e:Exception)
                {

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
        val doc_type_title = view.findViewById<TextView>(R.id.doc_type_title)
        val doc_name_title = view.findViewById<TextView>(R.id.doc_name_title)
        val gallery = view.findViewById<TextView>(R.id.gallery)
        val capture = view.findViewById<TextView>(R.id.capture)
        val edit_txt = view.findViewById<TextView>(R.id.edit_txt)
        val preview = view.findViewById<TextView>(R.id.preview)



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


    fun  openPDF(file_name:String,base64Pdf:String)
    {
            var dir_path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                        .toString() + "/" + "mParivahan_doc" + "/"
            } else {
                Environment.getExternalStorageDirectory()
                        .toString() + "/" + "mParivahan_doc" + "/"
            }

            var pdfFile = File(dir_path)
            if (!pdfFile.exists()) {
                pdfFile.mkdirs()
            }

            val fName = file_name
            val newFileValue = File(dir_path + fName)

            if (!newFileValue.exists()) {
                val pdfAsBytes: ByteArray =
                        Base64.decode(base64Pdf, Base64.DEFAULT)
                val os = FileOutputStream(newFileValue)
                os.write(pdfAsBytes)
                os.flush()
                os.close()
            }

            val path =
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                            .toString() + "/" + "mParivahan_doc" + "/" + /*"my_pdf_file.pdf"*/file_name

            pdfFile = File(path)
            val path1 = FileProvider.getUriForFile(
                    context,
                    BuildConfig.APPLICATION_ID + ".provider",
                    pdfFile
            )
            Log.e("create pdf uri path==>", "" + path1)
            try {
                val intent = Intent(Intent.ACTION_VIEW)
                intent.setDataAndType(path1, "application/pdf")
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                context.startActivity(intent)
                //finish();
            } catch (e: java.lang.Exception) {
            }



    }


}
package com.nic.mparivahan.dlservices.newlearner.Adapter

import android.annotation.SuppressLint
import android.app.Application
import android.app.DatePickerDialog
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Environment
import android.text.Editable
import android.text.TextWatcher
import android.util.Base64
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.*
import androidx.core.content.FileProvider
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.APIController
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.dlservices.data.model.temp.DocumentListItem
import com.nic.mparivahan.dlservices.data.model.temp.ProofList
import com.nic.mparivahan.dlservices.data.repo.DlRenewalGetListOfDocsRepository
import com.nic.mparivahan.dlservices.utilities.DMS_URL_FOR_IMAGE
import com.nic.mparivahan.dlservices.widget.PopUpClass
import com.nic.mparivahan.dlservices.widget.StringPickerDialog
import java.io.File
import java.io.FileOutputStream
import java.util.*
import kotlin.collections.ArrayList

class NewLLDocAdapter(
    val context: Context, val application: Application,
    val items: ArrayList<DocumentListItem?>?,
    val itemListener: ApplDocListItemListener
) : RecyclerView.Adapter<NewLLDocAdapter.MyViewHolder>() {

    var date: DatePickerDialog.OnDateSetListener? = null
    var myCalendar = Calendar.getInstance()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.items_dl_renewal_doc, parent, false)
        return MyViewHolder(view)
    }

    fun removeItem(position: Int) {
        items?.removeAt(position)
        notifyItemRemoved(position)
        items?.let { notifyItemRangeChanged(position, it.size) }
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val item = items?.get(position)
        item?.let { holder.bind(it) }

        val mSession = LanguageKeySession(context)

        holder.docType.hint = mSession.getPrefsData(
            LanguageConstants.SELECT_DOCUMETS, context.getString(
                R.string.select_documents
            )
        )
        holder.issueDesign.hint = mSession.getPrefsData(
            LanguageConstants.ISSUER, context.getString(
                R.string.issuer
            )
        )
        holder.docNumber.hint = mSession.getPrefsData(
            LanguageConstants.DOC_NUMBER, context.getString(
                R.string.doc_number
            )
        )
        holder.contact_number.hint = mSession.getPrefsData(
            LanguageConstants.CON_NUMBER, context.getString(
                R.string.con_number
            )
        )
        holder.issuedDate.hint =
            mSession.getPrefsData(LanguageConstants.DID, context.getString(R.string.d_i_d))
        holder.doc_documents.text = mSession.getPrefsData(
            LanguageConstants.DOC_DOCUMETS, context.getString(
                R.string.documents
            )
        )

        holder.doc_gallary.text = mSession.getPrefsData(
            LanguageConstants.LABEL_GALLERY, context.getString(
                R.string.gallery
            )
        )
        holder.doc_capture.text = mSession.getPrefsData(
            LanguageConstants.LABEL_CAPTURE, context.getString(
                R.string.capture
            )
        )

        holder.uploadTv.text = mSession.getPrefsData(LanguageConstants.LABEL_VIEW, "View")
        holder.txt_edit.text = mSession.getPrefsData(LanguageConstants.LABEL_EDIT, "Edit")


        holder.issueDesign.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {}
            override fun onTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {
                item?.issueAuthDesg = holder.issueDesign.text.toString()
                Log.e("issue-aut", item?.issueAuthDesg.toString())
            }

            override fun afterTextChanged(editable: Editable) {}
        })

        holder.docNumber.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {}
            override fun onTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {
                item?.docNo = holder.docNumber.text.toString()
            }

            override fun afterTextChanged(editable: Editable) {}
        })

        holder.contact_number.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {}
            override fun onTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {
                item?.contactNo = holder.contact_number.text.toString()
            }

            override fun afterTextChanged(editable: Editable) {}
        })


        holder.issuedDate.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {

            }

            override fun onTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {
                item?.issueDate = holder.issuedDate.text.toString()
            }

            override fun afterTextChanged(editable: Editable) {}
        })

        holder.issuedDate.setOnClickListener {
            if (item?.isDocInsertedStatus != true) {
                val datePickerDialog = DatePickerDialog(
                    context,
                    { view, year, monthOfYear, dayOfMonth ->
                        holder.issuedDate.setText(dayOfMonth.toString() + "-" + (monthOfYear + 1) + "-" + year)
                    },
                    myCalendar.get(Calendar.YEAR),
                    myCalendar.get(Calendar.MONTH),
                    myCalendar.get(Calendar.DAY_OF_MONTH)
                )
                datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
                datePickerDialog.show()
            }
        }

        holder.docType.setOnClickListener {
            if (item?.isDocInsertedStatus != true) {
                val dlRepo =
                    DlRenewalGetListOfDocsRepository(application, item?.stateCode, item?.id)
                dlRepo.responseData.observeForever {
                    if (it.responseBean?.statusCode == 200) {
                        openPicker(it.proofList, holder.docType, position)
                    }
                }
            }
        }

        holder.arrow_down.setOnClickListener {
            holder.arrow_up.visibility = View.VISIBLE
            holder.arrow_down.visibility = View.GONE
            holder.ll_layout.visibility = View.VISIBLE
        }

        holder.arrow_up.setOnClickListener {
            holder.arrow_down.visibility = View.VISIBLE
            holder.arrow_up.visibility = View.GONE
            holder.ll_layout.visibility = View.GONE
        }
        holder.captureImage.setOnClickListener {
            if (item?.isDocInsertedStatus != true || item.remarks.equals("Reject", true))
                if (holder.docType.text.toString().isNotEmpty())
                    item?.let { it1 ->
                        itemListener.onCaptureDoc(position, it1)
                    }
                else
                    Toast.makeText(
                        context,
                        mSession.getPrefsData(
                            LanguageConstants.SELECT_DOCUMENTS_TYPE, context.getString(
                                R.string.sel_doc_type
                            )
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
        }
        holder.browseImage.setOnClickListener {
            if (item?.isDocInsertedStatus != true || item.remarks.equals("Reject", true))
                if (holder.docType.text.toString().isNotEmpty())
                    item?.let { it1 ->
                        itemListener.onBrowseDoc(position, it1)
                    }
                else
                    Toast.makeText(
                        context,
                        mSession.getPrefsData(
                            LanguageConstants.SELECT_DOCUMENTS_TYPE, context.getString(
                                R.string.sel_doc_type
                            )
                        ),
                        Toast.LENGTH_SHORT
                    ).show()

        }

        holder.deleteImg.setOnClickListener {
            itemListener.onDelete(position)
        }

        holder.uploadImgLL.setOnClickListener {
            if (item?.fileNmae?.indexOf(".")!! > 0) {
                val popUpClass = PopUpClass()
                if (item.isDocInsertedStatus) {
                    val fName = item.fileNmae?.substring(0, item.fileNmae!!.lastIndexOf("."))
                    val DMS_URL_FOR_IMAGES =
                        DMS_URL_FOR_IMAGE + fName + "&folderName=" + items?.get(position)?.application_no + "&stateCode=" + items?.get(
                            position
                        )?.stateCode + "&status=NP&j_key=vVl%2FAz1yGsjOAG18WDeScg%3D%3D&j_securityKey=" + APIController.getInstance()
                            .sarthiDMSKey()
                    Log.d("DMS_URL_FOR_IMAGE", DMS_URL_FOR_IMAGES)


                    if (item.fileNmae?.contains(".pdf") == true) {

                    } else {
                        // popUpClass.showPopupWindow(holder.uploadImgLL, DMS_URL_FOR_IMAGES, "")
                        val d = Dialog(context)
                        d.setContentView(R.layout.dms_view)
                        d.window!!.setBackgroundDrawable(ColorDrawable(Color.WHITE))

                        val mWebview = d.findViewById(R.id.aboutUsWv) as WebView
                        val messageButton = d.findViewById(R.id.messageButton) as TextView

                        messageButton.text = mSession.getPrefsData(
                            LanguageConstants.BTN_OK,
                            context.getString(R.string.ok_txt)
                        )

                        messageButton.setOnClickListener { d.dismiss() }
                        try {
                            val html =
                                "<html><body><img src=\"$DMS_URL_FOR_IMAGES\" width=\"100%\" height=\"100%\"\"/></body></html>"
                            mWebview.loadData(html, "text/html", null)
                        } catch (e: Exception) {
                            Toast.makeText(
                                context,
                                mSession.getPrefsData(
                                    LanguageConstants.SERVICE_NOT_AVAIL,
                                    context.getString(R.string.no_Details_are_avail)
                                ),
                                Toast.LENGTH_SHORT
                            ).show()

                        }
                        d.show()
                    }

                } else {
                    if (item.fileNmae?.contains(".pdf") == true) {
                        val dir_path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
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

                        //val fName = "my_pdf_file" + ".pdf"
                        val fName = item.fileNmae
                        val newFileValue = File(dir_path + fName)

                        if (!newFileValue.exists()) {
                            val pdfAsBytes: ByteArray =
                                Base64.decode(item.fileToUpload, Base64.DEFAULT)
                            val os = FileOutputStream(newFileValue)
                            os.write(pdfAsBytes)
                            os.flush()
                            os.close()
                        }

                        val path =
                            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                                .toString() + "/" + "mParivahan_doc" + "/" + /*"my_pdf_file.pdf"*/item.fileNmae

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
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }

                    } else {
                        popUpClass.showPopupWindow(holder.uploadImgLL, "", item.fileToUpload,context)
                    }
                }
            }
        }
    }

    private fun openPicker(proofList: List<ProofList>?, view: EditText, pos: Int) {
        val rtos: ArrayList<String> = ArrayList()
        proofList?.forEach { rtos.add(it.name.toString()) }

        val activity: FragmentActivity = context as FragmentActivity

        val stringPickerDialog = StringPickerDialog.newInstance("Select Documents", rtos)
        stringPickerDialog.show(activity.supportFragmentManager, "DocumentsPicker")

        stringPickerDialog.setOnSelectedListener(object : StringPickerDialog.OnSelectedListener {
            override fun onSelect(`val`: String?, which: Int) {
                view.setText(`val`)
                items?.get(pos)?.docName = proofList?.get(which)?.name

                items?.get(pos)?.proofCode = proofList?.get(which)?.id
                items?.get(pos)?.docCode = proofList?.get(which)?.code
            }
        })
    }

    override fun getItemCount(): Int {
        return items?.size!!
    }

    class MyViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val uploadImgLL = view.findViewById<LinearLayout>(R.id.view_or_uploaded_doc_ll)
        val uploadImg = view.findViewById<ImageView>(R.id.doc_selected_iv)
        val uploadTv = view.findViewById<TextView>(R.id.doc_selected_tv)
        val txt_edit = view.findViewById<TextView>(R.id.txt_edit)
        val deleteImg = view.findViewById<LinearLayout>(R.id.edit_doc_ll)

        val title = view.findViewById<TextView>(R.id.title)
        val docType = view.findViewById<EditText>(R.id.proff_spinner)
        val issueDesign = view.findViewById<EditText>(R.id.issue_design)
        val contact_number = view.findViewById<EditText>(R.id.contact_number)
        val docNumber = view.findViewById<EditText>(R.id.document_number)
        val issuedDate = view.findViewById<EditText>(R.id.issued_date)

        val browseImage = view.findViewById<LinearLayout>(R.id.browse_button)
        val captureImage = view.findViewById<LinearLayout>(R.id.capture_button)

        val ll_layout = view.findViewById<LinearLayout>(R.id.ll_layout)
        val arrow_down = view.findViewById<ImageView>(R.id.arrow_down)
        val arrow_up = view.findViewById<ImageView>(R.id.arrow_up)
        val doc_documents = view.findViewById<TextView>(R.id.doc_documents)

        val doc_capture = view.findViewById<TextView>(R.id.doc_capture)
        val doc_gallary = view.findViewById<TextView>(R.id.doc_gallary)

        fun bind(item: DocumentListItem) {
            setPrevData(item)
        }

        private fun setPrevData(item: DocumentListItem) {
            try {
                title.setText(item.name)
                docType.setText(item.docName)
                issueDesign.setText(item.issueAuthDesg)

                if (item.issueDate.isEmpty()) {
                    issuedDate.setText("")
                } else {
                    if (item.issueDate == "null") {
                        issuedDate.setText("")
                    } else {
                        issuedDate.setText(item.issueDate)
                    }

                }
                if (item.contactNo == null || item.contactNo.isNullOrEmpty()) {
                    contact_number.setText("")
                } else {
                    if (item.contactNo == "null") {
                        contact_number.setText("")
                    } else {
                        contact_number.setText(item.contactNo)
                    }

                }
                docNumber.setText(item.docNo)

                if (item.isDocInsertedStatus) {
                    issueDesign.isFocusable = false
                    issueDesign.isFocusableInTouchMode = false

                    docNumber.isFocusable = false
                    docNumber.isFocusableInTouchMode = false

                    contact_number.isFocusable = false
                    contact_number.isFocusableInTouchMode = false

                    captureImage.visibility = View.GONE
                    browseImage.visibility = View.GONE

                    uploadImgLL.visibility = View.VISIBLE
                    //uploadTv.text = "View"
                    //uploadImgStatus.visibility = View.VISIBLE
                    if (item.fileNmae?.contains(".pdf") == true) {
                        uploadImg.setBackgroundResource(R.drawable.pdf)
                    }

                    if (item.remarks.equals("Reject", true)) {
                        //uploadImgStatus.setBackgroundResource(R.drawable.cross)
                        //browseImage.text = "Re-Upload(Gallery)"
                        browseImage.visibility = View.VISIBLE
                        //captureImage.text = "Re-Upload(Capture)"
                        captureImage.visibility = View.VISIBLE
                    }

                } else {
                    if (item.isBrowseStatus) {
                        if (item.fileNmae?.contains(".pdf") == true) {
                            uploadImg.setBackgroundResource(R.drawable.pdf)
                        } else {
                            uploadImg.setBackgroundResource(R.drawable.ga)
                        }
                        uploadImgLL.visibility = View.VISIBLE
                        deleteImg.visibility = View.VISIBLE
                        captureImage.visibility = View.GONE
                        browseImage.visibility = View.GONE
                    } else {
                        uploadImgLL.visibility = View.GONE
                        deleteImg.visibility = View.GONE
                        captureImage.visibility = View.VISIBLE
                        browseImage.visibility = View.VISIBLE
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    interface ApplDocListItemListener {
        fun onCaptureDoc(pos: Int, item: DocumentListItem)
        fun onBrowseDoc(pos: Int, item: DocumentListItem)
        fun onDelete(pos: Int)
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getItemViewType(position: Int): Int {
        return position
    }

}
package com.nic.mparivahan.dlservices.ui.ViewDocs

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.graphics.drawable.ColorDrawable
import android.net.http.SslError
import android.os.Build
import android.os.Environment
import android.os.Handler
import android.util.Base64
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.webkit.*
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.databinding.adapters.SeekBarBindingAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.APIController
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.dlservices.data.model.temp.InsertedDocBeanItem
import com.nic.mparivahan.dlservices.utilities.DMS_URL_FOR_IMAGE
import com.nic.mparivahan.dlservices.widget.PopUpClass
import java.io.File
import java.io.FileOutputStream
import java.util.*
import androidx.databinding.adapters.SeekBarBindingAdapter.setProgress
import com.nic.mparivahan.Echallan.Progress


class DocsListAdapter(
    private val mList: ArrayList<InsertedDocBeanItem>,
    private val mContext: Context,
    private val mAppNumber: String,
    private val stateCode: String,
) :
    RecyclerView.Adapter<DocsListAdapter.ViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.doc_list_adapter, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        var mSession = LanguageKeySession(mContext)
        val mModel = mList[position]

        holder.document_name_text.text = mSession.getPrefsData(LanguageConstants.Document_Name_Text, mContext.getString(R.string.doc_name))
        holder.proof_text.text = mSession.getPrefsData(LanguageConstants.proof_lbl, mContext.getString(R.string.proof))
        holder.issue_by_text.text = mSession.getPrefsData(LanguageConstants.issued_by, mContext.getString(R.string.issued_by))
        holder.issue_date_text.text = mSession.getPrefsData(LanguageConstants.doi, mContext.getString(R.string.issue_dates_dls))


        holder.document_name.text = mModel.docName
        holder.proof.text = mModel.docName

        if (mModel.issueAuthDesg.isNullOrEmpty() || mModel.issueAuthDesg == MultiServiceConstants.null_val) {
            holder.issued_by.text = MultiServiceConstants.NA
        } else {
            holder.issued_by.text = mModel.issueAuthDesg
        }

        if (mModel.issueDate.isNullOrEmpty() || mModel.issueDate == MultiServiceConstants.null_val) {
            holder.issued_date.text = MultiServiceConstants.NA
        } else {
            holder.issued_date.text = mModel.issueDate
        }

        holder.browse_button.setOnClickListener(View.OnClickListener {
            try{
                if (mModel?.fileNmae?.indexOf(".")!! > 0) {
                    val popUpClass = PopUpClass()
                    val fName = mModel.fileNmae?.substring(0, mModel.fileNmae!!.lastIndexOf("."))
                    val DMS_URL_FOR_IMAGES =
                        DMS_URL_FOR_IMAGE + fName + MultiServiceConstants.folder_name + mAppNumber +
                                MultiServiceConstants.state_code_2 + stateCode + "&status=NP&j_key=vVl%2FAz1yGsjOAG18WDeScg%3D%3D&j_securityKey=" + APIController.getInstance().sarthiDMSKey()
                    Log.d("DMS_URL_FOR_IMAGE", DMS_URL_FOR_IMAGES)


                    if (mModel.fileNmae?.contains(MultiServiceConstants.pdf_dot)!!) {
                        Log.d("gaurav1", mModel.fileNmae)
                        val d = Dialog(mContext)
                        d.setContentView(R.layout.view_docs_adapter)
                        d.window!!.setBackgroundDrawable(ColorDrawable(Color.WHITE))

                        var mWebview = d.findViewById(R.id.aboutUsWv) as WebView
                        val messageButton = d.findViewById(R.id.messageButton) as TextView

                        mWebview.settings.javaScriptEnabled = true
                        mWebview.loadUrl(DMS_URL_FOR_IMAGES)
                        messageButton.text = mSession.getPrefsData(LanguageConstants.BTN_OK,
                            mContext.getString(R.string.ok_txt))

                        messageButton.setOnClickListener { d.dismiss() }

                        //d.show()

                    } else {
                        val d = Dialog(mContext)
                        d.setContentView(R.layout.view_docs_adapter)
                        d.window!!.setBackgroundDrawable(ColorDrawable(Color.WHITE))

                        var mWebview = d.findViewById(R.id.aboutUsWv) as WebView

                        val messageButton = d.findViewById(R.id.messageButton) as TextView

                        messageButton.text = mSession.getPrefsData(LanguageConstants.BTN_OK,
                            mContext.getString(R.string.ok_txt))

                        messageButton.setOnClickListener { d.dismiss() }

                        try{
                            val pDialog = ProgressDialog(mContext)
                            val session = LanguageKeySession(mContext)
                            pDialog.setMessage(
                                session.getPrefsData(
                                    LanguageConstants.label_challan_please_wait,
                                    mContext.getString(R.string.please_wait)
                                )
                            )

                            val html = "<html><body><img src=\"$DMS_URL_FOR_IMAGES\" width=\"100%\" height=\"100%\"\"/></body></html>"
                            mWebview.loadData(html, MultiServiceConstants.text_html, null)

                            mWebview.webViewClient = object : WebViewClient() {
                                @SuppressLint("NewApi")
                                override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                                    val url = request?.url.toString()
                                    view?.loadUrl(url)
                                    return super.shouldOverrideUrlLoading(view, request)
                                }

                                override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                                    pDialog.show()
                                    super.onPageStarted(view, url, favicon)
                                }

                                override fun onPageFinished(view: WebView?, url: String?) {
                                    pDialog.dismiss()
                                    super.onPageFinished(view, url)
                                }

                                override fun onReceivedError(view: WebView, request: WebResourceRequest, error: WebResourceError) {
                                    pDialog.dismiss()
                                    super.onReceivedError(view, request, error)
                                }
                            }

                        }catch (e : Exception){
                            Toast.makeText(mContext,
                                mSession.getPrefsData(LanguageConstants.SERVICE_NOT_AVAIL,
                                    mContext.getString(R.string.no_Details_are_avail)),
                                Toast.LENGTH_SHORT).show()
                        }
                        d.show()
                    }

                }
            }catch (e : Exception){
            }
        })
    }


    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val document_name: TextView = itemView.findViewById(R.id.document_name)
        val proof: TextView = itemView.findViewById(R.id.proof)
        val issued_by: TextView = itemView.findViewById(R.id.issued_by)
        val issued_date: TextView = itemView.findViewById(R.id.issued_date)
        val browse_button: LinearLayout = itemView.findViewById(R.id.browse_button)

        val document_name_text: TextView = itemView.findViewById(R.id.document_name_text)
        val proof_text: TextView = itemView.findViewById(R.id.proof_text)
        val issue_by_text: TextView = itemView.findViewById(R.id.issue_by_text)
        val issue_date_text: TextView = itemView.findViewById(R.id.issue_date_text)

    }

}

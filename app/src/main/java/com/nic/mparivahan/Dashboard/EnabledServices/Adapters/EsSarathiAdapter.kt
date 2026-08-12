package com.nic.mparivahan.Dashboard.EnabledServices.Adapters

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.ClServices.View.NewCl.NewClOne
import com.nic.mparivahan.ClServicesMainScreens.ClServicesMainScreen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant
import com.nic.mparivahan.DLServicesAuth.View.DlServicesMainScreen
import com.nic.mparivahan.Dashboard.EnabledServices.EsActivity
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Dashboard.EsSectionActivity
import com.nic.mparivahan.LLMainScreen.LLMain
import com.nic.mparivahan.LLServices.editlearnerlicence.Activity.EditLearnerAppScreen
import com.nic.mparivahan.NewDlScreen.Activity.LLNoCheckActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.Sarathi.AddCov.View.CovApplication
import com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Activity.ApplicationDetails
import com.nic.mparivahan.Sarathithreeservices.view.ApplicationStatusActivity
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.dlservices.newlearner.LearnerLicenceAadharScreen
import com.nic.mparivahan.dlservices.newlearner.LearnerLicenceDownloadActivity
import com.nic.mparivahan.dlservices.newlearner.LearnerLicenseTestActivity
import com.nic.mparivahan.dlservices.ui.ViewDocs.AppNumberScreen
import com.nic.mparivahan.dlservices.ui.appcancel.ApplicationCancel

class EsSarathiAdapter (private val mList: ArrayList<Enabledservice>, private val mContext: Context,var state_code:String) :
    RecyclerView.Adapter<EsSarathiAdapter.ViewHolder>() {

    var count = "T"

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.es_sarathi_adapter, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val langSession = LanguageKeySession(mContext)

        if(count == "T" && position == 3)
        {

            holder.es_sarathi_service_name.text = langSession.getPrefsData(LanguageConstants.LABEL_VIEW_MORE, "View More")
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_view))

        }
        else
        {
            try
            {
                var mModel = mList[position]

                if (mModel.servCode == "513") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(LanguageConstants.CHECK_DL_SERV_DUPL_DL, mModel.servName)
                } else if (mModel.servCode == "514") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                            mModel.servName
                        )
                } else if (mModel.servCode == "515") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                            mModel.servName
                        )
                } else if (mModel.servCode == "516") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                            mModel.servName
                        )
                } else if (mModel.servCode == "523") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.CHECK_DL_SERV_EXTRACT_DL,
                            mModel.servName
                        )
                } else if (mModel.servCode == "525") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.CHECK_DL_SERV_INTERN_DL_PERM,
                            mModel.servName
                        )
                } else if (mModel.servCode == "524") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.hill_region_title,
                            mModel.servName
                        )
                }else if (mModel.servCode == "548") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.change_birth_dl,
                            mModel.servName
                        )
                }else if (mModel.servCode == "551") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.new_cl,
                            mModel.servName
                        )
                }else if (mModel.servCode == "559") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.change_name_in_cl,
                            mModel.servName
                        )
                }else if (mModel.servCode == "504") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.coa_ll,
                            mModel.servName
                        )
                }else if (mModel.servCode == "203") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.service_withdraw,
                            mModel.servName
                        )
                }else if (mModel.servCode == "201") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_APPLICATION_STATUS,
                            mModel.servName
                        )
                }else if (mModel.servCode == "553") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.coa_in_cl,
                            mModel.servName
                        )
                }else if (mModel.servCode == "554") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.duplicate_cl,
                            mModel.servName
                        )
                } else if (mModel.servCode == "204") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_DL_SERV_UPDATE_MOB,
                            mModel.servName
                        )
                } else if (mModel.servCode == "902") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.btn_Download_Appointment_Slip,
                            mModel.servName
                        )

                } else if (mModel.servCode == "901") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.BTN_CHALLAN_PRINT_RECEIPT,
                            mModel.servName
                        )
                } else if (mModel.servCode == "903") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.download_forms,
                            mModel.servName
                        )
                } else if (mModel.servCode == "502") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.duplicate_ll,
                            mModel.servName
                        )
                }else if (mModel.servCode == "552") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.renewal_of_cl,
                            mModel.servName
                        )
                }else if (mModel.servCode == "511") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.new_driving_licence,
                            mModel.servName
                        )
                }else if (mModel.servCode == "908") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.view_docs,
                            mModel.servName
                        )
                }else if (mModel.servCode == "909") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.add_class_of_vehicle,
                            mModel.servName
                        )
                }else if (mModel.servCode == "526") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.change_name_dl,
                            mModel.servName
                        )
                }else if (mModel.servCode == "460") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.app_cancel_service,
                            mModel.servName
                        )
                }else if (mModel.servCode == "907") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.edit_app_in_ll,
                            mModel.servName
                        )
                }else if (mModel.servCode == "574") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.change_name_in_ll,
                            mModel.servName
                        )
                }else if (mModel.servCode == "528") {
                    holder.es_sarathi_service_name.text =
                        langSession.getPrefsData(
                            LanguageConstants.PHOTO_SIGNATURE,
                            mModel.servName
                        )
                }else {
                    holder.es_sarathi_service_name.text = mModel.servName
                }
//                holder.es_sarathi_service_name.text = mModel.servName
                seticon(mModel.servCode,holder)
            }
            catch (e:Exception)
            {
                e.printStackTrace()
            }


        }



        holder.layout_es_sarathi.setOnClickListener(View.OnClickListener {

            if(position==3)
            {
              /*  var intent = Intent(mContext, EsActivity::class.java)
                intent.putExtra("state_code", state_code)
                mContext.startActivity(intent)
*/
                var intent = Intent(mContext, EsSectionActivity::class.java)
                intent.putExtra("state_code", state_code)
                mContext.startActivity(intent)

            }
            else
            {
                var mModel = mList[position]

                when (mModel.servCode) {
                    "511" -> {
                        val intent = Intent(mContext, LLNoCheckActivity::class.java)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            "511"
                        )
                        mContext.startActivity(intent)
                    }
                    "513" -> {
                        val intent = Intent(mContext, DlServicesMainScreen::class.java)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.DUPLICATE_DL_CODE
                        )
                        mContext.startActivity(intent)
                    }

                    "514" -> {
                        val intent = Intent(mContext, DlServicesMainScreen::class.java)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.DL_RENEWAL_CODE
                        )
                        mContext.startActivity(intent)
                    }

                    "515" -> {
                        val intent = Intent(mContext, DlServicesMainScreen::class.java)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.CHANGE_OF_ADDRESS_CODE
                        )
                        mContext.startActivity(intent)
                    }

                    "516" -> {
                        val intent = Intent(mContext, DlServicesMainScreen::class.java)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.DL_REPLACEMENT_CODE
                        )
                        mContext.startActivity(intent)
                    }

                    "523" -> {
                        val intent = Intent(mContext, DlServicesMainScreen::class.java)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.DL_EXTRACT_CODE
                        )
                        mContext.startActivity(intent)
                    }

                    "525" -> {
                        val intent = Intent(mContext, DlServicesMainScreen::class.java)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.SERVICE_IDP_OF_DL_CODE
                        )
                        mContext.startActivity(intent)
                    }

                    "501" -> {
                        val intent = Intent(mContext, LearnerLicenceAadharScreen::class.java)
                        intent.putExtra("state_code",state_code)
                        val sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.NEW_LL
                        )
                        mContext.startActivity(intent)
                    }

                    "201" -> {
                        val challan = Intent(mContext, ApplicationStatusActivity::class.java)
                        val sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(holder.es_sarathi_service_name.text.toString(), "201")
                        mContext.startActivity(challan)
                    }

                    "204" -> {
                        val challan = Intent(mContext, DlServicesMainScreen::class.java)
                        val sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(holder.es_sarathi_service_name.text.toString(), "204")
                        mContext.startActivity(challan)
                    }

                    "910" -> {
                        val intent = Intent(mContext, LearnerLicenseTestActivity::class.java)
                        intent.putExtra("state_code",state_code)
                        val sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.NEW_LL_TEST
                        )
                        mContext.startActivity(intent)
                    }
                    "960" -> {
                        val intent = Intent(mContext, LearnerLicenceDownloadActivity::class.java)
                        intent.putExtra("state_code", state_code)
                        val sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.NEW_LL_TEST
                        )
                        mContext.startActivity(intent)
                    }

                    "903" -> {
                        val d = Dialog(mContext)
                        d.setContentView(R.layout.download_forms)
                        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

                        val cancelIv = d.findViewById(R.id.cancelIv) as ImageView
                        val form_one = d.findViewById(R.id.form_one) as TextView
                        val form_two = d.findViewById(R.id.form_two) as TextView
                        val tv_title = d.findViewById(R.id.tv_title) as TextView

                        tv_title.text =
                            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
                        form_one.text =
                            langSession.getPrefsData(LanguageConstants.LABEL_VIEW_FORM_1, "View Form 1-A")
                        form_two.text =
                            langSession.getPrefsData(LanguageConstants.LABEL_VIEW_FORM_2, "View Form 2")

                        val i_session = SarthiSession(mContext)
                        if (i_session.getCode().equals("4", true)) {
                            form_two.text =
                                langSession.getPrefsData(LanguageConstants.LABEL_FORM_4, "View Form 4-A")
                        } else {
                            form_two.text =
                                langSession.getPrefsData(LanguageConstants.LABEL_VIEW_FORM_2, "View Form 2")
                        }

                        cancelIv.setOnClickListener {
                            d.dismiss()
                        }


                        form_one.setOnClickListener {
                            d.dismiss()
                            val challan = Intent(mContext, ApplicationStatusActivity::class.java)
                            val sahi_session = SarthiSession(mContext)
                            sahi_session.savePage(
                                langSession.getPrefsData(
                                    LanguageConstants.LABEL_VIEW_FORM_1,
                                    "View Form 1-A"
                                )!!,
                                "1000"
                            )
                            mContext.startActivity(challan)
                        }

                        form_two.setOnClickListener {
                            d.dismiss()
                            val challan = Intent(mContext, ApplicationStatusActivity::class.java)
                            val sahi_session = SarthiSession(mContext)
                            sahi_session.savePage(
                                langSession.getPrefsData(
                                    LanguageConstants.LABEL_VIEW_FORM_2,
                                    "View Form 2"
                                )!!,
                                "1002"
                            )
                            mContext.startActivity(challan)
                        }

                        d.show()

                    }
                    "902" -> {
                        val challan = Intent(mContext, ApplicationStatusActivity::class.java)
                        val sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(holder.es_sarathi_service_name.text.toString(), "902")
                        mContext.startActivity(challan)
                    }
                    "901" -> {
                        try {
                            val challan = Intent(mContext, ApplicationStatusActivity::class.java)
                            val sahi_session = SarthiSession(mContext)
                            sahi_session.savePage(holder.es_sarathi_service_name.text.toString(), "901")
                            mContext.startActivity(challan)
                        } catch (E: Exception) {
                            E.printStackTrace()
                        }

                    }
                    "559" -> {
                        try {
                            val challan = Intent(mContext, ClServicesMainScreen::class.java)
                            val sahi_session = SarthiSession(mContext)
                            sahi_session.savePage(holder.es_sarathi_service_name.text.toString(), "559")
                            mContext.startActivity(challan)
                        } catch (E: Exception) {
                            E.printStackTrace()
                        }

                    }
                    "552" -> {
                        try {
                            val challan = Intent(mContext, ClServicesMainScreen::class.java)
                            val sahi_session = SarthiSession(mContext)
                            sahi_session.savePage(holder.es_sarathi_service_name.text.toString(), "552")
                            mContext.startActivity(challan)
                        } catch (E: Exception) {
                            E.printStackTrace()
                        }
                    }
                    "553" -> {
                        try {
                            val challan = Intent(mContext, ClServicesMainScreen::class.java)
                            val sahi_session = SarthiSession(mContext)
                            sahi_session.savePage(holder.es_sarathi_service_name.text.toString(), "553")
                            mContext.startActivity(challan)
                        } catch (E: Exception) {
                            E.printStackTrace()
                        }
                    }
                    "554" -> {
                        try {
                            val challan = Intent(mContext, ClServicesMainScreen::class.java)
                            val sahi_session = SarthiSession(mContext)
                            sahi_session.savePage(holder.es_sarathi_service_name.text.toString(), "554")
                            mContext.startActivity(challan)
                        } catch (E: Exception) {
                            E.printStackTrace()
                        }
                    }
                    "524" -> {
                        try {
                            val challan = Intent(mContext, DlServicesMainScreen::class.java)
                            val sahi_session = SarthiSession(mContext)
                            sahi_session.savePage(holder.es_sarathi_service_name.text.toString(), "524")
                            mContext.startActivity(challan)
                        } catch (E: Exception) {
                            E.printStackTrace()
                        }
                    }
                    "548" -> {
                        try {
                            val challan = Intent(mContext, DlServicesMainScreen::class.java)
                            val sahi_session = SarthiSession(mContext)
                            sahi_session.savePage(holder.es_sarathi_service_name.text.toString(), "548")
                            mContext.startActivity(challan)
                        } catch (E: Exception) {
                            E.printStackTrace()
                        }
                    }
                    "551" -> {
                        try {
                            val challan = Intent(mContext, NewClOne::class.java)
                            val sahi_session = SarthiSession(mContext)
                            sahi_session.savePage(holder.es_sarathi_service_name.text.toString(), "551")
                            mContext.startActivity(challan)
                        } catch (E: Exception) {
                            E.printStackTrace()
                        }
                    }
                    "460" -> {
                        try {
                            val challan = Intent(mContext, ApplicationCancel::class.java)
                            val sahi_session = SarthiSession(mContext)
                            sahi_session.savePage(holder.es_sarathi_service_name.text.toString(), "460")
                            mContext.startActivity(challan)
                        } catch (E: Exception) {
                            E.printStackTrace()
                        }
                    }
                    "574" -> {
                        val intent = Intent(mContext, LLMain::class.java)
                        intent.putExtra("state_code",state_code)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.LL_CHANGE_NAME
                        )
                        mContext.startActivity(intent)
                    }
                    "502" -> {
                        val intent = Intent(mContext, LLMain::class.java)
                        intent.putExtra("state_code",state_code)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.LL_DUPLICATE
                        )
                        mContext.startActivity(intent)
                    }
                    "504" -> {
                        val intent = Intent(mContext, LLMain::class.java)
                        intent.putExtra("state_code",state_code)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.LL_CHANGE_ADDRESS
                        )
                        mContext.startActivity(intent)
                    }
                    "909" -> {
                        val intent = Intent(mContext, CovApplication::class.java)
                        intent.putExtra("state_code",state_code)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.add_documents
                        )
                        mContext.startActivity(intent)
                    }
                    "203" -> {
                        val intent = Intent(mContext, ApplicationDetails::class.java)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.service_with
                        )
                        mContext.startActivity(intent)
                    }
                    "907" -> {
                        val intent = Intent(mContext, EditLearnerAppScreen::class.java)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.ll_edit
                        )
                        mContext.startActivity(intent)
                    }
                    "908" -> {
                        val intent = Intent(mContext, AppNumberScreen::class.java)
                        intent.putExtra("state_code",state_code)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.view_upload_docs
                        )
                        mContext.startActivity(intent)
                    }
                    "909" -> {
                        val intent = Intent(mContext, CovApplication::class.java)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.add_documents
                        )
                        mContext.startActivity(intent)
                    }
                    "526" -> {
                        val intent = Intent(mContext, DlServicesMainScreen::class.java)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.DL_CHANGE_NAME
                        )
                        mContext.startActivity(intent)
                    }
                    "528" -> {
                        val intent = Intent(mContext, DlServicesMainScreen::class.java)
                        var sahi_session = SarthiSession(mContext)
                        sahi_session.savePage(
                            holder.es_sarathi_service_name.text.toString(),
                            SContant.PHOTO_SIGNATURE
                        )
                        mContext.startActivity(intent)
                    }
                    else -> {
                        var intent = Intent(mContext, EsActivity::class.java)
                        intent.putExtra("state_code", state_code)
                        mContext.startActivity(intent)
                    }
                }
            }
        })
    }



    override fun getItemCount(): Int
    {
        if(mList.size >= 3)
        {
            count = "T"
            return 4
        }
        else
        {
            count = "F"
            return mList.size
        }
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val es_sarathi_service_name: TextView = itemView.findViewById(R.id.es_sarathi_service_name)
        val layout_es_sarathi: LinearLayout = itemView.findViewById(R.id.layout_es_sarathi)
        val es_image: ImageView = itemView.findViewById(R.id.es_image)
    }


    fun seticon(servCode:String,holder: ViewHolder)
    {
        if(servCode == "513")
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_newdriving))
        }
        else if(servCode == "514")
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_learnerr))
        }
        else if(servCode == "515")
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.mvvm_ic_addres))

        }
        else if(servCode == "516")
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_exxtract))
        }
        else if(servCode == "523")
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.mvvm_ic_addres))
        }
        else if(servCode == "525")
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.mvvm_dl))
        }

        else if(servCode == "201")
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.check_list))


        }
        else if(servCode == "202")
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.dispose_icon))


        }
        else if(servCode == "204")
        {
            holder.es_image.setImageDrawable(mContext.resources.getDrawable(R.drawable.smartphone))
        }

        else
        {


        }

    }
}


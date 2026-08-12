package com.nic.mparivahan.Sos

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.LanguageChange.Companion.addContact
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Sos.NetworkServices.SOSService
import com.nic.mparivahan.Sos.SAdapter.ContactListAdapter
import com.nic.mparivahan.Sos.SAdapter.RelationAdapter
import com.nic.mparivahan.Sos.SModle.GetContact
import com.nic.mparivahan.Sos.SModle.MparRelation
import com.nic.mparivahan.Sos.SModle.MparSosContact
import com.nic.mparivahan.Sos.SRepository.SosRepository
import com.nic.mparivahan.Sos.SViewModle.SosViewModel
import com.nic.mparivahan.Sos.SViewModle.SosViewModelFactory
import com.nic.mparivahan.Sos.SosInterface.DeletContact
import com.nic.mparivahan.Sos.SosInterface.EditContactDetails
import com.nic.mparivahan.databinding.ActivityAddContactScreenBinding
import org.json.JSONObject

class AddContactScreen : AppCompatActivity(), DeletContact, EditContactDetails {
    lateinit var sosViewModle: SosViewModel
    private lateinit var sosService: SOSService
    lateinit var addContactFloatingButton: MovableFloatingActionButton
    lateinit var contactRecyclerView: RecyclerView
    lateinit var sessionManager: UserSessionManager
    lateinit var pDialog: ProgressDialog

    lateinit var getContact: GetContact
    var pos: Int = 0
    lateinit var contactadapter: ContactListAdapter
    var relationMasterHashMap: HashMap<Int, String> = HashMap<Int, String>()
    lateinit var list: ArrayList<MparRelation>
    var mcontactsosList = ArrayList<MparSosContact>()
    var capitalCities = HashMap<String, String>()
    lateinit var add_to_contact_linear: LinearLayout
    lateinit var recycle_linear: LinearLayout
    lateinit var nexgenarrow: LinearLayout

    private lateinit var binding: ActivityAddContactScreenBinding
    lateinit var session: LanguageKeySession

    @SuppressLint("NewApi")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddContactScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        session = LanguageKeySession(this)
        addContact(this@AddContactScreen, binding)
        sosService = SOSService.getInstance(this@AddContactScreen)
        //setContentView(R.layout.activity_add_contact_screen)

        addContactFloatingButton = findViewById(R.id.add_person_fab)
        contactRecyclerView = findViewById(R.id.contactRecyclerView)
        add_to_contact_linear = findViewById(R.id.add_to_contact_linear)
        recycle_linear = findViewById(R.id.recycle_linear)
        nexgenarrow = findViewById(R.id.nexgenarrow)
        contactRecyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        sessionManager = UserSessionManager(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(session.getPrefsData(LanguageConstants.label_challan_please_wait, "Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        nexgenarrow.setOnClickListener {

            finish()
        }

        addContactFloatingButton.setOnClickListener {

            addContactDiloge(this)
        }

        sosViewModle = ViewModelProvider(
            this,
            SosViewModelFactory(SosRepository(sosService))
        ).get(SosViewModel::class.java)
        pDialog.show()
        sosViewModle.getRelationMaster()

        //get the relationMasterList -- >
        sosViewModle.getrelationMasterList.observe(this) {
            // Log.e("GetRelationMasterList", it.toString())
            if (it.statusCode.equals("MSTR001", true)) {
                list = it.mparRelation as ArrayList<MparRelation>
                for (item in list) {
                    Log.e("item", item.relName)
                    relationMasterHashMap.put(item.relId, item.relName)
                }

                list.add(
                    0, MparRelation(
                        0,
                        session.getPrefsData(
                            LanguageConstants.LABEL_SELECT_RELATION,
                            "Select Relation"
                        )
                            .toString(), 0
                    )
                )


            }

            sosViewModle.getContactListService(sessionManager.getID().toLong())

        }


        sosViewModle.getrelationMasterListError.observe(this) {

            pDialog.dismiss()
        }


        //getContactlist --- >
        sosViewModle.getContList.observe(this) {
            //Log.e("ContactListMaster --> ", it.toString())
            pDialog.dismiss()
            try {
                mcontactsosList.clear()
                val jsonObject = JSONObject(it.toString())
                if (jsonObject.has("statusCode")) {
                    // Log.e("ContactListMaster --> ", "1")

                    val status_code = jsonObject.getString("statusCode")

                    if (status_code.toString().equals("SOS001", true)) {
                        var jsonArray = jsonObject.getJSONArray("sosContacts")

                        for (item in 0..jsonArray.length() - 1) {
                            //     Log.e("ContactListMaster --> ", "2")

                            var jobject = jsonArray.getJSONObject(item)
                            var soscRecordId = jobject.getInt("soscRecordId")
                            var soscCreatedAt = jobject.getString("soscCreatedAt")
                            var soscCtzId = jobject.getInt("soscCtzId")
                            var soscMobile = jobject.getString("soscMobile")
                            var soscName = jobject.getString("soscName")
                            var soscRelation = jobject.getInt("soscRelation")
                            var soscStatus = jobject.getInt("soscStatus")
                            var soscUpdatedAt = jobject.getString("soscUpdatedAt")

                            if (soscStatus == 1) {
                                Log.e("ContactListMaster --> ", "3")

                                var mparSosContact = MparSosContact(
                                    soscCreatedAt,
                                    soscCtzId,
                                    soscMobile,
                                    soscName,
                                    soscRecordId,
                                    soscRelation,
                                    soscStatus,
                                    soscUpdatedAt
                                )
                                mcontactsosList.add(mparSosContact)
                            }
                        }
                        if (mcontactsosList.size > 0) {
                            Log.e("ContactListMaster --> ", "1")
                            add_to_contact_linear.visibility = View.GONE
                            contactRecyclerView.visibility = View.VISIBLE
                            recycle_linear.visibility = View.VISIBLE
                            contactadapter =
                                ContactListAdapter(mcontactsosList, relationMasterHashMap, this)
                            contactRecyclerView.adapter = contactadapter
                            if (mcontactsosList.size >= 5) {
                                addContactFloatingButton.visibility = View.INVISIBLE
                            }
                        } else {
                            addContactFloatingButton.visibility = View.VISIBLE
                            contactRecyclerView.visibility = View.GONE
                            recycle_linear.visibility = View.GONE

                            add_to_contact_linear.visibility = View.VISIBLE
                        }
                    } else if (status_code.toString().equals("SOS099", true)) {
                        add_to_contact_linear.visibility = View.VISIBLE
                        addContactFloatingButton.visibility = View.VISIBLE
                        contactRecyclerView.visibility = View.GONE
                        recycle_linear.visibility = View.GONE


                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


        sosViewModle.getContListError.observe(this) {
            pDialog.dismiss()
            Log.e("error", it.toString())
        }


        //get the save contact details -->
        sosViewModle.contactsaveResult.observe(this) {
            //  Log.e("savecontactlist -- >", it.toString())

            when {
                it.statusCode.toString().equals("SOS001", true) -> {
                    Toast.makeText(
                        this,
                        session.getPrefsData(LanguageConstants.LABEL_CONTACT_ADDED_SUCCESSFULLY, "Contact details added successfully"),
                        Toast.LENGTH_SHORT
                    )
                        .show()

                    ///Toast.makeText(this, session.getPrefsData( LanguageKey.label_sos_cont_add_succ,"Contact details added successfully"), Toast.LENGTH_SHORT).show()

                    sosViewModle.getContactListService(sessionManager.getID().toLong())
                }
                it.statusCode.toString().equals("SOS006", true) -> {
                    pDialog.dismiss()
                    pop_up_msg(it.statusDesc.toString())
                }
                it.statusCode.equals("SOS005", true) -> {
                    pDialog.dismiss()
                    pop_up_msg(it.statusDesc)
                }
                else -> {
                    pDialog.dismiss()
                    pop_up_msg(session.getPrefsData(LanguageConstants.LABEL_UNABLE_ADD_CONTACT, "Unable to add the contact details, Please try after some time!"))


                }
            }

        }

        sosViewModle.contactsaveError.observe(this, Observer
        {
            pDialog.dismiss()
            Log.e("error", it.toString())
        })

        //updated Result -- >
        sosViewModle.updateSosContact.observe(this, Observer
        {
            // Log.e("savecontactlist -- >", it.toString())
            if (it.statusCode.toString().equals("SOS001", true)) {
                Toast.makeText(this, session.getPrefsData(LanguageConstants.LABEL_CONTACT_UPDATED_SUCCESSFULLY, "Contact details updated successfully"), Toast.LENGTH_SHORT)
                    .show()

                ///Toast.makeText(this, session.getPrefsData( LanguageKey.label_sos_cont_updt_succ,"Contact details updated successfully"), Toast.LENGTH_SHORT).show()


                sosViewModle.getContactListService(sessionManager.getID().toLong())
            } else if (it.statusCode.equals("SOS005", true)) {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                pop_up_msg(it.statusDesc)

                //pop_up_msg("")
            }

        })

        sosViewModle.updateSosContactError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            Log.e("error", it.toString())
        }




        sosViewModle.deletresult.observe(this) {
            Log.e("delet -- >", it.toString())

            if (it.statusCode.toString().equals("SOS001", true)) {
                pDialog.dismiss()
                contactadapter.removeItem(pos)
                if (contactadapter.getsize() == 0) {
                    add_to_contact_linear.visibility = View.VISIBLE
                    recycle_linear.visibility = View.GONE
                } else if (contactadapter.getsize() >= 5) {
                    recycle_linear.visibility = View.INVISIBLE
                    addContactFloatingButton.visibility = View.INVISIBLE
                } else {
                    recycle_linear.visibility = View.VISIBLE
                    addContactFloatingButton.visibility = View.VISIBLE
                }
                Toast.makeText(this, session.getPrefsData(LanguageConstants.LABEL_CONTACT_REMOVED_SUCCESSFULLY, "Contact removed successfully"), Toast.LENGTH_SHORT).show()
                ///Toast.makeText(this, session.getPrefsData( LanguageKey.label_sos_cont_remove_succ,"Contact removed successfully"), Toast.LENGTH_SHORT).show()

            } else {
                pDialog.dismiss()
                Toast.makeText(this, session.getPrefsData(LanguageConstants.LABEL_CONTACT_FAILED_TO_REMOVE, "Failed to remove the contact"), Toast.LENGTH_SHORT).show()
                ///Toast.makeText(this, session.getPrefsData( LanguageKey.label_sos_cont_remove_fail,"Failed to removed the contact"), Toast.LENGTH_SHORT).show()

            }
        }

        sosViewModle.deletresultError.observe(this, Observer
        {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            Toast.makeText(this, session.getPrefsData(LanguageConstants.LABEL_CONTACT_FAILED_TO_REMOVE, "Failed to remove the contact"), Toast.LENGTH_SHORT).show()
            ///Toast.makeText(this, session.getPrefsData( LanguageKey.label_sos_cont_remove_fail,"Failed to removed the contact"), Toast.LENGTH_SHORT).show()


        })

    }

    override fun onBackPressed() {
        //super.onBackPressed()
        finish()
    }

    fun addContactDiloge(context: Context?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.save_contact_diloge)
        d.setCancelable(false)
        d.setCanceledOnTouchOutside(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val ok_button = d.findViewById(R.id.save_button) as LinearLayout
        val closebutton = d.findViewById(R.id.closebutton) as LinearLayout


        val full_name = d.findViewById(R.id.full_name) as EditText
        val phone_number = d.findViewById(R.id.phone_number) as EditText
        val select_spinner = d.findViewById(R.id.select_spinner) as Spinner
        val tv_name = d.findViewById(R.id.tv_name) as TextView
        tv_name.text = session.getPrefsData(LanguageConstants.LABEL_NAME, "Name")
        full_name.hint=session.getPrefsData(LanguageConstants.LABEL_LOG_ENTR_NAME, "Name")

        val tv_phone_no = d.findViewById<TextView>(R.id.tv_phone_no)
        tv_phone_no.text = session.getPrefsData(LanguageConstants.LABEL_PHONE_NUMBER, "Phone Number")
        phone_number.hint=session.getPrefsData(LanguageConstants.LABEL_LOG_ENTR_MOB_NO, "Please enter the mobile number")

        val tv_relation = d.findViewById<TextView>(R.id.tv_relation)
        tv_relation.text = session.getPrefsData(LanguageConstants.LABEL_RELATION, "Relation")
        val tv_save = d.findViewById<TextView>(R.id.tv_save)
        //VAHAN_BTN_CANCEL
        tv_save.text = session.getPrefsData(LanguageConstants.LABEL_SAVE, "Save")

        val tv_close= d.findViewById<TextView>(R.id.tv_close)
        tv_close.text = session.getPrefsData(LanguageConstants.BTN_DL_SERV_CLOSE, "Close")

        /*val tv_name = d.findViewById<TextView>(R.id.tv_name)
        val tv_phone_no = d.findViewById<TextView>(R.id.tv_phone_no)
        val tv_relation = d.findViewById<TextView>(R.id.tv_relation)
        val tv_save = d.findViewById<TextView>(R.id.tv_save)
        val tv_close= d.findViewById<TextView>(R.id.tv_close)

        tv_name.text = session.getPrefsData(LanguageKey.label_sos_name, "Name")
        tv_phone_no.text = session.getPrefsData(LanguageKey.label_sos_phone_no, "Phone Number")
        tv_relation.text = session.getPrefsData(LanguageKey.label_sos_relation, "Relation")
        tv_save.text = session.getPrefsData(LanguageKey.btn_sos_save, "Save")
        tv_close.text = session.getPrefsData(LanguageKey.btn_sos_close, "Close")*/

        val adapter = RelationAdapter(this, list as ArrayList<MparRelation?>?)
        select_spinner.adapter = adapter
        closebutton.setOnClickListener(View.OnClickListener {

            d.dismiss()
        })

        ok_button.setOnClickListener {
            // d.dismiss()

            var name = full_name.text.toString()
            var mobile_no = phone_number.text.toString()

            if (name.length < 3) {
                Toast.makeText(this, session.getPrefsData(LanguageConstants.LABEL_ENTER_VALID_NAME, "Please enter the valid name"), Toast.LENGTH_SHORT).show()
                //Toast.makeText(this, session.getPrefsData(LanguageKey.label_usr_valid_name, "Please enter valid name"), Toast.LENGTH_SHORT).show()

            } else if (mobile_no.length < 10) {
                Toast.makeText(this, session.getPrefsData(LanguageConstants.LABEL_ENTER_VALID_MOBILE_NO, "Please enter the valid mobile number"), Toast.LENGTH_SHORT)
                    .show()

                ///Toast.makeText(this, session.getPrefsData( LanguageKey.label_log_entr_vali_mobno,"Please enter the valid mobile number"), Toast.LENGTH_SHORT).show()

            } else if (!UtilityUserAccout.isMobileValid(mobile_no)) {
                val toast = Toast.makeText(
                    applicationContext,
                    session.getPrefsData(LanguageConstants.LABEL_ENTER_VALID_MOBILE_NO, "Please enter the valid mobile number"),
                    Toast.LENGTH_LONG
                )
                toast.show()
                /* val toast = Toast.makeText(
              applicationContext,
              session.getPrefsData( LanguageKey.label_log_entr_vali_mobno,"Please enter the valid mobile number"),
              Toast.LENGTH_LONG
          )
          toast.show()*/

            } else if (select_spinner.selectedItemPosition == 0) {
                Toast.makeText(this, session.getPrefsData(LanguageConstants.LABEL_PLEASE_SELECT_RELATION, "Please select the relation"), Toast.LENGTH_SHORT).show()
                ///Toast.makeText(this, session.getPrefsData( LanguageKey.label_sos_selc_relat,"Please select the relation"), Toast.LENGTH_SHORT).show()

            } else {

                var reltion_contact = select_spinner.selectedItem as MparRelation
                pDialog.show()
                sosViewModle.saveContactDetails(
                    sessionManager.getID().toLong(),
                    name,
                    mobile_no,
                    reltion_contact.relId.toString()
                )
                d.dismiss()
            }

        }
        d.show()
    }

    override fun deletContact(position: Int, contact_id: Int) {
        pos = position
        pop_up_confirm(
            this,
            session.getPrefsData(
                LanguageConstants.LABEL_WANT_TO_PROCEED,
                getString(R.string.are_you_want_to_proceed)
            ),
            position,
            contact_id
        )
/*
        deletConfirmPopUp(
            this,
            "Are you Sure want to remove the contact from the list?",
            position,
            contact_id
        )
*/
    }


    fun deletConfirmPopUp(context: Context, message: String?, position: Int, contact_id: Int) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {
            pDialog.show()
            sosViewModle.deletTheResult(contact_id.toString())
            d.dismiss()
        }
        d.show()
    }

    fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView
        parivahan.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK,"OK")

        txt_dialog.text = message

        /*when (message) {
            "Unable to add the contact details, Please try after some time!" -> {
                txt_dialog.text = session.getPrefsData(LanguageKey.label_sos_unbl_add_cont, "Unable to add the contact details, Please try after some time!")
            }
        }*/

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    //update confirm diloge -- >
    fun updateConfirmDiloge(context: Context?, mcontact: MparSosContact) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.update_contact_details)
        d.setCancelable(false)
        d.setCanceledOnTouchOutside(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val ok_button = d.findViewById(R.id.save_button) as LinearLayout
        val closebutton = d.findViewById(R.id.closebutton) as LinearLayout
        val full_name = d.findViewById(R.id.full_name) as EditText
        val phone_number = d.findViewById(R.id.phone_number) as EditText
        val select_spinner = d.findViewById(R.id.select_spinner) as Spinner

        var contact: String = mcontact.soscName
        var phone_number_txt: String = mcontact.soscMobile

        full_name.setText(contact.toString())
        phone_number.setText(phone_number_txt.toString())
        val tv_name = d.findViewById(R.id.tv_name) as TextView
        tv_name.text = session.getPrefsData(LanguageConstants.LABEL_NAME, "Name")
        val tv_phone_no = d.findViewById<TextView>(R.id.tv_phone_no)
        tv_phone_no.text = session.getPrefsData(LanguageConstants.LABEL_PHONE_NUMBER, "Phone Number")
        val tv_relation = d.findViewById<TextView>(R.id.tv_relation)
        tv_relation.text = session.getPrefsData(LanguageConstants.LABEL_RELATION, "Relation")
        val tv_save = d.findViewById<TextView>(R.id.tv_update)
        tv_save.text = session.getPrefsData(LanguageConstants.BTN_UPDATE, "Update")

        val tv_close= d.findViewById<TextView>(R.id.tv_close)
        tv_close.text = session.getPrefsData(LanguageConstants.BTN_DL_SERV_CLOSE, "Close")

        /*val tv_name = d.findViewById<TextView>(R.id.tv_name)
        val tv_phone_no = d.findViewById<TextView>(R.id.tv_phone_no)
        val tv_relation = d.findViewById<TextView>(R.id.tv_relation)
        val tv_update = d.findViewById<TextView>(R.id.tv_update)
        val tv_close= d.findViewById<TextView>(R.id.tv_close)

        tv_name.text = session.getPrefsData(LanguageKey.label_sos_name, "Name")
        tv_phone_no.text = session.getPrefsData(LanguageKey.label_sos_phone_no, "Phone Number")
        tv_relation.text = session.getPrefsData(LanguageKey.label_sos_relation, "Relation")
        tv_update.text = session.getPrefsData(LanguageKey.btn_sos_update, "Update")
        tv_close.text = session.getPrefsData(LanguageKey.btn_sos_close, "Close")*/

        list.add(0, MparRelation(0, session.getPrefsData(LanguageConstants.LABEL_SELECT_RELATION, "Select Relation")
            .toString(), 0))
        val adapter = RelationAdapter(this, list as ArrayList<MparRelation?>?)
        select_spinner.adapter = adapter
        select_spinner.setSelection(getPosition(list, relationMasterHashMap, mcontact.soscRelation))


        closebutton.setOnClickListener {
            d.dismiss()
        }

        ok_button.setOnClickListener {
            // d.dismiss()

            var name = full_name.text.toString()
            var mobile_no = phone_number.text.toString()

            if (name.length < 3) {
                Toast.makeText(this, session.getPrefsData(LanguageConstants.LABEL_ENTER_VALID_NAME, "Please enter the valid name"), Toast.LENGTH_SHORT).show()
                //Toast.makeText(this, session.getPrefsData(LanguageKey.label_usr_valid_name, "Please enter valid name"), Toast.LENGTH_SHORT).show()

            } else if (mobile_no.length < 10) {
                Toast.makeText(this, session.getPrefsData(LanguageConstants.LABEL_ENTER_VALID_MOBILE_NO, "Please enter the valid mobile number"), Toast.LENGTH_SHORT)
                    .show()
                //Toast.makeText(this, session.getPrefsData( LanguageKey.label_log_entr_vali_mobno,"Please enter the valid mobile number"), Toast.LENGTH_LONG).show()

            } else if (select_spinner.selectedItemPosition == 0) {
                Toast.makeText(this, session.getPrefsData(LanguageConstants.LABEL_PLEASE_SELECT_RELATION, "Please select the relation"), Toast.LENGTH_SHORT).show()
                ///Toast.makeText(this, session.getPrefsData( LanguageKey.label_sos_selc_relat,"Please select the relation"), Toast.LENGTH_SHORT).show()


            } else {
                var reltion_contact = select_spinner.selectedItem as MparRelation
                pop_up_confirm(
                    d,
                    this,
                    session.getPrefsData(
                        LanguageConstants.LABEL_WANT_TO_PROCEED,
                        getString(R.string.are_you_want_to_proceed)
                    ),
                    mcontact.soscRecordId.toString(),
                    mobile_no,
                    name,
                    reltion_contact.relId.toString()
                )
            }

        }
        d.show()

    }

    private fun pop_up_confirm(
        mDialog: Dialog,
        context: Context?,
        message: String?,
        soscRecordId: String,
        mobile_no: String,
        name: String,
        reltion_contact: String
    ) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.confirmation_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val pop_up_msg = d.findViewById(R.id.pop_up_msg) as TextView
        val pop_up_proceed = d.findViewById(R.id.pop_up_proceed) as TextView
        val pop_up_cancel = d.findViewById(R.id.pop_up_cancel) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView

        parivahan.text = session.getPrefsData( LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        pop_up_proceed.text = session.getPrefsData( LanguageConstants.BUTTON_PROCEED,"Proceed")
        pop_up_cancel.text = session.getPrefsData( LanguageConstants.BUTTON_CANCEL,"Cancel")

        pop_up_msg.text = message

        /*when (message) {
            "Are you sure, You want to proceed ?" -> {
                pop_up_msg.text = session.getPrefsData(LanguageKey.label_usr_want_proceed, "Are you sure, You want to proceed ?")
            }
        }*/

        pop_up_cancel.setOnClickListener {
            d.dismiss()
            //mDialog.dismiss()
        }

        pop_up_proceed.setOnClickListener {
            d.dismiss()
            mDialog.dismiss()
            pDialog.show()
            sosViewModle.updateSosContact(
                soscRecordId.toLong(),
                sessionManager.getID().toLong(),
                mobile_no,
                name,
                reltion_contact
            )
        }
        d.show()
    }

    private fun pop_up_confirm(
        context: Context?,
        message: String?,
        position: Int,
        values: Int
    ) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.confirmation_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val pop_up_msg = d.findViewById(R.id.pop_up_msg) as TextView
        val pop_up_proceed = d.findViewById(R.id.pop_up_proceed) as TextView
        val pop_up_cancel = d.findViewById(R.id.pop_up_cancel) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView

        parivahan.text = session.getPrefsData( LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")
        pop_up_proceed.text = session.getPrefsData( LanguageConstants.BUTTON_PROCEED,"Proceed")
        pop_up_cancel.text = session.getPrefsData( LanguageConstants.BUTTON_CANCEL,"Cancel")

        pop_up_msg.text = message

        ///pop_up_msg.text = session.getPrefsData(LanguageKey.label_usr_want_proceed, "Are you sure, You want to proceed ?")


        /*when (message) {
            "Are you sure, You want to proceed ?" -> {
                pop_up_msg.text = session.getPrefsData(LanguageKey.label_usr_want_proceed, "Are you sure, You want to proceed ?")
            }
        }*/

        pop_up_cancel.setOnClickListener {
            d.dismiss()
        }

        pop_up_proceed.setOnClickListener {
            d.dismiss()

            pDialog.show()
            sosViewModle.deletTheResult(values.toString())
            d.dismiss()
        }
        d.show()
    }

    override fun editContactInfo(position: Int?, mcontact: MparSosContact) {
        updateConfirmDiloge(this, mcontact)
    }


    // for getting the position -- >
    fun getPosition(
        list: ArrayList<MparRelation>,
        relationMasterHashMap: HashMap<Int, String>,
        relation_id: Int
    ): Int {

        var MparRelation =
            MparRelation(relation_id, relationMasterHashMap.get(relation_id).toString(), 1)

        return try {
            list.indexOf(MparRelation)

        } catch (e: Exception) {
            0

        }

    }


    private fun languageData() {
        session = LanguageKeySession(this)
        binding.addAlarmActionText.text =
            session.getPrefsData(LanguageKey.butt_add_alarm, "Add Alarm")
        binding.tvManageEmergContact.text = session.getPrefsData(
            LanguageKey.label_manage_your_emerg,
            "Manage your emergency contacts"
        )
        binding.tvAddEmergContact.text =
            session.getPrefsData(LanguageKey.label_add_emerg_contact, "Add an Emergency Contact")
        binding.tvHelpNote.text = session.getPrefsData(
            LanguageKey.label_add_someone_help,
            "I can help best during critical moments if I have someone to reach out to. Go ahead and tap the (+) button above to add someone."
        )
        binding.title.text =
            session.getPrefsData(LanguageKey.label_emergency_contact, "Emergency Contact")

    }

}
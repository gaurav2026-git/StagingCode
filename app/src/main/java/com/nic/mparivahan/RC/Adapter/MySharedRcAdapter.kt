package com.nic.mparivahan.RC.Adapter

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.provider.Settings
import android.util.Log
import android.view.*
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.AuthFailureError
import com.android.volley.DefaultRetryPolicy
import com.android.volley.Response
import com.android.volley.RetryPolicy
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.SharedDoc
import com.nic.mparivahan.RC.RcInterface.DeletSharedRcDeletListner
import com.nic.mparivahan.RC.RcUtils.RcUtilFields
import com.nic.mparivahan.RC.RcUtils.RcUtilFields.Companion.parsedatetime
import com.nic.mparivahan.RC.SharedRcScreen
import com.nic.mparivahan.RC.ShowSharedRcScreen
import com.nic.mparivahan.RC.VirtualRcScreen
import org.json.JSONObject
import java.util.*
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.RC.Model.RcModelsDet
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback


class MySharedRcAdapter(private val shared_RcDetails: ArrayList<SharedDoc>, private val context: Context, private val deletSharedRcDeletListner: DeletSharedRcDeletListner) : RecyclerView.Adapter<MySharedRcAdapter.ViewHolder>() {


	// create new views
	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder
	{
		val view = LayoutInflater.from(parent.context).inflate(R.layout.mysharedrc_iem, parent, false)
		return ViewHolder(view)
	}

	 fun removeItem(position: Int) {
		shared_RcDetails.removeAt(position)
		notifyItemRemoved(position)
		notifyItemRangeChanged(position, shared_RcDetails.size)
	}

	// binds the list items to a view
	@SuppressLint("SetTextI18n")
	override fun onBindViewHolder(holder: ViewHolder, @SuppressLint("RecyclerView") position: Int)
	{
		try
		{
			var languageKeySession = LanguageKeySession(context)
			holder.shared_to.text = languageKeySession.getPrefsData(LanguageConstants.shared_to,"Shared to")
			getSharedUserDetails(holder.owner_name,holder.mobile_number_tx,shared_RcDetails[position].shrdToCtz.toString())
			val rc_numer = shared_RcDetails[position].shrdDocNumber
			val issue_date_val = shared_RcDetails[position].shrdCreatedAt
			val valid_date_val = shared_RcDetails[position].shrdExpireOn
			val valid_date: String = RcUtilFields.parseDate(valid_date_val.toString(), "yyyy-MM-dd", "dd MMM,yyyy").toString()
			holder.rc_number.text = rc_numer
			holder.issue_date.text = languageKeySession.getPrefsData(LanguageConstants.shared_date,"Shared Date")+ " " + parsedatetime(issue_date_val)
			holder.valid_upto.text = languageKeySession.getPrefsData(LanguageConstants.LABEL_DL_SERV_VALID_UPTO,"Valid Upto")+ " " +valid_date

			// delet the shared RC
			holder.delet.setOnClickListener {

			}

			holder.linear_parent.setOnClickListener {

			}


			holder.option_menu.setOnClickListener {

				val popup = PopupMenu(context, holder.option_menu)
				popup.inflate(R.menu.recived_rc_menu)
				
				val menuView : MenuItem = popup.menu.findItem(R.id.menu1)
				val menuDelete : MenuItem = popup.menu.findItem(R.id.menu3)

				menuView.title = languageKeySession.getPrefsData(LanguageConstants.LABEL_VIEW,"View")
				menuDelete.title = languageKeySession.getPrefsData(LanguageConstants.delete,"Delete")

				if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M)
				{
					popup.gravity = Gravity.END
				}
				popup.setOnMenuItemClickListener { item ->
					when (item.getItemId()) {
						R.id.menu1 -> {
							var intent = Intent(context, ShowSharedRcScreen::class.java)
							intent.putExtra("RcNumber", rc_numer)
							intent.putExtra("ShareRecivedFlag", false)
							context.startActivity(intent)
						}

						R.id.menu3 -> {

							pop_up_confirm(context,
								languageKeySession.getPrefsData(LanguageConstants.sure_to_dlt,"Are you sure, you want to delete?"),
								shared_RcDetails[position].shrdId.toString(),position)

						}
					}
					false
				}

				popup.show()


			}


		}
		catch (error: Exception)
		{

		}

	}

	// return the number of the items in the list
	override fun getItemCount(): Int {
		return shared_RcDetails.size
	}

	// Holds the views for adding it to image and text
	class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
	{
		val shared_rc: TextView = itemView.findViewById(R.id.shared_rc)
		val update: ImageView = itemView.findViewById(R.id.update)
		val delet: ImageView = itemView.findViewById(R.id.delet)
		val rc_number: TextView = itemView.findViewById(R.id.rc_number)
		val owner_name: TextView = itemView.findViewById(R.id.owner_name)
		val mobile_number: TextView = itemView.findViewById(R.id.mobile_number)
		val issue_date: TextView = itemView.findViewById(R.id.issue_date)
		val valid_upto: TextView = itemView.findViewById(R.id.valid_upto)
		val linear_parent: LinearLayout = itemView.findViewById(R.id.linear_parent)
		val mobile_number_tx: TextView = itemView.findViewById(R.id.mobile_number_tx)
		val option_menu: ImageView = itemView.findViewById(R.id.option_menu)
		val shared_to: TextView = itemView.findViewById(R.id.shared_to)

	}


	fun getSharedUserDetails(ownername:TextView,mobile_no:TextView,id:String)
	{
		val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
		var userSession = UserSessionManager(context)
		var currentTime: String = System.currentTimeMillis().toString()
		val requestBody: RequestBody = RequestBody.create(
			"application/json".toMediaTypeOrNull(),
				UtilityUserAccout.getCitizenDetailsReqId(id,mId,userSession.getMobileNo(),userSession.getCitizenToken()).toString()
		)
		val rcService:SignService = SignService.getInstance(context)
		val response = rcService.getUserDetails(NapixCons.getNexGenCitizen()+"service/getCitizenUserDetails",requestBody, currentTime)
		response.enqueue(object : Callback<SecurityModle> {
			override fun onResponse(
					call: Call<SecurityModle>?,
					response: retrofit2.Response<SecurityModle>?) {
				try {
					val res = response?.body()
					var decryptedString: String =
							if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
							{

								SecurityNexGen.decryptWithAES(currentTime, String(Base64.getDecoder().decode(res?.data))).toString()
							}
							else
							{
								com.nic.mparivahan.Security.SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
							}
				Log.d("getRcDetails", decryptedString)

					val jsonBody = JSONObject(decryptedString)
					if (jsonBody.has("statusCode")) {
						var statusCode = jsonBody.getString("statusCode")
						if (statusCode.equals("CTZN001", true))
						{

							var jsonObject = jsonBody.getJSONObject("mparCitizenUser")
							if (jsonObject.has("ctzDispName"))
							{
								var dispname = jsonObject.getString("ctzDispName")
							//	var ctzMobile = jsonObject.getString("ctzMobile")
								ownername.text = dispname.toString()
							//	mobile_no.text = "+91 " + ctzMobile.toString()
							}
						}
					}
				} catch (Eoor: Exception) {
					ownername.text = "--"
					mobile_no.text = "--"

				}
			}

			override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
			{
				Log.e("Error -- >001", t?.message.toString())
			}
		})

	}


	private fun pop_up_confirm(context: Context?, message: String?,rc_number: String?,position:Int)
	{
		val d = Dialog(context!!)
		d.setContentView(R.layout.confirmation_dialog)
		d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
		var mLanguageKeySession = LanguageKeySession(context)
		val pop_up_msg = d.findViewById(R.id.pop_up_msg) as TextView
		val pop_up_proceed = d.findViewById(R.id.pop_up_proceed) as TextView
		val pop_up_cancel = d.findViewById(R.id.pop_up_cancel) as TextView
		pop_up_msg.text = message

		pop_up_proceed.text = mLanguageKeySession.getPrefsData(LanguageConstants.RADIO_DL_SERV_YES, "Yes")
		pop_up_cancel.text = mLanguageKeySession.getPrefsData(LanguageConstants.RADIO_DL_SERV_NO, "No")


		pop_up_cancel.setOnClickListener {
			d.dismiss()
		}

		pop_up_proceed.setOnClickListener {

			d.dismiss()
			deletSharedRcDeletListner.onDeletListnerSharedRc(rc_number, position)

		}
		d.show()
	}



}

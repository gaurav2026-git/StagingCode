package com.nic.mparivahan.RC.Adapter

import android.content.Context
import android.content.Intent
import android.provider.Settings
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.view.menu.MenuView
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.Interface.UpdateDashboardRc
import com.nic.mparivahan.Dashboard.ui.Home.HomeFragment
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.RC.Model.NrvDetails
import com.nic.mparivahan.RC.Model.RcModelsDet
import com.nic.mparivahan.RC.RcInterface.DeletMyRcRcDeletListner
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.RcUtils.RcUtilFields
import com.nic.mparivahan.RC.SharedRcScreen
import com.nic.mparivahan.RC.VirtualRcScreen
import okhttp3.MediaType
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import java.util.*
import kotlin.collections.ArrayList


class CreateRcAlertsAdapter(private var rc_details: ArrayList<Document>, private val context: Context,private val updateDashboardRc: UpdateDashboardRc) : RecyclerView.Adapter<CreateRcAlertsAdapter.ViewHolder>() {

	 lateinit var rcService: RcService
	 var rcModle :RcModelsDet? = null
	 var databasehelper = DatabaseHelper.getInstance(context)
	 lateinit var session: LanguageKeySession
	 var userSessionManager:UserSessionManager = UserSessionManager(context)

	// create new views
	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder
	{
		if(rc_details.size>1)
		{
			 var view = LayoutInflater.from(parent.context).inflate(R.layout.rc_item_alert_create, parent, false)
			return ViewHolder(view)
		}
		else
		{
			var view = LayoutInflater.from(parent.context).inflate(R.layout.rc_create1, parent, false)
			return ViewHolder(view)
		}
	}

	fun removeItem(position: Int)
	{
		rc_details.removeAt(position)
		notifyItemRemoved(position)
		notifyItemRangeChanged(position, rc_details.size)
	}


	// binds the list items to a view
	override fun onBindViewHolder(holder: ViewHolder, position: Int)
	{
		try
		{
			var languageKey = LanguageKeySession(context)
			holder.tv_vehicle_no.text = languageKey.getPrefsData(LanguageConstants.label_challan_vehicle_no,"Vehicle No")
			holder.progressBar.visibility = View.GONE
			var rc_numer:String = rc_details[position].rc
			var rc_details_db : NrvDetails? = databasehelper.get_Rc_details_for_RC_Id(rc_numer)

			if(rc_numer!=null && rc_numer.isNotBlank())
			{
				holder.rc_number.text = rc_details[position].rc
				holder.viewdetails.text = languageKey.getPrefsData(LanguageConstants.MY_VIRTUAL_VIEW,"View Virtual RC")
			}
			if(rc_details_db!=null)
			{
				val owner_name_val = rc_details_db?.rc_owner_name
				val address_val = rc_details_db?.rc_present_address
				val issue_date_val = rc_details_db?.rc_regn_dt
				val valid_date_val = rc_details_db?.rc_fit_upto
			}
			else
			{
				val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
				var doc_id = databasehelper.getDocIdByRc(rc_details[position].rc.trim())
				val requestBody: RequestBody = RequestBody.create("application/json".toMediaTypeOrNull(), RcUtilFields.getReqUpdateRC(userSessionManager.getID(),doc_id,mId.toString(),userSessionManager.getMobileNo(),userSessionManager.getCitizenToken()).toString())
				rcService = RcService.getInstance(context)
				var currentTime: String = System.currentTimeMillis().toString()
				val response = rcService.UpdateVirtualRC(NapixCons.getNexgenNrapi()+ APIController.getInstance().VirtualRC(),requestBody, currentTime)
				response.enqueue(object : Callback<SecurityModle> {
					override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?)
					{
						try
						{
							val res = response?.body()
							var decryptedString: String =
									if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {

										SecurityNexGen.decryptWithAES(
												currentTime,
												String(Base64.getDecoder().decode(res?.data))
										).toString()
									} else {
										com.nic.mparivahan.Security.SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
									}
							val gson = Gson()
							val rcModle: RcModelsDet = gson.fromJson(decryptedString.toString(), RcModelsDet::class.java)

							if (rcModle?.statusCode.equals("NP001", true)) {

								if (databasehelper.updateRCDetails(rc_details[position].rc.trim(), rcModle?.nrvDetails) > 0)
								{
									notifyItemChanged(position)
									updateDashboardRc.onUpdateRecycleView(position)
								}
							}
						}
						catch (e:Exception)
						{

						}

					}

					override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
					{
						Log.e("Error -- >001",t?.message.toString())
					}
				})
			}



			holder.linear_parent.setOnClickListener(View.OnClickListener {

				var intent = Intent(context, VirtualRcScreen::class.java)
				intent.putExtra("RcNumber", rc_numer)
				context.startActivity(intent)
			})

			//delet icon -- >
			holder.delet_icon.setOnClickListener(View.OnClickListener {

				updateDashboardRc.deletRC(rc_numer,position)
			})

			holder.refresh.setOnClickListener {

				holder.progressBar.visibility = View.VISIBLE
				updateDashboardRc.onUpdateRc(rc_details_db?.rc_regn_no.toString(),position)
			}

		}
		catch (error: Exception)
		{
			Log.e("AdapterEoor", error.toString())
		}

	}

	// return the number of the items in the list
	override fun getItemCount(): Int
	{
		return rc_details.size
	}

	// Holds the views for adding it to image and text
	class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
	{
		val rc_number: TextView = itemView.findViewById(R.id.rc_number)
		val linear_parent: LinearLayout = itemView.findViewById(R.id.linear_parent)
		val delet_icon: LinearLayout = itemView.findViewById(R.id.delet_icon)
		var progressBar: ProgressBar = itemView.findViewById(R.id.progress_bar)
		var refresh: ImageView = itemView.findViewById(R.id.refresh)
		var viewdetails: TextView = itemView.findViewById(R.id.viewdetails)
		var tv_vehicle_no: TextView = itemView.findViewById(R.id.tv_vehicle_no)
	}
}

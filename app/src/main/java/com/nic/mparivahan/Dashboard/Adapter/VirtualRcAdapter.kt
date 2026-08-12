package com.nic.mparivahan.Dashboard.Adapter

import android.annotation.SuppressLint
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
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.RC.Model.NrvDetails
import com.nic.mparivahan.RC.Model.RcModelsDet
import com.nic.mparivahan.RC.RcInterface.DeletMyRcRcDeletListner
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.RcUtils.RcUtilFields
import com.nic.mparivahan.RC.SharedRcScreen
import com.nic.mparivahan.RC.VirtualRcScreen
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.SecurityNexGen
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*
import kotlin.collections.ArrayList



class VirtualRcAdapter(private var rc_details: ArrayList<Document>, private val context: Context, private val deletMyRcRcDeletListner: DeletMyRcRcDeletListner,private val updateDashboardRc: UpdateDashboardRc) : RecyclerView.Adapter<VirtualRcAdapter.ViewHolder>() {

	 lateinit var rcService: RcService
	 var rcModle :RcModelsDet? = null
	 var databasehelper = DatabaseHelper.getInstance(context)
	var session:UserSessionManager = UserSessionManager(context)

	// create new views
	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder
	{
		if(rc_details.size>1)
		{
			 var view = LayoutInflater.from(parent.context).inflate(R.layout.virtual_rc_dashboard_item, parent, false)
			return ViewHolder(view)

		}
		else
		{
			var view = LayoutInflater.from(parent.context).inflate(R.layout.vrd, parent, false)
			return ViewHolder(view)

		}



		var view = LayoutInflater.from(parent.context).inflate(R.layout.virtual_rc_dashboard_item, parent, false)
		return ViewHolder(view)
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
			var ssession = LanguageKeySession(context)

			holder.owner_name.visibility=View.INVISIBLE
			holder.address.visibility=View.INVISIBLE
			holder.issue_date.visibility=View.INVISIBLE
			holder.valid_upto.visibility=View.INVISIBLE
			holder.shared_rc.visibility=View.INVISIBLE
			holder.shared_rc.visibility=View.INVISIBLE
			holder.delet.visibility=View.INVISIBLE



			var rc_numer:String = rc_details[position].rc

			var rc_details_db : NrvDetails? = databasehelper.get_Rc_details_for_RC_Id(rc_numer)

			if(rc_numer!=null && rc_numer.isNotBlank())
			{
				holder.rc_number.text = rc_details[position].rc
			}


			if(rc_details_db!=null)
			{
				holder.owner_name.visibility=View.VISIBLE
				holder.address.visibility=View.VISIBLE
				holder.issue_date.visibility=View.VISIBLE
				holder.valid_upto.visibility=View.VISIBLE
				holder.shared_rc.visibility=View.VISIBLE
				holder.shared_rc.visibility=View.VISIBLE
				holder.delet.visibility=View.VISIBLE


				val owner_name_val = rc_details_db?.rc_owner_name
				val address_val = rc_details_db?.rc_present_address
				val issue_date_val = rc_details_db?.rc_regn_dt
				val valid_date_val = rc_details_db?.rc_fit_upto

				holder.owner_name.text = owner_name_val
				holder.address.text    = address_val
/*
				holder.issue_date.text = "Issue Date - " + issue_date_val
				holder.valid_upto.text = "Valid Upto - " + valid_date_val
*/

				holder.issue_date.text = ssession.getPrefsData(LanguageConstants.issue_date, "Issue Date") +" - " + issue_date_val
				holder.valid_upto.text = ssession.getPrefsData(LanguageConstants.LABEL_DL_SERV_VALID_UPTO, "Valid Upto") +" - " + valid_date_val

			}
			else
			{
				holder.progressBar.visibility = View.VISIBLE
				var doc_id = databasehelper.getDocIdByRc(rc_details[position].rc.trim())
				val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
				var UserSessionManager = UserSessionManager(context)

				val requestBody: RequestBody = RequestBody.create(
					"application/json".toMediaTypeOrNull(),
						RcUtilFields.getReqUpdateRC(session.getID(), doc_id,mId,UserSessionManager.getMobileNo(),UserSessionManager.getCitizenToken()).toString())
				rcService = RcService.getInstance(context)
				var currentTime: String = System.currentTimeMillis().toString()
				val response = rcService.UpdateVirtualRC(NapixCons.getNexgenNrapi()+ APIController.getInstance().VirtualRC(),requestBody, currentTime)
				response.enqueue(object : Callback<SecurityModle> {
					@SuppressLint("SetTextI18n")
					override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?)
					{
						holder.progressBar.visibility = View.GONE


						val res = response?.body()
						var decryptedString: String =
								if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {

									SecurityNexGen.decryptWithAES(
											currentTime,
											String(Base64.getDecoder().decode(res?.data))
									).toString()
								} else {
									SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
								}
					//	Log.d("getRcDetails", decryptedString)
						val gson = Gson()
						val rcModle_res: RcModelsDet =
								gson.fromJson(decryptedString.toString(), RcModelsDet::class.java)


						rcModle = rcModle_res

						if (databasehelper.updateRCDetails(rc_details[position].rc.trim(), rcModle?.nrvDetails) > 0)
						{
							var ssession = LanguageKeySession(context)
							val owner_name_val = rcModle?.nrvDetails?.rc_owner_name
							val address_val    = rcModle?.nrvDetails?.rc_present_address
							val issue_date_val = rcModle?.nrvDetails?.rc_regn_dt
							val valid_date_val = rcModle?.nrvDetails?.rc_fit_upto

							holder.owner_name.text = owner_name_val
							holder.address.text =    address_val

							holder.issue_date.text = ssession.getPrefsData(LanguageConstants.issue_date, "Issue Date") +" - " + issue_date_val
							holder.valid_upto.text = ssession.getPrefsData(LanguageConstants.LABEL_DL_SERV_VALID_UPTO, "Valid Upto") +" - " + valid_date_val
							notifyItemChanged(position)

						}

					}

					override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
					{
						holder.progressBar.visibility = View.GONE
					}
				})
			}

			holder.shared_rc.setOnClickListener(View.OnClickListener {

				var intent = Intent(context, SharedRcScreen::class.java)
				intent.putExtra("RcNumber", rc_numer)
				context.startActivity(intent)
			})


			holder.linear_parent.setOnClickListener(View.OnClickListener {

				var intent = Intent(context, VirtualRcScreen::class.java)
				intent.putExtra("RcNumber", rc_numer)
				context.startActivity(intent)
			})

//			holder.delet.visibility=View.INVISIBLE
//			holder.update.visibility=View.INVISIBLE
//			holder.shared_rc.visibility=View.GONE

			holder.delet.setOnClickListener(View.OnClickListener
			{

				deletMyRcRcDeletListner.onDeletListnerMyRc(rc_numer,position)
			})



			holder.update.setOnClickListener(View.OnClickListener {


					deletMyRcRcDeletListner.onUpateListner(rc_numer,position)
			})




		}
		catch (error: Exception)
		{

			Log.e("AdapterEoor", error.toString())
		}

	}

	// return the number of the items in the list
	override fun getItemCount(): Int {
		return rc_details.size
	}

	// Holds the views for adding it to image and text
	class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
	{
		val shared_rc: ImageView = itemView.findViewById(R.id.shared_rc)
		val update: ImageView = itemView.findViewById(R.id.update)
		val delet: ImageView = itemView.findViewById(R.id.delet)
		val rc_number: TextView = itemView.findViewById(R.id.rc_number)
		val owner_name: TextView = itemView.findViewById(R.id.owner_name)
		val address: TextView = itemView.findViewById(R.id.address)
		val issue_date: TextView = itemView.findViewById(R.id.issue_date)
		val valid_upto: TextView = itemView.findViewById(R.id.valid_upto)
		val linear_parent: LinearLayout = itemView.findViewById(R.id.linear_parent)
		var progressBar: ProgressBar = itemView.findViewById(R.id.progress_bar)
	}
}

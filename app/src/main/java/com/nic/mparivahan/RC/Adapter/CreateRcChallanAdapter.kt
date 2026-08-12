package com.nic.mparivahan.RC.Adapter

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
import com.nic.mparivahan.DPTNotice.NoticeSearchList
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.Interface.UpdateDashboardRc
import com.nic.mparivahan.Dashboard.ui.Home.HomeFragment
import com.nic.mparivahan.Echallan.*
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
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


class CreateRcChallanAdapter(
	private var rc_details: ArrayList<Document>,
	private val context: Context,
	var checkVal: Int,
	var name: String
) : RecyclerView.Adapter<CreateRcChallanAdapter.ViewHolder>() {

	lateinit var rcService: RcService
	var rcModle: RcModelsDet? = null
	var databasehelper = DatabaseHelper.getInstance(context)
	lateinit var langSess : LanguageKeySession
	var userSessionManager: UserSessionManager = UserSessionManager(context)

	// create new views
	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
		return if (rc_details.size > 1) {
			val view = LayoutInflater.from(parent.context)
				.inflate(R.layout.rc_item_alert_create, parent, false)
			ViewHolder(view)

		} else {
			val view =
				LayoutInflater.from(parent.context).inflate(R.layout.rc_create1, parent, false)
			ViewHolder(view)

		}

	}

	fun removeItem(position: Int) {
		rc_details.removeAt(position)
		notifyItemRemoved(position)
		notifyItemRangeChanged(position, rc_details.size)
	}


	// binds the list items to a view
	@SuppressLint("HardwareIds")
	override fun onBindViewHolder(holder: ViewHolder, @SuppressLint("RecyclerView") position: Int) {
		try {
			langSess = LanguageKeySession(context)
			holder.vehicleNo.text = langSess.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_VEHICLE_NO, "Vehicle No")
			holder.delet_icon.visibility = View.GONE
			Log.e("Check Value", checkVal.toString())
			if (checkVal == 1) {
				holder.viewdetails.text = langSess.getPrefsData(
					EchallanLanguageConstants.LABEL_VIEW_CHALLAN,
					context.getString(R.string.show_recent_challan)
				)
			}
			if (checkVal == 2) {

				if (!DashUtils.is_Null(name)) {
					//Need to replace
					holder.viewdetails.text = langSess.getPrefsData(
						LanguageConstants.View_Payment_Receipt,
						name
					)

				} else {
					holder.viewdetails.text = langSess.getPrefsData(
						EchallanLanguageConstants.LABEL_CHALLAN_VIEW_RECEIPT,
						"View Receipt"
					)
				}
			}

			if (checkVal == 3) {
				if (!DashUtils.is_Null(name)) {
					holder.viewdetails.text = langSess.getPrefsData(
						LanguageConstants.label_challan_download,
						name
					)

				} else {
					holder.viewdetails.text = langSess.getPrefsData(
						EchallanLanguageConstants.LABEL_VIEW_CHALLAN,
						context.getString(R.string.show_recent_challan)
					)
				}
			}

			if (checkVal == 10) {
				holder.viewdetails.text = langSess.getPrefsData(
					EchallanLanguageConstants.LABEL_VIEW_CHALLAN,
					context.getString(R.string.show_recent_challan)
				)
			}

			if (checkVal == 11) {
				holder.viewdetails.text = langSess.getPrefsData(
					EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT_STATUS,
					"Payment Status"
				)
			}
			if (checkVal == 12) {
				holder.viewdetails.text = langSess.getPrefsData(
					EchallanLanguageConstants.LABEL_CHALLAN_REPRINT_RECEIPT,
					"Reprint Receipt"
				)
			}

			if (checkVal == 13) {
				holder.viewdetails.text = langSess.getPrefsData(
					EchallanLanguageConstants.LABEL_VERIFY_PAYMENT_STATUS,
					"Verify Payment Status"
				)
			}

			if (checkVal == 15) {
				holder.viewdetails.text = "Notice Status"
			}


			val rc_numer: String = rc_details[position].rc
			val rc_details_db: NrvDetails? = databasehelper.get_Rc_details_for_RC_Id(rc_numer)

			if (rc_numer != null && rc_numer.isNotBlank()) {
				holder.rc_number.text = rc_details[position].rc
			}


			if (rc_details_db != null) {

				val owner_name_val = rc_details_db?.rc_owner_name
				val address_val = rc_details_db?.rc_present_address
				val issue_date_val = rc_details_db?.rc_regn_dt
				val valid_date_val = rc_details_db?.rc_fit_upto

			} else {
				val mId =
					Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
				val doc_id = databasehelper.getDocIdByRc(rc_details[position].rc.trim())
				val requestBody: RequestBody = RequestBody.create(
					"application/json".toMediaTypeOrNull(),
					RcUtilFields.getReqUpdateRC(
						userSessionManager.getID(),
						doc_id,
						mId,
						userSessionManager.getMobileNo(),
						userSessionManager.getCitizenToken()
					).toString()
				)
				rcService = RcService.getInstance(context)
				val currentTime: String = System.currentTimeMillis().toString()
				val response = rcService.UpdateVirtualRC(NapixCons.getNexgenNrapi()+ APIController.getInstance().VirtualRC(),requestBody, currentTime)
				response.enqueue(object : Callback<SecurityModle> {
					override fun onResponse(
						call: Call<SecurityModle>,
						response: Response<SecurityModle>
					) {
						//	holder.progressBar.visibility = View.GONE

						try {
							val res = response?.body()
							val decryptedString: String =
								if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {

									SecurityNexGen.decryptWithAES(
										currentTime,
										String(Base64.getDecoder().decode(res?.data))
									).toString()
								} else {
									com.nic.mparivahan.Security.SecurityNexGen.decryptWithAES(
										currentTime,
										String(
											android.util.Base64.decode(
												res?.data,
												android.util.Base64.DEFAULT
											)
										)
									).toString()
								}
							//	Log.d("getRcDetails", decryptedString)
							val gson = Gson()
							val rcModle: RcModelsDet =
								gson.fromJson(decryptedString.toString(), RcModelsDet::class.java)

							if (rcModle?.statusCode.equals("NP001", true)) {

								if (databasehelper.updateRCDetails(
										rc_details[position].rc.trim(),
										rcModle?.nrvDetails
									) > 0
								) {
									notifyItemChanged(position)
									//updateDashboardRc.onUpdateRecycleView(position)

								}
							}
						} catch (e: Exception) {

						}

					}

					override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
						//holder.progressBar.visibility = View.GONE
						Log.e("Error -- >001", t?.message.toString())
					}
				})
			}


			holder.linear_parent.setOnClickListener {
				var chassiNumber: String = " "
				var engineNumber: String = " "


				try
				{
					 chassiNumber = rc_details[position].nrvDetails?.rc_chasi_no.toString().substring(rc_details[position].nrvDetails?.rc_chasi_no?.length!!.minus(5),rc_details[position].nrvDetails?.rc_chasi_no?.length!!)
					 engineNumber =  rc_details[position].nrvDetails?.rc_eng_no.toString().substring(rc_details[position].nrvDetails?.rc_eng_no?.length!!.minus(5),rc_details[position].nrvDetails?.rc_eng_no?.length!!)
				}
				catch (e:Exception)
				{
               e.printStackTrace()
				}

				if (checkVal == 1)
				{
					val intent = Intent(context, SearchChallanListActivity::class.java)
					intent.putExtra(EchallanConstant.INPUT_ENGINE_NO, engineNumber)
					intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO,chassiNumber )
					intent.putExtra("inputValue", rc_numer)
					intent.putExtra("inputType", "RC")
					context.startActivity(intent)
				}

				if (checkVal == 2)
				{
					val intent = Intent(context, SearchPrintReceiptListActivity::class.java)
					intent.putExtra(EchallanConstant.INPUT_ENGINE_NO, engineNumber)
					intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO,chassiNumber )
					intent.putExtra("inputValue", rc_numer)
					intent.putExtra("inputType", "RC")
					intent.putExtra("Service_name", name)
					context.startActivity(intent)
				}

				if (checkVal == 3)
				{
					val intent = Intent(context, SearchPrintChallanListActivity::class.java)
					intent.putExtra(EchallanConstant.INPUT_ENGINE_NO, engineNumber)
					intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO,chassiNumber )
					intent.putExtra("inputValue", rc_numer)
					intent.putExtra("inputType", "RC")
					intent.putExtra("Service_name", name)
					context.startActivity(intent)
				}

				if (checkVal == 10) {
					val intent = Intent(context, PaymentSearchChallanList::class.java)
					intent.putExtra(EchallanConstant.INPUT_ENGINE_NO, engineNumber)
					intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO,chassiNumber )
					intent.putExtra("inputValue", rc_numer)
					intent.putExtra("inputType", "RC")
					context.startActivity(intent)
				}

				if (checkVal == 11)
				{
					val intent = Intent(context, TranscationStatusActivity::class.java)
					intent.putExtra(EchallanConstant.INPUT_ENGINE_NO, engineNumber)
					intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO,chassiNumber )
					intent.putExtra("inputValue", rc_numer)
					intent.putExtra("inputType", "RC")
					context.startActivity(intent)
				}
				if (checkVal == 12)
				{
					val intent = Intent(context, ReprintReceiptActivity::class.java)
					intent.putExtra(EchallanConstant.INPUT_ENGINE_NO, engineNumber)
					intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO,chassiNumber )
					intent.putExtra("inputValue", rc_numer)
					intent.putExtra("inputType", "RC")
					intent.putExtra("Service_name", name)
					context.startActivity(intent)
				}

				if (checkVal == 13)
				{
					val intent = Intent(context, VerifyPaymentChallanList::class.java)
					intent.putExtra(EchallanConstant.INPUT_ENGINE_NO, engineNumber)
					intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO,chassiNumber )
					intent.putExtra("inputValue", rc_numer)
					intent.putExtra("inputType", "RC")
					context.startActivity(intent)
				}

				if (checkVal == 15)
				{
					val intent = Intent(context, NoticeSearchList::class.java)
					intent.putExtra(EchallanConstant.INPUT_ENGINE_NO, engineNumber)
					intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO,chassiNumber )
					intent.putExtra("inputValue", rc_numer)
					intent.putExtra("inputType", "RC")
					context.startActivity(intent)
				}


			}


		} catch (error: Exception) {

			Log.e("Adaptererror", error.toString())
		}

	}

	// return the number of the items in the list
	override fun getItemCount(): Int {
		return rc_details.size
	}

	// Holds the views for adding it to image and text
	class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
		val rc_number: TextView = itemView.findViewById(R.id.rc_number)
		val viewdetails: TextView = itemView.findViewById(R.id.viewdetails)
		val linear_parent: LinearLayout = itemView.findViewById(R.id.linear_parent)
		val delet_icon: LinearLayout = itemView.findViewById(R.id.delet_icon)
		var progressBar: ProgressBar = itemView.findViewById(R.id.progress_bar)
		var vehicleNo: TextView = itemView.findViewById(R.id.tv_vehicle_no)

	}
}

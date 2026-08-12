package com.nic.mparivahan.RC.Adapter

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Build
import android.view.*
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Account.View.SignInDashBoard
import com.nic.mparivahan.Language.ChooseLanguagScreen
import com.nic.mparivahan.Language.Modle.LanguageModle
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.NrvDetails
import com.nic.mparivahan.RC.RcInterface.DeletMyRcRcDeletListner
import com.nic.mparivahan.RC.RcInterface.DeletSharedRcDeletListner
import com.nic.mparivahan.RC.SharedRcScreen
import com.nic.mparivahan.RC.VirtualRcScreen
import com.squareup.picasso.Picasso
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Language.LanguageConst.LanguageKey



class MyRcAdapter(private val rc_details: ArrayList<NrvDetails>, private val context: Context,private val deletMyRcRcDeletListner: DeletMyRcRcDeletListner) : RecyclerView.Adapter<MyRcAdapter.ViewHolder>() {

    lateinit var session: LanguageKeySession

	// create new views
	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder
	{
		val view = LayoutInflater.from(parent.context).inflate(R.layout.myrc_item, parent, false)
		return ViewHolder(view)
	}

	fun removeItem(position: Int) {
		rc_details.removeAt(position)
		notifyItemRemoved(position)
		notifyItemRangeChanged(position, rc_details.size)
	}


	// binds the list items to a view
	@SuppressLint("SetTextI18n")
	override fun onBindViewHolder(holder: ViewHolder, @SuppressLint("RecyclerView") position: Int)
	{
		try {

			val rc_numer = rc_details[position].rc_regn_no
			val owner_name_val = rc_details[position].rc_owner_name
			val address_val = rc_details[position].rc_present_address
			val issue_date_val = rc_details[position].rc_regn_dt
			val valid_date_val = rc_details[position].rc_fit_upto

			holder.rc_number.text = rc_numer
			holder.owner_name.text = owner_name_val
			holder.address.text = address_val
			holder.issue_date.text = "Issue Date : $issue_date_val"
			holder.valid_upto.text = "Valid Upto : $valid_date_val"

			holder.shareDoc.setOnClickListener {


				var intent = Intent(context, SharedRcScreen::class.java)
				intent.putExtra("RcNumber", rc_numer)
				context.startActivity(intent)
			}


			holder.linear_parent.setOnClickListener {

				var intent = Intent(context, VirtualRcScreen::class.java)
				intent.putExtra("RcNumber", rc_numer)
				context.startActivity(intent)
			}


			holder.delet.setOnClickListener {


				deletMyRcRcDeletListner.onDeletListnerMyRc(rc_numer, position)
			}



			holder.update.setOnClickListener {


				deletMyRcRcDeletListner.onUpateListner(rc_numer, position)
			}

			holder.option_menu.setOnClickListener {

				val popup = PopupMenu(context, holder.option_menu)
				popup.inflate(R.menu.menu_item_option)
				
				/////Language Key Add
				val menuView : MenuItem = popup.menu.findItem(R.id.menu1)
				val menuShare : MenuItem = popup.menu.findItem(R.id.menu2)
				val menuRefresh : MenuItem = popup.menu.findItem(R.id.menu3)
				val menuDelete : MenuItem = popup.menu.findItem(R.id.menu4)
				//session = LanguageKeySession(context)
				//menuView.title = session.getPrefsData(LanguageKey.menu_dl_view,"View")
				//menuShare.title = session.getPrefsData(LanguageKey.menu_dl_share,"Share")
				///menuRefresh.title = session.getPrefsData(LanguageKey.menu_dl_refresh,"Refresh")
				///menuDelete.title = session.getPrefsData(LanguageKey.menu_dl_delete,"Delete")
				
				if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
					popup.gravity = Gravity.END
				}
				popup.setOnMenuItemClickListener { item ->
					when (item.itemId) {
						R.id.menu1 -> {
							var intent = Intent(context, VirtualRcScreen::class.java)
							intent.putExtra("RcNumber", rc_numer)
							context.startActivity(intent)
						}
						R.id.menu2 -> {

							var intent = Intent(context, SharedRcScreen::class.java)
							intent.putExtra("RcNumber", rc_numer)
							context.startActivity(intent)

						}
						R.id.menu3 -> {
							deletMyRcRcDeletListner.onUpateListner(rc_numer, position)
						}

						R.id.menu4 -> {

							deletMyRcRcDeletListner.onDeletListnerMyRc(rc_numer, position)

						}
					}
					false
				}
				//displaying the popup
				//displaying the popup
				popup.show()


			}


		}
		catch (error:Exception)
		{

		}

	}

	// return the number of the items in the list
	override fun getItemCount(): Int {
		return rc_details.size
	}

	// Holds the views for adding it to image and text
	class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
	{
		val shared_rc: TextView = itemView.findViewById(R.id.shared_rc)
		val update: ImageView = itemView.findViewById(R.id.update)
		val delet: ImageView = itemView.findViewById(R.id.delet)
		val rc_number: TextView = itemView.findViewById(R.id.rc_number)
		val owner_name: TextView = itemView.findViewById(R.id.owner_name)
		val address: TextView = itemView.findViewById(R.id.address)
		val issue_date: TextView = itemView.findViewById(R.id.issue_date)
		val valid_upto: TextView = itemView.findViewById(R.id.valid_upto)
		val linear_parent: LinearLayout = itemView.findViewById(R.id.linear_parent)
		val shareDoc: ImageView = itemView.findViewById(R.id.share_doc)
		val option_menu: ImageView = itemView.findViewById(R.id.option_menu)



	}
}

package com.nic.mparivahan.Language.Adapter

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Account.View.SignInDashBoard
import com.nic.mparivahan.Language.ChooseLanguagScreen
import com.nic.mparivahan.Language.LanguageClickInterface
import com.nic.mparivahan.Language.Modle.Language
import com.nic.mparivahan.Language.Modle.LanguageModle
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.FeeModel.FeeDobj
import com.nic.mparivahan.VahanServices.VahanModel.FeesModleItem
import com.squareup.picasso.Picasso
import org.bouncycastle.asn1.x509.Holder


class FeePermitAdapter(private val language_modle: java.util.ArrayList<FeeDobj>, private val context: Context) : RecyclerView.Adapter<FeePermitAdapter.ViewHolder>()
{
	// create new views
	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder
	{
		val view = LayoutInflater.from(parent.context).inflate(R.layout.fess_item, parent, false)
		return ViewHolder(view)
	}

	override fun onBindViewHolder(holder: ViewHolder, position: Int)
	{
		var languageKeySession = LanguageKeySession(context)
		val ItemsViewModel = language_modle[position]
		holder.title.text = ItemsViewModel.feeHeadDescr
		holder.value.text = ItemsViewModel.feeAmount.toString()

	}
	override fun getItemCount(): Int
	{
		return language_modle.size
	}
	class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
	{
		val title: TextView = itemView.findViewById(R.id.feeTitle)
		val value: TextView = itemView.findViewById(R.id.fee_Value)
	}
}

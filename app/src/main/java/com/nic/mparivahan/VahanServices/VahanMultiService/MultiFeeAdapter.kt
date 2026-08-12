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
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.FeesModleItem
import com.nic.mparivahan.VahanServices.VahanMultiService.FeeModel.Fees
import com.squareup.picasso.Picasso
import org.bouncycastle.asn1.x509.Holder


class MultiFeeAdapter(private val language_modle: ArrayList<Fees>, private val context: Context) : RecyclerView.Adapter<MultiFeeAdapter.ViewHolder>()
{
	// create new views
	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder
	{
		val view = LayoutInflater.from(parent.context).inflate(R.layout.fees_item_multi_service, parent, false)
		return ViewHolder(view)
	}

	override fun onBindViewHolder(holder: ViewHolder, position: Int)
	{
		var languageKeySession = LanguageKeySession(context)
		val ItemsViewModel = language_modle[position]

		var feeHeadDescr = ItemsViewModel.feeHeadDescr
		var feeAmount = ItemsViewModel.feeAmount
		//var servicecharge = ItemsViewModel.servicecharge
	//	var fineAmount = ItemsViewModel.fineAmount
		if(VContant.isAvaliable(ItemsViewModel.purCd.toString()))
		{
			holder.feeTitle.text = "Fee Amount"
		}
		else
		{
			holder.feeTitle.text = feeHeadDescr

		}
		holder.fee_Value.text = feeAmount.toString()
	}
	override fun getItemCount(): Int
	{
		return language_modle.size
	}
	class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
	{
		val feeTitle: TextView = itemView.findViewById(R.id.feeTitle)
		val fee_Value: TextView = itemView.findViewById(R.id.fee_Value)


	}
}

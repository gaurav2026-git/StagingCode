package com.nic.mparivahan.RC.Adapter

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Account.View.SignInDashBoard
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Language.ChooseLanguagScreen
import com.nic.mparivahan.Language.Modle.LanguageModle
import com.nic.mparivahan.R
import com.squareup.picasso.Picasso


class RecivedRcAdapter(private val language_modle: LanguageModle, private val context: Context) : RecyclerView.Adapter<RecivedRcAdapter.ViewHolder>() {

	// create new views
	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder
	{
		val view = LayoutInflater.from(parent.context).inflate(R.layout.language_item, parent, false)
		return ViewHolder(view)
	}

	// binds the list items to a view
	override fun onBindViewHolder(holder: ViewHolder, position: Int)
	{
		val ItemsViewModel = language_modle.languages[position]
		val imagelink = ItemsViewModel.langIcon
		val picasso = Contstant.loadImages(context)

		picasso.load(imagelink).into(holder.imageView)
		holder.imageView.setOnClickListener(View.OnClickListener
		{
			var intent = Intent(context, SignInDashBoard::class.java)
			context.startActivity(intent)


		})
	}

	// return the number of the items in the list
	override fun getItemCount(): Int {
		return language_modle.languages.size
	}

	// Holds the views for adding it to image and text
	class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
	{
		val imageView: ImageView = itemView.findViewById(R.id.image)


	}
}

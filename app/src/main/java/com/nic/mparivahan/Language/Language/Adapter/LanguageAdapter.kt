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
import com.nic.mparivahan.Conts.Contstant.Companion.loadImages
import com.nic.mparivahan.Language.ChooseLanguagScreen
import com.nic.mparivahan.Language.LanguageClickInterface
import com.nic.mparivahan.Language.Modle.Language
import com.nic.mparivahan.Language.Modle.LanguageModle
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.dlservices.utilities.loadImage
import com.squareup.picasso.Callback
import com.squareup.picasso.MemoryPolicy
import com.squareup.picasso.Picasso
import org.bouncycastle.asn1.x509.Holder


class LanguageAdapter(
	private val language_modle: java.util.ArrayList<Language>, private val context: Context,
	private val mLanguageClickInterface: LanguageClickInterface
) :
	RecyclerView.Adapter<LanguageAdapter.ViewHolder>() {

	// create new views
	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
		val view =
			LayoutInflater.from(parent.context).inflate(R.layout.language_item, parent, false)
		return ViewHolder(view)
	}

	// binds the list items to a view
	override fun onBindViewHolder(holder: ViewHolder, position: Int)
	{
		var languageKeySession = LanguageKeySession(context)
		val ItemsViewModel = language_modle[position]
		val imagelink = ItemsViewModel.langIcon.trim()
		val resourceId = setUnselectIcon(ItemsViewModel.langCode);

		Picasso.Builder(context).build().load(resourceId).into(holder.imageView,object : Callback {

			//loadImages(context).load(setUnselectIcon(languageKeySession.getTemplangCode().toString())).placeholder(R.drawable.language_placeholder).into(holder.imageView,object : Callback {
			override fun onSuccess()
			{
				if(languageKeySession.getTemplangCode().equals(ItemsViewModel.langCode))
				{
					settheIcon(holder,languageKeySession.getTemplangCode().toString(),position)
				}
			}

			override fun onError(e: Exception?)
			{
				// Error occurred while loading the image
				println("Error loading image: ${e?.message}")
			}
		})


		holder.ll_select.setOnClickListener {
			mLanguageClickInterface.onSelectLanguage(ItemsViewModel.langCode, position)
			if (ItemsViewModel.langId == 2)
			{
				languageKeySession.setTempLangCode(ItemsViewModel.langCode)
				refresh_the_layout(position, language_modle.size)
			//	Picasso.Builder(context).build().load(R.drawable.english).into(holder.imageView)
				mLanguageClickInterface.onChooseLanguage(ItemsViewModel.langCode.toString(),position,"Continue in English","Choose Language")
			}
			else if (ItemsViewModel.langId == 10)
			{
				languageKeySession.setTempLangCode(ItemsViewModel.langCode)
				refresh_the_layout(position, language_modle.size)
			//	Picasso.Builder(context).build().load(R.drawable.gujarati).into(holder.imageView)
				mLanguageClickInterface.onChooseLanguage(ItemsViewModel.langCode.toString(),position,"ગુજરાતીમાં ચાલુ રાખો","ભાષા પસંદ કરો")
			}
			else if (ItemsViewModel.langId == 9)
			{
				languageKeySession.setTempLangCode(ItemsViewModel.langCode)
				refresh_the_layout(position, language_modle.size)
			//	Picasso.Builder(context).build().load(R.drawable.kannada).into(holder.imageView)
				mLanguageClickInterface.onChooseLanguage(ItemsViewModel.langCode.toString(),position,"Continue in English","ಭಾಷೆಯನ್ನು ಆರಿಸಿ")

			}
			else if (ItemsViewModel.langId == 6)
			{
				languageKeySession.setTempLangCode(ItemsViewModel.langCode)
				refresh_the_layout(position, language_modle.size)
			//	Picasso.Builder(context).build().load(R.drawable.malayalam).into(holder.imageView)
				mLanguageClickInterface.onChooseLanguage(ItemsViewModel.langCode.toString(),position,"ഇംഗ്ലീഷിൽ തുടരുക","ഭാഷ തിരഞ്ഞെടുക്കുക")
			}
			else if (ItemsViewModel.langId == 4)
			{
				languageKeySession.setTempLangCode(ItemsViewModel.langCode)
				refresh_the_layout(position, language_modle.size)
			//	Picasso.Builder(context).build().load(R.drawable.marathi).into(holder.imageView)
				mLanguageClickInterface.onChooseLanguage(ItemsViewModel.langCode.toString(),position,"मराठीत सुरू ठेवा","भाषा निवडा")

			}
			else if (ItemsViewModel.langId == 11)
			{

			}
			else if (ItemsViewModel.langId == 3)
			{
				languageKeySession.setTempLangCode(ItemsViewModel.langCode)
				refresh_the_layout(position, language_modle.size)
			//	Picasso.Builder(context).build().load(R.drawable.punjabi).into(holder.imageView)
				mLanguageClickInterface.onChooseLanguage(ItemsViewModel.langCode.toString(),position,"Continue in English","ਭਾਸ਼ਾ ਚੁਣੋ")

			}
			else if (ItemsViewModel.langId == 7)
			{
				languageKeySession.setTempLangCode(ItemsViewModel.langCode)
				refresh_the_layout(position, language_modle.size)
			//	Picasso.Builder(context).build().load(R.drawable.tamil).into(holder.imageView)
				mLanguageClickInterface.onChooseLanguage(ItemsViewModel.langCode.toString(),position,"తమిళంలో కొనసాగండి","மொழியைத் தேர்ந்தெடுக்கவும்")

			}
			else if (ItemsViewModel.langId == 8)
			{
				languageKeySession.setTempLangCode(ItemsViewModel.langCode)
				refresh_the_layout(position, language_modle.size)
			//	Picasso.Builder(context).build().load(R.drawable.telugu).into(holder.imageView)
				mLanguageClickInterface.onChooseLanguage(ItemsViewModel.langCode.toString(),position,"తెలుగులోనే కొనసాగించండి","భాషను ఎంచుకోండి")

			}
			else if (ItemsViewModel.langId == 12)
			{
				languageKeySession.setTempLangCode(ItemsViewModel.langCode)
				refresh_the_layout(position, language_modle.size)
			//	Picasso.Builder(context).build().load(R.drawable.asmiya).into(holder.imageView)
				mLanguageClickInterface.onChooseLanguage(ItemsViewModel.langCode.toString(),position,"অসমীয়াত অব্যাহত ৰাখক","ভাষা বাছক")

			}
			else if (ItemsViewModel.langId == 1)
			{
				languageKeySession.setTempLangCode(ItemsViewModel.langCode)
				refresh_the_layout(position, language_modle.size)
			//	Picasso.Builder(context).build().load(R.drawable.hindi).into(holder.imageView)
				mLanguageClickInterface.onChooseLanguage(ItemsViewModel.langCode.toString(),position,"हिंदी में जारी रखें","भाषा चुनें")

			}
			else if (ItemsViewModel.langId == 5)
			{
				languageKeySession.setTempLangCode(ItemsViewModel.langCode)
				refresh_the_layout(position, language_modle.size)
			//	Picasso.Builder(context).build().load(R.drawable.bangla).into(holder.imageView)
				mLanguageClickInterface.onChooseLanguage(ItemsViewModel.langCode.toString(),position,"বাংলায় চালিয়ে যান","ভাষা নির্বাচন করুন")

			}
			else if (ItemsViewModel.langId == 7)
			{
				languageKeySession.setTempLangCode(ItemsViewModel.langCode)
				refresh_the_layout(position, language_modle.size)
		//		Picasso.Builder(context).build().load(R.drawable.tamil).into(holder.imageView)
				mLanguageClickInterface.onChooseLanguage(ItemsViewModel.langCode.toString(),position,"இந்தியில் தொடரவும்","மொழியைத் தேர்ந்தெடுக்கவும்")
			}
			else
			{

			}
		}
	}

	fun refresh_the_layout(position: Int, Size: Int) {

		notifyDataSetChanged()
		//notifyItemChanged(position)

	}

	override fun getItemCount(): Int
	{
		return language_modle.size
	}

	class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
	{
		val imageView: ImageView = itemView.findViewById(R.id.image)
		val ll_select: LinearLayout = itemView.findViewById(R.id.ll_select)
	}

	fun settheIcon(holder: ViewHolder, lang_code:String,position: Int)
	{
		if(lang_code.equals("english",true))
		{
			Picasso.Builder(context).build().load(R.drawable.english).into(holder.imageView)
			mLanguageClickInterface.onChooseLanguage(lang_code,position,"Continue in English","Choose Language")
		}
		if(lang_code.equals("gujarati",true))
		{
			Picasso.Builder(context).build().load(R.drawable.gujarati).into(holder.imageView)
			mLanguageClickInterface.onChooseLanguage(lang_code,position,"ગુજરાતીમાં ચાલુ રાખો","ભાષા પસંદ કરો")
		}
		if(lang_code.equals("asamiya",true))
		{
			Picasso.Builder(context).build().load(R.drawable.asmiya).into(holder.imageView)
			mLanguageClickInterface.onChooseLanguage(lang_code,position,"অসমীয়াত অব্যাহত ৰাখক","Choose Language")
		}
		if(lang_code.equals("bengali",true))
		{
			Picasso.Builder(context).build().load(R.drawable.bangla).into(holder.imageView)
			mLanguageClickInterface.onChooseLanguage(lang_code,position,"বাংলায় চালিয়ে যান","ভাষা নির্বাচন করুন")
		}
		if(lang_code.equals("hindi",true))
		{
			Picasso.Builder(context).build().load(R.drawable.hindi).into(holder.imageView)
			mLanguageClickInterface.onChooseLanguage(lang_code,position,"हिंदी में जारी रखें","भाषा चुनें")

		}

		if(lang_code.equals("tamil",true))
		{
			Picasso.Builder(context).build().load(R.drawable.tamil).into(holder.imageView)
			mLanguageClickInterface.onChooseLanguage(lang_code,position,"తమిళంలో కొనసాగండి","மொழியைத் தேர்ந்தெடுக்கவும்")
		}
		if(lang_code.equals("malayalam",true))
		{
			Picasso.Builder(context).build().load(R.drawable.malayalam).into(holder.imageView)
			mLanguageClickInterface.onChooseLanguage(lang_code,position,"ഇംഗ്ലീഷിൽ തുടരുക","ഭാഷ തിരഞ്ഞെടുക്കുക")
		}
		if(lang_code.equals("marathi",true))
		{
			Picasso.Builder(context).build().load(R.drawable.marathi).into(holder.imageView)
			mLanguageClickInterface.onChooseLanguage(lang_code,position,"मराठी में जारी रखें","भाषा चुनें")
		}
		if(lang_code.equals("telugu",true))
		{
			Picasso.Builder(context).build().load(R.drawable.telugu).into(holder.imageView)
			mLanguageClickInterface.onChooseLanguage(lang_code,position,"తెలుగులోనే కొనసాగించండి","భాషను ఎంచుకోండి")
		}
	}

	fun setUnselectIcon(lang_code:String):Int
	{
		if(lang_code.equals("english",true))
		{
           return R.drawable.uenglish
		}
		if(lang_code.equals("gujarati",true))
		{
			return R.drawable.ugujarati
		}
		if(lang_code.equals("asamiya",true))
		{
			return R.drawable.ubengali
		}
		if(lang_code.equals("bengali",true))
		{
			return R.drawable.ubengali
		}
		if(lang_code.equals("hindi",true))
		{
			return R.drawable.uhindi
		}

		if(lang_code.equals("tamil",true))
		{
			return R.drawable.utamil
		}
		if(lang_code.equals("malayalam",true))
		{
			return R.drawable.umalayalam
		}
		if(lang_code.equals("marathi",true))
		{
			return R.drawable.umarathi
		}
		if(lang_code.equals("telugu",true))
		{
			return R.drawable.utelugu
		}
		else
		{
			return R.drawable.telugu
		}
	}

	fun getPos(langCode:String)
	{

	}
}

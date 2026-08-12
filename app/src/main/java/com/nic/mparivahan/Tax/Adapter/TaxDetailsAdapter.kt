package com.nic.mparivahan.Tax.Adapter

import android.content.Context
import android.graphics.Bitmap
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import android.widget.AdapterView.OnItemSelectedListener
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Tax.Model.TaxCalModleItem
import com.nic.mparivahan.Tax.Model.TaxModes
import java.util.Objects


class TaxDetailsAdapter(private var list:ArrayList<TaxCalModleItem>,val listener:ApplDocListItemListener, private val context: Context) : RecyclerView.Adapter<TaxDetailsAdapter.ViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        var view = LayoutInflater.from(parent.context).inflate(R.layout.tax_calculate_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int)
    {
        var langSession = LanguageKeySession(context)
        holder.taxhead.text = langSession.getPrefsData(
            LanguageConstants.mv_Tax,
            context.getString(R.string.mv_tax)
        )
        holder.taxmode.text = langSession.getPrefsData(
            LanguageConstants.TAX_MODE,
            context.getString(R.string.tax_mode)
        )
        holder.taxfrom.text = langSession.getPrefsData(
            LanguageConstants.LBL_TAX_FROM,
            context.getString(R.string.tax_from_date)
        )
        holder.taxUptoTxt.text = langSession.getPrefsData(
            LanguageConstants.TAX_UPTO,
            context.getString(R.string.tax_upto)
        )
        holder.selectcalcultaxupto.text = langSession.getPrefsData(
            LanguageConstants.TAX_UPTO,
            context.getString(R.string.tax_upto)
        )
        holder.taxAmountTxt.text = langSession.getPrefsData(
            LanguageConstants.LBL_TAX_AMOUNT,
            context.getString(R.string.tax_amount)
        )
        holder.taxamount.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_AMOUNT,
            context.getString(R.string.amount)
        )
        holder.penalityTxt.text = langSession.getPrefsData(
            LanguageConstants.LBL_PENALITY,
            context.getString(R.string.penalty)
        )
        holder.penality.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_AMOUNT,
            context.getString(R.string.amount)
        )
        holder.surchargeTxt.text = langSession.getPrefsData(
            LanguageConstants.LBL_SURCHARGE,
            context.getString(R.string.surcharge)
        )
        holder.surcharge.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_AMOUNT,
            context.getString(R.string.amount)
        )
        holder.rebateTxt.text = langSession.getPrefsData(
            LanguageConstants.LBL_REBATE,
            context.getString(R.string.rebate)
        )
        holder.rebate.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_AMOUNT,
            context.getString(R.string.amount)
        )
        holder.interestTxt.text = langSession.getPrefsData(
            LanguageConstants.LBL_INTEREST,
            context.getString(R.string.interest)
        )
        holder.interest.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_AMOUNT,
            context.getString(R.string.amount)
        )
        holder.additionalamountTxt.text = langSession.getPrefsData(
            LanguageConstants.ADDITIONAL_AMOUNT1,
            context.getString(R.string.additional_amount1)
        )
        holder.additionalamount.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_AMOUNT,
            context.getString(R.string.amount)
        )
        holder.totalAmountTxt.text = langSession.getPrefsData(
            LanguageConstants.TOTAL_AMOUNT,
            context.getString(R.string.total_amount)
        )
        holder.totalAmount.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_AMOUNT,
            context.getString(R.string.amount)
        )

        holder.taxfrom1.text = langSession.getPrefsData(
            LanguageConstants.LBL_TAX_FROM,
            context.getString(R.string.tax_from_date)
        )


        try
        {
            val state_name: String = list[position].tax_HEAD.toString()
            val taxStatus:Boolean = list[position].status
            holder.taxhead.text = state_name
            val taxMode:String = list[position].tax_MODE.toString()
            var taxModeList = list[position].listTaxModes!!
            var mode = TaxModes("Select Tax Mode","Select Tax Mode")
            if(taxModeList[0].tax_mode.equals("Select Tax Mode"))
            {

            }
            else
            {
                taxModeList.add(0,mode)
            }
            val spinnerAdapter = TaxSpinnerAdapter(context, taxModeList)
            holder.tax_mode_spinner.adapter = spinnerAdapter
            holder.tax_mode_spinner.setSelection(getIndexPosTaxMode(list[position].tax_MODE.toString(),taxModeList))

            if(taxStatus)
            {
                holder.linear_account.visibility = View.VISIBLE
                try
                {
                    holder.tax_mode_spinner.isEnabled = false
                    setData(holder,list[position])
                }
                catch (e:Exception)
                {

                }
            }
            else
            {
                holder.linear_account.visibility = View.GONE
            }

            holder.tax_mode_spinner?.onItemSelectedListener = object : AdapterView.OnItemSelectedListener
            {
                override fun onNothingSelected(parent: AdapterView<*>?)
                {

                }

                override fun onItemSelected(parent: AdapterView<*>?, view: View?, pos: Int, id: Long)
                {
                    Log.e("Postion --",holder.tax_mode_spinner.selectedItemPosition.toString())
                    if(holder.tax_mode_spinner.selectedItemPosition==0)
                    {
                       var taxSelectedItem = holder.tax_mode_spinner.selectedItem as TaxModes
                        if(taxSelectedItem.tax_mode.equals(taxMode,true))
                        {
                            // listener.onTaxModeUpdate(position,taxSelectedItem.tax_mode)
                        }
                        else
                        {
                            listener.onTaxModeUpdate(position,"Select Tax Mode")
                        }
                    }
                    else
                    {
                        var taxSelectedItem = holder.tax_mode_spinner.selectedItem as TaxModes
                        if(taxSelectedItem.tax_mode.equals(taxMode,true))
                        {
                           // listener.onTaxModeUpdate(position,taxSelectedItem.tax_mode)
                        }
                        else
                        {
                            listener.onTaxModeUpdate(position, taxSelectedItem.tax_mode.toString())
                        }
                    }
                }
            }
        }
        catch (error: Exception)
        {
            error.printStackTrace()
        }

    }

    override fun getItemCount(): Int
    {
        return list.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView)
    {
        val totalAmount: TextView=itemView.findViewById(R.id.total_amount)
        val totalAmountTxt: TextView=itemView.findViewById(R.id.total_amount_txt)
        val additionalamount: TextView=itemView.findViewById(R.id.additionalamount)
        val additionalamountTxt:TextView=itemView.findViewById(R.id.additionalamount_txt)
        val interest:TextView=itemView.findViewById(R.id.interest)
        val interestTxt: TextView=itemView.findViewById(R.id.interest_txt)
        val rebate: TextView=itemView.findViewById(R.id.rebate)
        val rebateTxt: TextView=itemView.findViewById(R.id.rebate_txt)
        val surcharge:TextView=itemView.findViewById(R.id.surcharge)
        val surchargeTxt: TextView=itemView.findViewById(R.id.surcharge_txt)
        val penalityTxt: TextView=itemView.findViewById(R.id.penality_txt)
        val taxAmountTxt: TextView=itemView.findViewById(R.id.tax_amount_txt)
        val selectcalcultaxupto: TextView=itemView.findViewById(R.id.selectcalcultaxupto)
        val taxUptoTxt: TextView=itemView.findViewById(R.id.tax_upto_txt)
        val taxhead: TextView = itemView.findViewById(R.id.taxhead)
        val taxmode:TextView=itemView.findViewById(R.id.taxmode)
        val linear_account: LinearLayout = itemView.findViewById(R.id.linear_account)
        var tax_mode_spinner: Spinner = itemView.findViewById(R.id.tax_mode_spinner)
        val purposeSpinner: Spinner = itemView.findViewById(R.id.purposeSpinner)
        val taxfrom: TextView = itemView.findViewById(R.id.selecttaxfrom)
        val taxfrom1: TextView = itemView.findViewById(R.id.taxfrom)

        val taxUpto: TextView = itemView.findViewById(R.id.selectcalcultaxupto)
        val taxamount: TextView = itemView.findViewById(R.id.taxamount)
        val penality: TextView = itemView.findViewById(R.id.penality)
        val surchargeText: TextView = itemView.findViewById(R.id.surcharge)
        val rebateText :TextView = itemView.findViewById(R.id.rebate)
        val interestText: TextView = itemView.findViewById(R.id.interest)
        val additionalamountText: TextView = itemView.findViewById(R.id.additionalamount)
        val total_amount: TextView = itemView.findViewById(R.id.total_amount)
    }

    fun timePeriodlist():ArrayList<String>
    {
        var list = ArrayList<String>()
        list.add("Select Number")
        list.add("1")
        list.add("2")
        list.add("3")
        list.add("4")
        list.add("5")
        list.add("6")
        list.add("7")
        list.add("8")
        list.add("9")
        list.add("10")
        list.add("11")
        list.add("12")
        list.add("13")
        list.add("14")
        list.add("15")
        list.add("16")
        list.add("17")
        list.add("18")
        list.add("19")
        list.add("20")
        list.add("21")
        list.add("22")
        list.add("23")
        list.add("24")
        list.add("25")

        return list
    }

    interface ApplDocListItemListener
    {
        fun onTaxModeUpdate(pos: Int,taxMode:String)
        fun onTimePeriodUpdate(pos: Int,timePersion:String)

    }

    fun getIndexPosTaxMode(mode:String,list: List<TaxModes>?):Int
    {
        for(item in list?.indices!!)
        {
            var taxmode  = list[item].tax_mode
            if(taxmode.equals(mode.trim()))
            {
                return item
                break
            }
        }
        return 0
    }

    fun setData(holder: ViewHolder,item:TaxCalModleItem)
    {
        holder.taxUpto.setText(item.tax_UPTO)
        holder.taxfrom.setText(item.tax_FROM)
        holder.taxamount.setText(item.amount.toString())
        holder.penality.setText(item.penalty.toString())
        holder.surchargeText.setText(item.surcharge.toString())
        holder.rebateText.setText(item.rebate.toString())
        holder.interestText.setText(item.interest.toString())
        holder.additionalamountText.setText(item.amount1.toString())
        holder.total_amount.setText(item.gamount.toString())
    }

}

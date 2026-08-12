package com.nic.mparivahan.bulkChallan

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.bulkChallan.models.Data
import com.nic.mparivahan.bulkChallan.updatedModel.Content
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/*
class MobSearchAdap(
    private val mList: ArrayList<Content>,
    private val mContext: Context
) : RecyclerView.Adapter<MobSearchAdap.ViewHolder>() {

    lateinit var session: LanguageKeySession

    fun addData(newItems: List<Content>) {
        val startPosition = mList.size
        mList.addAll(newItems)
        notifyItemRangeInserted(startPosition, newItems.size)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.mob_search_adapter, parent, false)

        return ViewHolder(view)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        session = LanguageKeySession(mContext)

        val mModel = mList[position]

        holder.tv_vehicle_no.text = session.getPrefsData(
            LanguageConstants.FITNESS_VALID_UPTO, "Fitness Valid Upto"
        )
        holder.tv_insurance.text = session.getPrefsData(
            LanguageConstants.INSURANCE_VALID_UPTO, "Insurance Valid Upto"
        )
        holder.tv_pucc.text = session.getPrefsData(
            LanguageConstants.PUCC_VALID_UPTO, "PUCC Valid Upto"
        )
        holder.tv_tax.text = session.getPrefsData(
            LanguageConstants.TAX_VALID_UPTO, "Tax Valid Upto"
        )
        holder.tv_permit.text = session.getPrefsData(
            LanguageConstants.PERMIT_VALID_UPTO, "Permit Valid Upto"
        )
        holder.tv_national.text = session.getPrefsData(
            LanguageConstants.NATIONAL_PERMIT_VALID_UPTO, "National Permit Valid Upto"
        )

*//*
        holder.tv_atp.text = session.getPrefsData(
            LanguageConstants.NATIONAL_PERMIT_VALID_UPTO, "National Permit Valid Upto"
        )
        holder.tv_cng.text = session.getPrefsData(
            LanguageConstants.NATIONAL_PERMIT_VALID_UPTO, "National Permit Valid Upto"
        )
        holder.tv_reg_no.text = session.getPrefsData(
            LanguageConstants.NATIONAL_PERMIT_VALID_UPTO, "National Permit Valid Upto"
        )
        holder.tv_vltd.text = session.getPrefsData(
            LanguageConstants.NATIONAL_PERMIT_VALID_UPTO, "National Permit Valid Upto"
        )
*//*


        try {
            setExpiryDate(holder.mobFitness, mModel.fitUpto, holder.tv_vehicle_no)
            setExpiryDate(holder.mobInsurance, mModel.insUpto, holder.tv_insurance)
            setExpiryDate(holder.mobP, mModel.puccUpto, holder.tv_pucc)
            setExpiryDate(holder.mobTax, mModel.taxUpto, holder.tv_tax)
            setExpiryDate(holder.mobPermit, mModel.permitUpto, holder.tv_permit)
            setExpiryDate(holder.mobNational, mModel.nptUpto, holder.tv_national)
            setExpiryDate(holder.mobAtp, mModel.aitpUpto, holder.tv_atp)
            setExpiryDate(holder.cngValid, mModel.cngkitUpto, holder.tv_cng)
            setExpiryDate(holder.regUpTo, mModel.regnUpto, holder.tv_reg_no)
            setExpiryDate(holder.vltd, mModel.vltdUpto, holder.tv_vltd)




            holder.mobVehicle.text = mModel.regNo.orNA()
            holder.rtoValue.text = "RTO : " + mModel.officeName.orNA()

            if (!mModel.ishypothetical) {
                holder.tvHypothicated.text = "No"
            } else {
                holder.tvHypothicated.text = "Yes"
            }

        } catch (e: Exception) {
        }

    }

    private fun setLanguage() {
        TODO("Not yet implemented")
    }

    override fun getItemCount(): Int {
        return mList.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {

        val tv_reg_no: TextView = itemView.findViewById(R.id.tv_reg_no)
        val tv_vehicle_no: TextView = itemView.findViewById(R.id.tv_vehicle_no)
        val tv_insurance: TextView = itemView.findViewById(R.id.tv_insurance)
        val tv_hyp: TextView = itemView.findViewById(R.id.tv_hyp)
        val tv_pucc: TextView = itemView.findViewById(R.id.tv_pucc)
        val tv_tax: TextView = itemView.findViewById(R.id.tv_tax)
        val tv_cng: TextView = itemView.findViewById(R.id.tv_cng)
        val tv_vltd: TextView = itemView.findViewById(R.id.tv_vltd)
        val tv_permit: TextView = itemView.findViewById(R.id.tv_permit)
        val tv_national: TextView = itemView.findViewById(R.id.tv_national)
        val tv_atp: TextView = itemView.findViewById(R.id.tv_atp)

        val mobFitness: TextView = itemView.findViewById(R.id.mob_fitness)
        val mobInsurance: TextView = itemView.findViewById(R.id.mob_insurance)
        val mobP: TextView = itemView.findViewById(R.id.mob_pucc)
        val mobTax: TextView = itemView.findViewById(R.id.mob_tax)
        val mobPermit: TextView = itemView.findViewById(R.id.mob_permit)
        val mobNational: TextView = itemView.findViewById(R.id.mob_national)
        val mobAtp: TextView = itemView.findViewById(R.id.mob_atp)
        val mobVehicle: TextView = itemView.findViewById(R.id.mob_veh_number)
        val tvHypothicated: TextView = itemView.findViewById(R.id.tv_hypothicated)
        val cngValid: TextView = itemView.findViewById(R.id.tv_cng_valid)
        val regUpTo: TextView = itemView.findViewById(R.id.registration_up_to)
        val vltd: TextView = itemView.findViewById(R.id.tv_vltd_upto)
        val rtoValue: TextView = itemView.findViewById(R.id.rto_value)
    }

    fun String?.orNA(): String {
        return if (this.isNullOrBlank()) "NA" else this
    }

    fun setExpiryDate(textView: TextView, date: String?, textView2: TextView) {
        val context = textView.context

        if (date.isNullOrBlank() || date.equals("NA", true)) {
//            textView.text = "NA"
//            textView.setTextColor(ContextCompat.getColor(context, R.color.never_mix))
            textView.visibility = View.GONE
            textView2.visibility = View.GONE
            return
        }

        try {
            textView.visibility = View.VISIBLE
            textView2.visibility = View.VISIBLE
            val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH)
            inputFormat.isLenient = false

            val outputFormat = SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH)

            val expiryDate = inputFormat.parse(date)
            val today = inputFormat.parse(inputFormat.format(Date()))

            val formattedDate = expiryDate?.let { outputFormat.format(it) } ?: date

            if (expiryDate != null && expiryDate.before(today)) {
                textView.text = "Expired on $formattedDate"
                textView.setTextColor(
                    ContextCompat.getColor(context, android.R.color.holo_red_dark)
                )
            } else {
                textView.text = formattedDate
                textView.setTextColor(
                    ContextCompat.getColor(context, R.color.never_mix)
                )
            }

        } catch (e: Exception) {
            textView.text = date
            textView.setTextColor(ContextCompat.getColor(context, R.color.never_mix))
        }
    }
}*/


class MobSearchAdap(
    private val mList: ArrayList<Content>,
    private val mContext: Context
) : RecyclerView.Adapter<MobSearchAdap.ViewHolder>() {

    lateinit var session: LanguageKeySession

    fun addData(newItems: List<Content>) {
        val startPosition = mList.size
        mList.addAll(newItems)
        notifyItemRangeInserted(startPosition, newItems.size)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.mob_search_adapter, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        session = LanguageKeySession(mContext)
        val mModel = mList[position]

        try {
            setExpiryDate(holder.mobFitness, mModel.fitUpto, holder.tv_vehicle_no)
            setExpiryDate(holder.mobInsurance, mModel.insUpto, holder.tv_insurance)
            setExpiryDate(holder.mobP, mModel.puccUpto, holder.tv_pucc)
            setExpiryDate(holder.mobTax, mModel.taxUpto, holder.tv_tax)
            setExpiryDate(holder.mobPermit, mModel.permitUpto, holder.tv_permit)
            setExpiryDate(holder.mobNational, mModel.nptUpto, holder.tv_national)
            setExpiryDate(holder.mobAtp, mModel.aitpUpto, holder.tv_atp)
            setExpiryDate(holder.cngValid, mModel.cngkitUpto, holder.tv_cng)
            setExpiryDate(holder.regUpTo, mModel.regnUpto, holder.tv_reg_no)
            setExpiryDate(holder.vltd, mModel.vltdUpto, holder.tv_vltd)

            holder.mobVehicle.text = mModel.regNo.orNA()

            if (!mModel.ishypothetical) {
                holder.tvHypothicated.text = "No"
            } else {
                holder.tvHypothicated.text = "Yes"
            }

        } catch (e: Exception) {
            // Context handling errors
        }
    }

    override fun getItemCount(): Int = mList.size

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val tv_reg_no: TextView = itemView.findViewById(R.id.tv_reg_no)
        val tv_vehicle_no: TextView = itemView.findViewById(R.id.tv_vehicle_no)
        val tv_insurance: TextView = itemView.findViewById(R.id.tv_insurance)
        val tv_hyp: TextView = itemView.findViewById(R.id.tv_hyp)
        val tv_pucc: TextView = itemView.findViewById(R.id.tv_pucc)
        val tv_tax: TextView = itemView.findViewById(R.id.tv_tax)
        val tv_cng: TextView = itemView.findViewById(R.id.tv_cng)
        val tv_vltd: TextView = itemView.findViewById(R.id.tv_vltd)
        val tv_permit: TextView = itemView.findViewById(R.id.tv_permit)
        val tv_national: TextView = itemView.findViewById(R.id.tv_national)
        val tv_atp: TextView = itemView.findViewById(R.id.tv_atp)

        val mobFitness: TextView = itemView.findViewById(R.id.mob_fitness)
        val mobInsurance: TextView = itemView.findViewById(R.id.mob_insurance)
        val mobP: TextView = itemView.findViewById(R.id.mob_pucc)
        val mobTax: TextView = itemView.findViewById(R.id.mob_tax)
        val mobPermit: TextView = itemView.findViewById(R.id.mob_permit)
        val mobNational: TextView = itemView.findViewById(R.id.mob_national)
        val mobAtp: TextView = itemView.findViewById(R.id.mob_atp)
        val mobVehicle: TextView = itemView.findViewById(R.id.mob_veh_number)
        val tvHypothicated: TextView = itemView.findViewById(R.id.tv_hypothicated)
        val cngValid: TextView = itemView.findViewById(R.id.tv_cng_valid)
        val regUpTo: TextView = itemView.findViewById(R.id.registration_up_to)
        val vltd: TextView = itemView.findViewById(R.id.tv_vltd_upto)
        val rtoValue: TextView = itemView.findViewById(R.id.rto_value)

    }

    fun String?.orNA(): String = if (this.isNullOrBlank()) "NA" else this

    fun setExpiryDate(textView: TextView, date: String?, textView2: TextView) {
        val context = textView.context

        if (date.isNullOrBlank() || date.equals("NA", true)) {
//            textView.text = "NA"
//            textView.setTextColor(ContextCompat.getColor(context, R.color.never_mix))
            textView.visibility = View.GONE
            textView2.visibility = View.GONE
            return
        }

        try {
            textView.visibility = View.VISIBLE
            textView2.visibility = View.VISIBLE
            val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH)
            inputFormat.isLenient = false

            val outputFormat = SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH)

            val expiryDate = inputFormat.parse(date)
            val today = inputFormat.parse(inputFormat.format(Date()))

            val formattedDate = expiryDate?.let { outputFormat.format(it) } ?: date

            if (expiryDate != null && expiryDate.before(today)) {
                textView.text = "Expired on $formattedDate"
                textView.setTextColor(
                    ContextCompat.getColor(context, android.R.color.holo_red_dark)
                )
            } else {
                textView.text = formattedDate
                textView.setTextColor(
                    ContextCompat.getColor(context, R.color.never_mix)
                )
            }

        } catch (e: Exception) {
            textView.text = date
            textView.setTextColor(ContextCompat.getColor(context, R.color.never_mix))
        }
    }
}

package com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.constraintlayout.widget.Group
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Sarathithreeservices.utilities.getJsonDataFromAsset
import com.nic.mparivahan.Sos.SAdapter.RelationAdapter
import com.nic.mparivahan.Sos.SModle.MparRelation
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Adapter.PasangerListAdapter
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.VaSplPassengerdto
import com.nic.mparivahan.databinding.ActivityPassangerResultBinding
import com.nic.mparivahan.databinding.TemporaryPermitActivityBinding

class PassangerResultActivity : AppCompatActivity() {

    override fun onBackPressed()
    {
        var intent = Intent()
        intent.putExtra("input",listPassengerdto)
        setResult(78,intent)
        super.onBackPressed()
    }

    lateinit var binding: ActivityPassangerResultBinding
    var listPassengerdto = ArrayList<VaSplPassengerdto>()
    lateinit var adapter :PasangerListAdapter
    var seatingCap:String = ""
    
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_passanger_result)
        binding = ActivityPassangerResultBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.serviceLabel.text = "Add Passanger List"
        binding.contactRecyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
               listPassengerdto.clear()
        listPassengerdto = intent.getSerializableExtra("PassagerList") as ArrayList<VaSplPassengerdto>
        seatingCap = intent.getStringExtra("SeatingCap").toString()

        adapter = PasangerListAdapter(listPassengerdto,this)
        binding.contactRecyclerView.adapter = adapter

        if(listPassengerdto.size>0)
        {
            binding.contactRecyclerView.visibility = View.VISIBLE
            binding.tvManageEmergContact.visibility = View.GONE
        }

        binding.addPersonFab.setOnClickListener(View.OnClickListener {
            if(seatingCap.toInt()>listPassengerdto.size)
            {
                addContactDiloge(this)
            }
        })

        // Nexgen Back -->
        binding.nexgenarrow.setOnClickListener(View.OnClickListener {

            var intent = Intent()
            intent.putExtra("input",listPassengerdto)
            setResult(78,intent)
        })
    }

    fun addContactDiloge(context: Context?)
    {
        val d = Dialog(context!!)
        d.setContentView(R.layout.add_passanger_diloge)
        d.setCancelable(false)
        d.setCanceledOnTouchOutside(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        var genderSelect = "Male"

        val full_name = d.findViewById(R.id.full_name) as EditText
        val ageEt = d.findViewById(R.id.ageEt) as EditText
        val address_edit = d.findViewById(R.id.address) as EditText
        val mail = d.findViewById(R.id.mail) as RadioButton
        val femail = d.findViewById(R.id.femail) as RadioButton
        val other = d.findViewById(R.id.other) as RadioButton
        val closebutton = d.findViewById(R.id.closebutton) as LinearLayout
        val savebutton = d.findViewById(R.id.save_button) as LinearLayout

        mail.setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener { buttonView, isChecked ->

            if(isChecked)
            {
                genderSelect = "Male"
                femail.isChecked = false
                other.isChecked = false
            }

        })
        femail.setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener { buttonView, isChecked ->

            if(isChecked)
            {
                genderSelect = "Female"
                mail.isChecked = false
                other.isChecked = false
            }

        })
        other.setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener { buttonView, isChecked ->

            if(isChecked)
            {
                genderSelect = "Other"
                mail.isChecked = false
                femail.isChecked = false
            }

        })

        closebutton.setOnClickListener(View.OnClickListener {

            d.dismiss()
        })

        savebutton.setOnClickListener {
            // d.dismiss()
            var name = full_name.text.toString()
            var age = ageEt.text.toString()
            var address = address_edit.text.toString()

            if(name.length<4)
            {
                Toast.makeText(this,"Please enter the valid Name",Toast.LENGTH_SHORT).show()
            }
            else if (age.length<1)
            {
                Toast.makeText(this,"Please enter the Age",Toast.LENGTH_SHORT).show()

            }
            else if (address.length<4)
            {
                Toast.makeText(this,"Please enter the valid Address",Toast.LENGTH_SHORT).show()
            }
            else
            {
                if(seatingCap.toInt()>listPassengerdto.size)
                {
                    var passgerDetails = VaSplPassengerdto(address,age.toInt(),genderSelect,name,listPassengerdto.size+1)
                    listPassengerdto.add(passgerDetails)
                    adapter.notifyDataSetChanged()

                    binding.contactRecyclerView.visibility = View.VISIBLE
                    binding.tvManageEmergContact.visibility = View.GONE

                    full_name.setText("")
                    ageEt.setText("")
                    address_edit.setText("")
                    Toast.makeText(this,"Passanger Sucessfully Added in the List",Toast.LENGTH_SHORT).show()
                }
            }
        }
        d.show()
    }
}
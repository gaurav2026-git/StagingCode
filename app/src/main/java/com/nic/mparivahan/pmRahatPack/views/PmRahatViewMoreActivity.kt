package com.nic.mparivahan.pmRahatPack.views

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.nic.mparivahan.pmRahatPack.adapters.PmRahatViewMoreAdapter
import com.nic.mparivahan.R
import com.nic.mparivahan.databinding.ActivityPmRahatViewMoreBinding

class PmRahatViewMoreActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPmRahatViewMoreBinding
    private var serviceNameList = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPmRahatViewMoreBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.header.vahanServiceLable.text = getString(R.string.sop_pro)
        initUI()
    }

    private fun initUI() {
        binding.header.mvvmBack.setOnClickListener { onBackPressed() }
        binding.header.vahanServiceLable.text = getString(R.string.faqs_sops)
        //serviceNameList.add(getString(R.string.faqs))
        serviceNameList.add(getString(R.string.sop_operator))
        serviceNameList.add(getString(R.string.collect_details))
        serviceNameList.add(getString(R.string.sop_gi))
        serviceNameList.add(getString(R.string.rah_veer))
        serviceNameList.add(getString(R.string.sop_hospital))
        serviceNameList.add(getString(R.string.police))
        serviceNameList.add(getString(R.string.sop_victim))

/*
        serviceNameList.add(getString(R.string.sop_good_sam))
        serviceNameList.add(getString(R.string.sop_police))
*/

        binding.pmRahatRv.layoutManager = GridLayoutManager(this,4)
        val adapter = PmRahatViewMoreAdapter(serviceNameList , this)
        binding.pmRahatRv.adapter = adapter
    }
}
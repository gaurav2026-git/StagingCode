package com.nic.mparivahan.Dashboard.ui.Home

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.EnabledServices.Adapters.EsVahanAdapterHome
import com.nic.mparivahan.Dashboard.EnabledServices.Adapters.EsVahanSectionAdapter
import com.nic.mparivahan.Dashboard.EnabledServices.Interfaces.ESInterface
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Dashboard.EnabledServices.Repository.ESRepository
import com.nic.mparivahan.Dashboard.EnabledServices.ViewModel.ESFactory
import com.nic.mparivahan.Dashboard.EnabledServices.ViewModel.ESViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Welcome.ViewModel.WelcomeViewModel
import java.util.*
import kotlin.collections.ArrayList
import kotlin.collections.HashMap

lateinit var nexgenarrow:LinearLayout

class VehicleServiceSectionView : AppCompatActivity()
{
    lateinit var lable:TextView
    lateinit var nexgenarrow:LinearLayout
    lateinit var pay_your_tax:LinearLayout
    lateinit var d_rc:LinearLayout
    lateinit var d_ht:LinearLayout
    lateinit var d_to:LinearLayout
    lateinit var change_of_address:LinearLayout
    lateinit var d_ha:LinearLayout
    lateinit var hc:LinearLayout
    lateinit var noc:LinearLayout
    lateinit var viewModel: WelcomeViewModel
    lateinit var pDialog: ProgressDialog
    lateinit var recyclerView_vahan : RecyclerView
    lateinit var sessionManager :UserSessionManager
    lateinit var mESViewModel: ESViewModel
    private lateinit var mESInterface : ESInterface
    var secion = ArrayList<Int>()

/*
    var sectionList  = ArrayList<HashMap<Int,ArrayList<Enabledservice>>>()
*/

    var sectionList  = ArrayList<ArrayList<Enabledservice>>()

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.sectionview)
        mESInterface = ESInterface.getInstance(this@VehicleServiceSectionView)
        nexgenarrow = findViewById(R.id.nexgenarrow)
        lable = findViewById(R.id.lableService)
        var langSession = LanguageKeySession(this)
        lable.text = langSession.getPrefsData(LanguageConstants.LABEL_VEHICLE_RELATED, getString(R.string.vehicle_related_service))
        recyclerView_vahan = findViewById<RecyclerView>(R.id.es_vahan_recyclerView)
        section()
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        sessionManager = UserSessionManager(this);
        nexgenarrow.setOnClickListener {

            finish()
        }

        mESViewModel = ViewModelProvider(
                this,
                ESFactory(ESRepository(mESInterface))
        ).get(ESViewModel::class.java)

        pDialog.show()
        mESViewModel.getEnableServiceVahan(intent.getStringExtra("state_code").toString())
        mESViewModel.mGetEnableServiceVahan.observe(this, Observer {
            try
            {
                pDialog.dismiss()
                var mList: ArrayList<Enabledservice> = it.enabledservice
                Collections.sort(mList)
                setSelectionList(mList)
            }
            catch (error: Exception)
            {
                pDialog.dismiss()
            }
        })

        mESViewModel.mGetEnableServiceVahanError.observe(this, Observer {
            try
            {
                pDialog.dismiss()
            }
            catch (error: Exception)
            {

            }
        })
    }

    // for showing the list --->
/*
    fun setSelectionList(mList: ArrayList<Enabledservice>)
    {
        var list1 = ArrayList<Enabledservice>()
        var list2 = ArrayList<Enabledservice>()
        var list3 = ArrayList<Enabledservice>()
        var map1 = HashMap<Int,ArrayList<Enabledservice>>()
        var map2 = HashMap<Int,ArrayList<Enabledservice>>()
        var map3 = HashMap<Int,ArrayList<Enabledservice>>()

        for(item in mList.indices)
        {
            if(mList[item].servSection==0)
            {
                list1.add(mList[item])
            }

            if(mList[item].servSection==1)
            {
                list1.add(mList[item])
            }
            if(mList[item].servSection==2)
            {
                list2.add(mList[item])
            }
            if(mList[item].servSection==3)
            {
                list3.add(mList[item])
            }
        }
        map1.put(1,list1)
        map2.put(2,list2)
        map3.put(3,list3)
        sectionList.add(0,map1)
        sectionList.add(1,map2)
        sectionList.add(2,map3)

        recyclerView_vahan.setLayoutManager(LinearLayoutManager(this))
        val esVahanAdapter = EsVahanSectionAdapter(sectionList, this,intent.getStringExtra("state_code").toString())
        recyclerView_vahan.adapter = esVahanAdapter
    }
*/

/*
    fun setSelectionList(mList: ArrayList<Enabledservice>)
    {
        for(i in secion.indices)
        {
            var list = ArrayList<Enabledservice>()
            list.clear()
            for(item in mList.indices)
            {
                if(secion[i]==mList[item].servSection)
                {
                    list.add(mList[item])
                }
            }
            var map = HashMap<Int,ArrayList<Enabledservice>>()
            map.clear()
            if(list.size>0)
            {
                Log.e("Test",i.toString())
                map.put(i,list)
                sectionList.add(map)
            }
        }
        recyclerView_vahan.setLayoutManager(LinearLayoutManager(this))
        val esVahanAdapter = EsVahanSectionAdapter(sectionList, this,intent.getStringExtra("state_code").toString())
        recyclerView_vahan.adapter = esVahanAdapter
    }
*/


    fun setSelectionList(mList: ArrayList<Enabledservice>)
    {
        for(i in secion.indices)
        {
            var list = ArrayList<Enabledservice>()
            list.clear()
            for(item in mList.indices)
            {
                if(secion[i]==mList[item].servSection)
                {
                    list.add(mList[item])
                }
            }

            if(list.size>0)
            {
                sectionList.add(list)
            }
        }
        recyclerView_vahan.setLayoutManager(LinearLayoutManager(this))
        val esVahanAdapter = EsVahanSectionAdapter(sectionList, this,intent.getStringExtra("state_code").toString())
        recyclerView_vahan.adapter = esVahanAdapter
    }


    fun section()
    {
        for(i in 0..3)
        {
            secion.add(i)
        }
    }

}
package com.m.mparivahan.vehicle

import android.content.ContentValues.TAG
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.MenuItem
import androidx.fragment.app.Fragment
import com.nic.mparivahan.R
import com.nic.mparivahan.databinding.ActivityVehicleBinding

class VehicleActivity : AppCompatActivity() {

    private  lateinit var binding : ActivityVehicleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVehicleBinding.inflate(LayoutInflater.from(this))
        setContentView(binding.root)

        addFragment(VehicleServiceFragment(), R.id.fragment_container)

    }

    fun AppCompatActivity.addFragment(fragment: Fragment, frameId: Int){

        supportFragmentManager.beginTransaction()
            .add(frameId, fragment)
            .commit()

    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                // todo: goto back activity from here
//                val intent = Intent(this@VehicleActivity, MainActivity::class.java)
//                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
//                startActivity(intent)
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

}
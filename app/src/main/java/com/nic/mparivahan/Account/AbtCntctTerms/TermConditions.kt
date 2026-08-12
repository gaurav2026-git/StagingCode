package com.nic.mparivahan.AbtCntctTerms

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import com.nic.mparivahan.R

class TermConditions : AppCompatActivity() {

    lateinit var mvvm_back: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_term_conditions)

        mvvm_back = findViewById(R.id.mvvm_back)
        mvvm_back.setOnClickListener {
            finish()
        }

    }
}
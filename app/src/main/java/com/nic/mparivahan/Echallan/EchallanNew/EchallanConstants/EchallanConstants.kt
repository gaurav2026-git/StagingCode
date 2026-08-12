package com.nic.mparivahan.Echallan.EchallanNew.EchallanConstants

import android.content.Context
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import java.util.*

class EchallanConstants  {
    companion object{

        fun changeToUpperCase(context: Context,editText: EditText){

            editText.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

                }

                override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                    if (p0 != null) {
                        if (p0.isNotEmpty()) {
                            editText.error = null
                        }
                    }
                    var s = p0.toString()
                    if (s != s.uppercase(Locale.getDefault())) {
                        s = s.uppercase(Locale.getDefault())
                        editText.setText(s)
                        editText.setSelection(editText.length()) //fix reverse texting
                    }
                }

                override fun afterTextChanged(p0: Editable?) {

                }

            })

        }
    }
}
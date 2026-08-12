package com.nic.mparivahan.dlservices.widget

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Typeface
import android.util.AttributeSet
import android.widget.TextView

@SuppressLint("AppCompatCustomView")
class MyTextView : TextView {
    constructor(context: Context?, attrs: AttributeSet?, defStyle: Int) : super(
        context,
        attrs,
        defStyle
    ) {
        init()
    }

    constructor(context: Context?, attrs: AttributeSet?) : super(context, attrs) {
        init()
    }

    constructor(context: Context?) : super(context) {
        init()
    }

    @SuppressLint("WrongConstant")
    fun init() {
        val tf = Typeface.createFromAsset(context.assets, "fonts/OpenSans-Regular.ttf")
        setTypeface(tf, 1)
    }
}
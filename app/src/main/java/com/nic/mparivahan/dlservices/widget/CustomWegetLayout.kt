package com.nic.mparivahan.dlservices.widget

import android.content.Context
import android.graphics.Color
import android.util.AttributeSet
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import com.nic.mparivahan.R

class CustomWegetLayout(context: Context, attrs: AttributeSet) : LinearLayout(context, attrs) {
    private var btn: TextView? = null
    private var pb: ProgressBar? = null
    private var buttonText: String? = null
    private var textColor = 0
    private var textSize = 0

    /*public void setProgressColor(int progressColor) {
        this.progressColor = progressColor;
        pb.setIndeterminateTintList(progressColor);
    }*/  var progressColor = 0
        private set
    private var progressWidth = 0
    var isInProgress = false
        private set

    private fun readAttrs(attrs: AttributeSet) {
        val a = context.theme.obtainStyledAttributes(
            attrs,
            R.styleable.CustomWegetLayout,
            0, 0
        )
        try {
            buttonText = a.getString(R.styleable.CustomWegetLayout_buttonText)
            textColor = a.getColor(R.styleable.CustomWegetLayout_buttonTextColor, Color.WHITE)
            textSize =
                a.getDimensionPixelSize(R.styleable.CustomWegetLayout_buttonTextSize, UNDEFINED)
            progressColor = a.getColor(R.styleable.CustomWegetLayout_progressColor, Color.WHITE)
            progressWidth =
                a.getDimensionPixelSize(R.styleable.CustomWegetLayout_progressWidth, UNDEFINED)
        } finally {
            a.recycle()
        }
    }

    private fun initializeViews(context: Context) {
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        inflater.inflate(R.layout.widget_button_layout, this)
        btn = findViewById<View>(R.id.btn_submit) as TextView
        pb = findViewById<View>(R.id.progress_bar) as ProgressBar
        btn!!.text = buttonText
        btn!!.setTextColor(textColor)
        if (textSize != UNDEFINED) btn!!.setTextSize(TypedValue.COMPLEX_UNIT_PX, textSize.toFloat())
    }

    fun setProgressVisible(visible: Boolean) {
        pb!!.visibility = if (visible) VISIBLE else GONE
    }

    override fun onFinishInflate() {
        super.onFinishInflate()


        /* if(progressWidth != UNDEFINED)
            progressWheel.setBarWidth(progressWidth);*/
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)

        //set progress wheel width and height based on parent height
        val size = h - paddingTop - paddingBottom
        val params = pb!!.layoutParams
        params.width = size
        params.height = size
        pb!!.layoutParams = params
    }

    fun setInProgress(inProgress: Boolean): Boolean {
        isInProgress = inProgress
        setViewValues()
        return inProgress
    }

    private fun setViewValues() {
        isEnabled = !isInProgress
        pb!!.visibility = if (isInProgress) VISIBLE else GONE
        btn!!.visibility = if (isInProgress) GONE else VISIBLE
    }

    public var text: String?
        public get() = buttonText
        set(text) {
            buttonText = text
            btn!!.text = buttonText
        }

    fun getTextColor(): Int {
        return textColor
    }

    fun setTextColor(textColor: Int) {
        this.textColor = textColor
        btn!!.setTextColor(textColor)
    }

    fun getTextSize(): Int {
        return textSize
    }

    fun setTextSize(pxTextSize: Int) {
        textSize = pxTextSize
        btn!!.setTextSize(TypedValue.COMPLEX_UNIT_PX, textSize.toFloat())
    }

    /* public int getProgressWidth() {
        return progressWidth;
    }*/
    /*public void setProgressWidth(int progressWidth) {
        this.progressWidth = progressWidth;
        pb.setprogressWidth);
    }*/
    companion object {
        private const val UNDEFINED = -1
    }

    init {
        readAttrs(attrs)
        initializeViews(context)
    }
}
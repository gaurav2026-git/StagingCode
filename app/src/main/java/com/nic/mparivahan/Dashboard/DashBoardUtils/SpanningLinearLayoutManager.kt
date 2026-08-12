package com.nic.mparivahan.Dashboard.DashBoardUtils

import android.content.Context
import android.util.AttributeSet
import android.view.ViewGroup
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SpanningLinearLayoutManager(context: Context?) : LinearLayoutManager(context)
{
    constructor(context: Context, horizontal: Int, b: Boolean) : this(context)

    @Override
    public override fun generateDefaultLayoutParams():RecyclerView.LayoutParams
    {
    return spanLayoutSize(super.generateDefaultLayoutParams())!!;
}

    @Override
    public override  fun generateLayoutParams(c: Context, attrs: AttributeSet) :RecyclerView.LayoutParams{
    return spanLayoutSize(super.generateLayoutParams(c, attrs))!!;
}

    @Override
    public  override fun generateLayoutParams(lp: ViewGroup.LayoutParams):RecyclerView.LayoutParams {
    return spanLayoutSize(super.generateLayoutParams(lp))!!;
}

    @Override
    public override fun checkLayoutParams(lp: RecyclerView.LayoutParams) : Boolean
    {
    return super.checkLayoutParams(lp);
    }


    @Override
    public override fun canScrollVertically():Boolean {
    return false;
}
    @Override
    public override fun canScrollHorizontally():Boolean  {
    return false;
}

    fun getHorizontalSpace() :Int{
    return getWidth() - getPaddingRight() - getPaddingLeft();
}

    fun  getVerticalSpace():Int{
    return getHeight() - getPaddingBottom() - getPaddingTop();
}


    private fun spanLayoutSize(layoutParams: RecyclerView.LayoutParams): RecyclerView.LayoutParams? {
        if (orientation == HORIZONTAL) {
            layoutParams.width = Math.round(getHorizontalSpace() / itemCount.toDouble()).toInt()
        } else if (orientation == VERTICAL) {
            layoutParams.height = Math.round(getVerticalSpace() / itemCount.toDouble()).toInt()
        }
        return layoutParams
    }
}
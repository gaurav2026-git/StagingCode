package com.m.mparivahan

import android.content.ContentValues.TAG
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentManager
import com.m.mparivahan.vehicle.VehicleServiceFragment
import com.nic.mparivahan.R


private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class VehicleDetailsFragment : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        var  view : View = inflater.inflate(R.layout.fragment_vehicle_details, container, false)
        /*changeIndicator(view.findViewById(R.id.iv_vehicle_details),
                        view.findViewById(R.id.tv_vehicle_details),
                        view.findViewById(R.id.cl_vehicle_details),
                        view.findViewById(R.id.cv_vehicle_details));*/
        return view
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            VehicleDetailsFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }

    private fun changeIndicator(imageView: ImageView, textView: TextView, linearLayout: LinearLayout, cardView: CardView){
        linearLayout.background = context?.let { ContextCompat.getDrawable(it, R.drawable.button_style) }
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            cardView.elevation = 20.0F
        };
        cardView.background = context?.let { ContextCompat.getDrawable(it, R.drawable.button_style) }

        imageView.setColorFilter(Color.argb(255, 255, 255, 255));
        textView.setTextColor(Color.argb(255, 255, 255, 255));
    }
}
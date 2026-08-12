package com.nic.mparivahan.Citizen.Fragments

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout


import android.content.Intent.getIntent
import com.nic.mparivahan.databinding.FragmentFeedbackBinding


class FeedbackFragment : Fragment() {
    private var _binding: FragmentFeedbackBinding? = null
    private val binding get() = _binding!!
    private val REQUEST_CODE = 200

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentFeedbackBinding.inflate(inflater, container, false)

        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {


        capturePhoto()


        super.onViewCreated(view, savedInstanceState)
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        val extras = getActivity()?.getIntent()?.extras
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK && requestCode == REQUEST_CODE && data != null) {
//            imageView.setImageBitmap(data.extras.get("data") as Bitmap)

            val imageView = ImageView(requireContext())
            imageView.setImageBitmap(data.extras?.get("data") as Bitmap)
            imageView.layoutParams = LinearLayout.LayoutParams(100, 100)
            binding.llImage.addView(imageView, 0)
        }
    }


    fun capturePhoto() {

        if (binding.llImage.indexOfChild(binding.ibAddImage) <= 4) {

            binding.ibAddImage.setOnClickListener {
                if (binding.llImage.indexOfChild(binding.ibAddImage) == 4) {
                    binding.llImage.removeView(binding.ibAddImage)
                }

                val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                startActivityForResult(cameraIntent, REQUEST_CODE)
            }


        }
    }

}






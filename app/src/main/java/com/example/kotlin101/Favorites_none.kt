package com.example.kotlin101

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.navigation.fragment.findNavController


class Favorites_none : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment

        val view = inflater.inflate(R.layout.fragment_favorites_none, container, false)
        val button_home = view.findViewById<Button>(R.id.button_home)
        val button_info = view.findViewById<Button>(R.id.button_information)
        val button_settings = view.findViewById<Button>(R.id.button_settings)

        button_home.setOnClickListener {
            findNavController().navigate(R.id.action_favorites_none_to_home4)
        }
        button_info.setOnClickListener {
            findNavController().navigate(R.id.action_favorites_none_to_fragment_country)
        }
        button_settings.setOnClickListener {
            findNavController().navigate(R.id.action_favorites_none_to_settings)
        }

        return view
    }


}
package com.example.kotlin101

import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [Settings.newInstance] factory method to
 * create an instance of this fragment.
 */
class Settings : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_settings, container, false)
        val button_home = view.findViewById<TextView>(R.id.button_home)
        val button_favorite = view.findViewById<TextView>(R.id.button_favorites)
        val button_info = view.findViewById<TextView>(R.id.button_information)
        val button_reset = view.findViewById<View>(R.id.button_reset)

        button_home.setOnClickListener {
            findNavController().navigate(R.id.action_settings_to_home4)
        }
        button_favorite.setOnClickListener {
            if (Favorites.favorites.isEmpty()) {
                findNavController().navigate(R.id.action_settings_to_favorites_none)
            }else{
                findNavController().navigate(R.id.action_settings_to_favorites)
            }
        }
        button_info.setOnClickListener {
            findNavController().navigate(R.id.action_settings_to_fragment_country)
        }

        button_reset.setOnClickListener{
            val snackbar = Snackbar.make(view, "Favorites cleared", Snackbar.LENGTH_SHORT)

            snackbar.show()
            Favorites.favorites.clear()
        }

        return view
    }



}
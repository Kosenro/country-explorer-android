package com.example.kotlin101

import android.content.Context
import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.navigation.fragment.findNavController
import com.google.android.material.internal.ContextUtils.getActivity
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter

class Favorites : Fragment() {
    companion object {

        var init : Array<String> = arrayOf()
        var favorites = init.toMutableList()
        fun setFavorite(index : Int): Boolean{

            for (i in 0 until Favorites.favorites.size) {
                if( index.toString() == Favorites.favorites[i]){
                    Favorites.favorites.removeAt(i)
                    return false
                }
            }
            Favorites.favorites += index.toString()
            return true
        }

        fun getInFavorite(index : Int): Boolean{
            for (i in 0 until Favorites.favorites.size) {
                if( index.toString() == Favorites.favorites[i]){
                    return true
                }
            }
            return false
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_favorites, container, false)

        val button_home = view.findViewById<TextView>(R.id.button_home)
        val button_country = view.findViewById<TextView>(R.id.button_information)
        val button_settings = view.findViewById<TextView>(R.id.button_settings)

        button_home.setOnClickListener {
            findNavController().navigate(R.id.action_favorites_to_home4)
        }
        button_country.setOnClickListener {
            findNavController().navigate(R.id.action_favorites_to_fragment_country)
        }
        button_settings.setOnClickListener {
            findNavController().navigate(R.id.action_favorites_to_settings)
        }
        // Inflate the layout for this fragment
        val viewGroup = view.findViewById<LinearLayout>(R.id.cardcontainer)

        for (i in 0 until Favorites.favorites.size) {
            val card = CardView(viewGroup.context)
            card.radius = 20f
            card.setCardElevation(10f)
            card.cardElevation = 10f
            // set card backgroundcolor to 555454
            card.setCardBackgroundColor(Color.parseColor("#555454"))
            //set background opacity
            card.alpha = 0.85f
            card.setContentPadding(10, 50, 10, 50)
            card.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            val params = card.layoutParams as LinearLayout.LayoutParams
            params.setMargins(0, 10, 0, 10)
            card.layoutParams = params
            val countryflag = TextView(card.context)
            countryflag.textSize = 40f
            countryflag.alpha = 1f
            countryflag.text = Home.data[Favorites.favorites[i].toInt()].flag.toString()
            countryflag.setPadding(30, 0, 0, 0)
            val countryname = TextView(card.context)
            countryname.text = Home.data[Favorites.favorites[i].toInt()].name.official
            //prevent the text to be on top of the flag
            countryname.setPadding(250, 40, 0, 0)
            card.addView(countryflag)
            card.addView(countryname)
            viewGroup.addView(card)

            card.setOnClickListener {
                Country.idCountry = Favorites.favorites[i].toInt()
                findNavController().navigate(R.id.action_favorites_to_fragment_country)
            }
        }
        return view
    }

}
package com.example.kotlin101

import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.cardview.widget.CardView
import androidx.navigation.fragment.findNavController
import java.io.BufferedReader
import java.io.File
import java.io.InputStreamReader
import kotlin.concurrent.thread


class Home : Fragment() {

    companion object {
        var data: Array<Countries> = arrayOf<Countries>()
        @JvmName("setData1")
        fun setData(data : Array<Countries>){
            data.sortBy { it.name.official }
            Home.data = data
        }

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_home, container, false)
        val button_info = view.findViewById<Button>(R.id.button_information)
        val button_favorite = view.findViewById<Button>(R.id.button_favorites)
        val button_settings = view.findViewById<Button>(R.id.button_settings)

        button_settings.setOnClickListener {
            findNavController().navigate(R.id.action_home4_to_settings)
        }
        button_favorite.setOnClickListener {
            if (Favorites.favorites.isEmpty()) {
                findNavController().navigate(R.id.action_home4_to_favorites_none)
            }else{
                findNavController().navigate(R.id.action_home4_to_favorites)
            }
        }
        button_info.setOnClickListener {
            findNavController().navigate(R.id.action_home4_to_fragment_country)
        }
        val viewModel = HomeViewModel()
        if(Home.data.isEmpty()) {
            viewModel.initialize()
        }
       thread {
            while (viewModel.countriesFlow.value.isEmpty() && Home.data.isEmpty()) {
                Thread.sleep(100)
            }
            activity?.runOnUiThread {
                if (Home.data.isEmpty()) {
                    setData(viewModel.countriesFlow.value)
                }
                updateUI(view)
            }
       }
        return view
    }

    private fun updateUI(view: View){
        val viewGroup = view.findViewById<LinearLayout>(R.id.cardcontainer)

        for (i in 0 until data.size) {
            val card = CardView(viewGroup.context)
            card.radius = 20f
            card.cardElevation = 10f
            card.setCardBackgroundColor(Color.parseColor("#555454"))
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
            countryflag.text = data[i].flag.toString()
            countryflag.setPadding(30, 0, 0, 0)
            val countryname = TextView(card.context)
            countryname.text = data[i].name.official
            countryname.setPadding(250, 40, 0, 0)

            card.setOnClickListener {
                Country.idCountry = i
                findNavController().navigate(R.id.action_home4_to_fragment_country)
            }

            card.addView(countryflag)
            card.addView(countryname)
            viewGroup.addView(card)

        }
    }

}
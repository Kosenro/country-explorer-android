package com.example.kotlin101

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.navigation.fragment.findNavController
import com.squareup.picasso.Picasso
import java.io.BufferedReader
import java.io.File
import java.io.InputStreamReader
import java.io.OutputStreamWriter


class Country : Fragment() {
    companion object {
        var idCountry : Int = 0
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_country, container, false)

        val button_home = view.findViewById<TextView>(R.id.button_home)
        val button_favorite = view.findViewById<TextView>(R.id.button_favorites)
        val button_settings = view.findViewById<TextView>(R.id.button_settings)

        button_home.setOnClickListener {
            findNavController().navigate(R.id.action_fragment_country_to_home4)
        }
        button_favorite.setOnClickListener {
            if (Favorites.favorites.isEmpty()) {
                findNavController().navigate(R.id.action_fragment_country_to_favorites_none)
            }else{
                findNavController().navigate(R.id.action_fragment_country_to_favorites)
            }
        }
        button_settings.setOnClickListener {
            findNavController().navigate(R.id.action_fragment_country_to_settings)
        }

        val buttonAddFavorites = view.findViewById<Button>(R.id.button_like)

        if ( Favorites.getInFavorite(Country.idCountry) ) {
            buttonAddFavorites.setBackgroundResource(R.drawable.button_like)
        }

        buttonAddFavorites.setOnClickListener {
            if (Favorites.setFavorite(Country.idCountry)) {
                buttonAddFavorites.setBackgroundResource(R.drawable.button_like)
            }else{
                buttonAddFavorites.setBackgroundResource(R.drawable.button_add)
            }
        }

        val textPopulation = view.findViewById<TextView>(R.id.population_stat)
        val textHours = view.findViewById<TextView>(R.id.utc)
        val textInternet = view.findViewById<TextView>(R.id.web_extension)
        val textLanguage = view.findViewById<TextView>(R.id.language_text)
        val textMoney = view.findViewById<TextView>(R.id.money_name)
        val textCountry = view.findViewById<TextView>(R.id.name_country)
        val textCapital = view.findViewById<TextView>(R.id.capital)
        val textContinent = view.findViewById<TextView>(R.id.continent)
        val imageFlag = view.findViewById<ImageView>(R.id.image_flag)
        val textSize = view.findViewById<TextView>(R.id.area_size)

        textPopulation.text = "${Home.data[Country.idCountry].population}"
        textHours.text = "${Home.data[Country.idCountry].timezones[0]}"
        textInternet.text = "${Home.data[Country.idCountry].tld[0]}"
        textLanguage.text = if (Home.data[Country.idCountry].languages == null) "No languages" else "${Home.data[Country.idCountry].languages.name}"
        textMoney.text = if (Home.data[Country.idCountry].currencies == null) "No money" else "${Home.data[Country.idCountry].currencies.currency?.name}"
        textCapital.text = if (Home.data[Country.idCountry].capital == null) "No capital" else "${Home.data[Country.idCountry].capital[0]}"

        textCountry.text = "${Home.data[Country.idCountry].name.common}"

        textContinent.text = "${Home.data[Country.idCountry].continents[0]}"
        textSize.text = "${Home.data[Country.idCountry].area}"

        Picasso.with(activity).load(Home.data[Country.idCountry].flags.png)
            .fit()
            .transform(RoundedCornersTransformation(30, 30))
            .into(imageFlag)



        return view
    }

}
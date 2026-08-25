package com.example.kotlin101

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.kittinunf.fuel.core.extensions.authentication
import com.github.kittinunf.fuel.httpGet
import com.github.kittinunf.result.Result
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.launch


class   HomeViewModel: ViewModel() {
    private val _countriesFlow = MutableStateFlow(arrayOf<Countries>())
    val countriesFlow: StateFlow<Array<Countries>> = _countriesFlow.asStateFlow()

    private fun fetchData() {
        //this thread fetch Countries data
        Thread {

            val gson = Gson()

            val (request, response, result) = "https://restcountries.com/v3.1/all"
                .httpGet()
                .responseString()

            val data = when (result) {
                is Result.Failure -> {
                     null
                }
                is Result.Success -> {
                    result.get()

                }
            }
            // turn data to Array<Countries>
            val listType = object : TypeToken<Array<Countries>>() {}.type
            val countries: Array<Countries> = gson.fromJson(data, listType)

            // update the flow
            _countriesFlow.value = countries


        }.start()
    }
    fun fetchPictureData(CountryName: String){
        //this thread fetch Countries data
        Thread {

            val gson = Gson()

            val (request, response, result) = "https://api.unsplash.com/search/photos?page=1&query=${CountryName.replace("/[^a-zA-Z0-9\\s]/g","+").replace("/\\s/g", "")}"
                .httpGet().authentication().bearer("HiuniGI3SOADKRUBclG8Aq-IAmjhBd1EXu75AGZPcjk")
                .responseString()

            val data = when (result) {
                is Result.Failure -> {
                    null
                }
                is Result.Success -> {
                    result.get()

                }
            }
            // turn data to Array<Countries>
            val listType = object : TypeToken<CountriesPicture>() {}.type
            val countriesPicture: CountriesPicture = gson.fromJson(data, listType)

            println(countriesPicture.results?.get(0)?.urls?.raw)

        }.start()
    }
    fun initialize() {
        viewModelScope.launch {
            fetchData ()

        }
    }
}


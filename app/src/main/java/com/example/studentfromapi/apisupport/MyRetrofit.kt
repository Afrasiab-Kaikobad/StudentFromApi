package com.example.studentfromapi.apisupport

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object MyRetrofit {

    private val okHttp = OkHttpClient.Builder()
    val BASEURL = "http://192.168.100.15/"

    val retrofit = Retrofit.Builder()
                .baseUrl(BASEURL)
                .addConverterFactory(GsonConverterFactory.create())
                .client(okHttp.build())
                .build()

    fun <T> getService(serviceType: Class<T>): T{
        return retrofit.create<T>(serviceType)
    }
}
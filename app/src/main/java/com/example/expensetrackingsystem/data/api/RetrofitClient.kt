package com.example.expensetrackingsystem.data.api

import android.content.Context
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL = "http://192.168.0.106:5000/"

    private fun getRetrofit(context: Context): Retrofit {

        val client = OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor(context))
            .build()

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    fun getAuthApi(context: Context): AuthApi {
        return getRetrofit(context).create(AuthApi::class.java)
    }

    fun getParentApi(context: Context): ParentApi {
        return getRetrofit(context).create(ParentApi::class.java)
    }

    fun getChildApi(context: Context): ChildApi {
        return getRetrofit(context).create(ChildApi::class.java)
    }
}
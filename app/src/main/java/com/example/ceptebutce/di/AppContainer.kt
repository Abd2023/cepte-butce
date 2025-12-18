package com.example.ceptebutce.di

import android.content.Context
import androidx.room.Room
import com.example.ceptebutce.data.local.AppDatabase
import com.example.ceptebutce.data.local.SettingsManager
import com.example.ceptebutce.data.remote.CurrencyApi
import com.example.ceptebutce.data.repository.ExpenseRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(private val context: Context) {
    
    val database by lazy {
        Room.databaseBuilder(context, AppDatabase::class.java, "cepte_butce_db")
            .build()
    }

    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.frankfurter.app/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val currencyApi: CurrencyApi by lazy {
        retrofit.create(CurrencyApi::class.java)
    }

    val expenseRepository by lazy {
        ExpenseRepository(database.expenseDao(), currencyApi)
    }

    val settingsManager by lazy {
        SettingsManager(context)
    }
}

package com.example.ceptebutce.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

data class CurrencyResponse(
    val amount: Double,
    val base: String,
    val date: String,
    val rates: Map<String, Double>
)

interface CurrencyApi {
    // https://api.frankfurter.app/latest?from=USD&to=TRY
    @GET("latest")
    suspend fun getRates(
        @Query("from") from: String = "USD",
        @Query("to") to: String = "TRY"
    ): CurrencyResponse
}

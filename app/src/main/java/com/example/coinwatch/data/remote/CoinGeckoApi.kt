package com.example.coinwatch.data.remote
import android.icu.util.Currency
import com.example.coinwatch.data.remote.dto.CoinDto
import retrofit2.http.GET
import retrofit2.http.Query
interface CoinGeckoApi {

    // The Logic:
    // 1. @GET: Tells Retrofit this is a HTTP GET request.
    // 2. "coins/markets": The specific path on the server.
    // 3. suspend: CRITICAL. Network calls take time (200ms - 2s).
    //    If we run this on the Main Thread (UI), the app freezes.
    //    'suspend' forces us to run this in a Coroutine (background thread).
    @GET("coins/markets")
    suspend fun getCoins(
        @Query("vs_currency") vsCurrency: String ="usd",
        @Query("ids") ids: String="bitcoin,ethereum,tether,solana,ripple"
    // Hardcoded for this crash course to keep it simple"
    ): List<CoinDto>
// The @Query annotation adds "?vs_currency=usd&ids=..." to the URL automatically.
}
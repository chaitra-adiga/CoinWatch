package com.example.coinwatch.data.remote.dto
import com.google.gson.annotations.SerializedName

data class CoinDto(
    val id: String,
    val symbol: String,
    val name: String,
    val image:String,

// WHY @SerializedName?
// The JSON sends "current_price" (snake_case).
// Kotlin conventions demand "currentPrice" (camelCase).
// This annotation maps the two together.
@SerializedName("current_price")
val currentPrice: Double,

@SerializedName("market_cap_rank")
val marketCapRank: Int,

@SerializedName("price_change_percentage_24h")
val priceChangePercentage24h: Double,

@SerializedName("low_24h")
val low24h: Double,

@SerializedName("high_24h")
val high24h: Double
)
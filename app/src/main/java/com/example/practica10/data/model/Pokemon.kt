package com.example.practica10.data.model

import com.google.gson.annotations.SerializedName

data class Pokemon(
    @SerializedName("id") val id: String? = null,
    @SerializedName("name") val name: String,
    @SerializedName("type") val type: String,
    @SerializedName("imageUrl") val imageUrl: String
)

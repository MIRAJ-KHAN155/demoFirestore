package com.example.demo

import com.google.firebase.firestore.GeoPoint

data class User(
    val name: String = "",
    val email: String = "",
    // You can add val location: GeoPoint? = null later
    val location: GeoPoint? = null
)
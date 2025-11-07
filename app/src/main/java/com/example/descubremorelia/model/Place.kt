package com.example.descubremorelia.model

data class Place(
    val id: Int,
    val name: String,
    val category: Category,
    val shortDescription: String,
    val longDescription: String,
    val address: String,
    val isPetFriendly: Boolean,
    val openingHours: String
)

enum class Category(val displayName: String) {
    CAFETERIAS("Cafeterías"),
    RESTAURANTES("Restaurantes"),
    LUGARES_HISTORICOS("Lugares históricos"),
    PARQUES("Parques y naturaleza"),
    MUSEOS("Museos")
}


package com.example.descubremorelia.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Museum
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable

@Composable
fun CategoryIcon(category: String) {

    val icon = when (category) {
        "Cafeterías" -> Icons.Filled.LocalCafe
        "Restaurantes" -> Icons.Filled.Restaurant
        "Lugares históricos" -> Icons.Filled.AccountBalance
        "Parques y naturaleza" -> Icons.Filled.Park
        "Museos" -> Icons.Filled.Museum
        else -> Icons.Filled.Star
    }

    Icon(
        imageVector = icon,
        contentDescription = category
    )
}

package com.example.descubremorelia.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.material3.Icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.descubremorelia.viewmodel.PlaceViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    placeId: Int,
    viewModel: PlaceViewModel,
    onBack: () -> Unit
) {
    val place = viewModel.getPlaceById(placeId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(place?.name ?: "Detalle") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { paddingValues ->
        if (place == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("Lugar no encontrado")
            }
            return@Scaffold
        }

        Column(modifier = Modifier
            .padding(paddingValues)
            .padding(16.dp)
            .fillMaxSize()
        ) {
            // Imagen placeholder (usa recursos propios si tienes)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = Icons.Default.Place, contentDescription = null, modifier = Modifier.size(80.dp))
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(text = place.name, style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = place.longDescription, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Dirección: ${place.address}", style = MaterialTheme.typography.bodySmall)
            Text("Horario: ${place.openingHours}", style = MaterialTheme.typography.bodySmall)
            Text("Pet friendly: ${if (place.isPetFriendly) "Sí" else "No"}", style = MaterialTheme.typography.bodySmall)
        }
    }
}


package com.example.descubremorelia.ui.theme.screens


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.descubremorelia.model.Category
import com.example.descubremorelia.viewmodel.PlaceViewModel
import com.google.android.libraries.places.api.model.Place

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryScreen(
    category: Category,
    viewModel: PlaceViewModel,
    onPlaceClick: (Int) -> Unit,
    onBack: () -> Unit
) {
    val places = viewModel.getPlacesByCategory(category)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(category.displayName) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { paddingValues ->
        if (places.isEmpty()) {
            Box(modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("No hay recomendaciones aún.")
            }
        } else {
            LazyColumn(modifier = Modifier.padding(paddingValues)) {
                items(places) { place ->
                    PlaceRow(place = place, onClick = { onPlaceClick(place.id) })
                    Divider()
                }
            }
        }
    }
}

@Composable
fun PlaceRow(place: com.example.descubremorelia.model.Place, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // ⬇️ Cambiar este ícono
        Icon(imageVector = Icons.Default.Favorite, contentDescription = null, modifier = Modifier.size(40.dp))

        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(text = place.name, style = MaterialTheme.typography.titleMedium)
            Text(text = place.shortDescription, style = MaterialTheme.typography.bodySmall)
        }
    }
}

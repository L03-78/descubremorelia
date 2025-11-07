package com.example.descubremorelia.ui.theme.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.descubremorelia.model.Category
import com.example.descubremorelia.viewmodel.PlaceViewModel

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: PlaceViewModel,
    onCategoryClick: (Category) -> Unit
) {
    val categories = Category.values().toList()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Descubre Morelia") })
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            items(categories) { category ->
                CategoryRow(category = category, onClick = { onCategoryClick(category) })
                Divider()
            }
        }
    }
}

@Composable
fun CategoryRow(category: Category, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Filled.Place,
            contentDescription = null,
            modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(text = category.displayName, style = MaterialTheme.typography.titleMedium)
            Text(text = "Ver recomendaciones", style = MaterialTheme.typography.bodySmall)
        }
    }
}

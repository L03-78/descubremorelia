package com.example.descubremorelia.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.descubremorelia.data.PlaceRepository
import com.example.descubremorelia.model.Category
import com.example.descubremorelia.model.Place
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PlaceViewModel : ViewModel() {

    private val _places = MutableStateFlow<List<Place>>(emptyList())
    val places: StateFlow<List<Place>> = _places

    init {
        // cargar datos (simulado)
        viewModelScope.launch {
            _places.value = PlaceRepository.getAll()
        }
    }

    fun getPlacesByCategory(category: Category): List<Place> =
        PlaceRepository.getByCategory(category)

    fun getPlaceById(id: Int): Place? =
        PlaceRepository.getById(id)
}

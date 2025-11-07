package com.example.descubremorelia.data

import com.example.descubremorelia.model.Category
import com.example.descubremorelia.model.Place

object PlaceRepository {

    private val places = listOf(
        // Cafeterías
        Place(
            id = 1,
            name = "Café Michelena",
            category = Category.CAFETERIAS,
            shortDescription = "Café de especialidad y repostería artesanal",
            longDescription = "Ambiente acogedor con café de especialidad, repostería casera y arte local. Ideal para trabajar o relajarse.",
            address = "Calle Michelena 100, Centro",
            isPetFriendly = true,
            openingHours = "8:00 - 22:00"
        ),
        Place(
            id = 2,
            name = "Blue Café",
            category = Category.CAFETERIAS,
            shortDescription = "Acogedor con buena vista",
            longDescription = "Espacio tranquilo con buen café y snacks; opción de terraza con vistas al centro histórico.",
            address = "Plaza Morelos 5",
            isPetFriendly = false,
            openingHours = "9:00 - 20:00"
        ),
        Place(
            id = 3,
            name = "Café Europa",
            category = Category.CAFETERIAS,
            shortDescription = "Tradicional y con historia",
            longDescription = "Café con estilo clásico, repostería tradicional y un ambiente ideal para charlas largas.",
            address = "Av. Madero 45",
            isPetFriendly = false,
            openingHours = "7:30 - 21:00"
        ),

        // Restaurantes
        Place(
            id = 10,
            name = "La Tradición Moreliana",
            category = Category.RESTAURANTES,
            shortDescription = "Comida típica michoacana",
            longDescription = "Platillos tradicionales, buen servicio y ambiente familiar. Prueba las carnitas y los uchepos.",
            address = "Calle Real 120",
            isPetFriendly = false,
            openingHours = "9:00 - 23:00"
        ),
        Place(
            id = 11,
            name = "El Rincón de la Tía",
            category = Category.RESTAURANTES,
            shortDescription = "Comida casera",
            longDescription = "Restaurante pequeño con recetas caseras y buenos precios.",
            address = "Col. Chapultepec",
            isPetFriendly = false,
            openingHours = "8:00 - 20:00"
        ),

        // Lugares históricos
        Place(
            id = 20,
            name = "Catedral de Morelia",
            category = Category.LUGARES_HISTORICOS,
            shortDescription = "Icono barroco de la ciudad",
            longDescription = "Construida en el siglo XVIII, su fachada y cúpulas son un ejemplo del barroco novohispano. Imperdible al anochecer con la iluminación.",
            address = "Plaza Valladolid",
            isPetFriendly = false,
            openingHours = "Abierto todo el día"
        ),
        Place(
            id = 21,
            name = "Acueducto de Morelia",
            category = Category.LUGARES_HISTORICOS,
            shortDescription = "Construcción emblemática",
            longDescription = "Estructura histórica con numerosos arcos; ideal para paseos y fotografías.",
            address = "Av. Vasco de Quiroga",
            isPetFriendly = true,
            openingHours = "Abierto todo el día"
        ),

        // Parques
        Place(
            id = 30,
            name = "Parque Zoológico Benito Juárez",
            category = Category.PARQUES,
            shortDescription = "Parque familiar con zoológico",
            longDescription = "Espacio amplio para familias, con áreas verdes, juegos y zona de picnic.",
            address = "Av. Acueducto S/N",
            isPetFriendly = false,
            openingHours = "9:00 - 18:00"
        ),

        // Museos
        Place(
            id = 40,
            name = "Museo Regional Michoacano",
            category = Category.MUSEOS,
            shortDescription = "Historia y cultura regional",
            longDescription = "Colección de artefactos históricos que narran la evolución cultural de la región.",
            address = "Plaza San Francisco",
            isPetFriendly = false,
            openingHours = "10:00 - 17:00"
        )
    )

    fun getAll(): List<Place> = places

    fun getByCategory(category: Category): List<Place> =
        places.filter { it.category == category }

    fun getById(id: Int): Place? = places.find { it.id == id }
}


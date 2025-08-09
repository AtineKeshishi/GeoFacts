package com.example.geofacts.presentation.navigation


interface Destination {
    val route: String
}

object HomeScreen : Destination {
    override val route = "home"
}

object DetailsScreen : Destination {
    override val route = "details"
}

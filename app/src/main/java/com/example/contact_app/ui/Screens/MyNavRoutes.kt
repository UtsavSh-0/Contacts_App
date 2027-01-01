package com.example.contact_app.ui.screens

import kotlinx.serialization.Serializable

@Serializable

sealed interface MyNavRoutes {
    @Serializable
    data object Contacts : MyNavRoutes

    @Serializable
    data object ContactCards : MyNavRoutes
}
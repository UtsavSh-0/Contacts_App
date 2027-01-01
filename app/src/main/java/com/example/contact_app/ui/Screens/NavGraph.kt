package com.example.contact_app.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavGraph2(modifier: Modifier =Modifier){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination=MyNavRoutes.Contacts
    ){
        composable<MyNavRoutes.Contacts>{
            Contacts(
                navController = navController,
                onContactClick = { _ ->
                    navController.navigate(MyNavRoutes.ContactCards)
                }
            )
        }
        composable<MyNavRoutes.ContactCards>{
            contactcard(navController)
        }
    }
}
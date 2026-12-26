package com.example.contact_app.ui.Screens

import android.R.attr.fontWeight
import android.R.attr.text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DrawerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(drawerState: DrawerState) {
    val scope= rememberCoroutineScope  ()
    TopAppBar(
        title={
            Text(
                text = "Contact_App",
                fontWeight = FontWeight.Bold,
            )
            },
        navigationIcon = {
            IconButton(onClick = {
                scope.launch{
                    drawerState.open()
                }
            }) {
                Icon(imageVector= Icons.Default.Menu, contentDescription = "Menu")
            }
        },
        actions={
            IconButton(onClick = {}){
                Icon(imageVector = Icons.Default.Search, contentDescription = "Search")
            }
        }
    )
}
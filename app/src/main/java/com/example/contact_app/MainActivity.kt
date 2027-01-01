package com.example.contact_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.contact_app.ui.screens.Contacts
import com.example.contact_app.ui.screens.NavGraph2
import com.example.contact_app.ui.theme.Contact_AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Contact_AppTheme {
               NavGraph2()
            }
        }
    }
}


package com.example.contact_app.ui.Screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DrawerContent(modifier: Modifier = Modifier) {
    Text(
        text="Settings",
        modifier = Modifier.padding(16.dp),
        style=MaterialTheme.typography.headlineSmall
    )
    HorizontalDivider()
    NavigationDrawerItem(
        label={Text("Blocklist")},
        selected = false,
        onClick = {}
    )
    NavigationDrawerItem(
        label={Text("Manage Contacts")},
        selected = false,
        onClick = {}
    )
    NavigationDrawerItem(
        label={Text("Settings")},
        selected = false,
        onClick = {}
    )
}
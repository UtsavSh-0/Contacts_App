package com.example.contact_app.ui.Screens

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun FAB(
    modifier: Modifier = Modifier,
    onAddClick: () -> Unit = {}
) {
    Scaffold(
        modifier = modifier,
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddClick,
                shape = RoundedCornerShape(20.dp),
                containerColor = Color.Green,
                contentColor = Color.White,
                elevation = FloatingActionButtonDefaults.elevation(8.dp),
                icon = {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add"
                    )
                },
                text = {
                    Text(text = "Add")
                }
            )
        }
    ) { _ -> }
}

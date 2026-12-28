package com.example.contact_app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Contacts
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ContactCards(modifier: Modifier = Modifier) {
    Card(modifier = Modifier.fillMaxWidth(),
        shape=RoundedCornerShape(20.dp),
        colors= CardDefaults.cardColors(
            containerColor = Color.LightGray
        ),
        border=BorderStroke(1.dp, Color.DarkGray)
    ) {
        Row(
            modifier=Modifier.fillMaxWidth()
                .padding(16.dp)
        ){
            IconButton(
                onClick = { /*TODO*/ },
                modifier = Modifier.size(24.dp)
            ){
                Icon(
                    imageVector = Icons.Default.Contacts,
                    contentDescription = "Call"
                )
            }
            Spacer(modifier=Modifier.width(15.dp))
            Text(
                text="My Contact",
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                fontSize = 20.sp
            )
        }
    }
}
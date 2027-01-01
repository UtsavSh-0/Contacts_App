package com.example.contact_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.RingVolume
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VideoCall
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun contactcard(navController: NavHostController,
    modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = Color.White)
            .padding(horizontal = 15.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 35.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.Default.ArrowBackIosNew,
                    contentDescription = "Back",
                    modifier = Modifier.size(24.dp),
                )
            }

            // Pushes the right icon group to the far right edge
            Spacer(modifier = Modifier.weight(1f))

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Favorite",
                    modifier = Modifier.size(29.dp),
                )
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit",
                    modifier = Modifier.size(27.dp),
                )
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menu",
                    modifier = Modifier.size(30.dp),
                )
            }
        }

        Column(modifier = Modifier.fillMaxSize()) {
            Text(
                text = "My Contact Name",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                val actionButtonModifier = Modifier
                    .weight(1f)
                    .height(56.dp)
                    .background(
                        color = Color(0xFFF1F3F4),
                        shape = RoundedCornerShape(12.dp),
                    )

                IconButton(
                    onClick = {},
                    modifier = actionButtonModifier,
                ) {
                    Icon(
                        imageVector = Icons.Default.Call,
                        contentDescription = "Call",
                    )
                }
                IconButton(
                    onClick = {},
                    modifier = actionButtonModifier,
                ) {
                    Icon(
                        imageVector = Icons.Default.Message,
                        contentDescription = "Message",
                    )
                }
                IconButton(
                    onClick = {},
                    modifier = actionButtonModifier,
                ) {
                    Icon(
                        imageVector = Icons.Default.VideoCall,
                        contentDescription = "Video Call",
                    )
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            Column(){
                Card(
                        modifier = Modifier.fillMaxWidth(),


                ){
                Row(
                    modifier= Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Icon(
                        imageVector = Icons.Default.Call,
                        contentDescription = null
                    )
                    Spacer(modifier=Modifier.width(25.dp))
                    Text(
                        text="123456789",
                            fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                    )
                    Spacer(modifier=Modifier.width(100.dp))
                    Text(
                        text="Mobile",
                        fontSize = 15.sp,
                    )
                }
            }
                Spacer(modifier=Modifier.height(20.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),


                    ){
                    Row(
                        modifier= Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Icon(
                            imageVector = Icons.Default.RingVolume,
                            contentDescription = null
                        )
                        Spacer(modifier=Modifier.width(25.dp))
                        Text(
                            text="Follow System",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,

                        )
                        Spacer(modifier=Modifier.width(86.dp))
                        Text(
                            text="Ringtone",
                            fontSize = 15.sp,
                        )
                    }
                }
                Spacer(modifier=Modifier.height(20.dp))
                Card(
                    modifier=Modifier.fillMaxWidth(),

                ){
                    Row(modifier=Modifier.fillMaxWidth().padding(16.dp)){
                        Icon(
                            imageVector = Icons.Default.Save,
                            contentDescription = null,
                        )
                        Spacer(modifier=Modifier.width(25.dp))
                        Text(
                            text="Saved in Device",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,

                            )
                        Spacer(modifier=Modifier.width(60.dp))
                        Text(
                            text="Save Location",
                            fontSize = 15.sp,
                        )
                    }
                }
                Spacer(modifier=Modifier.height(20.dp))
                Text(
                    text="Whatsapp"
                )
                Spacer(modifier=Modifier.height(5.dp))

                Card(){
                        Row(modifier=Modifier.fillMaxWidth().padding(16.dp)){
                            Icon(
                                imageVector = Icons.Default.Message,
                                contentDescription = null,
                            )
                            Spacer(modifier=Modifier.width(25.dp))
                            Text(text="Send Message on Whatsapp",fontSize = 18.sp,)
                        }
                }
                Spacer(modifier=Modifier.height(10.dp))
                Card(){
                    Row(modifier=Modifier.fillMaxWidth().padding(16.dp)){
                        Icon(
                            imageVector = Icons.Default.Call,
                            contentDescription = null,
                        )
                        Spacer(modifier=Modifier.width(25.dp))
                        Text(text="Voice Call on Whatsapp",fontSize = 18.sp,)
                    }
                }
                Spacer(modifier=Modifier.height(10.dp))
                Card(){
                    Row(modifier=Modifier.fillMaxWidth().padding(16.dp)){
                        Icon(
                            imageVector = Icons.Default.VideoCall,
                            contentDescription = null,
                        )
                        Spacer(modifier=Modifier.width(25.dp))
                        Text(text="Video Call on Whatsapp",fontSize = 18.sp,)
                    }
                }
            }
        }
    }
}



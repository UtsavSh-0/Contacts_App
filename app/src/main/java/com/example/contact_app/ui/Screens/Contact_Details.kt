package com.example.contact_app.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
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
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VideoCall
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat.startActivity
import androidx.navigation.NavHostController

@Composable
fun contactcard(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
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
                IconButton(onClick = {
                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, "Contact Name: My Contact Name, Phone Number=123456789")
                    }
                    context.startActivity(Intent.createChooser(intent, "Share Contact"))
                }) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "Share",
                        modifier = Modifier.size(29.dp),
                    )
                }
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
                    onClick = {
                        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:123456789"))
                        context.startActivity(intent)
                    },
                    modifier = actionButtonModifier,
                ) {
                    Icon(
                        imageVector = Icons.Default.Call,
                        contentDescription = "Call",
                    )
                }
                IconButton(
                    onClick = {

                            val intent=Intent(Intent.ACTION_SEND)
                            intent.type="text/plain"
                            intent.setPackage("com.google.android.apps.messaging")
                            intent.putExtra(Intent.EXTRA_TEXT,"Message")
                            context.startActivity(intent)


                    },
                    modifier = actionButtonModifier,
                ) {
                    Icon(
                        imageVector = Icons.Default.Message,
                        contentDescription = "Message",
                    )
                }
                IconButton(
                    onClick = {
                        val intent=Intent(Intent.ACTION_VIEW)
                        intent.data=Uri.parse("https://meet.google.com/home")
                        context.startActivity(intent)
                    },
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
                    onClick = {
                        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:123456789"))
                        context.startActivity(intent)
                    },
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
                    onClick = {
                        val intent=Intent(Intent.ACTION_MAIN)
                        intent.setPackage("com.android.settings")
                        context.startActivity(intent)

                    }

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

                Card(
                    onClick = {
                        val intent=Intent(Intent.ACTION_MAIN)
                        intent.setPackage("com.whatsapp")
                        try{
                            context.startActivity(intent)
                        } catch(e:Exception){
                            Toast.makeText(context,"Whatsapp is not installed. Switched to Defaults",Toast.LENGTH_SHORT).show()
                                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:123456789"))
                                context.startActivity(intent)

                        }

                    }
                ){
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
                Card(
                    onClick = {
                        val intent=Intent(Intent.ACTION_MAIN)
                        intent.setPackage("com.whatsapp")
                        try{
                            context.startActivity(intent)
                        } catch(e:Exception){
                            Toast.makeText(context,"Whatsapp is not installed. Switched to Defaults",Toast.LENGTH_SHORT).show()
                            val intent=Intent(Intent.ACTION_SEND)
                            intent.type="text/plain"
                            intent.setPackage("com.google.android.apps.messaging")
                            intent.putExtra(Intent.EXTRA_TEXT,"Download Message or Install Whatsapp")
                            context.startActivity(intent)
                        }

                    }
                ){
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
                Card(
                    onClick = {
                        val intent=Intent(Intent.ACTION_MAIN)
                        intent.setPackage("com.whatsapp")
                        try{
                            context.startActivity(intent)
                        } catch(e:Exception){
                            Toast.makeText(context,"Whatsapp is not installed. Switched to Defaults",Toast.LENGTH_SHORT).show()
                            val intent=Intent(Intent.ACTION_VIEW)
                            intent.data=Uri.parse("https://meet.google.com/home")
                            context.startActivity(intent)
                        }

                    }
                ){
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



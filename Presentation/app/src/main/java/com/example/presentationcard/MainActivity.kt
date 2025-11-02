package com.example.presentationcard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.presentationcard.ui.theme.PresentationCardCodelabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PresentationCardCodelabTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PresentationCard(
                        name = "Raúl Núñez Torres",
                        title = "Student at ULPGC",
                        phone = "+34 123 45 67 89",
                        email = "raul.nunez101@alu.ulpgc.es",
                        socialMedia = "@raulnunez",
                    )
                }
            }
        }
    }
}

@Composable
fun PresentationCard(name: String, title: String, phone: String, email: String, socialMedia: String, modifier: Modifier = Modifier) {
    Column (
        modifier.fillMaxSize().background(Color(0xFF073042)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ){
        Column (
            modifier = modifier.padding(top = 200.dp, bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            val image = painterResource(id = R.drawable.android_logo)
            Image(
                painter = image,
                contentDescription = "Android logo",
                modifier = Modifier.width(150.dp)
            )

            Text(
                text = name,
                fontSize = 32.sp,
                color = Color(0xFFECEFF1),
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(top = 12.dp, bottom = 6.dp)
            )
            Text(
                text = title,
                fontSize = 14.sp,
                color = Color(0xFF55C2A3),
                fontWeight = FontWeight.Normal
            )
        }

        Column (
            modifier = modifier
                .fillMaxWidth()
                .padding(bottom = 40.dp, start = 40.dp, end = 40.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.Start
        )
        {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 8.dp)){
                Icon(Icons.Rounded.Phone, contentDescription = "phone icon")
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = phone, color = Color(0xFFECEFF1))
            }
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 8.dp)){
                Icon(Icons.Rounded.Email, contentDescription = "email icon")
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = email, color = Color(0xFFECEFF1))
            }
            Row(verticalAlignment = Alignment.CenterVertically){
                Icon(Icons.Rounded.Share, contentDescription = "share icon")
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = socialMedia, color = Color(0xFFECEFF1))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PresentationCardCodelabTheme {
        PresentationCard(
            name = "Raúl Núñez Torres",
            title = "Student at ULPGC",
            phone = "+34 123 45 67 89",
            email = "raul.nunez101@alu.ulpgc.es",
            socialMedia = "@raulnunez",
        )
    }
}
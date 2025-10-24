package com.example.lab8

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth

@Composable
fun HomeScreen(navController: NavHostController) {
    val offset = androidx.compose.ui.geometry.Offset(5.0f, 6.0f)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF1C137)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.size(50.dp))

        Text(
            text = "PIZZERIA",
            style = TextStyle(
                fontSize = 38.sp,
                color = Color(0xFFD32C2C),
                fontWeight = FontWeight.Bold,
                letterSpacing = 9.sp,
                shadow = Shadow(
                    color = Color.Black,
                    offset = offset,
                    blurRadius = 0.5f
                )
            )
        )

        Spacer(modifier = Modifier.size(30.dp))

        Text(
            text = "Delivering \nDeliciousness right\nto your door!",
            fontSize = 32.sp,
            letterSpacing = 1.sp,
            lineHeight = 35.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.size(20.dp))

        Image(
            painter = painterResource(id = R.drawable._cham),
            contentDescription = "3doc",
            modifier = Modifier.size(60.dp)
        )

        Spacer(modifier = Modifier.size(30.dp))

        Button(
            onClick = {
                // TODO: Xử lý đặt hàng
            },
            shape = RoundedCornerShape(35.dp),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 15.dp,
                pressedElevation = 6.dp
            ),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFB90020)
            ),
            border = BorderStroke(0.5.dp, Color.Red)
        ) {
            Text(
                text = "START ORDER",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }

        Spacer(modifier = Modifier.size(40.dp))

        Button(
            onClick = {
                val firebaseAuth = FirebaseAuth.getInstance()
                firebaseAuth.signOut()
                navController.navigate(Screen.Signin.route)
            },
            shape = RoundedCornerShape(35.dp),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 15.dp,
                pressedElevation = 6.dp
            ),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFB90020)
            ),
            border = BorderStroke(0.5.dp, Color.Red)
        ) {
            Text(
                text = "Sign Out",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }

        Spacer(modifier = Modifier.size(50.dp))

        Image(
            painter = painterResource(id = R.drawable.man),
            contentDescription = "man",
            modifier = Modifier.height(250.dp),
            contentScale = androidx.compose.ui.layout.ContentScale.Crop
        )
    }
}

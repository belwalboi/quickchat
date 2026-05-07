package com.example.quickchat.presentation.welcomescreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quickchat.R
import androidx.compose.ui.res.colorResource


@Composable
@Preview(showSystemUi = true)
fun Welcomescreen() {

    Box(modifier = Modifier.fillMaxSize().background(color = colorResource(R.color.calm_blue))) {


        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(bottom = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.quickchatlogo1),
                contentDescription = "QuickChat Logo",
                modifier = Modifier.size(300.dp).align(Alignment.CenterHorizontally)
            )


            Button(
                onClick = { },
                modifier = Modifier.padding(top = 16.dp).size(240.dp, 40.dp),
                colors = ButtonDefaults.buttonColors(colorResource(R.color.navy_blue))
            ) {
                Text(
                    text = "Login via Google",
                    fontSize = 18.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_regular))
                )
            }
            Button(
                onClick = { },
                modifier = Modifier.padding(top = 16.dp).size(240.dp, 40.dp),
                colors = ButtonDefaults.buttonColors(colorResource(R.color.navy_blue))
            ) {
                Text(
                    text = "Login via Microsoft",
                    fontSize = 18.sp,
                    fontFamily = FontFamily(Font(R.font.montserrat_regular))
                )
            }
        }
    }
}

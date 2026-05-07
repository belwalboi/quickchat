package com.example.quickchat.presentation.splashscreen

// Deleted the conflicting android.graphics.Color import
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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





@Composable
@Preview(showSystemUi = true)
fun Splashscreen(){
    // Fixed the syntax inside the background modifier
    Box(modifier = Modifier.fillMaxSize().background(color = colorResource(R.color.calm_blue))){
        Image(
            painter = painterResource(id = R.drawable.quickchatlogo1),
            contentDescription = "QuickChat Logo",
            modifier = Modifier.size(300.dp).align(Alignment.Center)
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "a project by Harshit Belwal",
                fontSize = 18.sp,
                fontFamily = FontFamily(Font(R.font.montserrat_regular))
            )
        }
    }
}
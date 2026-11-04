package com.example.thecheezery.view.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.thecheezery.R
import com.example.thecheezery.ui.theme.Dusty_white
import com.example.thecheezery.ui.theme.Pinky
import com.example.thecheezery.ui.theme.Purple_grey
import com.example.thecheezery.ui.theme.helloBunny


@Composable
fun Welcome(modifier: Modifier = Modifier){
    Column(
        modifier = modifier

    ){
        Image(
            painter = painterResource(id = R.drawable.the_cheezery),
            contentDescription = "Gráfica de gasto contra estimado",
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillWidth
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Purple_grey),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(
                text = "Welcome to the cheezery",
                fontFamily = helloBunny,
                fontSize = 24.sp,
                color = Dusty_white

                
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = "home of the most wonderful desserts ever seen (and tasted) by the human being",
                textAlign = TextAlign.Center,
                color = Dusty_white
            )
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Pinky)
            )
            {
                Text(
                    text = "get started!",
                    color = Dusty_white
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun WelcomePreview(){
    Welcome()
}
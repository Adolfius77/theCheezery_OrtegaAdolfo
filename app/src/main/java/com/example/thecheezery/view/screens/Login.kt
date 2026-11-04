package com.example.thecheezery.view.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.thecheezery.R
import com.example.thecheezery.ui.theme.Dusty_white
import com.example.thecheezery.ui.theme.Pinky


@Composable
fun Login(modifier: Modifier = Modifier){

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier,


    ) {
        Image(
            painter = painterResource(id = R.drawable.grupo1),
            contentDescription = "Gráfica de gasto contra estimado",
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillWidth
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(20.dp))
            TextField(
                value = email,
                onValueChange = {email = it},
                placeholder = { Text("Correo electronico") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(focusedContainerColor = Dusty_white,
                    unfocusedTextColor = Dusty_white,
                    disabledContainerColor = Dusty_white)
            )
            Spacer(Modifier.height(10.dp))
            TextField(
                value = password,
                onValueChange = {password = it},
                placeholder = {Text("Contrasena")},
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(focusedContainerColor = Dusty_white,
                    unfocusedTextColor = Dusty_white,
                    disabledContainerColor = Dusty_white)
            )
            Spacer(Modifier.height(18.dp))

            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Pinky),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Sig ing",
                    color = Dusty_white,
                    fontSize = 16.sp
                )
            }

        }
    }
}

@Composable
@Preview(showBackground = true)
fun loginPreview(){
    Login()
}
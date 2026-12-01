package com.example.littlelemon.Composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.littlelemon.R
import com.example.littlelemon.ui.theme.Primary1
import com.example.littlelemon.ui.theme.Secondary3
import com.example.littlelemon.ui.theme.Typography

@Composable
fun Onboarding(modifier: Modifier = Modifier)
{
    val firstName = rememberSaveable() { mutableStateOf("") }
    val lastName = rememberSaveable() { mutableStateOf("") }
    val email = rememberSaveable() { mutableStateOf("") }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Header(modifier = Modifier.padding(16.dp))

            Row(
                modifier = Modifier.background(Primary1).fillMaxWidth()
                    .defaultMinSize(minHeight = 125.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Let's get to know you", color = Secondary3, textAlign = TextAlign.Center,
                    style = Typography.headlineMedium
                )
            }

            Column(
                modifier = Modifier,
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Personal Information",
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.Start).padding(16.dp)
                )

                TextField( modifier = Modifier.padding(16.dp),
                    value = firstName.value, label = { Text("First Name") }, singleLine = true,
                    onValueChange = {
                        firstName.value = it
                    })

                TextField( modifier = Modifier.padding(16.dp),
                    value = lastName.value, label = { Text("Last Name") }, singleLine = true,
                    onValueChange = {
                        lastName.value = it
                })

                TextField( modifier = Modifier.padding(16.dp),
                    value = email.value, placeholder = { Text("Email") }, singleLine = true,
                    onValueChange = {
                        email.value = it
                })
            }
        }
    }
}

@Composable
fun Header(modifier: Modifier = Modifier){
    val logoId = R.drawable.logo

    Image(
        painter = painterResource(logoId),
        contentDescription = "Logo",
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minWidth = 200.dp, minHeight = 40.dp)
    )
}

@Composable
@Preview
fun Onboarding_Preview(){
    Onboarding(modifier = Modifier)
}
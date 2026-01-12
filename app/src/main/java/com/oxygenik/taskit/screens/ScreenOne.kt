package com.oxygenik.taskit.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.oxygenik.taskit.Routing
import com.oxygenik.taskit.ui.theme.TaskitTheme


@Composable
fun ScreenOne(navController: NavController) {

    var userName by remember { mutableStateOf("") }
//    var password by remember { mutableStateOf("") }

//    For the third screen
    var firstName by remember { mutableStateOf("") }
    var age by remember { mutableStateOf(0) }


    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        Text(text = "Screen one")

        OutlinedTextField(
            value = userName,
            onValueChange = { nv -> userName = nv }
        )

        Button(
            onClick = { navController.navigate("${Routing.secondScreen}/${userName}") }
        )
        {
            Text(text = "Go to screen two")
        }

//        Third page navigation
        Text("Second page")

        OutlinedTextField(
            value = firstName,
            onValueChange = { nv -> firstName = nv }
        )

        OutlinedTextField(
            value = age.toString(),
            onValueChange = { nv -> age = nv.toIntOrNull() ?: 0 }
        )

        Button(
            onClick = { navController.navigate("${Routing.thirdScreen}/${firstName}/${age}") }
        )
        {
            Text(text = "Go to Third screen!")
        }


    }

}

@Preview(
    showSystemUi = true
)
@Composable
fun ScreenOnePreview() {
    TaskitTheme() {
        ScreenOne(navController = rememberNavController())
    }
}
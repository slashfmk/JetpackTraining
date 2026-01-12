package com.oxygenik.taskit.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.oxygenik.taskit.Routing
import com.oxygenik.taskit.ui.theme.TaskitTheme


@Composable
fun ScreenThird(navController: NavController, firstName: String, age: Int) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        Text(text = "Screen 2")

        Text(text = "The username is ${firstName}")
        Text(text = "Your age is ${age}")

        Button(onClick = { navController.navigate(Routing.firstScreen) }) {
            Text(text = "Go to screen One")

        }
    }
}

@Preview(
    showSystemUi = true
)
@Composable
fun ScreenThirdPreview() {
    TaskitTheme() {
        ScreenSecond(navController = rememberNavController(), userName = "Yannick")
    }
}
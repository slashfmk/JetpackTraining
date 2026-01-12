package com.oxygenik.taskit.testComposable

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.oxygenik.taskit.ui.theme.TaskitTheme


@Composable
fun DisplayText() {

    var textContent by remember { mutableStateOf("") }

    Text(
        text = "I am the King",
        fontSize = 20.sp,
        color = Color.Green,
        modifier = Modifier
            .clickable(
                onClick = { Log.v("App", "I have been clicked!!") }
            )

    )
}

@Preview
@Composable
fun Preview() {
    TaskitTheme {
        DisplayText()
    }
}
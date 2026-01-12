package com.oxygenik.taskit.testComposable

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun Container(text: String, content: @Composable () -> Unit) {
    Column() {
        Text(text=text)
        content()
    }
}

@Preview
@Composable
fun ContainerPreview() {

    Container(text = "This is a test") {
        Column() {
        Text(text = "Hello world!")
        Text(text = "Hello world!")
        Text(text = "Hello world!")
        }
    }

}
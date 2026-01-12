package com.oxygenik.taskit.testComposable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun StatelessTextField (userInput: String, onChange: (String) -> Unit) {

//    var text by remember { mutableStateOf("") }

    Column() {

    TextField(
        value = userInput,
        onValueChange = onChange ,
        placeholder = { Text(text = "Please type in sth")},
        label = { Text(text = "Enter text", modifier = Modifier)},
        modifier = Modifier.padding(vertical = 20.dp)
    )

    Text(text = "You have typed ${userInput}")

    }
}


@Preview
@Composable
fun PreviewStatelessTextField() {

    var text by remember { mutableStateOf("") }

    StatelessTextField(userInput = text, onChange = {})
}
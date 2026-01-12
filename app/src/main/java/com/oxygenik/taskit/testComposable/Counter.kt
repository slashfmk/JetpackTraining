package com.oxygenik.taskit.testComposable

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.oxygenik.taskit.ui.theme.TaskitTheme

@Composable
fun Counter() {

    var count by remember { mutableStateOf(0) }

    Column {

        Text(text = "Counting ${count}", modifier = Modifier.padding(all = 20.dp))
        Button(onClick = {
            count++
            Log.v("Tagy", "$count")
        }) {
            Text(text = "Increment by one", color = Color.White)
        }

    }
}


@Preview
@Composable
fun CounterPreview(){
    TaskitTheme() {
        Counter()
    }
}
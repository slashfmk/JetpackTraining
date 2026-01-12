package com.oxygenik.taskit.testComposable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.oxygenik.taskit.ui.theme.TaskitTheme

@Composable
fun VerticalScrollUser() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
//                    .fillMaxHeight()
    ) {
        for (i in 1..50) {
            SquareCard(i)
        }

    }
}

@Preview(
    showSystemUi = true,
)
@Composable
fun PreviewVerticalScrollUser() {
    TaskitTheme() {
        VerticalScrollUser()
    }
}
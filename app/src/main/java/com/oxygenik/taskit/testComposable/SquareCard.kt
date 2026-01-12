package com.oxygenik.taskit.testComposable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun SquareCard(number: Int) {
    Box (
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .width(300.dp)
            .height(300.dp)
            .padding(all = 20.dp)
            .background(Color.Blue)
    ) {

        Text(
            text = "${number}",
            modifier = Modifier,
            fontSize = 200.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}

@Preview
@Composable
fun SquareCardPreview() {
    SquareCard(2)
}
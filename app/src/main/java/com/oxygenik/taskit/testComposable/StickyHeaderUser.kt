package com.oxygenik.taskit.testComposable

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.oxygenik.taskit.R
import com.oxygenik.taskit.models.Item
import com.oxygenik.taskit.ui.theme.TaskitTheme


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CustomColumn() {

    val groupedItems = mapOf<String, List<Item>>(

        "Fruits" to listOf(
            Item("Apple", image = R.drawable.ui, weight = 30.2),
            Item("Banana", image = R.drawable.ui, weight = 30.2),
            Item("Mango", image = R.drawable.ui, weight = 30.2),
            Item("Lemon", image = R.drawable.ui, weight = 30.2),
            Item("Pineapple", image = R.drawable.ui, weight = 30.2),
            Item("Grape", image = R.drawable.ui, weight = 30.2),
            Item("Watermelon", image = R.drawable.ui, weight = 30.2),
            Item("Seed", image = R.drawable.ui, weight = 30.2),
        ),
        "Meats" to listOf(
            Item("Leopard", image = R.drawable.leo, weight = 890.2),
            Item("Beef", image = R.drawable.leo, weight = 890.2),
            Item("Pork", image = R.drawable.leo, weight = 890.2),
            Item("Lion", image = R.drawable.leo, weight = 890.2),
            Item("Tiger", image = R.drawable.leo, weight = 890.2),
            Item("Jaguar", image = R.drawable.leo, weight = 890.2),
            Item("Dinosaur", image = R.drawable.leo, weight = 890.2),
        )

    )

    LazyColumn() {
        groupedItems.forEach { (header, items) ->

            stickyHeader {
                Row() {
                    Text(
                        text = header,
                        modifier = Modifier
                            .background(Color.Magenta)
                            .fillMaxWidth()
                            .padding(all = 25.dp)
                    )
                }
            }

            items(items) { item ->
                Column() {
                    Text(
                        text = "${item.title} | ${item.weight}", fontSize = 30.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                    )
                    Image(
                        painter = painterResource(id = item.image),
                        contentDescription = item.title,
                        modifier = Modifier.fillMaxWidth(),
                        contentScale = ContentScale.Fit
                    )

                    Spacer(modifier = Modifier.height(95.dp))
                }
            }
        }
    }

}

@Preview(
    showSystemUi = true
)
@Composable
fun PreviewCustomColumn() {
    TaskitTheme() {
        CustomColumn()
    }
}
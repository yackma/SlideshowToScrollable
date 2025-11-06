package com.example.slideshowtoscrollable

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.slideshowtoscrollable.data.datasource
import com.example.slideshowtoscrollable.model.Food
import com.example.slideshowtoscrollable.ui.theme.SlideshowToScrollableTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SlideshowToScrollableTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FoodList(foodList = datasource().loadFood())
                }
            }
        }
    }
}

@Composable
fun FoodCard(food: Food, modifier: Modifier = Modifier){
    Card(modifier = modifier) {
        Column {
            Image(
                painter = painterResource(food.imageResourceId),
                contentDescription = stringResource(food.stringResourceId),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(194.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = LocalContext.current.getString(food.stringResourceId),
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.headlineSmall
            )
        }

    }
}

@Composable
fun FoodList(foodList: List<Food>, modifier: Modifier = Modifier){
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
    ) {
        items(foodList) { food ->
            FoodCard(
                food = food,
                modifier = Modifier.padding(8.dp)
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
fun FoodPreview(){
    FoodCard(Food(R.string.food1,R.drawable.image1))
}





/*
@Composable
fun SlideshowImage(modifier: Modifier = Modifier) {
    var slideNumber by remember { mutableStateOf("") }
    var result by remember { mutableStateOf(1) }
    val imageResource = when (result) {
        1 -> R.drawable.fall
        2 -> R.drawable.winter
        3 -> R.drawable.spring
        4 -> R.drawable.rain
        else -> R.drawable.summer
    }
    val seasonTitle= when (result){
        1 -> "Fall"
        2 -> "Winter"
        3 -> "Spring"
        4 -> "Rain"
        else -> "Summer"
    }
    Column (
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = seasonTitle,
            fontSize = 65.sp,
            lineHeight = 100.sp,
            color = Color.Black,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
        Image(
            painter = painterResource(imageResource),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {

        Button(
            onClick ={
                result =
                    if(result == 1) 5
                    else result - 1
            },
            modifier = Modifier
                .height(120.dp)
                .padding(25.dp)
        ) {
            Text(
                stringResource(R.string.back),
                fontSize = 20.sp,
            )
        }
        TextField(
            value = slideNumber,
            onValueChange = {slideNumber = it
                val number = it.toIntOrNull()
                if (number != null && number in 1..5) {
                    result = number
                }
            },
            label = { Text(stringResource(R.string.pagenum)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier
                .width(95.dp)
                .padding(horizontal = 1.dp)

        )

        Button(
            onClick= {
                result=
                    if (result == 5) 1
                    else result + 1
            },
            modifier = Modifier
                .height(120.dp)
                .padding(25.dp)
        ) {
            Text(
                stringResource(R.string.next),
                fontSize = 20.sp
            )
        }
    }
}

@Composable
fun EditNumberField(
    keyboardOptions: KeyboardOptions,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier= Modifier
){

    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier= modifier,
        label = { Text(stringResource(R.string.pagenum))},
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

    )
}

@Preview
@Composable
fun SlideShowApp(){
    SlideshowImage(modifier = Modifier.fillMaxSize().wrapContentSize(Alignment.Center))
}
 */

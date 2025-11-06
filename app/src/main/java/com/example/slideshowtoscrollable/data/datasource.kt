package com.example.slideshowtoscrollable.data

import com.example.slideshowtoscrollable.R
import com.example.slideshowtoscrollable.model.Food

class datasource {
    fun loadFood(): List<Food>{
        return listOf(
            Food(R.string.food1, R.drawable.image1),
            Food(R.string.food2, R.drawable.image2),
            Food(R.string.food3, R.drawable.image3),
            Food(R.string.food4, R.drawable.image4),
            Food(R.string.food5, R.drawable.image5),
            Food(R.string.food6, R.drawable.image6),
            Food(R.string.food7, R.drawable.image7),
            Food(R.string.food8, R.drawable.image8),
            Food(R.string.food9, R.drawable.image9),
            Food(R.string.food10, R.drawable.image10)
        )
    }
}

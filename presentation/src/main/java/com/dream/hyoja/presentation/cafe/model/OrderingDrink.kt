package com.dream.hyoja.presentation.cafe.model

import com.dream.hyoja.domain.cafe.DrinkDataInterface
import com.dream.hyoja.domain.cafe.drinkLinePrice

data class OrderingDrink(
    var degree:String, //Hot or Iced
    var freeOption:ArrayList<String>,
    var shot: Int = 0,
    var option:ArrayList<String>,
    var drink:DrinkDataInterface, // 고른 음료의 데이터
    var drinkCount:Int =1,
    var size:Int = 0, // 0이 regular
    var price:Int = drinkLinePrice(drink.price, shot, size, drinkCount)
)

fun OrderingDrink.refreshPrice() {
    price = drinkLinePrice(drink.price, shot, size, drinkCount)
}

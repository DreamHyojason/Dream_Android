package com.dream.hyoja.presentation.fastfoods.model

import com.dream.hyoja.domain.fastfoods.FoodDataInterface
import com.dream.hyoja.domain.fastfoods.setMenuDataInterface
import com.dream.hyoja.presentation.fastfoods.util.FoodAddListner


object FastFoodModel {
    var menuCategory: String = "newMenu" //카테고리 데이터
    lateinit var foodSelected: FoodDataInterface // 고른 음료
    var foodSelectedList= ArrayList<OrderingFood>()//고른 음료 리스트
    var priceToPay:Int = 0

    var setMenuCategory : String = "setDessert"
    lateinit var setMenuFoodSelected : setMenuDataInterface
    var setMenuSelectedList = ArrayList<setMenuDataInterface>()
    var payStepList = ArrayList<PayStep>()

    lateinit var currentActivity: FoodAddListner
}
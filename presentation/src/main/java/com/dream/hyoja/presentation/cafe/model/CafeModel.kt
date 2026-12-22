package com.dream.hyoja.presentation.cafe.model

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.dream.hyoja.domain.cafe.DrinkDataInterface
import com.dream.hyoja.presentation.cafe.util.DrinkAddListner

import com.dream.hyoja.domain.cafe.cafeOrderTotal

object CafeModel{
    var pickOrMarket: Boolean = true // 0은 픽업 1은 매장
    var menuCategory: String = "newMenu" // 카테고리 데이터
    lateinit var drinkSelected:DrinkDataInterface // 고른 음료
    var drinkSelectedList= ArrayList<OrderingDrink>() // 장바구니에 담은 음료 리스트
    var priceToPay:Int = getTotalPrice()
    var optionTemp:ArrayList<String> = ArrayList()

    lateinit var currentActivity: DrinkAddListner
    lateinit var ActivityStatus: AppCompatActivity
    lateinit var FragmentStatus: Fragment

    var payMethod = false
    fun getTotalPrice(): Int = cafeOrderTotal(drinkSelectedList.map { it.price })
}

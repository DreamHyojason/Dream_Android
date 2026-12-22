package com.dream.hyoja.presentation.cafe.util


// 음료주문 선택완료 콜백
interface DrinkAddListner {
    fun drinkAdded()
}

class ApplyOrderList(listener: DrinkAddListner){
    private val listener = listener
    fun drinkAdd(){
        listener.drinkAdded()
    }
}

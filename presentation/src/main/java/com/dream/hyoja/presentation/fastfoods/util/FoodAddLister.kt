package com.dream.hyoja.presentation.fastfoods.util

interface FoodAddListner {
    fun foodAdded()
    fun foodSet()
}

class ApplyFoodOrderList(listener: FoodAddListner){

    private val listener = listener
    fun foodAdded(){
        listener.foodAdded()
    }
    fun foodSet(){
        listener.foodSet()
    }
}
package com.dream.hyoja.presentation.cafe.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.dream.hyoja.presentation.cafe.model.CafeModel
import com.dream.hyoja.domain.cafe.DrinkDataInterface

import com.dream.hyoja.presentation.cafe.model.refreshPrice
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class MenuListViewModel: ViewModel() {
    val Tag:String = "MenuListViewModel"

    private val total = MutableStateFlow(0)
    val orderTotal = total.asStateFlow()

    fun refreshOrderTotal() {
        total.value = CafeModel.getTotalPrice()
    }

    fun changeQuantity(position: Int, delta: Int) {
        val item = CafeModel.drinkSelectedList[position]
        val quantity = item.drinkCount + delta
        if (quantity < 1) return
        item.drinkCount = quantity
        item.refreshPrice()
        refreshOrderTotal()
    }

    fun removeDrink(position: Int) {
        CafeModel.drinkSelectedList.removeAt(position)
        refreshOrderTotal()
    }

    private val category = MutableLiveData<String>()
    private val drinkSelected = MutableLiveData<DrinkDataInterface?>()
    private val orderList = MutableLiveData<String>()
    val categoryLiveData: LiveData<String> get() = category
    val drinkSelectedLiveData: LiveData<DrinkDataInterface?> get() = drinkSelected
    val orderListLiveData: LiveData<String> get() = orderList

    init {
        category.value = "newMenu"
        drinkSelected.value = null
    }

    fun categorySelectChanged(){
        category.value = CafeModel.menuCategory
        Log.d(Tag,"categorySelectChanged = "+category.value)
    }
    fun drinkSelectChanged(){
        drinkSelected.value = CafeModel.drinkSelected
        Log.d(Tag,"drinkSelectChanged = "+drinkSelected.value)
    }

    fun orderListChanged(){
        orderList.value = CafeModel.drinkSelectedList.size.toString()
        Log.d(Tag,"orderListChanged = "+ orderList.value)
    }
}

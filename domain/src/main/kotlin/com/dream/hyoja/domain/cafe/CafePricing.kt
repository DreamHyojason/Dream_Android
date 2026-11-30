package com.dream.hyoja.domain.cafe

private const val SHOT_PRICE = 500
private const val SIZE_UP_PRICE = 500

fun drinkLinePrice(basePrice: Int, shots: Int, sizeUp: Int, quantity: Int): Int =
    (basePrice + shots * SHOT_PRICE + sizeUp * SIZE_UP_PRICE) * quantity

fun cafeOrderTotal(linePrices: Iterable<Int>): Int = linePrices.sum()

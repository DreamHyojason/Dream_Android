package com.dream.hyoja.data.cafe

import java.util.logging.Logger
import com.dream.hyoja.local.cafe.Ade1
import com.dream.hyoja.local.cafe.Ade2
import com.dream.hyoja.local.cafe.Ade3
import com.dream.hyoja.local.cafe.Beverage1
import com.dream.hyoja.local.cafe.Beverage2
import com.dream.hyoja.local.cafe.Beverage3
import com.dream.hyoja.local.cafe.BubbleMilk1
import com.dream.hyoja.local.cafe.Coffee1
import com.dream.hyoja.local.cafe.Coffee2
import com.dream.hyoja.local.cafe.Coffee3
import com.dream.hyoja.local.cafe.Coffee4
import com.dream.hyoja.local.cafe.Coffee5
import com.dream.hyoja.local.cafe.Coffee6
import com.dream.hyoja.local.cafe.Coffee7
import com.dream.hyoja.local.cafe.Coffee8
import com.dream.hyoja.domain.cafe.DrinkDataInterface
import com.dream.hyoja.local.cafe.Flatccino1
import com.dream.hyoja.local.cafe.Flatccino2
import com.dream.hyoja.local.cafe.Flatccino3
import com.dream.hyoja.local.cafe.Flatccino4
import com.dream.hyoja.local.cafe.NewMenu1
import com.dream.hyoja.local.cafe.NewMenu2
import com.dream.hyoja.local.cafe.NewMenu3
import com.dream.hyoja.local.cafe.NewMenu4
import com.dream.hyoja.local.cafe.NewMenu5
import com.dream.hyoja.local.cafe.NewMenu6
import com.dream.hyoja.local.cafe.NewMenu7
import com.dream.hyoja.local.cafe.NewMenu8
import com.dream.hyoja.local.cafe.Ready
import com.dream.hyoja.local.cafe.Shake1
import com.dream.hyoja.local.cafe.Shake2
import com.dream.hyoja.local.cafe.Shake3
import com.dream.hyoja.local.cafe.Shake4
import com.dream.hyoja.local.cafe.Tea1
import com.dream.hyoja.local.cafe.Tea2
import com.dream.hyoja.local.cafe.Tea3
import com.dream.hyoja.local.cafe.Tea4

class DrinkDataFactory{
    companion object {
        // 빈 칸을 채울 때 쓰는 음료
        fun emptyDrink(): DrinkDataInterface = Ready()
    }

    private val logger = Logger.getLogger("DrinkDataFactory")

    // 모든 음료
    private var drinkArrayList: ArrayList<DrinkDataInterface> = ArrayList()
    // 카테고리별 음료
    private var newMenuArrayList: ArrayList<DrinkDataInterface> = ArrayList()
    private var coffeeArrayList: ArrayList<DrinkDataInterface> = ArrayList()
    private var teaArrayList: ArrayList<DrinkDataInterface> = ArrayList()
    private var beverageArrayList: ArrayList<DrinkDataInterface> = ArrayList()
    private var shakeArrayList: ArrayList<DrinkDataInterface> = ArrayList()
    private var flatccinoArrayList: ArrayList<DrinkDataInterface> = ArrayList()
    private var bubbleMilkArrayList: ArrayList<DrinkDataInterface> = ArrayList()
    private var adeArrayList: ArrayList<DrinkDataInterface> = ArrayList()

    init {
        makeDrinkList()
        seperateCategory()
        fillCategory()
    }
    fun getDrinkArrayList(): ArrayList<DrinkDataInterface>{
        return drinkArrayList
    }
    fun getNewMenuArrayList(): ArrayList<DrinkDataInterface>{
        return newMenuArrayList
    }
    fun getCoffeeArrayList(): ArrayList<DrinkDataInterface>{
        return coffeeArrayList
    }
    fun getTeaArrayList(): ArrayList<DrinkDataInterface>{
        return teaArrayList
    }
    fun getShakeArrayList(): ArrayList<DrinkDataInterface>{
        return shakeArrayList
    }
    fun getBeverageArrayList(): ArrayList<DrinkDataInterface>{
        return beverageArrayList
    }
    fun getAdeArrayList(): ArrayList<DrinkDataInterface>{
        return adeArrayList
    }
    fun getFlatccinoArrayList(): ArrayList<DrinkDataInterface>{
        return flatccinoArrayList
    }
    fun getBubbleMilkArrayList(): ArrayList<DrinkDataInterface>{
        return bubbleMilkArrayList
    }

    //카테고리별로 나누기
    private fun seperateCategory(){
        for(i in 0 until drinkArrayList.size){
            var drinkItem: DrinkDataInterface = drinkArrayList[i]
            when(drinkItem.category){
                "NewMenu" -> newMenuArrayList.add(drinkItem)
                "Coffee" -> coffeeArrayList.add(drinkItem)
                "Tea" -> teaArrayList.add(drinkItem)
                "Shake" -> shakeArrayList.add(drinkItem)
                "Ade" -> adeArrayList.add(drinkItem)
                "Flatccino" -> flatccinoArrayList.add(drinkItem)
                "Beverage" -> beverageArrayList.add(drinkItem)
                "BubbleMilk" -> bubbleMilkArrayList.add(drinkItem)
            }
        }

    }

    //데이터가 없는 공간은 그만큼 ready로 채워준다.
    private fun fillCategory(){
        val value = UtilValue()

        logger.fine("fill drink: ${newMenuArrayList.size}//${teaArrayList.size}")

        if(newMenuArrayList.size < value.newMenuListSize){
            while (drinkArrayList.size<value.newMenuListSize){
                drinkArrayList.add(Ready())
            }
        }
        logger.fine("fill drink1111111: ${newMenuArrayList.size}//${drinkArrayList.size}")

        if(coffeeArrayList.size < value.coffeeListSize){
            while (coffeeArrayList.size<value.newMenuListSize){
                coffeeArrayList.add(Ready())
            }
        }
        logger.fine("fill drink2222222: ${coffeeArrayList.size}//${coffeeArrayList.size}")

        if(shakeArrayList.size < value.shakeListSize){
            while (shakeArrayList.size<value.newMenuListSize){
                shakeArrayList.add(Ready())
            }
        }

        logger.fine("fill drink3333333: ${shakeArrayList.size}//${coffeeArrayList.size}")

        if(beverageArrayList.size < value.beverageListSize){
            while (beverageArrayList.size<value.newMenuListSize){
                beverageArrayList.add(Ready())
            }
        }
        logger.fine("fill drink4444444: ${drinkArrayList.size}//${adeArrayList.size}")
        if(bubbleMilkArrayList.size < value.bubbleMilkSize){
            while (bubbleMilkArrayList.size<value.newMenuListSize){
                bubbleMilkArrayList.add(Ready())
            }
        }
        if(adeArrayList.size < value.adeListSize){
            while (adeArrayList.size<value.newMenuListSize){
                adeArrayList.add(Ready())
            }
        }
        logger.fine("fill drink55555: ${drinkArrayList.size}//${adeArrayList.size}")

        if(flatccinoArrayList.size<value.flatccinoListSize){
            while (flatccinoArrayList.size<value.newMenuListSize){
                flatccinoArrayList.add(Ready())
            }
        }
        if(teaArrayList.size<value.teaListSize){
            while (teaArrayList.size<value.newMenuListSize){
                teaArrayList.add(Ready())
            }
        }
    }


    //ArrayList에 음료데이터 모두 넣기
    //음료 추가할때 여기도 봐줘야 함
    private fun makeDrinkList(){
        drinkArrayList.add(NewMenu1())
        drinkArrayList.add(NewMenu2())
        drinkArrayList.add(NewMenu3())
        drinkArrayList.add(NewMenu4())
        drinkArrayList.add(NewMenu5())
        drinkArrayList.add(NewMenu6())
        drinkArrayList.add(NewMenu7())
        drinkArrayList.add(NewMenu8())

        drinkArrayList.add(Coffee1())
        drinkArrayList.add(Coffee2())
        drinkArrayList.add(Coffee3())
        drinkArrayList.add(Coffee4())
        drinkArrayList.add(Coffee5())
        drinkArrayList.add(Coffee6())
        drinkArrayList.add(Coffee7())
        drinkArrayList.add(Coffee8())

        drinkArrayList.add(Flatccino1())
        drinkArrayList.add(Flatccino2())
        drinkArrayList.add(Flatccino3())
        drinkArrayList.add(Flatccino4())

        drinkArrayList.add(Tea1())
        drinkArrayList.add(Tea2())
        drinkArrayList.add(Tea3())
        drinkArrayList.add(Tea4())

        drinkArrayList.add(Shake1())
        drinkArrayList.add(Shake2())
        drinkArrayList.add(Shake3())
        drinkArrayList.add(Shake4())

        drinkArrayList.add(Beverage1())
        drinkArrayList.add(Beverage2())
        drinkArrayList.add(Beverage3())

        drinkArrayList.add(Ade1())
        drinkArrayList.add(Ade2())
        drinkArrayList.add(Ade3())

        drinkArrayList.add(BubbleMilk1())
    }
}

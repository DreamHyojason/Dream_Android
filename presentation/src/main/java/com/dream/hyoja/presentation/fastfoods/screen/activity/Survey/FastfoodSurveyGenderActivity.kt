package com.dream.hyoja.presentation.fastfoods.screen.activity.Survey

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.dream.hyoja.presentation.databinding.ActivityFastFoodSurveyGenderBinding

//import com.dream.hyoja.databinding.ActivitySurveyGenderBinding

class FastfoodSurveyGenderActivity : AppCompatActivity() {

    private val Tag : String = " FastFoodSurveyGenderActivity"

    //Binding 선언
    lateinit var binding : ActivityFastFoodSurveyGenderBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFastFoodSurveyGenderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.surveyGenderFemaleBtn.setOnClickListener {

        }

        binding.surveyGenderMaleBtn.setOnClickListener{

        }

    }
}
package com.example.healthybite.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.healthybite.data.NutritionRepository
import com.example.healthybite.model.FoodItem

/**
 * ViewModel del diario (Activity 3).
 * Maneja la lista de alimentos y el total acumulado para mostrarlos en el RecyclerView.
 */
class DiaryViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = NutritionRepository.getInstance(application)

    private val _foods = MutableLiveData<List<FoodItem>>()
    val foods: LiveData<List<FoodItem>> = _foods

    private val _accumulatedCalories = MutableLiveData<Int>()
    val accumulatedCalories: LiveData<Int> = _accumulatedCalories

    // carga lo que haya en el repository hasta el momento
    fun loadDiary() {
        _foods.value = repository.getFoodHistory()
        _accumulatedCalories.value = repository.getAccumulatedCalories()
    }

    // reinicia el dia: borra la lista y el total, despues recarga
    fun resetDay() {
        repository.resetDay()
        loadDiary()
    }
}

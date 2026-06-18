package com.example.healthybite.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.healthybite.data.NutritionRepository
import com.example.healthybite.model.FoodItem

/**
 * ViewModel de la pantalla de calculo (Activity 2).
 * Aca vive la logica de calculo: si el alimento es procesado se le suma un 10% de calorias.
 */
class CalculationViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = NutritionRepository.getInstance(application)

    // el alimento ya con el total calculado, la activity lo observa para mostrarlo
    private val _food = MutableLiveData<FoodItem>()
    val food: LiveData<FoodItem> = _food

    // recargo del 10% para los alimentos procesados. Lo dejo como constante por si hay que cambiarlo
    private val processedSurcharge = 0.10

    fun calculateTotal(rawFood: FoodItem) {
        var total = rawFood.baseCalories
        if (rawFood.isProcessed) {
            total = (rawFood.baseCalories + rawFood.baseCalories * processedSurcharge).toInt()
        }
        _food.value = rawFood.copy(totalCalories = total)
    }

    // guarda el alimento en el historial (y de paso suma al total del dia)
    fun confirmFood() {
        _food.value?.let { repository.addFood(it) }
    }
}

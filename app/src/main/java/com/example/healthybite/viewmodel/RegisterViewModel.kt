package com.example.healthybite.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.healthybite.data.NutritionRepository
import com.example.healthybite.model.FoodItem

/**
 * ViewModel de la pantalla de registro (Activity 1).
 * Se encarga de las validaciones y de armar el FoodItem que se manda a la siguiente pantalla.
 * Tambien expone el nombre del usuario y el total acumulado que vienen del repository.
 */
class RegisterViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = NutritionRepository.getInstance(application)

    // estos flags avisan a la activity si tiene que mostrar el error en el EditText
    private val _nameError = MutableLiveData<Boolean>()
    val nameError: LiveData<Boolean> = _nameError

    private val _caloriesError = MutableLiveData<Boolean>()
    val caloriesError: LiveData<Boolean> = _caloriesError

    private val _userName = MutableLiveData<String?>()
    val userName: LiveData<String?> = _userName

    private val _accumulatedCalories = MutableLiveData<Int>()
    val accumulatedCalories: LiveData<Int> = _accumulatedCalories

    // lee de las prefs el nombre y el total para mostrar el saludo al abrir la app
    fun loadUserData() {
        _userName.value = repository.getUserName()
        _accumulatedCalories.value = repository.getAccumulatedCalories()
    }

    fun refreshAccumulated() {
        _accumulatedCalories.value = repository.getAccumulatedCalories()
    }

    fun saveUserName(name: String) {
        repository.saveUserName(name)
        _userName.value = name
    }

    /**
     * Valida los datos y si esta todo bien devuelve el alimento, sino devuelve null.
     * Las reglas: el nombre no puede estar vacio y las calorias tienen que ser mayores a 0.
     */
    fun validateAndBuild(name: String, caloriesText: String, category: String, isProcessed: Boolean): FoodItem? {
        val calories = caloriesText.toIntOrNull() ?: 0

        val isNameValid = name.isNotBlank()
        val areCaloriesValid = calories > 0

        _nameError.value = !isNameValid
        _caloriesError.value = !areCaloriesValid

        if (!isNameValid || !areCaloriesValid) return null

        // todavia no calculo el total, eso lo hace la pantalla 2
        return FoodItem(
            name = name.trim(),
            baseCalories = calories,
            category = category,
            isProcessed = isProcessed
        )
    }
}

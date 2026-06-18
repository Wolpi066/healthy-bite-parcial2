package com.example.healthybite.data

import android.content.Context
import com.example.healthybite.model.FoodItem

/**
 * Repository que centraliza los datos de la app.
 * Maneja las SharedPreferences (nombre del usuario y total acumulado del dia)
 * y tambien guarda en memoria la lista de alimentos de la sesion.
 *
 * Lo hago singleton para que las 3 pantallas compartan la misma lista.
 */
class NutritionRepository private constructor(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    // lista de la sesion (se vacia cuando se cierra la app, como pide la consigna)
    private val foodHistory = mutableListOf<FoodItem>()

    // --- nombre del usuario ---

    fun getUserName(): String? = prefs.getString(KEY_USER_NAME, null)

    fun saveUserName(name: String) {
        prefs.edit().putString(KEY_USER_NAME, name).apply()
    }

    // --- total de calorias acumuladas (esto si se persiste) ---

    fun getAccumulatedCalories(): Int = prefs.getInt(KEY_TOTAL_CALORIES, 0)

    // --- lista de alimentos ---

    fun addFood(food: FoodItem) {
        foodHistory.add(food)
        // cada vez que sumo un alimento actualizo el total guardado
        val newTotal = getAccumulatedCalories() + food.totalCalories
        prefs.edit().putInt(KEY_TOTAL_CALORIES, newTotal).apply()
    }

    fun getFoodHistory(): List<FoodItem> = foodHistory.toList()

    // borra todo para arrancar un dia nuevo
    fun resetDay() {
        foodHistory.clear()
        prefs.edit().putInt(KEY_TOTAL_CALORIES, 0).apply()
    }

    companion object {
        private const val PREFS_NAME = "healthybite_prefs"
        private const val KEY_USER_NAME = "user_name"
        private const val KEY_TOTAL_CALORIES = "accumulated_calories"

        @Volatile
        private var instance: NutritionRepository? = null

        fun getInstance(context: Context): NutritionRepository {
            // uso applicationContext para no filtrar una activity en el singleton
            return instance ?: NutritionRepository(context.applicationContext).also { instance = it }
        }
    }
}

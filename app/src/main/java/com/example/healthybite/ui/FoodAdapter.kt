package com.example.healthybite.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.healthybite.databinding.ItemFoodBinding
import com.example.healthybite.model.FoodItem

/**
 * Adapter del RecyclerView del diario.
 * El ViewHolder usa View Binding como pide la consigna.
 */
class FoodAdapter(private var foods: List<FoodItem>) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    // el ViewHolder guarda el binding de la celda (item_food.xml)
    inner class FoodViewHolder(val binding: ItemFoodBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val binding = ItemFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FoodViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val food = foods[position]
        holder.binding.textFoodName.text = food.name
        holder.binding.textFoodCategory.text = food.category
        holder.binding.textFoodCalories.text = "${food.totalCalories} kcal"
        // muestro el cartelito de "Procesado" solo si corresponde
        holder.binding.textProcessed.visibility = if (food.isProcessed) View.VISIBLE else View.GONE
    }

    override fun getItemCount(): Int = foods.size

    // refresca la lista cuando el ViewModel manda datos nuevos
    fun updateFoods(newFoods: List<FoodItem>) {
        foods = newFoods
        notifyDataSetChanged()
    }
}

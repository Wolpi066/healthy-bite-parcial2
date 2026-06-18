package com.example.healthybite

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.IntentCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.healthybite.databinding.ActivityCalculationBinding
import com.example.healthybite.model.FoodItem
import com.example.healthybite.viewmodel.CalculationViewModel

/**
 * Activity 2: Calculo y Confirmacion.
 * Recibe el alimento de la pantalla anterior, muestra el total ya calculado
 * y al confirmar lo guarda en el diario.
 */
class CalculationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculationBinding
    private val viewModel: CalculationViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCalculationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyInsets()

        observeViewModel()

        // recupero el alimento que mando la pantalla 1 (viaja como Parcelable)
        val rawFood = IntentCompat.getParcelableExtra(intent, EXTRA_FOOD, FoodItem::class.java)
        if (rawFood == null) {
            finish()
            return
        }
        viewModel.calculateTotal(rawFood)

        setupButtons()
    }

    private fun observeViewModel() {
        viewModel.food.observe(this) { food ->
            binding.textName.text = food.name
            binding.textCategory.text = food.category
            binding.textTotal.text = getString(R.string.kcal_format, food.totalCalories)

            // si se pasa de 500 kcal pinto el total de rojo, sino verde
            val color = if (food.totalCalories > 500) R.color.alert_red else R.color.green_dark
            binding.textTotal.setTextColor(ContextCompat.getColor(this, color))
        }
    }

    private fun setupButtons() {
        // la flecha del toolbar vuelve a la pantalla anterior
        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.buttonConfirm.setOnClickListener {
            viewModel.confirmFood()
            Toast.makeText(this, R.string.saved_ok, Toast.LENGTH_SHORT).show()
            // despues de guardar voy directo al diario
            startActivity(Intent(this, DiaryActivity::class.java))
            finish()
        }
    }

    private fun applyInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    companion object {
        // clave del extra para pasar el alimento entre activities
        const val EXTRA_FOOD = "extra_food"
    }
}

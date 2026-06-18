package com.example.healthybite

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.healthybite.databinding.ActivityMainBinding
import com.example.healthybite.util.CalorieGoal
import com.example.healthybite.viewmodel.RegisterViewModel

/**
 * Activity 1: Registro.
 * Es la pantalla de inicio. Muestra el saludo con el nombre guardado y deja
 * cargar un alimento nuevo (nombre, calorias, categoria y si es procesado).
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: RegisterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyInsets()

        observeViewModel()
        setupButtons()

        // levanto los datos guardados y si todavia no hay nombre lo pido
        viewModel.loadUserData()
        if (viewModel.userName.value.isNullOrBlank()) {
            askForUserName()
        }
    }

    override fun onResume() {
        super.onResume()
        // al volver de las otras pantallas el total pudo haber cambiado
        viewModel.refreshAccumulated()
    }

    private fun observeViewModel() {
        // saludo con el nombre del usuario
        viewModel.userName.observe(this) { name ->
            binding.textGreeting.text = if (name.isNullOrBlank()) {
                getString(R.string.greeting_default)
            } else {
                getString(R.string.greeting_format, name)
            }
        }

        // actualiza la barra y el cartel con el total del dia
        viewModel.accumulatedCalories.observe(this) { total ->
            CalorieGoal.bindStatus(this, binding.progressCalories, binding.textAmount, binding.textStatus, total)
        }

        // estos dos observers muestran o limpian el error de cada campo
        viewModel.nameError.observe(this) { hasError ->
            binding.inputFoodName.error = if (hasError) getString(R.string.error_name) else null
        }
        viewModel.caloriesError.observe(this) { hasError ->
            binding.inputCalories.error = if (hasError) getString(R.string.error_calories) else null
        }
    }

    private fun setupButtons() {
        binding.buttonCalculate.setOnClickListener {
            val name = binding.editFoodName.text.toString()
            val calories = binding.editCalories.text.toString()
            val category = binding.spinnerCategory.selectedItem.toString()
            val isProcessed = binding.checkProcessed.isChecked

            // si la validacion pasa, el ViewModel devuelve el alimento y vamos a la pantalla 2
            val food = viewModel.validateAndBuild(name, calories, category, isProcessed)
            if (food != null) {
                val intent = Intent(this, CalculationActivity::class.java)
                intent.putExtra(CalculationActivity.EXTRA_FOOD, food)
                startActivity(intent)
            }
        }

        binding.buttonViewDiary.setOnClickListener {
            startActivity(Intent(this, DiaryActivity::class.java))
        }
    }

    // dialogo simple para pedir el nombre la primera vez y guardarlo en las prefs
    private fun askForUserName() {
        val input = EditText(this)
        input.hint = getString(R.string.dialog_name_hint)

        AlertDialog.Builder(this)
            .setTitle(R.string.dialog_name_title)
            .setView(input)
            .setCancelable(false)
            .setPositiveButton(R.string.dialog_name_save) { _, _ ->
                val name = input.text.toString().trim()
                if (name.isNotEmpty()) {
                    viewModel.saveUserName(name)
                }
            }
            .show()
    }

    private fun applyInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}

package com.example.healthybite

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.healthybite.databinding.ActivityDiaryBinding
import com.example.healthybite.ui.FoodAdapter
import com.example.healthybite.util.CalorieGoal
import com.example.healthybite.viewmodel.DiaryViewModel

/**
 * Activity 3: Mi Diario.
 * Lista en un RecyclerView todos los alimentos cargados en la sesion y el total acumulado.
 */
class DiaryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDiaryBinding
    private val viewModel: DiaryViewModel by viewModels()
    private val adapter = FoodAdapter(emptyList())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDiaryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyInsets()

        setupRecycler()
        observeViewModel()

        // la flecha del toolbar vuelve al inicio
        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.buttonReset.setOnClickListener {
            viewModel.resetDay()
        }

        // el boton flotante vuelve a la pantalla de registro para cargar otro alimento
        binding.fabAdd.setOnClickListener { finish() }

        viewModel.loadDiary()
    }

    private fun setupRecycler() {
        binding.recyclerFoods.layoutManager = LinearLayoutManager(this)
        binding.recyclerFoods.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.foods.observe(this) { foods ->
            adapter.updateFoods(foods)
            // muestro el cartel de vacio cuando no hay nada cargado
            binding.textEmpty.visibility = if (foods.isEmpty()) View.VISIBLE else View.GONE
        }

        // actualiza la barra y el cartel con el total del dia
        viewModel.accumulatedCalories.observe(this) { total ->
            CalorieGoal.bindStatus(this, binding.progressCalories, binding.textAmount, binding.textStatus, total)
        }
    }

    private fun applyInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}

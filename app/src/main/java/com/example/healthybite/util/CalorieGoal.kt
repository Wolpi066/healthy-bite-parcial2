package com.example.healthybite.util

import android.content.Context
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.example.healthybite.R
import com.google.android.material.progressindicator.LinearProgressIndicator

/**
 * Objetivo de calorias del dia y el estado segun cuanto llevamos.
 * Lo dejo aca asi lo usan tanto la pantalla de inicio como el diario sin repetir codigo.
 */
object CalorieGoal {

    // objetivo fijo del dia, se puede cambiar facil si lo piden en la defensa
    const val DAILY_GOAL = 2000

    enum class Status { OK, WARNING, OVER }

    fun statusFor(total: Int): Status = when {
        total > DAILY_GOAL -> Status.OVER
        total >= DAILY_GOAL * 0.8 -> Status.WARNING
        else -> Status.OK
    }

    // porcentaje para la barra (lo corto en 100 para que no se pase)
    fun progress(total: Int): Int {
        val percent = total * 100 / DAILY_GOAL
        return if (percent > 100) 100 else percent
    }

    /**
     * Actualiza la barra de progreso, el texto del total y el cartel de estado.
     * El color cambia: verde si vamos bien, naranja si estamos cerca y rojo si nos pasamos.
     */
    fun bindStatus(
        context: Context,
        progressBar: LinearProgressIndicator,
        amountText: TextView,
        statusText: TextView,
        total: Int
    ) {
        val status = statusFor(total)
        val colorRes = when (status) {
            Status.OK -> R.color.green_dark
            Status.WARNING -> R.color.warning_orange
            Status.OVER -> R.color.alert_red
        }
        val color = ContextCompat.getColor(context, colorRes)

        progressBar.progress = progress(total)
        progressBar.setIndicatorColor(color)

        amountText.text = context.getString(R.string.calories_of_goal, total, DAILY_GOAL)

        statusText.setTextColor(color)
        statusText.text = when (status) {
            Status.OK -> context.getString(R.string.status_ok, DAILY_GOAL - total)
            Status.WARNING -> context.getString(R.string.status_warning)
            Status.OVER -> context.getString(R.string.status_over, total - DAILY_GOAL)
        }
    }
}

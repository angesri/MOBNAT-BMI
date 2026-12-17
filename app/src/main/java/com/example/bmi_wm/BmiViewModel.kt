package com.example.bmi_wm
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel

class BmiViewModel: ViewModel() {
    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")

    val bmi: Float
        get() {
            val height = heightInput.toFloatOrNull() ?: 0.0f
            val weight = weightInput.toFloatOrNull() ?: 0.0f

            return if (weight >0 && height > 0)
            {
                weight/(height * height)
            } else
            {
                0.0f
            }
        }
}
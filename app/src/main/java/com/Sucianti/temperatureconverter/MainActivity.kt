package com.Sucianti.temperatureconverter

import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var etCelsius: TextInputEditText
    private lateinit var btnConvert: MaterialButton
    private lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        initViews()


        setupConvertButton()
    }

    private fun initViews() {
        etCelsius = findViewById(R.id.etCelsius)
        btnConvert = findViewById(R.id.btnConvert)
        tvResult = findViewById(R.id.tvResult)
    }

    private fun setupConvertButton() {
        btnConvert.setOnClickListener {
            val celsiusInput = etCelsius.text.toString()


            if (celsiusInput.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please enter a temperature value",
                    Toast.LENGTH_SHORT
                ).show()
                etCelsius.error = "Field cannot be empty"
                return@setOnClickListener
            }

            try {
                val celsius = celsiusInput.toDouble()
                val fahrenheit = convertCelsiusToFahrenheit(celsius)


                displayResult(fahrenheit)


                animateButton()

            } catch (e: NumberFormatException) {
                Toast.makeText(
                    this,
                    "Invalid number format",
                    Toast.LENGTH_SHORT
                ).show()
                etCelsius.error = "Please enter a valid number"
            }
        }
    }

    private fun convertCelsiusToFahrenheit(celsius: Double): Double {
        // Formula: F = (C × 9/5) + 32
        return (celsius * 9.0 / 5.0) + 32.0
    }

    private fun displayResult(fahrenheit: Double) {
        // Format to 2 decimal places
        val formattedResult = String.format("%.2f°F", fahrenheit)
        tvResult.text = formattedResult

        // Add fade-in animation to result
        val fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
        tvResult.startAnimation(fadeIn)
    }

    private fun animateButton() {
        // Scale animation for button
        btnConvert.animate()
            .scaleX(0.95f)
            .scaleY(0.95f)
            .setDuration(100)
            .withEndAction {
                btnConvert.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(100)
                    .start()
            }
            .start()
    }
}
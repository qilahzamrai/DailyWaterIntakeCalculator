
package com.example.dailywaterintakecalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Input : AppCompatActivity() {

    private var userName = ""
    private var userAge = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_input)

        userName = intent.getStringExtra("USER_NAME") ?: ""
        userAge = intent.getIntExtra("USER_AGE", 0)

        val etWeight = findViewById<EditText>(R.id.etWeight)
        val radioGroupActivity = findViewById<RadioGroup>(R.id.radioGroupActivity)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        btnCalculate.setOnClickListener {

            val weightText = etWeight.text.toString().trim()

            if (weightText.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please enter your weight",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val weight = weightText.toDoubleOrNull()

            if (weight == null || weight <= 0) {
                Toast.makeText(
                    this,
                    "Please enter a valid weight",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // Get selected activity level
            val selectedId = radioGroupActivity.checkedRadioButtonId

            if (selectedId == -1) {
                Toast.makeText(
                    this,
                    "Please select your activity level",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val selectedRadioButton =
                findViewById<RadioButton>(selectedId)

            val activityLevel = when (selectedId) {
                R.id.rbLow -> "Low"
                R.id.rbModerate -> "Moderate"
                R.id.rbHigh -> "High"
                else -> selectedRadioButton.text.toString()
            }

            // Calculate daily water intake
            val waterIntake = weight * 35
            val waterLitres = waterIntake / 1000

            // Navigate to Result page
            val intent = Intent(this, Result::class.java)

            intent.putExtra("USER_NAME", userName)
            intent.putExtra("USER_AGE", userAge)
            intent.putExtra("USER_WEIGHT", weight)
            intent.putExtra("ACTIVITY_LEVEL", activityLevel)
            intent.putExtra("WATER_ML", waterIntake)
            intent.putExtra("WATER_LITRES", waterLitres)

            startActivity(intent)
        }

        btnLogout.setOnClickListener {
            logout()
        }
    }

    private fun logout() {
        val intent = Intent(this, SplashActivity::class.java)

        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                Intent.FLAG_ACTIVITY_CLEAR_TASK

        startActivity(intent)
    }
}

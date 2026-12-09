
package com.example.dailywaterintakecalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Result : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val tvName = findViewById<TextView>(R.id.tvName)
        val tvAge = findViewById<TextView>(R.id.tvAge)
        val tvWeight = findViewById<TextView>(R.id.tvWeight)
        val tvActivity = findViewById<TextView>(R.id.tvActivity)
        val tvWaterML = findViewById<TextView>(R.id.tvWaterML)
        val tvWaterLitres = findViewById<TextView>(R.id.tvWaterLitres)
        val tvRecommendation = findViewById<TextView>(R.id.tvRecommendation)

        val btnBack = findViewById<Button>(R.id.btnBack)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        val name = intent.getStringExtra("USER_NAME") ?: ""
        val age = intent.getIntExtra("USER_AGE", 0)
        val weight = intent.getDoubleExtra("USER_WEIGHT", 0.0)
        val activity = intent.getStringExtra("ACTIVITY_LEVEL") ?: ""
        val waterML = intent.getDoubleExtra("WATER_ML", 0.0)
        val waterLitres = intent.getDoubleExtra("WATER_LITRES", 0.0)

        tvName.text = "Name: $name"
        tvAge.text = "Age: $age"
        tvWeight.text = "Weight: ${weight} kg"
        tvActivity.text = "Activity Level: $activity"
        tvWaterML.text = "Daily Water Intake: ${waterML.toInt()} ml"
        tvWaterLitres.text = "Approximately %.2f litres per day".format(waterLitres)

        tvRecommendation.text =
            "Remember to drink water regularly throughout the day."

        btnBack.setOnClickListener {
            finish()
        }

        btnLogout.setOnClickListener {
            val logoutIntent = Intent(this, SplashActivity::class.java)
            logoutIntent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(logoutIntent)
        }
    }
}

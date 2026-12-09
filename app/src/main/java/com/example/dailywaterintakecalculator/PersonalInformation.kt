
package com.example.dailywaterintakecalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.jvm.java

class PersonalInfo : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_personal_info)

        val etName = findViewById<EditText>(R.id.etName)
        val etAge = findViewById<EditText>(R.id.etAge)
        val btnStart = findViewById<Button>(R.id.btnStart)

        btnStart.setOnClickListener {

            val name = etName.text.toString().trim()
            val ageText = etAge.text.toString().trim()

            if (name.isEmpty() || ageText.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please fill in all fields",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val age = ageText.toIntOrNull()

            if (age == null || age <= 0) {
                Toast.makeText(
                    this,
                    "Please enter a valid age",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val intent = Intent(this, Input::class.java)
            intent.putExtra("USER_NAME", name)
            intent.putExtra("USER_AGE", age)
            startActivity(intent)
        }
    }
}

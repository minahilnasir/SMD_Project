package com.example.doit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        val btnRegister = findViewById<Button>(R.id.btn_register)
        val rgRole = findViewById<RadioGroup>(R.id.rg_signup_role)

        btnRegister.setOnClickListener {
            val selectedId = rgRole.checkedRadioButtonId

            // Safety check: Ensure a role is selected
            if (selectedId == -1) {
                Toast.makeText(this, "Please select a role to proceed", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            when (selectedId) {
                R.id.rb_signup_availer -> {
                    // Availers go straight to services or a simple profile setup
                    val intent = Intent(this, ServicesActivity::class.java)
                    startActivity(intent)
                    finish()
                }
                R.id.rb_signup_provider -> {
                    // Providers MUST fill the detailed form (Name, Address, Service Type, etc.)
                    val intent = Intent(this, SignUpProviderActivity::class.java)
                    startActivity(intent)
                    // We don't finish() here yet so they can go back if they picked the wrong role
                }
            }
        }
    }
}
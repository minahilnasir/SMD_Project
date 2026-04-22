package com.example.doit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnLogin = findViewById<Button>(R.id.btn_login)
        val rgRole = findViewById<RadioGroup>(R.id.rg_role)
        val tvGoToSignup = findViewById<TextView>(R.id.tv_go_to_signup)

        // 1. Handle Login Navigation
        btnLogin.setOnClickListener {
            val selectedId = rgRole.checkedRadioButtonId

            if (selectedId == -1) {
                Toast.makeText(this, "Please select a role", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Logic: Corrected Navigation
            when (selectedId) {
                R.id.rb_availer -> {
                    // FIXED: Changed ServicesActivity to MainActivity
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                }
                R.id.rb_provider -> {
                    startActivity(Intent(this, ProviderMainActivity::class.java))
                    finish()
                }
            }
        }

        // 2. Handle Moving to Sign Up Page (Kept Unchanged)
        tvGoToSignup.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }
    }
}
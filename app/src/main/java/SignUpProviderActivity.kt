package com.example.doit

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class SignUpProviderActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup_provider)

        // 1. Initialize Views once
        val etName = findViewById<EditText>(R.id.et_provider_name)
        val etPhone = findViewById<EditText>(R.id.et_provider_phone)
        val spinner = findViewById<Spinner>(R.id.spinner_services)
        val btnSignUp = findViewById<Button>(R.id.btn_provider_signup)
        val tvBackToLogin = findViewById<TextView>(R.id.tv_back_to_login) // Standard for signups

        // 2. Setup Spinner for Service Selection
        val serviceTypes = arrayOf("Electrician", "Plumber", "AC Technician", "Carpenter", "Painter", "Cleaner")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, serviceTypes)
        spinner.adapter = adapter

        // 3. Signup Button Logic
        btnSignUp.setOnClickListener {
            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val selectedService = spinner.selectedItem.toString()

            // Validation
            if (name.isEmpty()) {
                etName.error = "Name is required"
                return@setOnClickListener
            }

            if (phone.length < 10) {
                etPhone.error = "Enter a valid phone number"
                return@setOnClickListener
            }

            // If valid
            Toast.makeText(this, "Welcome, $name! Registered as $selectedService", Toast.LENGTH_LONG).show()

            // Navigate to Provider Main
            val intent = Intent(this, ProviderMainActivity::class.java)
            startActivity(intent)
            finish()
        }

        // 4. Back to Login link
        tvBackToLogin?.setOnClickListener {
            finish() // Simply goes back to the previous screen (Login)
        }
    }
}
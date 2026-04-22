package com.example.doit

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private var isEditing = false // State tracker

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val btnBack = findViewById<ImageView>(R.id.btn_back)
        val btnUpdate = findViewById<Button>(R.id.btn_update)
        val etName = findViewById<EditText>(R.id.profile_name)
        val etEmail = findViewById<EditText>(R.id.profile_email)
        val etPhone = findViewById<EditText>(R.id.profile_phone)

        btnBack.setOnClickListener { finish() }

        btnUpdate.setOnClickListener {
            if (!isEditing) {
                // 1. Enter Edit Mode
                isEditing = true
                btnUpdate.text = "Save Profile"

                // Enable inputs
                enableFields(etName, etEmail, etPhone)
                etName.requestFocus() // Set focus to first field

                Toast.makeText(this, "You can now edit your details", Toast.LENGTH_SHORT).show()
            } else {
                // 2. Save Mode
                isEditing = false
                btnUpdate.text = "Update"

                // Disable inputs
                disableFields(etName, etEmail, etPhone)

                // Here you would normally save the strings to your database
                val newName = etName.text.toString()
                Toast.makeText(this, "Profile Saved: $newName", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun enableFields(vararg fields: EditText) {
        for (field in fields) {
            field.isFocusableInTouchMode = true
            field.isFocusable = true
            field.isClickable = true
            field.alpha = 1.0f // Make it look active
        }
    }

    private fun disableFields(vararg fields: EditText) {
        for (field in fields) {
            field.isFocusable = false
            field.isFocusableInTouchMode = false
            field.isClickable = false
            field.alpha = 0.7f // Make it look "read-only"
        }
    }
}
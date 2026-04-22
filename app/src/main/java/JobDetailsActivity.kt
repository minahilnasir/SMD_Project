package com.example.doit

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class JobDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_job_details)

        val btnBack = findViewById<ImageView>(R.id.btn_back_details)
        val btnAccept = findViewById<Button>(R.id.btn_accept_job)

        btnBack?.setOnClickListener {
            finish()
        }

        btnAccept?.setOnClickListener {
            // Logic to update job status in your database would go here
            Toast.makeText(this, "Job Accepted! Customer has been notified.", Toast.LENGTH_LONG).show()

            // Optionally close the page after accepting
            finish()
        }
    }
}
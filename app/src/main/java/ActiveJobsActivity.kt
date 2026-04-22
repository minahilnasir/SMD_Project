package com.example.doit

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class ActiveJobsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_active_jobs)

        // 1. Back Button Logic
        val btnBack = findViewById<ImageView>(R.id.btn_back_jobs)
        btnBack?.setOnClickListener {
            finish()
        }

        // 2. View Details Button Logic
        // This assumes your button in activity_active_jobs.xml has the ID: btn_view_details
        val btnViewDetails = findViewById<Button>(R.id.btn_view_details)

        btnViewDetails?.setOnClickListener {
            // This opens the new JobDetailsActivity we created
            val intent = Intent(this, JobDetailsActivity::class.java)
            startActivity(intent)
        }
    }
}
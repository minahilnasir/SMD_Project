package com.example.doit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.switchmaterial.SwitchMaterial

class ProviderMainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_provider)

        // 1. Status Switch
        val statusSwitch = findViewById<SwitchMaterial>(R.id.switch_online_status)
        statusSwitch?.setOnCheckedChangeListener { _, isChecked ->
            statusSwitch.text = if (isChecked) "Online" else "Offline"
            val message = if (isChecked) "You are now visible for jobs" else "You are now hidden"
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }

        // 2. Navigation Logic
        // We added a button inside the card for a more "Actionable" feel
        val btnJobs = findViewById<Button>(R.id.btn_view_active_jobs)
        val layoutJobs = findViewById<LinearLayout>(R.id.layout_active_jobs)

        val openJobsList = {
            val intent = Intent(this, ActiveJobsActivity::class.java)
            startActivity(intent)
        }

        btnJobs?.setOnClickListener { openJobsList() }
        layoutJobs?.setOnClickListener { openJobsList() }
    }
}
package com.example.doit

import android.content.Intent // Added for navigation
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ServicesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_services)

        val rootView = findViewById<View>(R.id.services_main_layout)
        ViewCompat.setOnApplyWindowInsetsListener(rootView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<ImageView>(R.id.btn_back).setOnClickListener { finish() }

        // Setup the 8 Services
        setCard(R.id.serv_plumber, "Plumber")
        setCard(R.id.serv_ac, "AC Repair")
        setCard(R.id.serv_cleaning, "Cleaning")
        setCard(R.id.serv_electrician, "Electrician")
        setCard(R.id.serv_painting, "Painting")
        setCard(R.id.serv_laundry, "Laundry")
        setCard(R.id.serv_mechanic, "Mechanic")
        setCard(R.id.serv_gardening, "Gardening")
    }

    private fun setCard(id: Int, title: String) {
        val root = findViewById<View>(id)
        root.findViewById<TextView>(R.id.service_name).text = title

        // Navigation Logic: Opens the list page when clicked
        root.setOnClickListener {
            val intent = Intent(this, ServiceProvidersActivity::class.java)
            intent.putExtra("SERVICE_NAME", title) // Passes the title (e.g., "Plumber") to the next page
            startActivity(intent)
        }
    }
}
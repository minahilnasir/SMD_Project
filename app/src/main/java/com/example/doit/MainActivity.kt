package com.example.doit

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 1. Set Padding for System Bars
        val rootView = findViewById<View>(R.id.main)
        rootView?.let { view ->
            ViewCompat.setOnApplyWindowInsetsListener(view) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom)
                insets
            }
        }

        // 2. Initialize Views
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        val tvSeeAll = findViewById<TextView>(R.id.tv_see_all)

        // Service Cards
        val cardPlumber = findViewById<View>(R.id.card_plumber)
        val cardElectrician = findViewById<View>(R.id.card_electrician)
        val cardCarpenter = findViewById<View>(R.id.card_carpenter)
        val cardPainting = findViewById<View>(R.id.card_painting)
        val cardCleaning = findViewById<View>(R.id.card_cleaning)

        // 3. Click Listener for "See All"
        tvSeeAll?.setOnClickListener {
            val intent = Intent(this, OffersActivity::class.java)
            startActivity(intent)
        }

        // 4. Click Listeners for Service Cards
        val services = mapOf(
            cardPlumber to "Plumber",
            cardElectrician to "Electrician",
            cardCarpenter to "Carpenter",
            cardPainting to "Painting",
            cardCleaning to "Cleaning"
        )

        services.forEach { (view, category) ->
            view?.setOnClickListener {
                val intent = Intent(this, ServicesActivity::class.java)
                intent.putExtra("CATEGORY", category)
                startActivity(intent)
            }
        }

        // 5. Bottom Navigation Logic
        bottomNav?.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_services -> {
                    startActivity(Intent(this, ServicesActivity::class.java))
                    true
                }
                R.id.nav_notifications -> {
                    startActivity(Intent(this, NotificationsActivity::class.java))
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}
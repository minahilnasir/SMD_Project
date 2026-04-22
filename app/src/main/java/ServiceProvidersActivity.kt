package com.example.doit

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ServiceProvidersActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service_providers)

        // Get the service name clicked (e.g., "Plumber")
        val serviceName = intent.getStringExtra("SERVICE_NAME") ?: "Service"

        findViewById<TextView>(R.id.tv_category_title).text = serviceName
        findViewById<ImageView>(R.id.btn_back).setOnClickListener { finish() }

        val rvProviders = findViewById<RecyclerView>(R.id.rv_providers)
        val tvEmptyMessage = findViewById<TextView>(R.id.tv_empty_message)

        // --- MANUALLY ADDED DATA (Now with 6 records and phone numbers) ---
        val providerList = listOf(
            Provider("Esther Howard", "4.8", "5k", serviceName, "$60/hr", R.drawable.sample_profile, "03001112223"),
            Provider("Arlene McCoy", "4.5", "5k", serviceName, "$40/hr", R.drawable.sample_profile, "03114445556"),
            Provider("Guy Hawkins", "4.9", "3k", serviceName, "$55/hr", R.drawable.sample_profile, "03227778889"),
            Provider("Robert Fox", "4.7", "2k", serviceName, "$50/hr", R.drawable.sample_profile, "03330001112"),
            Provider("Jacob Jones", "4.6", "1k", serviceName, "$45/hr", R.drawable.sample_profile, "03442223334"),
            Provider("Jane Cooper", "5.0", "8k", serviceName, "$70/hr", R.drawable.sample_profile, "03556667778")
        )

        // Logic to show list OR empty message
        if (providerList.isEmpty()) {
            rvProviders.visibility = View.GONE
            tvEmptyMessage.visibility = View.VISIBLE
        } else {
            rvProviders.visibility = View.VISIBLE
            tvEmptyMessage.visibility = View.GONE

            rvProviders.layoutManager = LinearLayoutManager(this)
            rvProviders.adapter = ProviderAdapter(providerList)
        }
    }
}
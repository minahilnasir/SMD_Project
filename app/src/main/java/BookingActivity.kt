package com.example.doit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BookingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        // 1. Setup Back Button
        findViewById<ImageView>(R.id.btn_booking_back).setOnClickListener { finish() }

        // 2. Get Data from Intent (Passed from ProviderAdapter)
        val name = intent.getStringExtra("PROVIDER_NAME") ?: "Name"
        val service = intent.getStringExtra("PROVIDER_SERVICE") ?: "Service"
        val price = intent.getStringExtra("PROVIDER_PRICE") ?: "N/A"
        val phone = intent.getStringExtra("PROVIDER_PHONE") ?: ""
        val rating = intent.getStringExtra("PROVIDER_RATING") ?: "4.5"
        val image = intent.getIntExtra("PROVIDER_IMAGE", R.drawable.sample_profile)

        // 3. Set Data to Views
        findViewById<TextView>(R.id.tv_book_name).text = name
        findViewById<TextView>(R.id.tv_book_service).text = service
        findViewById<TextView>(R.id.tv_book_rate).text = price
        findViewById<TextView>(R.id.tv_book_rating).text = "⭐ $rating"
        findViewById<ImageView>(R.id.iv_book_profile).setImageResource(image)

        // Static placeholders for demonstration (In a real app, these come from the Intent)
        findViewById<TextView>(R.id.tv_book_address).text = "Sector I-10, Islamabad"
        findViewById<TextView>(R.id.tv_book_timings).text = "09:00 AM - 08:00 PM"

        // 4. Message Button Logic - Opens Internal Chat
        findViewById<Button>(R.id.btn_message_provider).setOnClickListener {
            val intent = Intent(this, ChatActivity::class.java).apply {
                putExtra("P_NAME", name)
                putExtra("P_SERVICE", service)
                putExtra("P_IMAGE", image)
            }
            startActivity(intent)
        }

        // 5. Confirm Booking Logic - GOES TO PAYMENT & FEEDBACK
        findViewById<Button>(R.id.btn_confirm_booking).setOnClickListener {
            val intent = Intent(this, PaymentActivity::class.java).apply {
                // Pass data to PaymentActivity for the receipt and rating
                putExtra("P_NAME", name)
                putExtra("P_PRICE", price)
            }
            startActivity(intent)
        }
    }
}
package com.example.doit

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class PaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        // 1. Retrieve Data from the Booking screen
        // We use default values in case the intent extras are missing
        val providerName = intent.getStringExtra("P_NAME") ?: "Provider"
        val servicePrice = intent.getStringExtra("P_PRICE") ?: "RS. 0"

        // 2. Initialize UI Components
        val tvProvider = findViewById<TextView>(R.id.tv_payment_provider)
        val tvAmount = findViewById<TextView>(R.id.tv_payment_amount)
        val rgPayment = findViewById<RadioGroup>(R.id.rg_payment_options)
        val ratingBar = findViewById<RatingBar>(R.id.rating_bar)
        val btnSubmit = findViewById<MaterialButton>(R.id.btn_submit_payment)

        // 3. Set Display Values to UI
        tvProvider.text = "Service by: $providerName"
        tvAmount.text = servicePrice

        // 4. Handle Final Confirmation
        btnSubmit.setOnClickListener {
            // Get the ID of the selected RadioButton
            val selectedId = rgPayment.checkedRadioButtonId

            // Validation: Ensure a payment method is selected
            if (selectedId == -1) {
                // If no ID is found, show warning
                Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // If an ID exists, find the button and get its text
            val selectedButton = findViewById<RadioButton>(selectedId)
            val paymentMethod = selectedButton.text.toString()
            val userRating = ratingBar.rating

            // 5. Success Feedback
            // Since BookingDoneActivity is deleted, we notify the user here
            Toast.makeText(
                this,
                "Success! Booked with $providerName via $paymentMethod ($userRating stars)",
                Toast.LENGTH_LONG
            ).show()

            // 6. Navigate back to Home (MainActivity)
            val intentHome = Intent(this, MainActivity::class.java)

            // FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK
            // This prevents the user from clicking "Back" and seeing the payment screen again
            intentHome.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intentHome)

            // Close this activity
            finish()
        }
    }
}
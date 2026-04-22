package com.example.doit

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ChatActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        // 1. Get Data from BookingActivity
        val providerName = intent.getStringExtra("P_NAME") ?: "Provider"
        val providerService = intent.getStringExtra("P_SERVICE") ?: "Service"

        // 2. Initialize Views
        val tvChatName = findViewById<TextView>(R.id.tv_chat_name)
        val btnBack = findViewById<ImageView>(R.id.btn_chat_back)
        val etMessage = findViewById<EditText>(R.id.et_chat_message)
        val btnSend = findViewById<ImageButton>(R.id.btn_send_message)

        // 3. Set Header Info
        tvChatName.text = providerName

        // 4. Back Button Logic
        btnBack.setOnClickListener {
            finish()
        }

        // 5. Send Message Logic
        btnSend.setOnClickListener {
            val messageText = etMessage.text.toString().trim()

            if (messageText.isNotEmpty()) {
                // For now, we show a toast. Later, we can add a RecyclerView to show bubbles.
                Toast.makeText(this, "Message sent to $providerName", Toast.LENGTH_SHORT).show()
                etMessage.text.clear()
            } else {
                Toast.makeText(this, "Please enter a message", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
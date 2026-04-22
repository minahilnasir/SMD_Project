package com.example.doit

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProviderAdapter(private val list: List<Provider>) : RecyclerView.Adapter<ProviderAdapter.ViewHolder>() {

    // ViewHolder holds all views defined in item_provider_card.xml
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tv_provider_name)
        val serviceType: TextView = view.findViewById(R.id.tv_provider_type)
        val price: TextView = view.findViewById(R.id.tv_provider_price)
        val rating: TextView = view.findViewById(R.id.tv_provider_rating)
        val phone: TextView = view.findViewById(R.id.tv_provider_phone)
        val image: ImageView = view.findViewById(R.id.iv_provider_img)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_provider_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val provider = list[position]

        // Binding basic data to the list card
        holder.name.text = provider.name
        holder.price.text = provider.price
        holder.serviceType.text = provider.serviceType
        holder.rating.text = "⭐ ${provider.rating} (${provider.reviews})"
        holder.phone.text = provider.phoneNumber
        holder.image.setImageResource(provider.imageRes)

        // Navigation to the Professional Booking Page
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context

            // Intent to carry data from this card to BookingActivity
            val intent = Intent(context, BookingActivity::class.java).apply {
                putExtra("PROVIDER_NAME", provider.name)
                putExtra("PROVIDER_SERVICE", provider.serviceType)
                putExtra("PROVIDER_PRICE", provider.price)
                putExtra("PROVIDER_PHONE", provider.phoneNumber)
                putExtra("PROVIDER_RATING", provider.rating)
                putExtra("PROVIDER_REVIEWS", provider.reviews)
                putExtra("PROVIDER_IMAGE", provider.imageRes)
                // Note: If your Provider model has 'address' or 'timing', add them here too!
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = list.size
}
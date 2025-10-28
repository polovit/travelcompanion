package com.example.travelcompanion.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.travelcompanion.R
import com.example.travelcompanion.model.Trip

class TripAdapter(
    private var trips: MutableList<Trip>,
    private val onTripClick: (Trip) -> Unit,
    private val onTripDelete: (Trip) -> Unit
) : RecyclerView.Adapter<TripAdapter.TripViewHolder>() {

    inner class TripViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val destinationText: TextView = view.findViewById(R.id.textDestination)
        val typeText: TextView = view.findViewById(R.id.textType)
        val deleteButton: ImageView = view.findViewById(R.id.deleteButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TripViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_trip, parent, false)
        return TripViewHolder(view)
    }

    override fun onBindViewHolder(holder: TripViewHolder, position: Int) {
        val trip = trips[position]
        holder.destinationText.text = trip.destination
        holder.typeText.text = trip.type

        holder.itemView.setOnClickListener {
            onTripClick(trip)
        }

        holder.deleteButton.setOnClickListener {
            onTripDelete(trip)
        }
    }

    override fun getItemCount(): Int = trips.size

    fun updateList(newTrips: List<Trip>) {
        trips.clear()
        trips.addAll(newTrips)
        notifyDataSetChanged()
    }
}


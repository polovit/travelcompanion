package com.example.travelcompanion.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.travelcompanion.R
import com.example.travelcompanion.model.Trip
import com.google.android.material.floatingactionbutton.FloatingActionButton

class TripsFragment : Fragment() {

    private val tripsViewModel: TripsViewModel by viewModels()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TripAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_trips, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewTrips)

        adapter = TripAdapter(
            mutableListOf(),
            onTripClick = { trip ->
                val fragment = TripDetailsFragment().apply {
                    arguments = Bundle().apply { putInt("tripId", trip.id) }
                }
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit()
            },
            onTripDelete = { trip ->
                tripsViewModel.deleteTrip(trip)
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        val fab = view.findViewById<FloatingActionButton>(R.id.addTripButton)
        fab.setOnClickListener {
            showAddTripDialog()
        }

        tripsViewModel.allTrips.observe(viewLifecycleOwner) { trips ->
            adapter.updateList(trips)
        }

        return view
    }


    private fun showAddTripDialog() {
        val options = arrayOf("Local Trip", "Day Trip", "Multiday Trip")

        AlertDialog.Builder(requireContext())
            .setTitle("Choose Trip Type")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> showLocalTripDialog()
                    1 -> showDayTripDialog()
                    2 -> showMultidayTripDialog()
                }
            }
            .show()
    }
    private fun openTripDetails(trip: Trip) {
        val fragment = TripDetailsFragment().apply {
            arguments = Bundle().apply {
                putInt("tripId", trip.id)
                putString("tripName", trip.destination)
                putString("startDate", trip.startDate)
                putString("endDate", trip.endDate)
            }
        }

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }


    private fun showLocalTripDialog() {
        val layout = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 20, 50, 0)
        }

        val destination = EditText(requireContext()).apply { hint = "Destination" }
        val startDate = EditText(requireContext()).apply { hint = "Start Date (dd/mm/yyyy)" }
        val endDate = EditText(requireContext()).apply { hint = "End Date (dd/mm/yyyy)" }

        layout.addView(destination)
        layout.addView(startDate)
        layout.addView(endDate)

        AlertDialog.Builder(requireContext())
            .setTitle("Create Local Trip")
            .setView(layout)
            .setPositiveButton("Add") { _, _ ->
                val trip = Trip(
                    destination = destination.text.toString(),
                    type = "Local Trip"
                    // se vuoi, aggiungi anche date qui
                )
                tripsViewModel.insertTrip(trip)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }


    private fun showDayTripDialog() {
        val layout = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 20, 50, 0)
        }

        val from = EditText(requireContext()).apply { hint = "From" }
        val to = EditText(requireContext()).apply { hint = "To" }

        layout.addView(from)
        layout.addView(to)

        AlertDialog.Builder(requireContext())
            .setTitle("Day Trip")
            .setView(layout)
            .setPositiveButton("Add") { _, _ ->
                val tripDesc = "${from.text} → ${to.text}"
                tripsViewModel.insertTrip(Trip(destination = tripDesc, type = "Day Trip"))
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showMultidayTripDialog() {
        val input = EditText(requireContext()).apply { hint = "Enter stops separated by commas" }

        AlertDialog.Builder(requireContext())
            .setTitle("Multiday Trip")
            .setView(input)
            .setPositiveButton("Add") { _, _ ->
                val stops = input.text.toString()
                tripsViewModel.insertTrip(Trip(destination = stops, type = "Multiday Trip"))
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showDeleteConfirmationDialog(trip: Trip) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Trip")
            .setMessage("Are you sure you want to delete this trip?")
            .setPositiveButton("Delete") { _, _ ->
                tripsViewModel.deleteTrip(trip)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}

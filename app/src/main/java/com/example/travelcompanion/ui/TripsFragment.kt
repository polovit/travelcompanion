package com.example.travelcompanion.ui

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.travelcompanion.R
import com.example.travelcompanion.databinding.DialogAddTripBinding // <-- IMPORTA il binding del DIALOG
import com.example.travelcompanion.databinding.FragmentTripsBinding // <-- IMPORTA il binding del FRAGMENT
import com.example.travelcompanion.model.Trip
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class TripsFragment : Fragment() {

    // USARE L'ALTRO VIEWMODEL SE NECESSARIO, MA TRIPSVIEWMODEL HA GIÀ TUTTO
    private val tripsViewModel: TripsViewModel by viewModels()
    private lateinit var adapter: TripAdapter // Definizione dell'adapter

    // --- VIEW BINDING per FragmentTrips ---
    private var _binding: FragmentTripsBinding? = null
    private val binding get() = _binding!!
    // --- FINE VIEW BINDING ---


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // --- VIEW BINDING ---
        _binding = FragmentTripsBinding.inflate(inflater, container, false)
        val view = binding.root
        // --- FINE VIEW BINDING ---

        // --- Configurazione Adapter ---
        // Assicurati che TripAdapter accetti 'onTripClick' e 'onTripDelete' nel costruttore
        adapter = TripAdapter(
            onTripClick = { trip: Trip -> // Specifica il tipo : Trip
                val action = TripsFragmentDirections.actionNavTripsToTripDetailsFragment(trip.id)
                findNavController().navigate(action)
            },
            onTripDelete = { trip: Trip -> // Specifica il tipo : Trip
                showDeleteConfirmationDialog(trip)
            }
        )
        // --- Fine Configurazione Adapter ---

        binding.recyclerViewTrips.layoutManager = LinearLayoutManager(context) // Usa binding
        binding.recyclerViewTrips.adapter = adapter // Usa binding

        tripsViewModel.allTrips.observe(viewLifecycleOwner) { trips ->
            trips?.let {
                adapter.updateList(it) // Chiama il metodo corretto dell'adapter
                Log.d("TripsFragment", "Trips updated: ${it.size}")
            }
        }

        // --- ACCEDI AL FAB TRAMITE BINDING ---
        binding.addTripFab.setOnClickListener { // Usa l'ID corretto dal tuo XML (es. addTripFab)
            showAddTripDialog()
        }
        // --- FINE ACCESSO FAB ---

        return view // Restituisci la root del binding
    }

    // --- VIEW BINDING ---
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null // Pulisci il riferimento al binding
    }
    // --- FINE VIEW BINDING ---

    // --- Dialog per aggiungere viaggio ---
    private fun showAddTripDialog() {
        val dialogBinding = DialogAddTripBinding.inflate(LayoutInflater.from(requireContext())) // Usa ViewBinding anche per il dialog

        AlertDialog.Builder(requireContext())
            .setView(dialogBinding.root) // Imposta la view del binding
            .setTitle("Add New Trip")
            .setPositiveButton("Add") { dialog, id ->
                val destination = dialogBinding.destinationEditText.text.toString() // Accedi tramite binding
                val selectedTypeId = dialogBinding.tripTypeRadioGroup.checkedRadioButtonId // Accedi tramite binding
                val type = when (selectedTypeId) {
                    dialogBinding.radioLocal.id -> "Local trip" // Accedi tramite binding
                    dialogBinding.radioDay.id -> "Day trip" // Accedi tramite binding
                    dialogBinding.radioMultiDay.id -> "Multi-day trip" // Accedi tramite binding
                    else -> "Unknown"
                }

                if (destination.isNotBlank() && type != "Unknown") {
                    // Converti il timestamp Long in Stringa formattata
                    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                    val currentDateString = dateFormat.format(Date(System.currentTimeMillis()))

                    val newTrip = Trip(
                        destination = destination,
                        type = type,
                        startDate = currentDateString, // Salva come Stringa
                        endDate = null
                    )
                    tripsViewModel.insertTrip(newTrip)
                } else {
                    android.widget.Toast.makeText(context, "Please fill all fields", android.widget.Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel") { dialog, id ->
                dialog.cancel()
            }
            .create()
            .show()
    }
    // --- Fine Dialog ---

    private fun showDeleteConfirmationDialog(trip: Trip) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Trip")
            .setMessage("Are you sure you want to delete the trip to ${trip.destination}?")
            .setPositiveButton("Delete") { _, _ ->
                tripsViewModel.deleteTrip(trip)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    // Aggiungi questo metodo se non c'è già, per creare l'adapter corretto
    private fun createTripAdapter(): TripAdapter {
        return TripAdapter(
            onTripClick = { trip ->
                val action = TripsFragmentDirections.actionNavTripsToTripDetailsFragment(trip.id)
                findNavController().navigate(action)
            },
            onTripDelete = { trip ->
                showDeleteConfirmationDialog(trip)
            }
        )
    }
}
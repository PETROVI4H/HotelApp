package com.hotel.app.presentation.transport

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hotel.app.R
import com.hotel.app.data.model.BusSchedule

class BusScheduleAdapter(
    private val schedules: List<BusSchedule>
) : RecyclerView.Adapter<BusScheduleAdapter.BusViewHolder>() {

    inner class BusViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvRouteNumber: TextView = itemView.findViewById(R.id.tvRouteNumber)
        val tvDestination: TextView = itemView.findViewById(R.id.tvDestination)
        val tvInterval: TextView = itemView.findViewById(R.id.tvInterval)
        val tvNextDepartures: TextView = itemView.findViewById(R.id.tvNextDepartures)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BusViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_bus_route, parent, false)
        return BusViewHolder(view)
    }

    override fun onBindViewHolder(holder: BusViewHolder, position: Int) {
        val schedule = schedules[position]

        holder.tvRouteNumber.text = "🚌  Маршрут ${schedule.routeNumber}"
        holder.tvDestination.text = schedule.destination
        holder.tvInterval.text = "Интервал: каждые ${schedule.intervalMinutes} мин"

        val nextTimes = schedule.departureTimes.take(4).joinToString("  •  ")
        holder.tvNextDepartures.text = "Ближайшие: $nextTimes"
    }

    override fun getItemCount(): Int = schedules.size
}

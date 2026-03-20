package com.hotel.app.presentation.transport

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hotel.app.R
import com.hotel.app.data.model.BusSchedule

class BusScheduleFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_bus_schedule, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewBus)
        val adapter = BusScheduleAdapter(getMockSchedules())

        recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            this.adapter = adapter
        }
    }

    private fun getMockSchedules(): List<BusSchedule> {
        return listOf(
            BusSchedule(
                routeNumber = "15",
                destination = "Центр города (пл. Ленина)",
                departureTimes = listOf("07:00", "07:15", "07:30", "07:45",
                    "08:00", "08:15", "08:30", "09:00", "09:30", "10:00"),
                intervalMinutes = 15
            ),
            BusSchedule(
                routeNumber = "23",
                destination = "Аэропорт Шереметьево",
                departureTimes = listOf("06:00", "07:00", "08:00", "09:00",
                    "10:00", "11:00", "12:00", "13:00"),
                intervalMinutes = 60
            ),
            BusSchedule(
                routeNumber = "47А",
                destination = "ТЦ «Мега»",
                departureTimes = listOf("09:00", "09:30", "10:00", "10:30",
                    "11:00", "11:30", "12:00"),
                intervalMinutes = 30
            ),
            BusSchedule(
                routeNumber = "101",
                destination = "Железнодорожный вокзал",
                departureTimes = listOf("06:30", "08:00", "10:00", "12:00",
                    "14:00", "16:00", "18:00", "20:00"),
                intervalMinutes = 120
            ),
            BusSchedule(
                routeNumber = "5Э",
                destination = "Экспресс в аэропорт Домодедово",
                departureTimes = listOf("05:00", "06:00", "07:00", "08:00",
                    "09:00", "10:00"),
                intervalMinutes = 60
            )
        )
    }
}

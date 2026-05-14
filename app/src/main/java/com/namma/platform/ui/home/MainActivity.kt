package com.namma.platform.ui.home

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.namma.platform.R
import com.namma.platform.adapter.StationAdapter
import com.namma.platform.databinding.ActivityMainBinding
import com.namma.platform.model.Station
import com.namma.platform.model.StationsResponse
import com.namma.platform.ui.station.StationActivity
import java.io.InputStreamReader

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var allStations: List<Station>
    private lateinit var stationAdapter: StationAdapter
    private var selectedStation: Station? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadStations()
        setupRecyclerView()
        setupSearch()
        setupGoButton()
    }

    private fun loadStations() {
        val inputStream = resources.openRawResource(R.raw.trains_data)
        val response = Gson().fromJson(InputStreamReader(inputStream), StationsResponse::class.java)
        allStations = response.stations
    }

    private fun setupRecyclerView() {
        stationAdapter = StationAdapter(allStations) { station ->
            selectedStation = station
            binding.etSearch.setText("${station.kannadaName}  •  ${station.name}")
            binding.etSearch.clearFocus()
            binding.rvStations.visibility = View.GONE
            updatePreviewCard(station)
            binding.btnGo.isEnabled = true
            binding.btnGo.alpha = 1f
        }
        binding.rvStations.layoutManager = LinearLayoutManager(this)
        binding.rvStations.adapter = stationAdapter
    }

    private fun setupSearch() {
        binding.etSearch.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                binding.rvStations.visibility = View.VISIBLE
                stationAdapter.updateList(allStations)
            }
        }
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (s.isNullOrEmpty()) {
                    stationAdapter.updateList(allStations)
                } else {
                    val filtered = allStations.filter {
                        it.name.contains(s, ignoreCase = true) ||
                        it.kannadaName.contains(s) ||
                        it.id.contains(s, ignoreCase = true)
                    }
                    stationAdapter.updateList(filtered)
                }
            }
        })
    }

    private fun updatePreviewCard(station: Station) {
        binding.previewCard.visibility = View.VISIBLE
        binding.tvPreviewName.text = station.kannadaName
        binding.tvPreviewNameEn.text = station.name
        binding.tvPlatformCount.text = station.platforms.toString()
        binding.tvTrainCount.text = station.trains.size.toString()
    }

    private fun setupGoButton() {
        binding.btnGo.isEnabled = false
        binding.btnGo.alpha = 0.5f
        binding.btnGo.setOnClickListener {
            selectedStation?.let { station ->
                val intent = Intent(this, StationActivity::class.java)
                intent.putExtra(StationActivity.EXTRA_STATION_ID, station.id)
                startActivity(intent)
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
            }
        }
    }
}

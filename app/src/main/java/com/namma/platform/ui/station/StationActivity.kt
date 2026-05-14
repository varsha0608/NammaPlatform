package com.namma.platform.ui.station

import android.media.AudioManager
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.namma.platform.R
import com.namma.platform.adapter.TrainAdapter
import com.namma.platform.databinding.ActivityStationBinding
import com.namma.platform.model.Station
import com.namma.platform.model.StationsResponse
import com.namma.platform.model.Train
import java.io.InputStreamReader
import java.util.Locale

class StationActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    companion object {
        const val EXTRA_STATION_ID = "STATION_ID"
        private const val TAG = "NammaTTS"
    }

    private lateinit var binding: ActivityStationBinding
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var currentSpeakingId: String? = null
    private lateinit var trainAdapter: TrainAdapter
    private lateinit var audioManager: AudioManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        audioManager = getSystemService(AUDIO_SERVICE) as AudioManager

        val stationId = intent.getStringExtra(EXTRA_STATION_ID) ?: run { finish(); return }

        val inputStream = resources.openRawResource(R.raw.trains_data)
        val response = Gson().fromJson(InputStreamReader(inputStream), StationsResponse::class.java)
        val station = response.stations.firstOrNull { it.id == stationId } ?: run { finish(); return }

        tts = TextToSpeech(this, this)

        setupHeader(station)
        setupTrainList(station)
        setupBackButton()
    }

    override fun onInit(status: Int) {
        if (status != TextToSpeech.SUCCESS) {
            Log.e(TAG, "TTS init failed, status=$status")
            runOnUiThread {
                Toast.makeText(this,
                    "TTS engine failed. Please install Google Text-to-Speech.",
                    Toast.LENGTH_LONG).show()
            }
            return
        }

        val engine = tts ?: return

        // Try Kannada → Hindi → English, use first one that works
        val localesToTry = listOf(
            Locale("kn", "IN"),
            Locale("hi", "IN"),
            Locale.ENGLISH
        )

        var chosenLocale: Locale? = null
        for (locale in localesToTry) {
            val result = engine.isLanguageAvailable(locale)
            Log.d(TAG, "Locale ${locale.toLanguageTag()} availability=$result")
            if (result >= TextToSpeech.LANG_AVAILABLE) {
                engine.setLanguage(locale)
                chosenLocale = locale
                break
            }
        }

        if (chosenLocale == null) {
            engine.setLanguage(Locale.getDefault())
        }

        engine.setSpeechRate(0.80f)
        engine.setPitch(1.0f)
        ttsReady = true
        Log.d(TAG, "TTS ready. Locale: ${chosenLocale?.toLanguageTag() ?: "default"}")
    }

    private fun handleSpeak(train: Train) {
        if (!ttsReady || tts == null) {
            Toast.makeText(this,
                "ಒಂದು ಕ್ಷಣ… TTS ಸಿದ್ಧಗೊಳ್ಳುತ್ತಿದೆ",
                Toast.LENGTH_SHORT).show()
            return
        }

        val engine = tts!!

        // Tapping same card again → stop
        if (currentSpeakingId == train.trainNumber) {
            engine.stop()
            currentSpeakingId = null
            trainAdapter.setSpeakingTrain(null)
            return
        }

        if (engine.isSpeaking) engine.stop()

        // Auto-raise volume if muted
        val maxVol = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
        val curVol = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC)
        if (curVol == 0) {
            audioManager.setStreamVolume(
                AudioManager.STREAM_MUSIC,
                (maxVol * 0.6).toInt(),
                AudioManager.FLAG_SHOW_UI
            )
            Toast.makeText(this, "🔊 ವಾಲ್ಯೂಮ್ ಹೆಚ್ಚಿಸಲಾಗಿದೆ", Toast.LENGTH_SHORT).show()
        }

        currentSpeakingId = train.trainNumber
        trainAdapter.setSpeakingTrain(train.trainNumber)

        engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                Log.d(TAG, "Speaking started: $utteranceId")
            }
            override fun onDone(utteranceId: String?) {
                Log.d(TAG, "Speaking done: $utteranceId")
                runOnUiThread {
                    currentSpeakingId = null
                    trainAdapter.setSpeakingTrain(null)
                }
            }
            override fun onError(utteranceId: String?) {
                Log.e(TAG, "Speaking error: $utteranceId")
                runOnUiThread {
                    currentSpeakingId = null
                    trainAdapter.setSpeakingTrain(null)
                    Toast.makeText(this@StationActivity,
                        "ಶಬ್ದ ಬರಲಿಲ್ಲ. Google TTS ಡೌನ್‌ಲೋಡ್ ಮಾಡಿ.",
                        Toast.LENGTH_LONG).show()
                }
            }
        })

        val params = Bundle()
        params.putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, 1.0f)

        val result = engine.speak(
            train.kannadaAnnouncement,
            TextToSpeech.QUEUE_FLUSH,
            params,
            train.trainNumber
        )

        if (result == TextToSpeech.ERROR) {
            Log.e(TAG, "engine.speak() returned ERROR")
            currentSpeakingId = null
            trainAdapter.setSpeakingTrain(null)
            Toast.makeText(this,
                "ಶಬ್ದ ಪ್ರಾರಂಭಿಸಲು ಸಾಧ್ಯವಾಗಲಿಲ್ಲ. Google TTS ಇನ್ಸ್ಟಾಲ್ ಮಾಡಿ.",
                Toast.LENGTH_LONG).show()
        }
    }

    private fun setupHeader(station: Station) {
        binding.tvStationNameKn.text = station.kannadaName
        binding.tvStationNameEn.text = station.name
        binding.tvStationCode.text = station.id
        binding.tvPlatformsInfo.text = "${station.platforms} ಪ್ಲಾಟ್ಫಾರ್ಮ್ಗಳು"
        binding.tvNextTrainsCount.text = "ಮುಂದಿನ ${minOf(station.trains.size, 3)} ರೈಲುಗಳು"
    }

    private fun setupTrainList(station: Station) {
        trainAdapter = TrainAdapter(
            trains = station.trains.take(3),
            onSpeakClick = { train -> handleSpeak(train) }
        )
        binding.rvTrains.layoutManager = LinearLayoutManager(this)
        binding.rvTrains.adapter = trainAdapter
    }

    private fun setupBackButton() {
        binding.btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    override fun finish() {
        super.finish()
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        super.onDestroy()
    }
}

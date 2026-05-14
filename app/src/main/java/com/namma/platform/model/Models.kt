package com.namma.platform.model

import com.google.gson.annotations.SerializedName

data class StationsResponse(
    @SerializedName("stations") val stations: List<Station>
)

data class Station(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("kannada_name") val kannadaName: String,
    @SerializedName("platforms") val platforms: Int,
    @SerializedName("trains") val trains: List<Train>
)

data class Train(
    @SerializedName("train_number") val trainNumber: String,
    @SerializedName("train_name") val trainName: String,
    @SerializedName("kannada_name") val kannadaName: String,
    @SerializedName("destination") val destination: String,
    @SerializedName("kannada_destination") val kannadaDestination: String,
    @SerializedName("platform") val platform: Int,
    @SerializedName("arrival_time") val arrivalTime: String,
    @SerializedName("departure_time") val departureTime: String,
    @SerializedName("status") val status: String,
    @SerializedName("coach_sequence") val coachSequence: List<String>,
    @SerializedName("general_coach_position") val generalCoachPosition: Int,
    @SerializedName("kannada_announcement") val kannadaAnnouncement: String
)

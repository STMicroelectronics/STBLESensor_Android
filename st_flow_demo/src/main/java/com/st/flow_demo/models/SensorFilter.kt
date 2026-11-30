package com.st.flow_demo.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class SensorFilter(
    @SerialName(value = "sensorId")
    var sensorId: String = "",
    @SerialName(value = "board_compatibility")
    var board_compatibility: ArrayList<String> = ArrayList(),
    @SerialName(value = "values")
    var values: List<FilterHolder> = ArrayList()
)

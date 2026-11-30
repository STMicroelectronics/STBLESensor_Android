package com.st.flow_demo.models
import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class PropertyEnumValue(
    @SerialName(value = "label")
    var label: String,
    @SerialName(value = "value")
    var value: Int
)
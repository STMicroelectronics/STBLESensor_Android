package com.st.flow_demo.uploader

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class BoardRegConfig(
    @SerialName(value = "regConfig")
    var regConfig: String,
    @SerialName(value = "mlcLabels")
    var mlcLabels: String?=null,
    @SerialName(value = "fsmLabels")
    var fsmLabels: String?=null
)
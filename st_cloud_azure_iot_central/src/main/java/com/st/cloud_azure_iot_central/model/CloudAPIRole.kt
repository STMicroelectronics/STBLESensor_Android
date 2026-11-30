package com.st.cloud_azure_iot_central.model

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class CloudAPIRole(
    @SerialName("role")
    val role: String
)

package com.st.cloud_azure_iot_central.model

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class CloudCapabilityModel (
    @SerialName("@id")
    val id: String,
    @SerialName("@type")
    val type: String,
    @SerialName("displayName")
    val displayName: String?=null,
    @SerialName("contents")
    val contents: List<CloudContentCapabilityModel>
)
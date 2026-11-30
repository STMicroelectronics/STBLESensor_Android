package com.st.catalog.Model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class SensorForCatalog (
    @SerialName(value = "unique_id")
    var unique_id: Int?=null,
    @SerialName(value = "model")
    var model: String = ""
)

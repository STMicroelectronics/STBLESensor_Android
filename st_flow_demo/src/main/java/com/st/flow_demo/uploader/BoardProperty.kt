package com.st.flow_demo.uploader

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class BoardProperty(
    @SerialName(value = "id")
    var id: String,
    @SerialName(value = "values")
    var values: List<BoardPropertyElement>
)
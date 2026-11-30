package com.st.cloud_azure_iot_central.model

import androidx.annotation.Keep
import com.st.cloud_azure_iot_central.model.serializer.CloudContentSchemaModelSerializer
import com.st.cloud_azure_iot_central.model.serializer.FieldModelSerializer
import com.st.cloud_azure_iot_central.model.serializer.StringToArrayTypeSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable(with = CloudContentSchemaModelSerializer::class)
sealed class CloudContentSchemaModel {
    @Keep
    @Serializable
    @SerialName("schema_obj")
    data class CloudContentSchemaModelObj (
        @SerialName("@id")
        val id: String?=null,
        @SerialName("@type")
        @Serializable(with = StringToArrayTypeSerializer::class)
        val type: List<String?>?=null,
        @SerialName("displayName")
        val displayName: String?=null,
        @SerialName("name")
        val name: String,
        @SerialName("comment")
        val comment: String?=null,
        @SerialName("description")
        val description: String?=null,
        @SerialName("unit")
        val unit: String?=null,
        @SerialName("writable")
        val writable:Boolean?=null,
        @SerialName("schema")
        val schema:SchemaModel?=null
    ): CloudContentSchemaModel()

    @Keep
    @Serializable
    @SerialName("schema_string")
    data class CloudContentSchemaModelString (
        @SerialName("@id")
        val id: String?=null,
        @SerialName("@type")
        @Serializable(with = StringToArrayTypeSerializer::class)
        val type: List<String?>?=null,
        @SerialName("displayName")
        val displayName: String?=null,
        @SerialName("name")
        val name: String,
        @SerialName("comment")
        val comment: String?=null,
        @SerialName("description")
        val description: String?=null,
        @SerialName("unit")
        val unit: String?=null,
        @SerialName("writable")
        val writable:Boolean?=null,
        @SerialName("schema")
        val schema:String?=null
    ): CloudContentSchemaModel()
}

@Keep
@Serializable
data class SchemaModel(
    @SerialName("@type")
    val type: String?=null,
    @SerialName("description")
    val description: String?=null,
    @SerialName("displayName")
    val displayName: String?=null,
    @SerialName("fields")
    val fields: List<FieldModel?>?=null
)

@Keep
@Serializable(with = FieldModelSerializer::class)
sealed class FieldModel {
    @Keep
    @Serializable
    @SerialName("field_model_obj")
    data class FieldModelObj (
        @SerialName("displayName")
        val displayName: String?=null,
        @SerialName("name")
        val name: String?=null,
        @SerialName("schema")
        val schema: SchemaModel?
    ): FieldModel()

    @Serializable
    @SerialName("field_model_string")
    data class FieldModelString (
        @SerialName("displayName")
        val displayName: String?=null,
        @SerialName("name")
        val name: String?=null,
        @SerialName("schema")
        val schema: String?
    ): FieldModel()
}
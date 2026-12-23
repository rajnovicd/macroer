package com.rajnovicd.macroer.macro.definition

enum class FieldType {
    TEXT,
    NUMBER,
    DECIMAL,
    BOOLEAN,
    SELECT
}

data class FieldOption(
    val label: String,
    val value: String
)

data class BlockField(
    val key: String,
    val label: String,
    val type: FieldType,
    val defaultValue: String = "",
    val options: List<FieldOption> = emptyList(),
    val min: Float? = null,
    val max: Float? = null
)
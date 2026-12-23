package com.rajnovicd.macroer.macro.definition

import com.rajnovicd.macroer.macro.model.ConditionOperator

data class ConditionField(
    val key: String,
    val label: String,
    val type: FieldType,
    val operators: List<ConditionOperator>
)

package com.rajnovicd.macroer.macro.definition

import android.R.attr.label
import com.rajnovicd.macroer.macro.model.ConditionOperator

object ConditionRegistry {
    private val comparisonOperators = listOf(
        ConditionOperator.GREATER_THAN_OR_EQUALS,
        ConditionOperator.GREATER_THAN,
        ConditionOperator.LESS_THAN_OR_EQUALS,
        ConditionOperator.LESS_THAN,
        ConditionOperator.EQUALS,
        ConditionOperator.NOT_EQUALS
    )
    private val definitions = listOf(
        ConditionField(
            key = "battery_level",
            label = "Battery level",
            type = FieldType.NUMBER,
            operators = comparisonOperators
        ),
        ConditionField(
            key = "is_charging",
            label = "Is charging",
            type = FieldType.BOOLEAN,
            operators = listOf(
                ConditionOperator.EQUALS,
                ConditionOperator.NOT_EQUALS
            )
        ),
        ConditionField(
            key = "screen_brightness",
            label = "Screen brightness",
            type = FieldType.NUMBER,
            operators = comparisonOperators
        )
    )

    fun getDefinition(key: String): ConditionField? {
        return definitions.find { it.key == key }
    }
}
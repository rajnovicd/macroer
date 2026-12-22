package com.rajnovicd.macroer.macro.model

data class BlockCondition(
    val field: String,
    val operator: ConditionOperator,
    val value: String
)

enum class ConditionOperator(
    val label: String
) {
    EQUALS("Equals"),
    NOT_EQUALS("Does not equal"),

    LESS_THAN("Less than"),
    LESS_THAN_OR_EQUALS("Less than or equal"),

    GREATER_THAN("Greater than"),
    GREATER_THAN_OR_EQUALS("Greater than or equal"),

    CONTAINS("Contains"),
    NOT_CONTAINS("Does not contain")
}

enum class ConditionLogic {
    AND,
    OR
}
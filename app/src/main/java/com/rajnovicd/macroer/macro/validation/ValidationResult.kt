package com.rajnovicd.macroer.macro.validation

data class ValidationResult(
    val errors: List<String> = emptyList()
) {
    val isValid: Boolean
        get() = errors.isEmpty()
}
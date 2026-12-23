package com.rajnovicd.macroer.macro.validation

import com.rajnovicd.macroer.macro.definition.BlockRegistry
import com.rajnovicd.macroer.macro.definition.ConditionRegistry
import com.rajnovicd.macroer.macro.definition.FieldType
import com.rajnovicd.macroer.macro.model.Macro
import com.rajnovicd.macroer.macro.model.MacroBlock

object MacroValidator {
    fun validate(macro: Macro): ValidationResult {
        val errors = mutableListOf<String>()

        if (macro.name.isBlank()) {
            errors.add("Macro name cannot be empty.")
        }
        validateBlocks(macro.blocks, errors)

        return ValidationResult(errors)
    }

    private fun validateBlocks(
        blocks: List<MacroBlock>,
        errors: MutableList<String>
    ) {
        for (block in blocks) {
            // Validate block parameters
            val definition = BlockRegistry.getDefinition(block.type)

            definition?.fields?.forEach { field ->
                val value = block.parameters[field.key]
                    ?: field.defaultValue

                if (value.isNotBlank()) {
                    when (field.type) {
                        FieldType.NUMBER,
                        FieldType.DECIMAL -> {
                            val number = value.toFloatOrNull()

                            if (number == null) {
                                errors.add(
                                    "${field.label} must be a valid number."
                                )
                            } else {
                                if (field.min != null && number < field.min) {
                                    errors.add(
                                        "${field.label} is below the minimum."
                                    )
                                }

                                if (field.max != null && number > field.max) {
                                    errors.add(
                                        "${field.label} is above the maximum."
                                    )
                                }
                            }
                        }

                        FieldType.BOOLEAN -> {
                            if (value != "true" && value != "false") {
                                errors.add(
                                    "${field.label} must be true or false."
                                )
                            }
                        }

                        FieldType.SELECT -> {
                            if (field.options.none { it.value == value }) {
                                errors.add(
                                    "${field.label} has an invalid selection."
                                )
                            }
                        }

                        FieldType.TEXT -> Unit
                    }
                }
            }

            // Validate conditions
            block.conditions.forEach { condition ->
                val conditionField =
                    ConditionRegistry.getDefinition(condition.field)

                if (conditionField == null) {
                    errors.add("Unknown condition field: ${condition.field}")
                } else {
                    if (condition.operator !in conditionField.operators) {
                        errors.add(
                            "Unsupported operator for ${conditionField.label}."
                        )
                    }

                    when (conditionField.type) {
                        FieldType.NUMBER,
                        FieldType.DECIMAL -> {
                            if (condition.value.toFloatOrNull() == null) {
                                errors.add(
                                    "Condition value for ${conditionField.label} must be a number."
                                )
                            }
                        }

                        FieldType.BOOLEAN -> {
                            if (
                                condition.value != "true" &&
                                condition.value != "false"
                            ) {
                                errors.add(
                                    "Condition value for ${conditionField.label} must be true or false."
                                )
                            }
                        }

                        else -> Unit
                    }
                }
            }

            // Validate nested blocks
            validateBlocks(block.children, errors)
        }
    }
}
package com.rajnovicd.macroer.macro.model

data class Macro(
    val id: String,
    val name: String,
    val description: String = "",
    val enabled: Boolean = false,
    val blocks: List<MacroBlock> = emptyList()
)
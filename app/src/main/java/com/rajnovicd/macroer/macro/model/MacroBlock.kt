package com.rajnovicd.macroer.macro.model

data class MacroBlock(
    val id: String,
    val type: BlockType,
    val parameters: Map<String, String> = emptyMap(),
    val conditions: List<BlockCondition> = emptyList(),
    val conditionLogic: ConditionLogic = ConditionLogic.AND,
    val children: List<MacroBlock> = emptyList()
)
package com.rajnovicd.macroer.macro.definition

import com.rajnovicd.macroer.macro.model.BlockType

data class BlockDefinition(
    val type: BlockType,
    val description: String,
    val fields: List<BlockField> = emptyList()
)
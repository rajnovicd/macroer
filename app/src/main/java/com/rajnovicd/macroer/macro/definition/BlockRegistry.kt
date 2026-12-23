package com.rajnovicd.macroer.macro.definition

import android.R.attr.type
import com.rajnovicd.macroer.macro.model.BlockType

object BlockRegistry {
    private val definitions = listOf(
        // FLOW
        BlockDefinition(
            type = BlockType.IF,
            description = "Executes an action only if specified conditions are met."
        ),
        BlockDefinition(
            type = BlockType.WAIT,
            description = "Waits for a specified number of seconds during execution.",
            fields = listOf(
                BlockField(
                    key = "seconds",
                    label = "Seconds",
                    type = FieldType.DECIMAL,
                    defaultValue = "1.00",
                    min = 0.00F,
                    max = 60.00F
                )
            )
        ),
        BlockDefinition(
            type = BlockType.WAIT_UNTIL,
            description = "Locks macro execution until specified conditions are met."
        ),
        BlockDefinition(
            type = BlockType.NOTIFY,
            description = "Displays a message as a notification.",
            fields = listOf(
                BlockField(
                    key = "message",
                    label = "Message",
                    type = FieldType.TEXT
                )
            )
        ),

    )

    fun getDefinition(type: BlockType): BlockDefinition? {
        return definitions.find { it.type == type }
    }
}
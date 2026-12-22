package com.rajnovicd.macroer.macro.model

enum class BlockType(
    val label: String,
    val category: BlockCategory
) {
    // Flow
    IF("If", BlockCategory.FLOW),
    ELSE_IF("Else If", BlockCategory.FLOW),
    ELSE("Else", BlockCategory.FLOW),
    WAIT("Wait", BlockCategory.FLOW),
    WAIT_UNTIL("Wait Until", BlockCategory.FLOW),

    // Event
    BATTERY_CHANGED("Battery Changed", BlockCategory.EVENT),
    CHARGING("Charging", BlockCategory.EVENT),

    // Actions
    SET_BRIGHTNESS("Set Brightness", BlockCategory.ACTION),
    NOTIFY("Notify", BlockCategory.ACTION)
}

enum class BlockCategory {
    FLOW,
    EVENT,
    ACTION
}
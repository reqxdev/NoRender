package render.Chat

import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource
import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component

object Output {
    const val PREFIX = "Render >> "

    fun toggle(source: FabricClientCommandSource, enabled: Boolean): Int {
        source.sendFeedback(Component.literal(PREFIX)
            .append(Component.literal(if (enabled) "ENABLED" else "DISABLED")
                .withStyle(if (enabled) ChatFormatting.GREEN else ChatFormatting.RED, ChatFormatting.BOLD)))
        return 1
    }

    fun radius(source: FabricClientCommandSource, radius: Int): Int {
        source.sendFeedback(Component.literal(PREFIX)
            .append(Component.literal(radius.toString()).withStyle(ChatFormatting.BOLD))
            .append(Component.literal(" chunk radius")))
        return 1
    }
}

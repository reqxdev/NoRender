package render.Chat

import com.mojang.brigadier.arguments.IntegerArgumentType
import com.mojang.brigadier.context.CommandContext
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback
import net.fabricmc.fabric.api.client.command.v2.ClientCommands
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource
import net.minecraft.client.Minecraft
import render.Config
import render.Render
import render.RenderMod

object Commands {
    fun register() {
        ClientCommandRegistrationCallback.EVENT.register { dispatcher, _ ->
            dispatcher.register(ClientCommands.literal(RenderMod.MOD_ID)
                .executes(::toggle)
                .then(ClientCommands.argument("radius", IntegerArgumentType.integer(1, Render.MAX_RADIUS))
                    .executes(::setRadius)))
        }
    }

    private fun toggle(context: CommandContext<FabricClientCommandSource>): Int {
        Render.toggle(Minecraft.getInstance())
        Config.save()
        return Output.toggle(context.source, Render.enabled)
    }

    private fun setRadius(context: CommandContext<FabricClientCommandSource>): Int {
        val radius = IntegerArgumentType.getInteger(context, "radius")
        Render.resize(Minecraft.getInstance(), radius)
        Config.save()
        return Output.radius(context.source, radius)
    }
}

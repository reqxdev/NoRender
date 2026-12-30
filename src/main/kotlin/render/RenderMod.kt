package render

import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import render.Chat.Commands

class RenderMod : ClientModInitializer {
    override fun onInitializeClient() {
        Config.load()
        Commands.register()
        ClientTickEvents.END_CLIENT_TICK.register(Render::tick)
    }

    companion object {
        const val MOD_ID = "render"
    }
}

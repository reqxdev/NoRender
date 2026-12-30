package render

import com.google.gson.Gson
import com.google.gson.JsonParseException
import java.io.IOException
import kotlin.io.path.exists
import kotlin.io.path.readText
import kotlin.io.path.writeText
import net.fabricmc.loader.api.FabricLoader

object Config {
    private val file = FabricLoader.getInstance().configDir.resolve("${RenderMod.MOD_ID}.json")
    private val gson = Gson()

    private class Settings(val enabled: Boolean = false, val radius: Int = 0)

    fun load() {
        if (!file.exists()) return
        try {
            val settings = gson.fromJson(file.readText(), Settings::class.java) ?: return
            Render.enabled = settings.enabled
            if (settings.radius in 1..Render.MAX_RADIUS) Render.radius = settings.radius
        } catch (e: IOException) {
            System.err.println("Render: Could not load config: $e")
        } catch (e: JsonParseException) {
            System.err.println("Render: Could not load config: $e")
        }
    }

    fun save() {
        try {
            file.writeText(gson.toJson(Settings(Render.enabled, Render.radius)))
        } catch (e: IOException) {
            System.err.println("Render: Could not save config: $e")
        }
    }
}

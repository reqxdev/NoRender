package render

import net.minecraft.client.Minecraft
import net.minecraft.core.SectionPos

object Render {
    const val MAX_RADIUS = 8

    var enabled = false
    var radius = 1
    private var center = SectionPos.of(0, 0, 0)

    fun toggle(client: Minecraft) {
        center = SectionPos.of(client.player!!.blockPosition())
        enabled = !enabled
        client.levelExtractor.allChanged()
    }

    fun resize(client: Minecraft, next: Int) {
        radius = next
        if (enabled) client.levelExtractor.allChanged()
    }

    fun tick(client: Minecraft) {
        val position = client.player?.blockPosition() ?: return
        if (!enabled || center.center().distChessboard(position) <= 12) return
        val previous = center
        center = SectionPos.of(position)
        rebuild(client, previous, center)
        rebuild(client, center, previous)
    }

    fun hides(section: SectionPos) = enabled && center.distChessboard(section) > radius

    private fun rebuild(client: Minecraft, around: SectionPos, except: SectionPos) {
        SectionPos.cube(around, radius).filter { it.distChessboard(except) > radius }
            .forEach { client.levelExtractor.setSectionDirty(it.x, it.y, it.z) }
    }
}

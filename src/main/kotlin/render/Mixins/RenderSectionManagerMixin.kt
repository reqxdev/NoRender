package render.Mixins

import com.llamalad7.mixinextras.sugar.Local
import net.caffeinemc.mods.sodium.client.render.chunk.RenderSection
import net.caffeinemc.mods.sodium.client.render.chunk.RenderSectionManager
import net.caffeinemc.mods.sodium.client.render.chunk.compile.tasks.ChunkBuilderMeshingTask
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
import render.Render

@Mixin(RenderSectionManager::class, remap = false)
class RenderSectionManagerMixin {
    @Inject(method = ["createRebuildTask"], at = [At("HEAD")], cancellable = true)
    private fun `render$skipHidden`(cir: CallbackInfoReturnable<ChunkBuilderMeshingTask?>, @Local(argsOnly = true) section: RenderSection) {
        if (Render.hides(section.position)) cir.returnValue = null
    }
}

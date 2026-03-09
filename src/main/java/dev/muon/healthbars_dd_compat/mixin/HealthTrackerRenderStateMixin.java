package dev.muon.healthbars_dd_compat.mixin;

import dev.muon.healthbars_dd_compat.compat.DynamicDifficultyCompat;
import fuzs.healthbars.client.renderer.entity.state.HealthTrackerRenderState;
import fuzs.healthbars.config.ClientConfig;
import fuzs.healthbars.world.entity.HealthTracker;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = HealthTrackerRenderState.class, remap = false)
public abstract class HealthTrackerRenderStateMixin {

    @Inject(
            method = "extractRenderState",
            at = @At("RETURN"),
            remap = false
    )
    private static void ddCompat$appendLevel(
            HealthTracker healthTracker,
            LivingEntity livingEntity,
            float partialTick,
            ClientConfig.BarConfig config,
            CallbackInfoReturnable<HealthTrackerRenderState> cir
    ) {
        HealthTrackerRenderState renderState = cir.getReturnValue();
        if (renderState == null) return;

        Component updated = DynamicDifficultyCompat.appendLevelSuffix(renderState.displayName, livingEntity);
        if (updated != renderState.displayName) {
            renderState.displayName = updated;
        }
    }
}

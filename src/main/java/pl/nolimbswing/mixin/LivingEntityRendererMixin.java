package pl.nolimbswing.mixin;

import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {

	@Inject(
		method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V",
		at = @At("TAIL")
	)
	private void nolimbswing$freezeLimbs(LivingEntity entity, LivingEntityRenderState state, float tickDelta, CallbackInfo ci) {
		if (state instanceof PlayerEntityRenderState) {
			// zerujemy animacje chodzenia/biegania: rece i nogi zostaja w pozycji "stoi w miejscu"
			state.limbFrequency = 0.0F;
			state.limbAmplitudeMultiplier = 0.0F;
		}
	}
}

package com.nyfaria.awcapi.mixin;

import com.nyfaria.awcapi.entity.IAdvancedClimber;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LivingEntity.class)
public class MixinLivingEntity {

    // the client only uses the horizontal movement for the walk animation, climbers need the vertical one too
    @ModifyVariable(method = "calculateEntityAnimation", at = @At("HEAD"), argsOnly = true)
    private boolean includeHeight(boolean includeHeight) {
        return includeHeight || (Object) this instanceof IAdvancedClimber;
    }
}

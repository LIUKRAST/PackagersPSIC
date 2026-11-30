package net.liukrast.packagerspsic.mixin.compat.fluidlogistics;

import com.simibubi.create.content.contraptions.actors.psi.PortableFluidInterfaceBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "com.yision.fluidlogistics.content.logistics.fluidPackager.FluidPackagerBlockEntity", remap = false)
public class FluidPackagerBlockEntityMixin {

    @Inject(method = {"supportsFluidTarget", "supportsItemTarget"}, at = @At("RETURN"), cancellable = true, require = 0)
    private void packagerspsic$allowPortableFluidInterface(BlockEntity target, CallbackInfoReturnable<Boolean> cir) {
        if (target instanceof PortableFluidInterfaceBlockEntity) cir.setReturnValue(true);
    }
}

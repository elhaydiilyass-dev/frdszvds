package com.danan.blackedition.client;

import com.danan.blackedition.DananBlackEdition;
import com.danan.blackedition.registry.ModFluids;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

/** Client only: tells the game which textures to draw for the two fluids. */
@EventBusSubscriber(modid = DananBlackEdition.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientSetup {
    private ClientSetup() {}

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerFluidType(new SimpleFluidTextures("banan_oil"), ModFluids.BANAN_OIL_TYPE.get());
        event.registerFluidType(new SimpleFluidTextures("danon_banan"), ModFluids.DANON_BANAN_TYPE.get());
    }

    private static final class SimpleFluidTextures implements IClientFluidTypeExtensions {
        private final ResourceLocation still;
        private final ResourceLocation flowing;

        SimpleFluidTextures(String name) {
            this.still = ResourceLocation.fromNamespaceAndPath(DananBlackEdition.MOD_ID, "block/" + name + "_still");
            this.flowing = ResourceLocation.fromNamespaceAndPath(DananBlackEdition.MOD_ID, "block/" + name + "_flow");
        }

        @Override
        public ResourceLocation getStillTexture() {
            return still;
        }

        @Override
        public ResourceLocation getFlowingTexture() {
            return flowing;
        }
    }
}

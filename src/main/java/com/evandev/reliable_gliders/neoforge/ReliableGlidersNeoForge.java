package com.evandev.reliable_gliders.neoforge;

//? if neoforge {
import com.evandev.reliable_gliders.CommonClass;
import com.evandev.reliable_gliders.Constants;
import com.evandev.reliable_gliders.api.GlidingState;
import com.evandev.reliable_gliders.network.SetGliderStatePayload;
import com.evandev.reliable_gliders.network.SyncGliderSettingsPayload;
import com.evandev.reliable_gliders.registry.ModItems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(Constants.MOD_ID)
public class ReliableGlidersNeoForge {
    public ReliableGlidersNeoForge(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::buildContents);
        modEventBus.addListener(this::onRegister);
        modEventBus.addListener(this::registerPayloads);

        //? if >=26.1 {
        /*if (FMLEnvironment.getDist().isClient()) {
        *///?} else {
        if (FMLEnvironment.dist.isClient()) {
        //?}
            ReliableGlidersNeoForgeClient.register(modContainer, modEventBus);
        }
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        CommonClass.init();
    }

    private void onRegister(RegisterEvent event) {
        if (event.getRegistryKey().equals(Registries.ITEM)) {
            ModItems.init((id, item) -> Registry.register(BuiltInRegistries.ITEM, id, item));
        }
    }

    private void buildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.GLIDER);
        }
    }

    private void registerPayloads(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar(Constants.MOD_ID);
        registrar.playToServer(
                SetGliderStatePayload.TYPE,
                SetGliderStatePayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> GlidingState.receiveClientState(context.player(), payload.isGliding()))
        );

        registrar.playToServer(
                SyncGliderSettingsPayload.TYPE,
                SyncGliderSettingsPayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> GlidingState.setKeyBound(context.player(), payload.isKeyBound()))
        );
    }
}
//?}

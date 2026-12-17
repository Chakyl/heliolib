package io.github.chakyl.heliolib;

import io.github.chakyl.heliolib.events.ResourceReloadEvent;
import io.github.chakyl.heliolib.network.PayloadHelper;
import io.github.chakyl.heliolib.reload.ReloadListenerPayloads;
import io.github.chakyl.heliolib.tabs.TabFillingRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.LogicalSide;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


@Mod(HelioLib.MODID)
@SuppressWarnings("deprecation")
public class HelioLib {
    public static final String MODID = "heliolib";
    public static final Logger LOGGER = LogManager.getLogger(MODID);

    public HelioLib(IEventBus bus) {
        bus.register(this);
        NeoForge.EVENT_BUS.addListener(this::serverReload);
        bus.addListener(TabFillingRegistry::fillTabs);
        bus.register(new PayloadHelper());
        NeoForge.EVENT_BUS.start();
    }

    @SubscribeEvent
    public void setup(FMLCommonSetupEvent e) {
        PayloadHelper.registerPayload(new ReloadListenerPayloads.Start.Provider());
        PayloadHelper.registerPayload(new ReloadListenerPayloads.Content.Provider<>());
        PayloadHelper.registerPayload(new ReloadListenerPayloads.End.Provider());
    }

    public void serverReload(AddReloadListenerEvent e) {
        e.addListener((ResourceManagerReloadListener) res -> NeoForge.EVENT_BUS.post(new ResourceReloadEvent(res, LogicalSide.SERVER)));
    }


    public static ResourceLocation loc(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

}
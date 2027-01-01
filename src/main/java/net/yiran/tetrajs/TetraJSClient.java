package net.yiran.tetrajs;

import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.yiran.tetrajs.items.ShieldModularItem;
import net.yiran.tetrajs.kubejs.events.StatBarRegisterEventJS;
import net.yiran.tetrajs.kubejs.events.StatSorterRegisterEventJS;
import net.yiran.tetrajs.kubejs.events.TetraJSEvents;
import se.mickelus.tetra.blocks.workbench.gui.WorkbenchStatsGui;
import se.mickelus.tetra.gui.stats.bar.GuiStatBar;
import se.mickelus.tetra.items.InitializableItem;
import se.mickelus.tetra.items.modular.impl.holo.gui.craft.HoloStatsGui;
import se.mickelus.tetra.items.modular.impl.shield.ModularShieldItem;

import java.util.List;

public class TetraJSClient {
    public static void itemClientInit(List<InitializableItem> items){
        for (InitializableItem item : items) {
            item.clientInit();
        }
    }

    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        var extension = IClientItemExtensions.of(ModularShieldItem.instance);
        for (var item : BuiltInRegistries.ITEM) {
            if (item instanceof ShieldModularItem) {
                event.registerItem(extension, item);
            }
        }
    }

    public static void onClientSetup(FMLClientSetupEvent event) {
        var registerEvent = new StatBarRegisterEventJS();
        TetraJSEvents.StatBarRegister.post(registerEvent);
        registerEvent.getStatBars().forEach(builder -> {
            GuiStatBar arg = builder.build();
            WorkbenchStatsGui.addBar(arg);
            HoloStatsGui.addBar(arg);
        });
        TetraJSEvents.StatSorterRegister.post(new StatSorterRegisterEventJS());
    }
}

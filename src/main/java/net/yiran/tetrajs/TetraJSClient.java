package net.yiran.tetrajs;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.util.Lazy;
import net.yiran.tetrajs.items.ShieldModularItem;
import net.yiran.tetrajs.kubejs.events.StatBarRegisterEventJS;
import net.yiran.tetrajs.kubejs.events.StatSorterRegisterEventJS;
import net.yiran.tetrajs.kubejs.events.TetraJSEvents;
import se.mickelus.tetra.blocks.workbench.gui.WorkbenchStatsGui;
import se.mickelus.tetra.gui.stats.bar.GuiStatBar;
import se.mickelus.tetra.items.InitializableItem;
import se.mickelus.tetra.items.modular.impl.holo.gui.craft.HoloStatsGui;
import se.mickelus.tetra.items.modular.impl.shield.ModularShieldRenderer;

import java.util.List;

public class TetraJSClient {
    public static void itemClientInit(List<InitializableItem> items){
        for (InitializableItem item : items) {
            item.clientInit();
        }
    }

    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        // 显式构造盾牌渲染扩展，不再从注册表反查，避免依赖 Tetra 监听器先于本模组执行
        var renderer = Lazy.of(() -> new ModularShieldRenderer(Minecraft.getInstance()));
        var extension = new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return renderer.get();
            }
        };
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

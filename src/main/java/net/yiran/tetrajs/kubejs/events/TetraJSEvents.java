package net.yiran.tetrajs.kubejs.events;

import dev.latvian.mods.kubejs.event.EventGroup;
import dev.latvian.mods.kubejs.event.EventHandler;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;

public interface TetraJSEvents {
    EventGroup GROUP = EventGroup.of("TetraJSEvents");
    EventHandler StatBarRegister = FMLEnvironment.dist == Dist.CLIENT ? GROUP.client("registerStatBar",()-> StatBarRegisterEventJS.class) : null;
    EventHandler EnchantAspectRegister = GROUP.startup("registerEnchantAspect",()-> EnchantAspectRegisterEventJS.class);
    EventHandler StatSorterRegister = FMLEnvironment.dist == Dist.CLIENT ? GROUP.client("registerStatSorter",()-> StatSorterRegisterEventJS.class) : null;

}

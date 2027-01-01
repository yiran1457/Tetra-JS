package net.yiran.tetrajs.compat;

import dev.latvian.mods.kubejs.registry.BuilderTypeRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.NeoForge;
import net.yiran.tetra_addition.TetraAddition;
import net.yiran.tetrajs.TetraJS;
import net.yiran.tetrajs.compat.curios.CuriosHelper;
import net.yiran.tetrajs.compat.curios.builders.items.CuriosModularItemBuilder;
import net.yiran.tetrajs.compat.curios.builders.items.DynamicCuriosModularItemBuilder;
import net.yiran.tetrajs.compat.tetra_addition.events.WorkbenchTileCraftEventJS;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.function.BiConsumer;

public class CompatManager {
    public static boolean CuriosLoaded = ModList.get().isLoaded(CuriosApi.MODID);
    public static boolean TetraAdditionLoaded = ModList.get().isLoaded(TetraAddition.MODID);

    public static void init(IEventBus modEventBus) {
        TetraJS.LOGGER.debug("TetraJS Compat Init");
        if (TetraAdditionLoaded) {
            NeoForge.EVENT_BUS.register(WorkbenchTileCraftEventJS.class);
        }
    }

    public static void registerCompatItemBuilder(BuilderTypeRegistry.Callback<Item> registryInfo) {
        //TetraJS.LOGGER.debug("Registering TetraJS Compat ItemBuilder");
        if (CuriosLoaded) {
            registryInfo.add(ResourceLocation.parse("tetrajs:curiosmodularitem"), CuriosModularItemBuilder.class, CuriosModularItemBuilder::new);
            registryInfo.add(ResourceLocation.parse("tetrajs:dynamiccuriosmodularitem"), DynamicCuriosModularItemBuilder.class, DynamicCuriosModularItemBuilder::new);
        }
    }

    public static void registerCompatBindings(BiConsumer<String, Object> register) {
        //TetraJS.LOGGER.debug("Registering TetraJS Compat Bindings");
        if (CuriosLoaded) {
            register.accept("CuriosHelper", CuriosHelper.getInstance());
        }
    }
}

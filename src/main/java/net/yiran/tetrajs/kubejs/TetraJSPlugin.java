package net.yiran.tetrajs.kubejs;

import dev.latvian.mods.kubejs.event.EventGroupRegistry;
import dev.latvian.mods.kubejs.plugin.KubeJSPlugin;
import dev.latvian.mods.kubejs.registry.BuilderTypeRegistry;
import dev.latvian.mods.kubejs.script.BindingRegistry;
import dev.latvian.mods.kubejs.script.TypeWrapperRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
import net.yiran.tetrajs.api.*;
import net.yiran.tetrajs.compat.CompatManager;
import net.yiran.tetrajs.compat.tetra_addition.TetraAdditionEvents;
import net.yiran.tetrajs.kubejs.builders.items.*;
import net.yiran.tetrajs.kubejs.events.TetraJSEvents;
import net.yiran.tetrajs.util.NbtSlotData;
import se.mickelus.tetra.aspect.ItemAspect;
import se.mickelus.tetra.data.DataManager;
import se.mickelus.tetra.effect.ItemEffect;

public class TetraJSPlugin implements KubeJSPlugin {
    @Override
    public void registerBuilderTypes(BuilderTypeRegistry registry) {
        registry.of(Registries.ITEM, items -> {
            items.add(ResourceLocation.parse("tetrajs:basemodularitem"), BaseModularItemBuilder.class, BaseModularItemBuilder::new);
            items.add(ResourceLocation.parse("tetrajs:twohandedmodularitem"), TwoHandedModularItemBuilder.class, TwoHandedModularItemBuilder::new);
            items.add(ResourceLocation.parse("tetrajs:dynamicmodularitem"), DynamicModularItemBuilder.class, DynamicModularItemBuilder::new);
            items.add(ResourceLocation.parse("tetrajs:bowmodularitem"), BowModularItemBuilder.class, BowModularItemBuilder::new);
            items.add(ResourceLocation.parse("tetrajs:shieldmodularitem"), ShieldModularItemBuilder.class, ShieldModularItemBuilder::new);
            items.add(ResourceLocation.parse("tetrajs:crossbowmodularitem"), CrossBowModularItemBuilder.class, CrossBowModularItemBuilder::new);
            items.add(ResourceLocation.parse("tetrajs:equipmodularitem"), EquipModularItemBuilder.class, EquipModularItemBuilder::new);
            CompatManager.registerCompatItemBuilder(items);
        });
    }

    @Override
    public void registerTypeWrappers(TypeWrapperRegistry typeWrappers) {
        typeWrappers.register(ItemEffect.class, TetraJSWrappers::toItemEffect);
        typeWrappers.register(NbtSlotData.class, TetraJSWrappers::toNbtSlotData);
        typeWrappers.register(ItemAspect.class, TetraJSWrappers::toItemAspect);
    }

    @Override
    public void registerBindings(BindingRegistry event) {
        event.add("DynamicModularHelper", DynamicModularHelper.INSTANCE);
        event.add("TetraDataManager", DataManager.instance);
        event.add("TetraJSUtils", TetraJSUtils.INSTANCE);
        event.add("ShowModelHelper", ShowModelHelper.INSTANCE);
        addTetraJSBinding(event, "DynamicModularHelper", DynamicModularHelper.INSTANCE);
        if (FMLEnvironment.dist == Dist.CLIENT) {
            event.add("StatBarHelper", StatBarHelper.INSTANCE);
            addTetraJSBinding(event, "StatBarHelper", StatBarHelper.INSTANCE);
        }
        addTetraJSBinding(event, "DataManager", DataManager.instance);
        addTetraJSBinding(event, "TetraJSUtils", TetraJSUtils.INSTANCE);
        addTetraJSBinding(event, "ShowModelHelper", ShowModelHelper.INSTANCE);
        addTetraJSBinding(event, "LangUtils", LangUtils.INSTANCE);
        addTetraJSBinding(event, "SchematicUtils", SchematicUtils.INSTANCE);
        CompatManager.registerCompatBindings((name, value) -> addTetraJSBinding(event, name, value));
    }

    public static void addTetraJSBinding(BindingRegistry event, String name, Object value) {
        event.add("TetraJS$" + name, value);
    }

    @Override
    public void registerEvents(EventGroupRegistry registry) {
        if (CompatManager.TetraAdditionLoaded) {
            TetraAdditionEvents.init();
        }
        registry.register(TetraJSEvents.GROUP);
    }
}

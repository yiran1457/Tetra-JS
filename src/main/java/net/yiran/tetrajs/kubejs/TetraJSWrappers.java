package net.yiran.tetrajs.kubejs;

import dev.latvian.mods.kubejs.plugin.builtin.wrapper.NBTWrapper;
import dev.latvian.mods.rhino.Context;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.NbtOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.neoforged.neoforge.common.ItemAbility;
import net.yiran.tetrajs.util.NbtSlotData;
import se.mickelus.tetra.aspect.ItemAspect;
import se.mickelus.tetra.effect.ItemEffect;

public class TetraJSWrappers {
    public static ItemEffect toItemEffect(Object o) {
        if (o instanceof ItemEffect) {
            return (ItemEffect) o;
        }
        if (o instanceof String) {
            return ItemEffect.get((String) o);
        }
        return ItemEffect.get(o.toString());
    }

    public static ItemAbility toToolAction(Object o) {
        if (o instanceof ItemAbility) {
            return (ItemAbility) o;
        }
        if (o instanceof String) {
            return ItemAbility.get((String) o);
        }
        return ItemAbility.get(o.toString());
    }

    public static NbtSlotData toNbtSlotData(Context context, Object o) {
        if (o instanceof NbtSlotData) {
            return (NbtSlotData) o;
        }
        return NbtSlotData.CODEC.parse(NbtOps.INSTANCE, NBTWrapper.wrapCompound(context, o)).result().get();
    }

    public static Attribute toAttribute(Object o) {
        if (o instanceof Attribute) {
            return (Attribute) o;
        }
        if (o instanceof ResourceLocation) {
            return BuiltInRegistries.ATTRIBUTE.get((ResourceLocation) o);
        }
        return BuiltInRegistries.ATTRIBUTE.get(ResourceLocation.parse(o.toString()));
    }
    public static ItemAspect toItemAspect(Object o) {
        if (o instanceof ItemAspect) {
            return (ItemAspect) o;
        }
        if (o instanceof String) {
            return ItemAspect.get((String) o);
        }
        return ItemAspect.get(o.toString());
    }
}

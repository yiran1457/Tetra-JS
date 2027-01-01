package net.yiran.tetrajs.kubejs.events;

import dev.latvian.mods.kubejs.event.KubeEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import se.mickelus.tetra.aspect.ItemAspect;
import se.mickelus.tetra.aspect.TetraEnchantmentHelper;

public class EnchantAspectRegisterEventJS implements KubeEvent {
    @SafeVarargs
    public final void register(ItemAspect aspect, TagKey<Item>... categories) {
        TetraEnchantmentHelper.registerMapping(aspect, categories);
    }
}

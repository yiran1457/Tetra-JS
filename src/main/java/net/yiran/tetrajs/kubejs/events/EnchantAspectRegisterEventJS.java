package net.yiran.tetrajs.kubejs.events;

import dev.latvian.mods.kubejs.event.KubeEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import se.mickelus.tetra.aspect.ItemAspect;
import se.mickelus.tetra.aspect.TetraEnchantmentHelper;

public class EnchantAspectRegisterEventJS implements KubeEvent {
    /**
     * 注册附魔词条与物品标签的映射。
     * <p>
     * 1.21.1 已无 {@code EnchantmentCategory}，参数改为 {@link TagKey}。
     * KubeJS 7 会经 {@code ID.mc} 解析标签 id 且不会去掉 {@code #} 前缀，
     * 因此脚本应传不带 {@code #} 的标签 id（如 {@code "minecraft:swords"}）。
     */
    @SafeVarargs
    public final void register(ItemAspect aspect, TagKey<Item>... categories) {
        TetraEnchantmentHelper.registerMapping(aspect, categories);
    }
}

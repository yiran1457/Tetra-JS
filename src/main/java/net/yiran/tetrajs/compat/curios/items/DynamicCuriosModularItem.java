package net.yiran.tetrajs.compat.curios.items;

import com.google.common.collect.Multimap;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.yiran.tetrajs.compat.curios.CuriosHelper;
import net.yiran.tetrajs.items.DynamicModularItem;
import se.mickelus.tetra.properties.AttributeHelper;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;


public class DynamicCuriosModularItem extends DynamicModularItem implements ICurioItem {
    public boolean providerAttribute;
    public boolean isUnbreakable;

    public DynamicCuriosModularItem(ResourceLocation itemID, boolean canHone, int honeBase, int honeIntegrityMultiplier, String[] synergiesPath, boolean providerAttribute, boolean isUnbreakable) {
        super(itemID, canHone, honeBase, honeIntegrityMultiplier, synergiesPath);
        this.providerAttribute = providerAttribute;
        this.isUnbreakable = isUnbreakable;
    }

    @Override
    public Multimap<Holder<Attribute>, AttributeModifier> getAttributeModifiers(SlotContext slotContext, ResourceLocation id, ItemStack stack) {
        if (!providerAttribute || isBroken(stack)) {
            return AttributeHelper.emptyMap;
        }
        return CuriosHelper.Curios$fixIdentifiers(slotContext, this.getAttributeModifiersCached(stack));
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack itemStack) {
        return ItemAttributeModifiers.EMPTY;
    }

    public Multimap<Holder<Attribute>, AttributeModifier> fixIdentifiers(Multimap<Holder<Attribute>, AttributeModifier> modifiers) {
        return modifiers;
    }

    @Override
    public boolean isDamageable(ItemStack stack) {
        return !isUnbreakable && super.isDamageable(stack);
    }

    @Override
    public int getMaxDamage(ItemStack itemStack) {
        return isUnbreakable ? -1 : super.getMaxDamage(itemStack);
    }

    @Override
    public boolean isBroken(int damage, int maxDamage) {
        return !isUnbreakable && super.isBroken(damage, maxDamage);
    }
}

package net.yiran.tetrajs.items;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.Multimaps;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.yiran.tetrajs.util.SlotData;

import java.util.List;
import java.util.Map;

public class EquipModularItem extends BaseModularItem implements Equipable {
    public EquipmentSlot slot;
    public boolean providerAttribute;

    public EquipModularItem(ResourceLocation itemID, List<SlotData> majorsData, List<SlotData> minorsData, boolean canHone, int honeBase, int honeIntegrityMultiplier, String[] synergiesPath, EquipmentSlot slot, boolean providerAttribute) {
        super(itemID, majorsData, minorsData, canHone, honeBase, honeIntegrityMultiplier, synergiesPath);
        this.slot = slot;
        this.providerAttribute = providerAttribute;
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack itemStack) {
        if (!providerAttribute || this.isBroken(itemStack)) {
            return ItemAttributeModifiers.EMPTY;
        }
        var builder = ItemAttributeModifiers.builder();
        Equip$fixIdentifiers(slot, this.getAttributeModifiersCached(itemStack))
                .forEach((attribute, modifier) -> builder.add(attribute, modifier, EquipmentSlotGroup.bySlot(slot)));
        return builder.build().withTooltip(false);
    }

    public Multimap<Holder<Attribute>, AttributeModifier> fixIdentifiers(Multimap<Holder<Attribute>, AttributeModifier> modifiers) {
        return modifiers;
    }

    @Override
    public EquipmentSlot getEquipmentSlot() {
        return slot;
    }

    @Override
    public EquipmentSlot getEquipmentSlot(ItemStack stack) {
        return slot;
    }

    public Multimap<Holder<Attribute>, AttributeModifier> Equip$fixIdentifiers(EquipmentSlot slot, Multimap<Holder<Attribute>, AttributeModifier> modifiers) {
        return modifiers.entries()
                .stream()
                .collect(Multimaps.toMultimap(
                        Map.Entry::getKey,
                        (entry) ->
                                new AttributeModifier(
                                        entry.getValue().id().withSuffix("/" + slot.getName()),
                                        entry.getValue().amount(),
                                        entry.getValue().operation()
                                ),
                        ArrayListMultimap::create));
    }
}

package gg.zeck.wrapper.impl;

public class EnchantmentModifierDamage
extends EnchantmentModifier {
    public DamageSource getSource() {
        return new DamageSource(EnchantmentModifierDamage.zeckInstance.getMappingsMapperCompat().enchantmentDamageModifier.getSource(this.I));
    }

    public void setSource(DamageSource damageSource) {
        EnchantmentModifierDamage.zeckInstance.getMappingsMapperCompat().enchantmentDamageModifier.setSource(this.I, damageSource.getObject());
    }

    public int getDamageModifierValue() {
        return EnchantmentModifierDamage.zeckInstance.getMappingsMapperCompat().enchantmentDamageModifier.getDamageModifier(this.I);
    }

    public void setDamageModifier(int damageModifier) {
        EnchantmentModifierDamage.zeckInstance.getMappingsMapperCompat().enchantmentDamageModifier.setDamageModifier(this.I, damageModifier);
    }

    public EnchantmentModifierDamage(Object handle) {
        super(handle);
    }
}

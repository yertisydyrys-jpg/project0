package com.narxoz.rpg.equipment;

public class MagicFactory implements EquipmentFactory {
    @Override
    public Weapon createWeapon() {
        return new MagicStaff();
    }

    @Override
    public Armor createArmor() {
        return new MagicRobe();
    }
}
package com.narxoz.rpg.equipment;

public class MagicStaff implements Weapon {
    @Override
    public String getWeaponName() { return "Magic Staff"; }

    @Override
    public int getDamage() { return 20; }

    @Override
    public void useWeapon() {
        System.out.println("The staff glows with arcane energy!");
    }
}
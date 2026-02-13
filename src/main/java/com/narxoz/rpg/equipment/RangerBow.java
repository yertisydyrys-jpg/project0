package com.narxoz.rpg.equipment;

public class RangerBow implements Weapon {
    @Override
    public String getWeaponName() { return "Ranger's Bow"; }

    @Override
    public int getDamage() { return 18; }

    @Override
    public void useWeapon() {
        System.out.println("You draw the bowstring and release an arrow silently.");
    }
}
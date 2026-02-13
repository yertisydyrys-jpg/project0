package com.narxoz.rpg.equipment;

public class MedievalSword implements Weapon {
    @Override
    public String getWeaponName() { return "Medieval Sword"; }

    @Override
    public int getDamage() { return 15; }

    @Override
    public void useWeapon() {
        System.out.println("Swinging a heavy medieval sword!");
    }
}
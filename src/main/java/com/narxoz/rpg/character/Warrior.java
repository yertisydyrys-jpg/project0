package com.narxoz.rpg.character;

import com.narxoz.rpg.equipment.Weapon;
import com.narxoz.rpg.equipment.Armor;

public class Warrior implements RPGCharacter {
    private String name;
    private int health;
    private int attackPower;
    private Weapon weapon;
    private Armor armor;

    public Warrior(String name) {
        this.name = name;
        this.health = 150;
        this.attackPower = 20;
    }

    @Override
    public String getName() { return name; }

    @Override
    public int getHealth() { return health; }

    @Override
    public int getAttackPower() { return attackPower; }

    @Override
    public void attack() {
        System.out.print(name + " (Warrior) ");
        if (weapon != null) {
            weapon.useWeapon();
        } else {
            System.out.println("punches with bare hands!");
        }
    }

    @Override
    public String getStats() {
        String weaponStr = (weapon != null) ? weapon.getWeaponName() : "none";
        String armorStr = (armor != null) ? armor.getArmorName() : "none";
        return String.format("Warrior %s | HP: %d | ATK: %d | Weapon: %s | Armor: %s",
                name, health, attackPower, weaponStr, armorStr);
    }

    @Override
    public void equipWeapon(Weapon weapon) { this.weapon = weapon; }

    @Override
    public void equipArmor(Armor armor) { this.armor = armor; }

    @Override
    public Weapon getWeapon() { return weapon; }

    @Override
    public Armor getArmor() { return armor; }
}
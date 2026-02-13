package com.narxoz.rpg.character;

import com.narxoz.rpg.equipment.Weapon;
import com.narxoz.rpg.equipment.Armor;

public interface RPGCharacter {
    String getName();
    int getHealth();
    int getAttackPower();
    void attack();
    String getStats();

    // Новые методы для экипировки
    void equipWeapon(Weapon weapon);
    void equipArmor(Armor armor);
    Weapon getWeapon();
    Armor getArmor();
}
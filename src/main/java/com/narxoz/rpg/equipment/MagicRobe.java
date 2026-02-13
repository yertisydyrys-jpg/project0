package com.narxoz.rpg.equipment;

public class MagicRobe implements Armor {
    @Override
    public String getArmorName() { return "Enchanted Robe"; }

    @Override
    public int getDefense() { return 5; }

    @Override
    public void protect() {
        System.out.println("The robe shimmers and deflects some magic.");
    }
}
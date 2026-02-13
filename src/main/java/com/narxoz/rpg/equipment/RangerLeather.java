package com.narxoz.rpg.equipment;

public class RangerLeather implements Armor {
    @Override
    public String getArmorName() { return "Leather Armor"; }

    @Override
    public int getDefense() { return 8; }

    @Override
    public void protect() {
        System.out.println("Your leather armor blends with the forest.");
    }
}
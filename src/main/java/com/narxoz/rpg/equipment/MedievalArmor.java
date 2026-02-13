package com.narxoz.rpg.equipment;

public class MedievalArmor implements Armor {
    @Override
    public String getArmorName() { return "Medieval Plate Armor"; }

    @Override
    public int getDefense() { return 10; }

    @Override
    public void protect() {
        System.out.println("Clanking in steel armor, you feel protected.");
    }
}
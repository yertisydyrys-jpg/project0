package com.narxoz.rpg.character;

public class MageFactory implements CharacterFactory {
    @Override
    public RPGCharacter createCharacter(String name) {
        return new Mage(name);
    }
}
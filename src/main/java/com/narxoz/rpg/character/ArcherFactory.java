package com.narxoz.rpg.character;

public class ArcherFactory implements CharacterFactory {
    @Override
    public RPGCharacter createCharacter(String name) {
        return new Archer(name);
    }
}
package com.narxoz.rpg.character;

public class WarriorFactory implements CharacterFactory {
    @Override
    public RPGCharacter createCharacter(String name) {
        return new Warrior(name);
    }
}
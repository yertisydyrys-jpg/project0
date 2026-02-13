package com.narxoz.rpg;

import com.narxoz.rpg.character.*;
import com.narxoz.rpg.equipment.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== RPG Character & Equipment Demo ===\n");

        // 1. Создаём персонажей через Factory Method
        CharacterFactory warriorFactory = new WarriorFactory();
        CharacterFactory mageFactory = new MageFactory();
        CharacterFactory archerFactory = new ArcherFactory();

        RPGCharacter conan = warriorFactory.createCharacter("Conan");
        RPGCharacter gandalf = mageFactory.createCharacter("Gandalf");
        RPGCharacter legolas = archerFactory.createCharacter("Legolas");

        // 2. Создаём фабрики экипировки (Abstract Factory)
        EquipmentFactory medievalFactory = new MedievalFactory();
        EquipmentFactory magicFactory = new MagicFactory();
        EquipmentFactory rangerFactory = new RangerFactory();

        // 3. Экипируем персонажей разными тематическими наборами
        System.out.println("--- Equipping characters ---");
        conan.equipWeapon(medievalFactory.createWeapon());
        conan.equipArmor(medievalFactory.createArmor());

        gandalf.equipWeapon(magicFactory.createWeapon());
        gandalf.equipArmor(magicFactory.createArmor());

        legolas.equipWeapon(rangerFactory.createWeapon());
        legolas.equipArmor(rangerFactory.createArmor());

        // 4. Демонстрация
        System.out.println("\n--- Character stats ---");
        System.out.println(conan.getStats());
        System.out.println(gandalf.getStats());
        System.out.println(legolas.getStats());

        System.out.println("\n--- Attack actions ---");
        conan.attack();
        gandalf.attack();
        legolas.attack();

        // 5. Дополнительно: демонстрация гибкости – переодеваем Конна в магический сет
        System.out.println("\n--- Conan changes to magic equipment ---");
        conan.equipWeapon(magicFactory.createWeapon());
        conan.equipArmor(magicFactory.createArmor());
        System.out.println(conan.getStats());
        conan.attack();

        // 6. Создадим ещё одного персонажа, но без экипировки
        RPGCharacter nakedHero = warriorFactory.createCharacter("Spartacus");
        System.out.println("\n--- Naked hero ---");
        System.out.println(nakedHero.getStats());
        nakedHero.attack();
    }
}
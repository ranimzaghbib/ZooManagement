package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class ZooManagement {
    public static void main(String[] args) {
        Zoo myZoo = new Zoo();

        Animal a1 = new Animal("Lion", 5);
        Animal a2 = new Animal("Tigre", -2); // test âge négatif
        Animal a3 = new Animal("Ours", 3);
        Animal a4 = new Animal("Panda", 2); // test zoo plein

        try {
            myZoo.addAnimal(a1);
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println(e.getMessage());
        }

        try {
            myZoo.addAnimal(a2);
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println(e.getMessage());
        }

        try {
            myZoo.addAnimal(a3);
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println(e.getMessage());
        }

        try {
            myZoo.addAnimal(a4);
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}

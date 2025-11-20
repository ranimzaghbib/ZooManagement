package tn.esprit.gestionzoo.main;
import tn.esprit.gestionzoo.entities.*;
import java.util.Scanner;


import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;
public class ZooManagement {
    public static void main(String[] args){
        Animal a = new Animal();
        Aquatic aq = new Aquatic();
        Terrestrial t = new Terrestrial();
        Dolphin d = new Dolphin();
        Penguin p = new Penguin();
    int nbrCages = 20;
    String zooName = "my zoo";
    System.out.println(zooName +" comporte "+nbrCages +"cages");
    Scanner input = new Scanner(System.in);
        do {
            System.out.print("Insérez le nom du zoo : ");
            zooName = input.nextLine();
            if (zooName.trim().isEmpty()) {
                System.out.println("le nom du zoo ne doit pas être vide !");
            }
        } while (zooName.trim().isEmpty());

        do {
            System.out.print("Insérez le nombre de cages : ");
            nbrCages = input.nextInt();
            if (nbrCages <= 0) {
                System.out.println("le nombre de cages doit être un entier positif !");
            }
        } while (nbrCages <= 0);
    System.out.println("zooName :"+zooName+" nbrCages :"+nbrCages);

        Animal lion = new Animal("Simba", "Lion", 5, true);
        Animal elephant = new Animal("elph", "Elephant", 4, true);
        Animal Cat = new Animal("9atousaaa", "Cat", 3, true);
        Zoo myZoo = new Zoo("My Zoo", "Tunis", 3);
        System.out.println(myZoo);
        System.out.println(lion);
        System.out.println(elephant);
        System.out.println(Cat);

        myZoo.addAnimal(Cat);
        myZoo.addAnimal(lion);
        myZoo.addAnimal(elephant);

        System.out.println("\nAnimaux dans le zoo :");
        myZoo.displayAnimals();

        int indexLion = myZoo.searchAnimal(lion);
        System.out.println("\nIndice du Lion = " + indexLion);


        Animal lion2 = new Animal("lion", "Lionne", 11, true);
        int indexlion2 = myZoo.searchAnimal(lion2);
        System.out.println("\nIndice du 2eme Lion = " + indexlion2);


    System.out.println("\nAnimaux avant suppression :");
        myZoo.displayAnimals();
        myZoo.removeAnimal(Cat);
        System.out.println("\nAnimaux après suppression :");
        myZoo.displayAnimals();

        Zoo zoo1 = new Zoo("Zoo de Tunis", "Tunis", 5);
        System.out.println(zoo1);
        zoo1.addAnimal(new Animal("Lion3", "Lion", 5, true));
        zoo1.addAnimal(new Animal("Tigree", "Tigre", 4, true));


        Zoo zoo2 = new Zoo("Grand Zoo", "Sousse", 5);
        System.out.println(zoo2);
        zoo2.addAnimal(new Animal("Eleph", "Elephant", 8, true));
        Zoo biggerZoo = Zoo.comparerZoo(zoo1, zoo2);
        if (biggerZoo != null) {
            System.out.println("Le zoo avec le plus d’animaux est : " + biggerZoo.getName());
        } else {
            System.out.println("Les deux zoos ont le même nombre d’animaux.");
        }
        Animal giraffe = new Animal("zarafaa", "Giraffe", 6, true);
        System.out.println("Zoo plein ? " + myZoo.isZooFull());
        myZoo.addAnimal(giraffe);
    }
    Dolphin d = new Dolphin();
    Penguin p = new Penguin();
    Animal a2 = new Animal("Mammal", "animal", 5, true);
    Aquatic aq2 = new Aquatic("Fish", "Shark", 8, false, "Ocean");
    Terrestrial t2 = new Terrestrial("Mammal", "Tiger", 6, true, 4);
    Dolphin d2 = new Dolphin("Mammal", "Dolphin", 10, true, "Sea", 25.5f);
    Penguin p2 = new Penguin("Bird", "Penguin", 4, false, "Ice", 100.0f);

    Zoo myZoo2 = new Zoo("Aquatic Zoo", "Tunis", 25);
    Dolphin d1 = new Dolphin("Dolphin 1", "Dolphin 1", 5, true, "Ocean", 15.5f);
    Penguin p1 = new Penguin("penguin 1", "penguin 1", 3, false, "Ice", 80.0f);

myZoo.addAquaticAnimal(d1);
myZoo.addAquaticAnimal(p1);


}

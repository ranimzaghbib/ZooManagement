public class Zoo {

    Animal[] animals;
    String name;
    String city;
    int nbrCages;
    int animalCount;
    private static final int max_cages = 25;

    public boolean isZooFull(){
        return animalCount >= animals.length;
    }
    public Zoo(String name, String city, int nbrCages) {
        if (nbrCages > max_cages) {
            nbrCages = max_cages;
        }
        animals = new Animal[nbrCages];
        this.name = name;
        this.city = city;
        this.animalCount = 0;
    }

    public void displayZoo() {
        System.out.println("Zoo name: " + name + ", City: " + city + ", Number of cages: " + nbrCages);
    }

    @Override
    public String toString() {
        return "Zoo [name=" + name + ", city=" + city + ", capacity" + animals.length + "]";
    }

    public boolean addAnimal(Animal animal) {
        if (animalCount >= nbrCages) {
            System.out.println("❌ Impossible d'ajouter " + animal.getName() + " : zoo plein !");
            return false;
        }


        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                System.out.println("❌ L'animal " + animal.getName() + " existe déjà dans le zoo !");
                return false;
            }
        }


        animals[animalCount] = animal;
        animalCount++;
        System.out.println("✅ " + animal.getName() + " ajouté avec succès !");
        return true;
    }

    public void displayAnimals() {
        if (animalCount == 0) {
            System.out.println("Aucun animal dans le zoo.");
        } else {
            for (int i = 0; i < animalCount; i++) {
                System.out.println(animals[i]);
            }
        }
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                return i;
            }
        }
        return -1;
    }
    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);

        if (index == -1) {
            System.out.println("❌ L'animal " + animal.getName() + " n'existe pas dans le zoo.");
            return false;
        }
    for (int i = index; i < animalCount - 1; i++) {
        animals[i] = animals[i + 1];
    }
        animals[animalCount - 1] = null;
        animalCount--;
        System.out.println("✅ L'animal " + animal.getName() + " a été supprimé avec succès !");
        return true;}

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.animalCount > z2.animalCount) {
            return z1;
        } else if (z2.animalCount > z1.animalCount) {
            return z2;
        } else {
            return null;
        }
    }

}

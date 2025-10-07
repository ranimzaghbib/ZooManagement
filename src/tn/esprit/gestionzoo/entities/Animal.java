package tn.esprit.gestionzoo.entities;
public class Animal {
        private String family;
        private String name;
        private int age;
        private boolean isMammal;

        public Animal(String family, String name, int age, boolean isMammal) {
            this.family = family;
            this.name = name;
            this.age = age;
            this.isMammal = isMammal;
        }
    public Animal() {
        this.family = "";
        this.name = "";
        this.age = 0;
        this.isMammal = false;
    }
    public String getFamily() {
            return family;
        }
    public void setFamily(String family) {
            this.family = family;
        }

    public String getName() {
        return name;
    }
    public void setName(String name) {
            this.name = name;
        }
    public int getAge() {
            return age;
        }
    public void setAge(int age) {
        if (age < 0) {
            System.out.println("L’âge d’un animal ne peut pas être négatif !");
            this.age = 0;
        } else {
            this.age = age;
        }
    }
    public boolean isMammal() {
            return isMammal;
        }
    public void setMammal(boolean mammal) {
            isMammal = mammal;
        }
        @Override
        public String toString() {
            return "Animal [family=" + family + ", name=" + name + ", age=" + age + ", isMammal=" + isMammal + "]";

    }
    }


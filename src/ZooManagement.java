import java.util.Scanner;

public class ZooManagement {
    public static void main(String[] args){

    int nbrCages = 20;
    String zooName = "my zoo";
    System.out.println(zooName +"comporte"+nbrCages +"cages");
    Scanner input = new Scanner(System.in);
        do {
            System.out.print("Insérez le nom du zoo : ");
            zooName = input.nextLine();
            if (zooName.trim().isEmpty()) {
                System.out.println("Erreur : le nom du zoo ne doit pas être vide !");
            }
        } while (zooName.trim().isEmpty());

        do {
            System.out.print("Insérez le nombre de cages : ");
            nbrCages = input.nextInt();
            if (nbrCages <= 0) {
                System.out.println("Erreur : le nombre de cages doit être un entier positif !");
            }
        } while (nbrCages <= 0);
    System.out.println("zooName :"+zooName+" nbrCages :"+nbrCages);

}
}

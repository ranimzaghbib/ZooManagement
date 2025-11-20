import java.util.Set;

public interface IDepartement<T> {
    void ajouterDepartement(T t);
    boolean rechercherDepartement(T t);
    boolean rechercherDepartement(String nomDepartement);
    void supprimerDepartement(T t);
    void afficherDepartements();
}

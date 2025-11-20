import java.util.HashSet;

public class DepartementHashSet implements IDepartement<Departement> {
    private HashSet<Departement> listeDepartements = new HashSet<>();

    @Override
    public void ajouterDepartement(Departement d) {
        listeDepartements.add(d);
    }

    @Override
    public boolean rechercherDepartement(Departement d) {
        return listeDepartements.contains(d);
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : listeDepartements) {
            if (d.getNomDepartement().equalsIgnoreCase(nomDepartement))
                return true;
        }
        return false;
    }

    @Override
    public void supprimerDepartement(Departement d) {
        listeDepartements.remove(d);
    }

    @Override
    public void afficherDepartements() {
        for (Departement d : listeDepartements) {
            System.out.println(d);
        }
    }
}

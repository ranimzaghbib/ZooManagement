import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SocieteArrayList implements IGestion<Employe> {

    private ArrayList<Employe> list = new ArrayList<>();

    @Override
    public void ajouterEmploye(Employe e) {
        list.add(e);
    }

    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employe e : list) {
            if (e.getNom().equalsIgnoreCase(nom))
                return true;
        }
        return false;
    }

    @Override
    public boolean rechercherEmploye(Employe t) {
        return list.contains(t);
    }

    @Override
    public void supprimerEmploye(Employe t) {
        list.remove(t);
    }

    @Override
    public void displayEmploye() {
        for (Employe e : list)
            System.out.println(e);
    }

    @Override
    public void trierEmployeParId() {
        Collections.sort(list);
    }

    @Override
    public void trierEmployeParNomDépartementEtGrade() {
        Collections.sort(list, new Comparator<Employe>() {
            @Override
            public int compare(Employe a, Employe b) {
                int dep = a.getNomDepartement().compareToIgnoreCase(b.getNomDepartement());
                if (dep != 0) return dep;

                return Integer.compare(a.getGrade(), b.getGrade());
            }
        });
    }
}

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class SocieteArrayList implements IGestion<Employe>, IRechercheAvancee<Employe> {
    private final List<Employe> employes = new ArrayList<>();

    @Override
    public void ajouterEmploye(Employe e) {
        employes.add(e);
    }

    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employe employe : employes) {
            if (nom != null && employe.getNom() != null && employe.getNom().equalsIgnoreCase(nom)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherEmploye(Employe employe) {
        return employes.contains(employe);
    }

    @Override
    public void supprimerEmploye(Employe employe) {
        employes.remove(employe);
    }

    @Override
    public void displayEmploye() {
        for (Employe employe : employes) {
            System.out.println(employe);
        }
    }

    @Override
    public void trierEmployeParId() {
        employes.sort(null);
    }

    @Override
    public void trierEmployeParNomDépartementEtGrade() {
        employes.sort(Comparator.comparing(Employe::getNomDepartement,
                        Comparator.nullsFirst(String::compareToIgnoreCase))
                .thenComparingInt(Employe::getGrade)
                .thenComparing(Employe::getNom, Comparator.nullsFirst(String::compareToIgnoreCase)));
    }

    @Override
    public List<Employe> rechercherParDepartement(String nomDepartement) {
        List<Employe> result = new ArrayList<>();
        for (Employe employe : employes) {
            if (nomDepartement != null
                    && employe.getNomDepartement() != null
                    && employe.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                result.add(employe);
            }
        }
        return result;
    }
}

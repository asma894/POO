import java.util.Comparator;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class DepartementHashSet implements IDepartement<Departement> {
    private final Set<Departement> departements = new HashSet<>();

    @Override
    public void ajouterDepartement(Departement departement) {
        if (departements.add(Objects.requireNonNull(departement, "Le département ne peut pas être null"))) {
            System.out.println("Département ajouté : " + departement);
        } else {
            System.out.println("Le département existe déjà : " + departement);
        }
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement departement : departements) {
            if (nomDepartement != null
                    && departement.getNomDepartement() != null
                    && departement.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement departement) {
        return departements.contains(departement);
    }

    @Override
    public void supprimerDepartement(Departement departement) {
        if (departements.remove(departement)) {
            System.out.println("Département supprimé : " + departement);
        } else {
            System.out.println("Département introuvable : " + departement);
        }
    }

    @Override
    public void afficherDepartements() {
        for (Departement departement : departements) {
            System.out.println(departement);
        }
    }

    @Override
    public void trierDepartementsParId() {
        Set<Departement> departementsTries = new TreeSet<>(departements);
        for (Departement departement : departementsTries) {
            System.out.println(departement);
        }
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        Comparator<Departement> comparateur = Comparator
                .comparing(Departement::getNomDepartement, Comparator.nullsFirst(String::compareTo))
                .thenComparingInt(Departement::getNombreEmployes);
        Set<Departement> departementsTries = new TreeSet<>(comparateur);
        departementsTries.addAll(departements);
        for (Departement departement : departementsTries) {
            System.out.println(departement);
        }
    }
}

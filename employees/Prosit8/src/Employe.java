public class Employe implements Comparable<Employe> {

    private int id;
    private String nom;
    private String prenom;
    private String nomDépartement;
    private int grade;

    public Employe() {
    }

    public Employe(int id, String nom, String prenom, String nomDépartement, int grade) {
        this.nom=nom;
        this.id=id;
        this.prenom=prenom;
        this.nomDépartement=nomDépartement;
        this.grade=grade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id=id;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom=prenom;
    }

    public String getNomDépartement() {
        return nomDépartement;
    }

    public void setNomDépartement(String nomDépartement) {
        this.nomDépartement=nomDépartement;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade=grade;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom=nom;
    }

    @Override
    public String toString() {
        return "id=" + id + ", nom='" + nom + "', prenom='" + prenom
                + "', nomDépartement='" + nomDépartement + "', grade=" + grade;
    }

    @Override
    public int compareTo(Employe autre) {
        return Integer.compare(this.id, autre.id);
    }
}

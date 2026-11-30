public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();
        Employe employe1 = new Employe(456889, "Asma", "A", "depB", 4);
        Employe employe2 = new Employe(68567, "Mariem", "M", "depC", 2);
        Employe employe3 = new Employe(875567, "Nour", "N", "depB", 2);
        Employe employe4 = new Employe(123456, "Amine", "Am", "depB", 2);

        societe.ajouterEmploye(employe1);
        societe.ajouterEmploye(employe2);
        societe.ajouterEmploye(employe3);
        societe.ajouterEmploye(employe4);

        System.out.println("Tri par id :");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("Tri par département, grade et nom :");
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();

        System.out.println("Employés du département depB :");
        for (Employe employe : societe.rechercherParDepartement("depB")) {
            System.out.println(employe);
        }
    }
}

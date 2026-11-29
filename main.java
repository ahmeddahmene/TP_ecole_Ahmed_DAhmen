package ecole;

public class main {
	public static void main(String[] args) {

        etudiant etudiant1 = new etudiant("Ben Ali", "Sami", "sami.benali@ecole.tn", "ETU-2026-01", 5);
        etudiant1.ajouterNote(15.5);
        etudiant1.ajouterNote(17.0);
        etudiant1.ajouterNote(14.5);

        etudiant etudiant2 = new etudiant("Trabelsi", "Nour", "nour.trabelsi@ecole.tn", "ETU-2026-02", 5);
        etudiant2.ajouterNote(18.0);
        etudiant2.ajouterNote(16.5);

        enseignant enseignant1 = new enseignant("Mansouri", "Karim", "karim.mansouri@ecole.tn", "Programmation Java", 42);
        enseignant enseignant2 = new enseignant("Gharbi", "Amira", "amira.gharbi@ecole.tn", "Bases de données", 36);

        person[] personnes = { etudiant1, etudiant2, enseignant1, enseignant2 };

        for (person p : personnes) {
            System.out.println("**");
            p.afficherInfos();
        }
        System.out.println("**");
    }
}

package ecole;

public class etudiant extends person {
    private final String matricule;
    private final double[] notes;
    private int nbNotes;

    public etudiant(String nom, String prenom, String email, String matricule, int capaciteNotes) {
        super(nom, prenom, email);
        this.matricule = matricule;
        this.notes = new double[capaciteNotes];
        this.nbNotes = 0;
    }
    public String getMatricule() {
        return matricule;
    }

    public void ajouterNote(double note) {
        if (nbNotes < notes.length) {
            notes[nbNotes] = note;
            nbNotes++;
        } else {
            System.out.println("Impossible d'ajouter plus de notes pour " + getPrenom() + " " + getNom() + ".");
        }
    }

    public double calculerMoyenne() {
        if (nbNotes == 0) {
            return 0.0;
        }
        double somme = 0.0;
        for (int i = 0; i < nbNotes; i++) {
            somme += notes[i];
        }
        return somme / nbNotes;
    }

    @Override
    public String getRole() {
        return "Étudiant";
    }    
    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Matricule : " + matricule);
        System.out.println("Moyenne : " + calculerMoyenne());
    }
}
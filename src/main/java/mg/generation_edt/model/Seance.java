
package mg.generation_edt.model;

public class Seance {

    private Long id;
    private Matiere matiere;
    private Professeur professeur;
    private Classe classe;
    private int dureeMinutes;

    private Creneau creneau;
    private Salle salle;

    public Seance(Long id, Matiere matiere,
            Professeur professeur, Classe classe,
            int dureeMinutes) {

        if (matiere == null || professeur == null || classe == null) {
            throw new IllegalArgumentException(
                    "Matière, professeur et classe obligatoires");
        }

        if (dureeMinutes <= 0) {
            throw new IllegalArgumentException(
                    "La durée doit être positive");
        }

        this.id = id;
        this.matiere = matiere;
        this.professeur = professeur;
        this.classe = classe;
        this.dureeMinutes = dureeMinutes;
    }

    public void deprogrammer() {
        this.creneau = null;
        this.salle = null;
    }

    public Long getId() {
        return id;
    }

    public Matiere getMatiere() {
        return matiere;
    }

    public Professeur getProfesseur() {
        return professeur;
    }

    public Classe getClasse() {
        return classe;
    }

    public int getDureeMinutes() {
        return dureeMinutes;
    }

    public Creneau getCreneau() {
        return creneau;
    }

    public Salle getSalle() {
        return salle;
    }

    public void programmer(Creneau creneau, Salle salle) {
        if (creneau == null || salle == null) {
            throw new IllegalArgumentException(
                    "Créneau et salle obligatoires");
        }

        this.creneau = creneau;
        this.salle = salle;
    }
}

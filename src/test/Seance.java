
package mg.generation_edt.model;

public class Seance {

    private Long id;
    private Matiere matiere;
    private Professeur professeur;
    private Groupe groupe;
    private int dureeMinutes;

    private Creneau creneau;
    private Salle salle;

    public Seance(Long id, Matiere matiere,
                  Professeur professeur, Groupe groupe,
                  int dureeMinutes) {

        if (matiere == null || professeur == null || groupe == null) {
            throw new IllegalArgumentException(
                    "Matière, professeur et groupe obligatoires"
            );
        }

        if (dureeMinutes <= 0) {
            throw new IllegalArgumentException(
                    "La durée doit être positive"
            );
        }

        this.id = id;
        this.matiere = matiere;
        this.professeur = professeur;
        this.groupe = groupe;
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

    public Groupe getGroupe() {
        return groupe;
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
                    "Créneau et salle obligatoires"
            );
        }

        this.creneau = creneau;
        this.salle = salle;
    }
}

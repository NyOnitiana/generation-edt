<<<<<<< HEAD

package mg.generation_edt.model;
import mg.generation_edt.model.matiere.*;;

public class Seance {

    private Long id;
    private IMatiere matiere;
    private IProfesseur professeur;
    private Classe classe;
    private int dureeMinutes;

    private Creneau creneau;
    private Salle salle;

    public Seance(Long id, IMatiere matiere,
            IProfesseur professeur, Classe classe,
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

    public IMatiere getMatiere() {
        return matiere;
    }

    public IProfesseur getProfesseur() {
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
=======
package mg.generation_edt.model;

import java.time.LocalTime;

public class Seance {

    private int idSeance;
    private JourSemaine jour;
    private LocalTime heureDebut;
    private LocalTime heureFin;
    private String classe;
    private String matiere;
    private String salle;
    private String statutProf;

    // Constructeur vide
    public Seance() {
    }

    // Getters et Setters
    public int getIdSeance() {
        return idSeance;
    }

    public void setIdSeance(int idSeance) {
        this.idSeance = idSeance;
    }

    public JourSemaine getJour() {
        return jour;
    }

    public void setJour(JourSemaine jour) {
        this.jour = jour;
    }

    public LocalTime getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }

    public LocalTime getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(LocalTime heureFin) {
        this.heureFin = heureFin;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public String getMatiere() {
        return matiere;
    }

    public void setMatiere(String matiere) {
        this.matiere = matiere;
    }

    public String getSalle() {
        return salle;
    }

    public void setSalle(String salle) {
        this.salle = salle;
    }

    public String getStatutProf() {
        return statutProf;
    }

    public void setStatutProf(String statutProf) {
        this.statutProf = statutProf;
    }
>>>>>>> origin/profs
}

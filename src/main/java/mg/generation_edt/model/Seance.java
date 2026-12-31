package mg.generation_edt.model;

import java.time.LocalTime;
import mg.generation_edt.model.matiere.IMatiere;

public class Seance {

    private int idSeance;
    private JourSemaine jour;
    private LocalTime heureDebut;
    private LocalTime heureFin;
    private String classe;
    private String matiere;
    private String salle;
    private String statutProf;
    private String nomProfesseur;
    private String prenomProfesseur;

    // pour la génération
    private Classe classeObjet;
    private IMatiere matiereObjet;
    private IProfesseur professeurObjet;
    private int dureeMinutes;
    private Creneau creneauObjet;
    private Salle salleObjet;

    // constructeur pour la génération
    public Seance(
            IMatiere matiere,
            IProfesseur professeur,
            Classe classe,
            int dureeMinutes) {

        if (matiere == null || professeur == null || classe == null) {
            throw new IllegalArgumentException(
                    "Matière, professeur et classe obligatoires");
        }

        if (dureeMinutes <= 0) {
            throw new IllegalArgumentException(
                    "La durée doit être positive");
        }

        this.matiereObjet = matiere;
        this.professeurObjet = professeur;
        this.classeObjet = classe;
        this.dureeMinutes = dureeMinutes;

        this.matiere = matiere.getNom();
        this.classe = classe.getNom() + " " + classe.getNiveau();
    }

    /*
     * Méthodes pour la génération
     */
    public void programmer(Creneau creneau, Salle salle) {
        if (creneau == null || salle == null) {
            throw new IllegalArgumentException(
                    "Créneau et salle obligatoires");
        }

        this.creneauObjet = creneau;
        this.salleObjet = salle;

        this.jour = creneau.getJour();
        this.heureDebut = creneau.getHeureDebut();
        this.heureFin = creneau.getHeureFin();
        this.salle = salle.getNom();
    }

    public void deprogrammer() {
        this.creneauObjet = null;
        this.salleObjet = null;

        this.jour = null;
        this.heureDebut = null;
        this.heureFin = null;
        this.salle = null;
    }

    /*
     * Getters pour la génération
     */
    public Classe getClasseObjet() {
        return classeObjet;
    }

    // setter pour donner la classe quand on charge depuis la base
    public void setClasseObjet(Classe classeObjet) {
        this.classeObjet = classeObjet;

        if (classeObjet != null) {
            this.classe = classeObjet.getNom() + " " + classeObjet.getNiveau();
        }
    }

    public IMatiere getMatiereObjet() {
        return matiereObjet;
    }

    public IProfesseur getProfesseurObjet() {
        return professeurObjet;
    }

    public int getDureeMinutes() {
        return dureeMinutes;
    }

    public Creneau getCreneauObjet() {
        return creneauObjet;
    }

    public Salle getSalleObjet() {
        return salleObjet;
    }

    /*
     * getter et setter pour le EDT déjà généré
     */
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

    public String getNomProfesseur() {
        return nomProfesseur;
    }

    public void setNomProfesseur(String nomProfesseur) {
        this.nomProfesseur = nomProfesseur;
    }

    public String getPrenomProfesseur() {
        return prenomProfesseur;
    }

    public void setPrenomProfesseur(String prenomProfesseur) {
        this.prenomProfesseur = prenomProfesseur;
    }
}

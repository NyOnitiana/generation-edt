package mg.generation_edt.model;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

// Cette classe sert à montrer quand deux séances se chevauchent.
public class ConflitHoraire {

    // Ce format sert à afficher les heures comme 08:00.
    private static final DateTimeFormatter FORMAT_HEURE =
            DateTimeFormatter.ofPattern("HH:mm");

    // Le semestre du conflit (pair ou impair).
    private final String semestre;

    // On garde les deux séances pour utiliser leurs getters.
    private final Seance seance1;
    private final Seance seance2;

    // Ici on reçoit directement les deux séances.
    public ConflitHoraire(String semestre, Seance seance1, Seance seance2) {
        // Si une séance est vide, on ne peut pas faire le conflit.
        if (seance1 == null || seance2 == null) {
            throw new IllegalArgumentException(
                    "Les deux séances sont obligatoires"
            );
        }

        // On enregistre le semestre et les deux séances.
        this.semestre = semestre;
        this.seance1 = seance1;
        this.seance2 = seance2;
    }

    // Ce constructeur sert pour les anciens appels.
    public ConflitHoraire(String semestre,
                          String classe,
                          JourSemaine jour,
                          LocalTime heureDebut1,
                          LocalTime heureFin1,
                          LocalTime heureDebut2,
                          LocalTime heureFin2,
                          int idSeance1,
                          int idSeance2) {
        // On crée les deux séances à partir des informations reçues.
        this(semestre,
                creerSeance(idSeance1, classe, jour, heureDebut1, heureFin1),
                creerSeance(idSeance2, classe, jour, heureDebut2, heureFin2));
    }

    // Ce constructeur sert quand on n'a pas le semestre.
    public ConflitHoraire(String classe,
                          JourSemaine jour,
                          LocalTime heureDebut1,
                          LocalTime heureFin1,
                          LocalTime heureDebut2,
                          LocalTime heureFin2,
                          int idSeance1,
                          int idSeance2) {
        this(null, classe, jour, heureDebut1, heureFin1,
                heureDebut2, heureFin2, idSeance1, idSeance2);
    }

    // Petite méthode pour créer une séance sans répéter le code.
    private static Seance creerSeance(int idSeance,
                                      String classe,
                                      JourSemaine jour,
                                      LocalTime heureDebut,
                                      LocalTime heureFin) {
        // On crée une séance vide puis on met les informations dedans.
        Seance seance = new Seance();
        seance.setIdSeance(idSeance);
        seance.setClasse(classe);
        seance.setJour(jour);
        seance.setHeureDebut(heureDebut);
        seance.setHeureFin(heureFin);

        // On retourne la séance remplie.
        return seance;
    }

    // Getter pour le semestre.
    public String getSemestre() {
        return semestre;
    }

    // Getter pour la première séance.
    public Seance getSeance1() {
        return seance1;
    }

    // Getter pour la deuxième séance.
    public Seance getSeance2() {
        return seance2;
    }

    // Ici on demande directement la classe à la séance.
    public String getClasse() {
        return seance1.getClasse();
    }

    // Ici on demande directement le jour à la séance.
    public JourSemaine getJour() {
        return seance1.getJour();
    }

    // Ici on demande directement l'heure de début de la séance 1.
    public LocalTime getHeureDebut1() {
        return seance1.getHeureDebut();
    }

    // Ici on demande directement l'heure de fin de la séance 1.
    public LocalTime getHeureFin1() {
        return seance1.getHeureFin();
    }

    // Ici on demande directement l'heure de début de la séance 2.
    public LocalTime getHeureDebut2() {
        return seance2.getHeureDebut();
    }

    // Ici on demande directement l'heure de fin de la séance 2.
    public LocalTime getHeureFin2() {
        return seance2.getHeureFin();
    }

    // Ici on demande directement l'id de la séance 1.
    public int getIdSeance1() {
        return seance1.getIdSeance();
    }

    // Ici on demande directement l'id de la séance 2.
    public int getIdSeance2() {
        return seance2.getIdSeance();
    }

    // On affiche le conflit d'une façon simple à lire.
    @Override
    public String toString() {
        return getClasse() + " : " + getJour() + " "
                + getHeureDebut1().format(FORMAT_HEURE) + "-"
                + getHeureFin1().format(FORMAT_HEURE) + " / "
                + getHeureDebut2().format(FORMAT_HEURE) + "-"
                + getHeureFin2().format(FORMAT_HEURE);
    }
}

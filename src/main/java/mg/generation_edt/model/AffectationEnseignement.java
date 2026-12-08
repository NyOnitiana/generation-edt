
package mg.generation_edt.model;

public class AffectationEnseignement {

    private Long id;
    private Professeur professeur;
    private Matiere matiere;
    private String niveau;
    private int nombreSeancesParSemaine;
    private int dureeSeanceMinutes;

    public AffectationEnseignement(
            Long id,
            Professeur professeur,
            Matiere matiere,
            String niveau,
            int nombreSeancesParSemaine,
            int dureeSeanceMinutes) {

        if (professeur == null || matiere == null || niveau == null
                || niveau.isBlank()) {
            throw new IllegalArgumentException(
                    "Professeur, matière et niveau obligatoires");
        }

        if (nombreSeancesParSemaine <= 0 || dureeSeanceMinutes <= 0) {
            throw new IllegalArgumentException(
                    "Le nombre et la durée des séances doivent être positifs");
        }

        this.id = id;
        this.professeur = professeur;
        this.matiere = matiere;
        this.niveau = niveau;
        this.nombreSeancesParSemaine = nombreSeancesParSemaine;
        this.dureeSeanceMinutes = dureeSeanceMinutes;
    }

    public Long getId() {
        return id;
    }

    public Professeur getProfesseur() {
        return professeur;
    }

    public Matiere getMatiere() {
        return matiere;
    }

    public String getNiveau() {
        return niveau;
    }

    public int getNombreSeancesParSemaine() {
        return nombreSeancesParSemaine;
    }

    public int getDureeSeanceMinutes() {
        return dureeSeanceMinutes;
    }
}

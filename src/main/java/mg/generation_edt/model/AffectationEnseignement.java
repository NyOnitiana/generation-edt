
package mg.generation_edt.model;
import mg.generation_edt.model.matiere.*;;;

public class AffectationEnseignement {

    private Long id;
    private IProfesseur professeur;
    private IMatiere matiere;
    private String niveau;
    private int nombreSeancesParSemaine;
    private int dureeSeanceMinutes;
    private float heureParSemaine;
    private int nombreSeancesMaxParSemaine;

    public AffectationEnseignement(
            Long id,
            IProfesseur professeur,
            IMatiere matiere,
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

        this.heureParSemaine = nombreSeancesParSemaine * dureeSeanceMinutes / 60f;
        this.nombreSeancesMaxParSemaine = nombreSeancesParSemaine;
    }

    public Long getId() {
        return id;
    }

    public IProfesseur getProfesseur() {
        return professeur;
    }

    public IMatiere getMatiere() {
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

    public float getHeureParSemaine() {
        return heureParSemaine;
    }

    public void setHeureParSemaine(float heureParSemaine) {
        this.heureParSemaine = heureParSemaine;
    }

    public int getNombreSeancesMaxParSemaine() {
        return nombreSeancesMaxParSemaine;
    }

    public void setNombreSeancesMaxParSemaine(int nombreSeancesMaxParSemaine) {
        this.nombreSeancesMaxParSemaine = nombreSeancesMaxParSemaine;
    }
}

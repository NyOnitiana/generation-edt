
package mg.generation_edt.model;

public class Matiere {

    private Long id;
    private String nom;
    private int dureeMinutes;
    private int nombreSeancesParSemaine;

    public Matiere(Long id, String nom, int dureeMinutes,
                   int nombreSeancesParSemaine) {
        this.id = id;
        this.nom = nom;
        this.dureeMinutes = dureeMinutes;
        this.nombreSeancesParSemaine = nombreSeancesParSemaine;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public int getDureeMinutes() {
        return dureeMinutes;
    }

    public int getNombreSeancesParSemaine() {
        return nombreSeancesParSemaine;
    }
}

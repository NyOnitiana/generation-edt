
package mg.generation_edt.model;

public class Groupe {

    private Long id;
    private String nom;
    private int effectif;

    public Groupe(Long id, String nom, int effectif) {
        this.id = id;
        this.nom = nom;
        this.effectif = effectif;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public int getEffectif() {
        return effectif;
    }
}

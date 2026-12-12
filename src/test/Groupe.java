
package mg.generation_edt.model;

public class Groupe {

    private Long id;
    private String nom;
    private String niveau;
    private int effectif;

    public Groupe(Long id, String nom, String niveau, int effectif) {
        this.id = id;
        this.nom = nom;
        this.niveau = niveau;
        this.effectif = effectif;
    }
    public String getNiveau(){
        return niveau;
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

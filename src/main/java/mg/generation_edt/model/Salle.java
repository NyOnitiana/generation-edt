
package mg.generation_edt.model;

public class Salle {

    private Long id;
    private String nom;
    private int capacite;
    private TypeSalle type;
    private boolean disponible;

    public Salle(Long id, String nom, int capacite,
                 TypeSalle type, boolean disponible) {
        this.id = id;
        this.nom = nom;
        this.capacite = capacite;
        this.type = type;
        this.disponible = disponible;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public int getCapacite() {
        return capacite;
    }

    public TypeSalle getType() {
        return type;
    }

    public boolean isDisponible() {
        return disponible;
    }
}

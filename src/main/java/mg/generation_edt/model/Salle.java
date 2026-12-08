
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

    public int getIdSalle() {
        return id == null ? 0 : id.intValue();
    }

    public void setIdSalle(int idSalle) {
        this.id = (long) idSalle;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public TypeSalle getType() {
        return type;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public String getStatut() {
        return disponible ? "DISPONIBLE" : "INDISPONIBLE";
    }

    public void setStatut(String statut) {
        if (statut == null) {
            throw new IllegalArgumentException("Statut obligatoire");
        }

        if ("DISPONIBLE".equalsIgnoreCase(statut)) {
            this.disponible = true;
        } else if ("INDISPONIBLE".equalsIgnoreCase(statut)) {
            this.disponible = false;
        } else {
            throw new IllegalArgumentException("Statut invalide : " + statut);
        }
    }
}

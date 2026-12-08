package mg.generation_edt.model;

public class Salle {

    private int idSalle;
    private String nom;
    private int capacite;
    private String statut;

    public Salle(int idSalle, String nom, int capacite, String statut) {
        this.idSalle = idSalle;
        this.nom = nom;
        this.capacite = capacite;
        this.statut = statut;
    }


       public int getIdSalle() {
        return idSalle;
    }

    public void setIdSalle(int idSalle) {
        this.idSalle = idSalle;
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

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}

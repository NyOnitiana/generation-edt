package mg.generation_edt.model;

import java.time.LocalTime;

public class Proposition {

    private Long idSeance;
    private String matiere;
    private String classe;
    private String salle;
    private JourSemaine jour;
    private LocalTime heureDebut;
    private LocalTime heureFin;
    private String statut;

    public Proposition() {
    }

    public Long getIdSeance() {
        return idSeance;
    }

    public String getMatiere() {
        return matiere;
    }

    public String getClasse() {
        return classe;
    }

    public String getSalle() {
        return salle;
    }

    public JourSemaine getJour() {
        return jour;
    }

    public LocalTime getHeureDebut() {
        return heureDebut;
    }

    public LocalTime getHeureFin() {
        return heureFin;
    }

    public String getStatut() {
        return statut;
    }
    
    public void setIdSeance( Long paramIdSeance ) {
        idSeance = paramIdSeance;
    }
    
    public void setMatiere( String paramMatiere ) {
        matiere = paramMatiere;
    }
    
    public void setClasse( String paramClasse ) {
        classe = paramClasse;
    }
    
    public void setSalle( String paramSalle ) {
        salle = paramSalle;
    }
    
    public void setJour( JourSemaine paramJour ) {
        jour = paramJour;
    }
    
    public void setHeureDebut( LocalTime paramHeureDebut ) {
        heureDebut = paramHeureDebut;
    }
    
    public void setHeureFin( LocalTime paramHeureFin ) {
        heureFin = paramHeureFin;
    }
    
    public void setStatut( String paramStatut ) {
        statut = paramStatut;
    }
    
}
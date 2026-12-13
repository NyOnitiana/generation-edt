package mg.generation_edt.model;

import java.util.ArrayList;
import java.util.List;

public class EmploiDuTemps {

    private Long id;
    private Classe classe;
    private String anneeScolaire;
    private String semestre;
    private List<Seance> seances;

    public EmploiDuTemps(Long id, Classe classe, String anneeScolaire, String semestre) {
        this.id = id;
        this.classe = classe;
        this.anneeScolaire = anneeScolaire;
        this.semestre = semestre;
        this.seances = new ArrayList<>();
    }

    public void ajouterSeance(Seance seance) {
        if (seance != null) {
            this.seances.add(seance);
        }
    }

    public void supprimerSeance(Seance seance) {
        this.seances.remove(seance);
    }

    public List<Seance> getSeances() {
        return seances;
    }

    public List<Seance> getSeancesParJour(JourSemaine jour) {
        List<Seance> resultat = new ArrayList<>();
        for (Seance seance : seances) {
            Creneau creneau = seance.getCreneauObjet();
            if (creneau != null && creneau.getJour() == jour) {
                resultat.add(seance);
            }
        }
        return resultat;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Classe getClasse() {
        return classe;
    }

    public void setClasse(Classe classe) {
        this.classe = classe;
    }

    public String getAnneeScolaire() {
        return anneeScolaire;
    }

    public void setAnneeScolaire(String anneeScolaire) {
        this.anneeScolaire = anneeScolaire;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public void setSeances(List<Seance> seances) {
        this.seances = seances;
    }
}

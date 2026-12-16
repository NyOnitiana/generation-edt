package mg.generation_edt.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EmploiDuTemps
{
    private int idEdt;
    private int idClasse;
    private int idSemestre;
    private String nomSemestre;
    private String anneeScolaire;
    private LocalDateTime dateGeneration;
    private String statut;
    private List<Seance> seances = new ArrayList<>();

    public int getIdEdt()
    {
        return idEdt;
    }

    public void setIdEdt(int idEdt)
    {
        this.idEdt = idEdt;
    }

    public int getIdClasse()
    {
        return idClasse;
    }

    public void setIdClasse(int idClasse)
    {
        this.idClasse = idClasse;
    }

    public int getIdSemestre()
    {
        return idSemestre;
    }

    public void setIdSemestre(int idSemestre)
    {
        this.idSemestre = idSemestre;
    }

    public String getNomSemestre()
    {
        return nomSemestre;
    }

    public void setNomSemestre(String nomSemestre)
    {
        this.nomSemestre = nomSemestre;
    }

    public String getAnneeScolaire()
    {
        return anneeScolaire;
    }

    public void setAnneeScolaire(String anneeScolaire)
    {
        this.anneeScolaire = anneeScolaire;
    }

    public LocalDateTime getDateGeneration()
    {
        return dateGeneration;
    }

    public void setDateGeneration(LocalDateTime dateGeneration)
    {
        this.dateGeneration = dateGeneration;
    }

    public String getStatut()
    {
        return statut;
    }

    public void setStatut(String statut)
    {
        this.statut = statut;
    }

    public List<Seance> getSeances()
    {
        return seances;
    }

    public void setSeances(List<Seance> seances)
    {
        this.seances = seances == null ? new ArrayList<>() : seances;
    }
}

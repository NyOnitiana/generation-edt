package mg.generation_edt.model;

import java.time.LocalDate;

public class Semestre 
{

    private Long idSemestre;
    private TypeSemestre nom;
    private LocalDate dateDebut;
    private LocalDate dateFin;

    public Semestre(Long idSemestre, TypeSemestre nom, LocalDate dateDebut, LocalDate dateFin) 
    {
        if (nom == null || dateDebut == null || dateFin == null) 
        {
            throw new IllegalArgumentException("Les informations du semestre sont obligatoires");
        }

        if (dateDebut.isAfter(dateFin)) 
        {
            throw new IllegalArgumentException("La date de début doit être antérieure à la date de fin");
        }

        this.idSemestre = idSemestre;
        this.nom = nom;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }

    public Long getIdSemestre() 
    {
        return idSemestre;
    }

    public TypeSemestre getNom() 
    {
        return nom;
    }

    public LocalDate getDateDebut() 
    {
        return dateDebut;
    }

    public LocalDate getDateFin() 
    {
        return dateFin;
    }
}

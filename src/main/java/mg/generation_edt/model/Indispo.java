package mg.generation_edt.model;

import java.sql.SQLException;
import java.util.List;

import mg.generation_edt.dao.ISeanceDAO;
import mg.generation_edt.dao.SeanceDAOImpl;

public class Indispo
{
    //Le professeur qui demande une indisponibilité
    private IProfesseur Prof;
    //Les jour ou il sera absent
    private List<Seance> Seances;

    public Indispo()
    {
    }

    //Declaration des indisponibilitées du prof
    public boolean declare() throws SQLException
    {
        boolean reponse;
        ISeanceDAO profSeanceDAO = new SeanceDAOImpl();
        List<Seance> profSeance = profSeanceDAO.findByProf(Prof.getId());


        reponse = false;



        return reponse;
    }

    public void setProf(IProfesseur prof)
    {
        Prof = prof;
    }

    public void setJour(List<Seance> seances)
    {
        Seances = seances;
    }

    public IProfesseur getProf()
    {
        return Prof;
    }

    public List<Seance> getJourSemaine()
    {
        return Seances;
    }
}
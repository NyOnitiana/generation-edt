package mg.generation_edt.model;

import java.sql.SQLException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
        if (Prof == null || Seances == null || Seances.isEmpty())
        {
            return false;
        }

        ISeanceDAO profSeanceDAO = new SeanceDAOImpl();
        List<Seance> profSeance = profSeanceDAO.findByProf(Prof.getId());
        Set<Integer> idsProf = new HashSet<>();
        for (Seance seance : profSeance)
        {
            idsProf.add(seance.getIdSeance());
        }

        Set<Integer> idsDemandes = new HashSet<>();
        for (Seance seance : Seances)
        {
            if (seance == null
                    || !idsProf.contains(seance.getIdSeance())
                    || !idsDemandes.add(seance.getIdSeance()))
            {
                return false;
            }
        }
        return true;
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
package mg.generation_edt.model.matiere;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import mg.generation_edt.exception.MatiereException;
import mg.generation_edt.util.DBConnection;

public class MatiereImpl implements IMatiere
{
    private static final int HEURES_PAR_CREDIT = 10;

    private int id;
    private String nom;
    private int credit;
    private String niveau;
    private String classe;
    private float heure_par_semaine;
    private int nb_seance_par_semaine;
    private float heure_par_seance;

    public MatiereImpl(String nom, int credit, String niveau, String classe, String semestre)
            throws MatiereException
    {
        this.setNom(nom);
        this.setCredit(credit);
        this.setNiveau(niveau);
        this.setClasse(classe);
        this.setHeure_par_semaine(semestre);
        this.setNb_seance_par_semaine();
    }

    public MatiereImpl(String nom, int credit, String niveau, String classe) throws MatiereException
    {
        this.setNom(nom);
        this.setCredit(credit);
        this.setNiveau(niveau);
        this.setClasse(classe);
    }

    public void setHeure_par_semaine(float heure)
    {
        this.heure_par_semaine = heure;
    }

    public void setNb_seance_par_semaine(int nb)
    {
        this.nb_seance_par_semaine = nb;
    }

    @Override
    public void setId(int id)
    {
        this.id = id;
    }

    @Override
    public void setNom(String nom)
    {
        this.nom = nom;
    }

    @Override
    public void setCredit(int credit) throws MatiereException
    {
        if (credit <= 0 || credit > 9)
        {
            throw new MatiereException("credit invalide");
        }
        this.credit = credit;
    }

    @Override
    public void setNiveau(String niveau) throws MatiereException
    {
        if (!niveau.equals("L1") && !niveau.equals("L2") && !niveau.equals("L3")
                && !niveau.equals("M1") && !niveau.equals("M2"))
        {
            throw new MatiereException("niveau invalide");
        }
        this.niveau = niveau;
    }

    @Override
    public void setClasse(String classe)
    {
        this.classe = classe;
    }

    @Override
    public void setHeure_par_semaine(String semestre) throws MatiereException
    {
        if (!"pair".equals(semestre) && !"impair".equals(semestre))
        {
            throw new MatiereException("semestre invalide");
        }

        // Barème : fréquence selon le crédit
        float heureParSemaine;
        if (credit >= 1 && credit <= 3)
        {
            heureParSemaine = 2f;
        }
        else if (credit >= 4 && credit <= 6)
        {
            heureParSemaine = 4f;
        }
        else if (credit >= 7 && credit <= 9)
        {
            heureParSemaine = 6f;
        }
        else
        {
            throw new MatiereException("credit invalide");
        }

        try (Connection connection = DBConnection.getConnection())
        {
            LocalDate debut;
            LocalDate fin;

            String sqlSemestre = "SELECT date_debut, date_fin FROM SEMESTRE WHERE nom = ?";
            try (PreparedStatement statement = connection.prepareStatement(sqlSemestre))
            {
                statement.setString(1, semestre);
                try (ResultSet resultSet = statement.executeQuery())
                {
                    if (!resultSet.next())
                    {
                        throw new MatiereException("semestre introuvable");
                    }
                    debut = resultSet.getDate("date_debut").toLocalDate();
                    fin = resultSet.getDate("date_fin").toLocalDate();
                }
            }

            Set<LocalDate> feries = new HashSet<>();
            String sqlFeries = "SELECT date_ferie FROM JOUR_FERIE WHERE date_ferie BETWEEN ? AND ?";
            try (PreparedStatement statement = connection.prepareStatement(sqlFeries))
            {
                statement.setDate(1, Date.valueOf(debut));
                statement.setDate(2, Date.valueOf(fin));
                try (ResultSet resultSet = statement.executeQuery())
                {
                    while (resultSet.next())
                    {
                        feries.add(resultSet.getDate("date_ferie").toLocalDate());
                    }
                }
            }

            int jours = 0;
            for (LocalDate courant = debut; !courant.isAfter(fin); courant = courant.plusDays(1))
            {
                DayOfWeek jour = courant.getDayOfWeek();
                if (jour == DayOfWeek.SATURDAY
                        || jour == DayOfWeek.SUNDAY
                        || feries.contains(courant))
                {
                    continue;
                }
                jours++;
            }

            if (jours == 0)
            {
                throw new MatiereException("periode sans jour enseignable");
            }

            float semainesDispo = jours / 5f;
            float volume = credit * HEURES_PAR_CREDIT;
            float semainesNecessaires = volume / heureParSemaine;

            // doit finir avant (ou à) la fin du semestre
            if (semainesNecessaires > semainesDispo)
            {
                heureParSemaine = volume / semainesDispo;
                if (heureParSemaine > 12f)
                {
                    throw new MatiereException("impossible de terminer avant la fin du semestre");
                }
            }

            this.heure_par_semaine = Math.round(heureParSemaine * 100f) / 100f;
        }
        catch (SQLException exception)
        {
            throw new MatiereException("lecture du semestre impossible : " + exception.getMessage());
        }
    }

    @Override
    public void setNb_seance_par_semaine() throws MatiereException
    {
        if (heure_par_semaine <= 0)
        {
            throw new MatiereException("heure par semaine invalide");
        }

        int nb = (int) Math.ceil(heure_par_semaine / 4f);
        if (nb < 1)
        {
            nb = 1;
        }
        if (nb > 3)
        {
            throw new MatiereException("charge horaire trop elevee pour 3 seances");
        }

        float heureParSeance = heure_par_semaine / nb;
        if (heureParSeance < 1 || heureParSeance > 4)
        {
            throw new MatiereException("heure par seance hors limites");
        }

        this.nb_seance_par_semaine = nb;
        this.heure_par_seance = heureParSeance;
    }

    @Override
    public int getId()
    {
        return id;
    }

    @Override
    public String getNom()
    {
        return nom;
    }

    @Override
    public int getCredit()
    {
        return credit;
    }

    @Override
    public String getNiveau()
    {
        return niveau;
    }

    @Override
    public String getClasse()
    {
        return classe;
    }

    @Override
    public float getHeure_par_semaine()
    {
        return heure_par_semaine;
    }

    @Override
    public int getNb_seance_par_semaine()
    {
        return nb_seance_par_semaine;
    }

    @Override
    public int getDuree_seance_minutes()
    {
        return Math.round(heure_par_seance * 60);
    }
}
package mg.generation_edt.model;

public class Indispo 
{
    private IProfesseur Prof;
    private JourSemaine Jour;

    public Indispo()
    {
    }

    public void decalre()
    {

    }

    public void setProf(IProfesseur prof)
    {
        Prof = prof;
    }

    public void setJour(JourSemaine jour)
    {
        Jour = jour;
    }

    public IProfesseur getProf()
    {
        return Prof;
    }

    public JourSemaine getJourSemaine()
    {
        return Jour;
    }
}
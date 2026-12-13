package mg.generation_edt.model;

public class IndispoImpl implements  IIndispo 
{
    private IProfesseur Prof;
    private JourSemaine Jour;

    public IndispoImpl()
    {
    }

    @Override
    public void decalre()
    {

    }

    @Override
    public void setProf(IProfesseur prof)
    {
        Prof = prof;
    }

    @Override
    public void setJour(JourSemaine jour)
    {
        Jour = jour;
    }

    @Override
    public IProfesseur getProf()
    {
        return Prof;
    }

    @Override
    public JourSemaine getJourSemaine()
    {
        return Jour;
    }
}
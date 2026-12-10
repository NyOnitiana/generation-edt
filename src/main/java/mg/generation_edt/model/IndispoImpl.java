package mg.generation_edt.model;

import mg.generation_edt.model.ProfeseurImpl;

public class IndispoImpl implements  IIndispo
{
    private ProfeseurImpl Prof;
    private JourSemaine Jour;

    public IndispoImpl()
    {
    }

    public void decalre()
    {

    }
    public void setProf(ProfeseurImpl prof)
    {
        Prof = prof;
    }
    public void setJour(JourSemaine jour)
    {
        Jour = jour;
    }
    public ProfeseurImpl getProf()
    {
        return Prof;
    }
    public JourSemaine getJourSemaine()
    {
        return Jour;
    }
}
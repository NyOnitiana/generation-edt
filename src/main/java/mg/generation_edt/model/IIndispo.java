package mg.generation_edt.model;

import mg.generation_edt.model.ProfeseurImpl;
import mg.generation_edt.model.JourSemaine;

public interface IIndispo
{
    void decalre();
    void setProf(ProfeseurImpl prof);
    void setJour(JourSemaine jour);
    ProfeseurImpl getProf();
    JourSemaine getJourSemaine();
}
package mg.generation_edt.model;

public interface IIndispo
{
    void decalre();
    void setProf(IProfesseur prof);
    void setJour(JourSemaine jour);
    IProfesseur getProf();
    JourSemaine getJourSemaine();
}
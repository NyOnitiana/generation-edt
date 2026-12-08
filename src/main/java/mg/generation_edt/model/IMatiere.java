package mg.generation_edt.model;

import mg.generation_edt.exception.MatiereException;

public interface IMatiere 
{
    void setNom(String nom);
    void setCredit(int credit) throws MatiereException;
    void setClasse(String classe) throws MatiereException;
    String getNom();
    int getCredit();
    String getClasse();
}
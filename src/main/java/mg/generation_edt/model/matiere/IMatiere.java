package mg.generation_edt.model.matiere;

import mg.generation_edt.exception.MatiereException;

public interface IMatiere
{
    void setNom(String nom);
    void setCredit(int credit) throws MatiereException;
    void setNiveau(String niveau) throws MatiereException;
    void setClasse(String classe);
    void setId(int id);
    void setHeure_par_semaine(String semestre) throws MatiereException;
    void setNb_seance_par_semaine() throws MatiereException;

    int getId();
    String getNom();
    int getCredit();
    String getNiveau();
    String getClasse();
    float getHeure_par_semaine();
    int getNb_seance_par_semaine();
    int getDuree_seance_minutes();
}
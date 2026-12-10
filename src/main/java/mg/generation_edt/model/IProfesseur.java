package mg.generation_edt.model;

public interface IProfesseur 
{
    void setId(String id);
    void setNom(String nom);
    void setPrenom(String prenom);
    void setEmail(String email);
    String getId();
    String getNom();
    String getPrenom();
    String getEmail();
}

package mg.generation_edt.model;

public interface IProfesseur 
{
    void setId(String id);
    void setNom(String nom);
    void setPrenom(String prenom);
    void setEmail(String email);
    void setPassword(String Password);
    String getId();
    String getNom();
    String getPrenom();
    String getEmail();
    String getPassword();
}

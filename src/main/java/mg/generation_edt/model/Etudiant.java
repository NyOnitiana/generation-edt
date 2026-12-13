package mg.generation_edt.model;

public class Etudiant
{
    private String idEtudiant;
    private String nom;
    private String prenom;
    private String email;
    private Integer idClasse;

    public Etudiant()
    {

    }
    public Etudiant(String idEtudiant,String nom,String prenom, String email ,Integer idClasse)
    {
        this.idEtudiant =idEtudiant;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.idClasse = idClasse;
    }

    public String getIdEtudiant() 
    {
        return(idEtudiant);
    }

    public void setIdEtudiant(String idEtudiant) 
    {
        this.idEtudiant = idEtudiant;
    }

    public String getNom() 
    {
        return(nom);
    }

     public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() 
    {
        return(prenom);
    }

    public void setPrenom(String prenom) 
    {     
        this.prenom = prenom;
    }

    public String getEmail() 
    {
        return(email);
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public Integer getIdClasse() 
    {
        return(idClasse);
    }

    public void setIdClasse(Integer idClasse) 
    {
        this.idClasse = idClasse;
    }
}
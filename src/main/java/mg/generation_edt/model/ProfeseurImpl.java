package mg.generation_edt.model;

public class ProfeseurImpl implements IProfesseur
{
<<<<<<< HEAD
    private String nom, prenom, email, id;
    
    public ProfeseurImpl(String id, String nom, String prenom, String email)
=======
    private String nom, prenom, email, id, password;
    
    public ProfeseurImpl(String id, String nom, String prenom, String email, String password)
>>>>>>> develop
    {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
<<<<<<< HEAD
    }

    @Override
=======
        this.password = password;
    }

    @Override
    public void setPassword(String Password)
    {
        this.password = Password;
    }
    @Override
>>>>>>> develop
    public void setId(String id)
    {
        this.id = id;
    }

    @Override
    public void setNom(String nom)
    {
        this.nom = nom;
    }

    @Override
    public void setPrenom(String prenom)
    {
        this.prenom = prenom;
    }

    @Override
    public void setEmail(String email)
    {
        this.email = email;
    }

    @Override
    public String getId()
    {
        return id;
    }

    @Override
    public String getNom()
    {
        return nom;
    }

    @Override
    public String getPrenom()
    {
        return prenom;
    }

    @Override
    public String getEmail()
    {
        return email;
    }
<<<<<<< HEAD
=======

    @Override
    public String getPassword()
    {
        return password;
    }
>>>>>>> develop
}

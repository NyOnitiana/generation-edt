package mg.generation_edt.model;

public class Classe 
{
    private Integer idClasse;
    private String nom;
    private String niveau;
    private int effectif;

    public Classe()
    {

    }
    public Classe(Integer idClasse, String nom, String niveau, int effectif) 
    {
        this.idClasse = idClasse;
        this.nom = nom;
        this.niveau = niveau;
        this.effectif = effectif;
    }

    public Integer getIdClasse() 
    {
        return (idClasse);
    }

    public void setIdClasse(Integer idClasse) 
    {
        this.idClasse = idClasse;
    }

    public String getNom() 
    {
        return (nom);
    }

    public void setNom(String nom)
    {
        this.nom = nom;
    }

    public String getNiveau() 
    {
        return (niveau);
    }

    public void setNiveau(String niveau) 
    {
        this.niveau = niveau;
    }

    public int getEffectif() 
    {
        return effectif;
    }

    public void setEffectif(int effectif) 
    {
        this.effectif = effectif;
    }

}

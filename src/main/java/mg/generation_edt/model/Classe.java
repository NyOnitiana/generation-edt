package mg.generation_edt.model;

public class Classe
{
    private Integer idClasse;
    private String nom;
    private String niveau;

    public Classe() 
    {

    }
    public Classe(Integer idClasse, String nom, String niveau)
    {
        this.idClasse =idClasse;
        this.nom =nom;
        this.niveau = niveau;
    }

    public Integer getIdClasse()
    {
        return(idClasse);
    }

    public void setIdClasse(Integer idClasse)
    {
        this.idClasse = idClasse;
    }

    public String getNom()
    {
        return(nom);
    }
    public void setNom(String nom)
    {
        this.nom =nom;
    }

    public String getNiveau()
    {
        return(niveau);
    }

    public void setNiveau(String niveau)
    {
        this.niveau = niveau;
    }


}
package mg.generation_edt.model.admin;

public class AdminImpl implements IAdmin
{
    private String id, identifiant, mdpHashe;

    public AdminImpl(String id, String identifiant, String mdpHashe)
    {
        this.id = id;
        this.identifiant = identifiant;
        this.mdpHashe = mdpHashe;
    }
    public void setId(String id)    
    {
        this.id = id;
    }

    public void setIdentifiant(String identifiant)
    {
        this.identifiant = identifiant;
    }

    public void setMdpHashe(String mdpHashe)
    {
        this.mdpHashe = mdpHashe;
    }

    public String getId()
    {
        return id;
    }

    public String getIdentifiant()
    {
        return identifiant;
    }

    public String getMdpHashe()
    {
        return mdpHashe;
    }
}

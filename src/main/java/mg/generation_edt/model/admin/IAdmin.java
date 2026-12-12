package mg.generation_edt.model.admin;

public interface IAdmin 
{
    void setId(String id);
    void setIdentifiant(String identifiant);
    void setMdpHashe(String mdp_hashe);
    String getId();
    String getIdentifiant();
    String getMdpHashe();
}

package mg.generation_edt.model;

import mg.generation_edt.exception.MatiereException;

public class MatiereImpl implements IMatiere
{
	private String nom;
    private int credit;
    private String classe;

	public MatiereImpl(String nom,int credit) throws MatiereException
	{
		this.setNom(nom);
		this.setCredit(credit);
	}
	
	@Override
	public void setNom(String nom)
	{
		this.nom = nom;
	}
	
	@Override
	public void setCredit(int credit) throws MatiereException
	{
		if(credit <= 0 || credit > 9)
		{
			throw new MatiereException("credit invalide");
		}
		this.credit = credit;
	}
	
	@Override
	public void setClasse(String classe) throws MatiereException
	{
		if(!classe.equals("L1") && !classe.equals("L2") && !classe.equals("L3") && !classe.equals("M1") && !classe.equals("M2"))
		{
			throw new MatiereException("classe invalide");
		}
		this.classe = classe;
	}
	
	@Override
	public String getNom()
	{
		return nom;
	}
	
	@Override
	public int getCredit()
	{
		return credit;
	}
	
	@Override
	public String getClasse()
	{
		return classe;
	}
}
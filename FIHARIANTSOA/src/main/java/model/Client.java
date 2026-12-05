package model;

import exception.ClientException;

public class Client {
	int id;
	private String nom;
	private String telephone;
	private String adresse;
	
	public Client() {
		
	}
	
	public Client(int id, String nom, String telephone, String adresse) throws ClientException {
		if(id < 0) throw new ClientException("ID client négatif non validé !");
		this.id = id;
		
		if(nom.isBlank() || nom == null) throw new ClientException("Nom du client vide non validé !");
		this.nom = nom;
		
		if(telephone == null || telephone.length() != 10 || !telephone.startsWith("0")) throw new ClientException("Numéro télephone du client non validé !");
		this.telephone = telephone;
		
		if(adresse ==null || adresse.isBlank() ) throw new ClientException("Adresse de client vide non validé !");
		this.adresse = adresse;
	}
	
	public void setId(int id) throws ClientException{
		if(id < 0) throw new ClientException("ID client négatif non validé !");
		this.id = id;
	}
	
	public void setNom(String nom) throws ClientException{
		if(nom.isBlank() || nom == null) throw new ClientException("Nom du client vide non validé !");
		this.nom = nom;
	}
	
	public void setTelephone(String telephone) throws ClientException{
		if(telephone == null || telephone.length() != 10 || !telephone.startsWith("03")) throw new ClientException("Numéro télephone du client non validé !");
		this.telephone = telephone;
	}
	
	public void setAdresse(String adresse) throws ClientException{
		if(adresse ==null || adresse.isBlank() ) throw new ClientException("Adresse de client vide non validé !");
		this.adresse = adresse;
	}
	
	public int getId() {
		return id;
	}
	
	public String getNom() {
		return nom;
	}
	
	public String getTelephone() {
		return telephone;
	}
	
	public String getAdresse() {
		return adresse;
	}
}

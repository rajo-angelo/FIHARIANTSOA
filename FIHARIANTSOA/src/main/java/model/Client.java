package model;

import java.util.ArrayList;

import exception.ClientException;

public class Client {
	int id;
	private String nom;
	private String telephone;
	private String adresse;
	private ArrayList<Commande> commandes;
	private double montant_payee;
	private double montants_totaux;
	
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
	
	public void setCommandes(ArrayList<Commande> commandes) throws ClientException {
		if(commandes == null || commandes.isEmpty()) throw new ClientException("Commande vide de client invalide !");
		this.commandes = commandes;
	}
	
	public ArrayList<Commande> getCommandes(){
		return commandes;
	}
	
	public void setMontantPaye(double montant_payee) throws ClientException {
		if( montant_payee < 0 ) throw new ClientException("Le dete de client doit etre supperieur ou egal 0 ");
		this.montant_payee = montant_payee;
	}
	
	public double getMontantPaye() {
		return montant_payee;
	}
	
	public void setMontantsTotaux(double montant) throws ClientException {
		if( montant < 0 ) throw new ClientException("Le montant totale de client doit etre supperieur ou egal 0 ");
		this.montants_totaux = montant;
	}
	
	public double MontantTotal() throws ClientException {
		if(commandes == null || commandes.isEmpty()) throw new ClientException("Client n'a aucun commande !");
		double total = 0;
		for(Commande commande : commandes) {
			total += commande.getMontantTotal();
		}	
		return Math.round(total * 100.0) / 100.0;
	}
	
	public double MontantPaye() throws ClientException {
		if(commandes == null || commandes.isEmpty()) throw new ClientException("Client n'a aucun commande !");
		double total = 0;
		for(Commande commande : commandes) {
			total += commande.getMontantPayee();
		}	
		return Math.round(total * 100.0) / 100.0;
	}
}

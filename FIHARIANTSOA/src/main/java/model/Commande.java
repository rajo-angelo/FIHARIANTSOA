package model;

import java.util.ArrayList;

import exception.CommandeException;

public class Commande {
	private int id;
	private Client client;
	private String date_commande;
	private double montant_total;
	private String statut;
	private String mode_paiement;
	private String date_livraison;
	private String statut_paiement;
	private double montant_payee;
	private ArrayList<LigneCommande> lignesCommande;
	
	public Commande() {
		
	}
	
	public Commande(int id, Client client, String date_commande, double montant_total, String statut, String mode_paiement) throws CommandeException{
		if(id<0) throw new CommandeException("l'ID doit etre un entier positive !");
		this.id = id;
		
		if(date_commande == null || date_commande.isBlank()) throw new CommandeException("Commande n'ayant pas de date sera non validee !");
		this.date_commande = date_commande;
		
		if(client== null) throw new CommandeException("Le commande n'ayant pas de client sera invalide !");
		this.client = client;
		
		if(montant_total<=0) throw new CommandeException("Montant total d'un commande n'est pas validee !");
		this.montant_total = montant_total;
		
		if(statut==null || statut.isBlank()) throw new CommandeException("Commande sans statut n'est pas validee");
		this.statut = statut;
		
		if(mode_paiement==null || mode_paiement.isBlank()) throw new CommandeException("Mode de paiement vide");
		this.mode_paiement = mode_paiement;
						
	}
	
	public Commande(int id, String date_commande, double montant_total, String statut, String mode_paiement) throws CommandeException{
		if(id<0) throw new CommandeException("l'ID doit etre un entier positive !");
		this.id = id;
		
		if(date_commande == null || date_commande.isBlank()) throw new CommandeException("Commande n'ayant pas de date sera non validee !");
		this.date_commande = date_commande;
		
		
		if(montant_total<=0) throw new CommandeException("Montant total d'un commande n'est pas validee !");
		this.montant_total = montant_total;
		
		if(statut==null || statut.isBlank()) throw new CommandeException("Commande sans statut n'est pas validee");
		this.statut = statut;
		
		if(mode_paiement==null || mode_paiement.isBlank()) throw new CommandeException("Mode de paiement vide");
		this.mode_paiement = mode_paiement;
						
	}
	
	public void setMontantPayee(double montant) throws CommandeException{
		if(montant<0) throw new CommandeException("Montant payée invalide !");
		this.montant_payee = montant;
	}
	
	public void setId(int id) throws CommandeException{
		if(id<0) throw new CommandeException("l'ID doit etre un entier positive !");
		this.id = id;
	}
	
	public void setClient(Client client) throws CommandeException{
		if(client== null) throw new CommandeException("Le commande n'ayant pas de client sera invalide !");
		this.client = client;
	}
	
	public void setDateCommande(String date_commande) throws CommandeException{
		if(date_commande == null || date_commande.isBlank()) throw new CommandeException("Commande n'ayant pas de date sera non validee !");
		this.date_commande = date_commande;
	}
	
	public void setMontantTotal(double montant_total) throws CommandeException{
		if(montant_total<=0) throw new CommandeException("Montant total d'un commande n'est pas validee !");
		this.montant_total = montant_total;
	}
	
	public void setStatut(String statut) throws CommandeException{
		if(statut==null || statut.isBlank()) throw new CommandeException("Commande sans statut n'est pas validee");
		this.statut = statut;
	}
	
	public void setStatutPaiement(String statut) throws CommandeException{
		if(statut==null || statut.isBlank()) throw new CommandeException("Statut de paiment  invalide");
		this.statut_paiement = statut;
	}
	
	public void setModePaiment(String mode_paiement) throws CommandeException{
		if(mode_paiement==null || mode_paiement.isBlank()) throw new CommandeException("Mode de paiement vide");
		this.mode_paiement = mode_paiement;
	}
	
	public void setDateLivraison(String date_livraison) throws CommandeException{
		if(date_livraison== null || date_livraison.isBlank()) throw new CommandeException("Date de livraison vide !");
		this.date_livraison = date_livraison;
	}
	
	public void setLigneCommande(ArrayList<LigneCommande> lignesCommande) throws CommandeException{
		if(lignesCommande == null || lignesCommande.isEmpty()) throw new CommandeException("lignes commande vide !");
		this.lignesCommande = lignesCommande;
	}
	
	
	public int getId() {
		return id;
	}
	
	public Client getClient() {
		return client;
	}
	
	public String getDateCommande() {
		return date_commande;
	}
	
	public double getMontantTotal() {
		return montant_total;
	}
	
	public String getStatut() {
		return statut;
	}
	
	public String getModePaiement() {
		return mode_paiement;
	}
	
	public ArrayList<LigneCommande> getLignesCommande(){
		return lignesCommande;
	}
	
	public String getDateLivraison() {
		return date_livraison;
	}
	
	public double getMontantPayee() {
		return montant_payee;
	}
	
	public String getStatutPaiement() {
		return statut_paiement;
	}
	
	public void mise_a_jour_status() {
		if(montant_payee==montant_total) statut_paiement = "payée";
		else if(montant_payee== 0) statut_paiement = "non_payée";
		else statut_paiement = "partiellement";
	}
	
	public void payer(double valeur) throws CommandeException {
		if(montant_payee + valeur > montant_total) throw new CommandeException("Le montant à depasse le credit reste !");
		if( valeur <= 0 ) throw new CommandeException("Le valeur invalide pour le payement !");
		montant_payee += valeur;
		mise_a_jour_status();
	}
	
}

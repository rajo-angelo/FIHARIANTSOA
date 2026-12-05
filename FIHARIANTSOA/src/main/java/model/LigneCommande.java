package model;

import exception.LigneCommandeException;

public class LigneCommande {
	private int id;
	private int quantite;
	private double prix;
	private Produit produit;
	
	public LigneCommande() {}
	
	public LigneCommande(int id, Produit produit, int quantite, double prix) throws LigneCommandeException {
		if(id < 0) throw new LigneCommandeException("l'ID de ligne commande doit etre entier positif !");
		this.id = id;
		
		if(produit == null) throw new LigneCommandeException("Aucun produit commandé !");
		this.produit = produit;
		
		if(quantite <= 0) throw new LigneCommandeException("La quantité de produit à commandée faut superieur à 0 !");
		this.quantite = quantite;
		
		if(prix<0) throw new LigneCommandeException("Le prix ne doit pas etre negatif ! "); 
		this.prix = prix;
	}
	
	public void setId(int id) throws LigneCommandeException{
		if(id < 0) throw new LigneCommandeException("l'ID de ligne commande doit etre entier positif !");
		this.id = id;
	}
	
	public void setProduit(Produit produit) throws LigneCommandeException{
		if(produit == null) throw new LigneCommandeException("Aucun produit commandé !");
		this.produit = produit;
	}
	
	public void setQuantite(int quantite) throws LigneCommandeException{
		if(quantite <= 0) throw new LigneCommandeException("La quantité de produit à commandée faut superieur à 0 !");
		this.quantite = quantite;
	}
	
	public void setPrix(double prix) throws LigneCommandeException{
		if(prix<0) throw new LigneCommandeException("Le prix ne doit pas etre negatif ! "); 
		this.prix = prix;
	}
	
	public int getId() {
		return id;
	}
	
	public Produit getProduit() {
		return produit;
	}
	
	public int getQuantite() {
		return quantite;
	}
	
	public double getPrix() {
		return prix;
	}
}

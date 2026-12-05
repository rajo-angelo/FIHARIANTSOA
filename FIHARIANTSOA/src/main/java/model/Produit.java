package model;

import exception.ProduitException;


public class Produit {

	private int id;
	private TypeProduit typeProduit;
	private String reference;
	private int stock;
	private double prix;
	
	public Produit(int id, String reference, TypeProduit typeProduit, int stock, double prix) throws ProduitException {
		if(id<=0) throw new ProduitException("l'ID doit etre entier positif!");
		this.id = id;
		
		if(reference.isBlank() || reference == null) new ProduitException("Reference du produit vide non validé !");
		this.reference = reference;
		
		
		if(stock < 0 ) throw new ProduitException("Stocke de produit négatif non validé");
		this.stock = stock;
		
		if(prix< 0 ) throw new ProduitException("Prix unitaire de produit négatif non validé");
		this.prix = prix;
		
		if(typeProduit == null) throw new ProduitException("Type de produit null non validée !");
		this.typeProduit = typeProduit;
		
	}
	
	public Produit() {
		
	}
	
	public void setId(int id) throws ProduitException{
		if(id<=0) throw new ProduitException("l'ID doit etre entier positif!");
		this.id = id;
	}
	
	public void setReference(String reference) throws ProduitException{
		if(reference.isBlank() || reference == null) new ProduitException("Reference du produit vide non validé !");
		this.reference = reference;
	}
	
	public void setTypeProduit(TypeProduit typeProduit) throws ProduitException{
		if(typeProduit == null) throw new ProduitException("Type de produit null non validée !");
		this.typeProduit = typeProduit;
	}
	
	public void setStock(int stock) throws ProduitException{
		if(stock < 0 ) throw new ProduitException("Stocke de produit négatif non validé");
		this.stock = stock;
	}
	
	public void setPrix(int prix) throws ProduitException{
		if(prix< 0 ) throw new ProduitException("Prix unitaire de produit négatif non validé");
		this.prix = prix;
	}
	
	public int getId() {
		return id;
	}
	
	public String getReference() {
		return reference;
	}
	
	public TypeProduit getTypeProduit() {
		return typeProduit;
	}
	
	public int getStock() {
		return stock;
	}
	
	public double getPrix() {
		return prix;
	}
}


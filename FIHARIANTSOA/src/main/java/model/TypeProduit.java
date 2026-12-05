package model;

import exception.TypeProduitException;

public class TypeProduit {

	private int id;
	private String libelle;
	private String description;
	
	public TypeProduit(int id, String libelle, String description) throws TypeProduitException{
		if(id < 0) throw new TypeProduitException("l'ID de categorie doit etre entier positive !");
		this.id = id;
		
		if(libelle==null || libelle.isBlank()) throw new TypeProduitException("Le nom de categorie vide ou null non validé !");
		this.libelle = libelle;
		
		if(description==null || description.isBlank()) throw new TypeProduitException("La description de categorie vide ou null non validé !");
		this.description = description;
		
	}
	
	public TypeProduit() {
		
	}
	
	public void setId(int id) throws TypeProduitException{
		if(id < 0) throw new TypeProduitException("l'ID de categorie doit etre entier positive !");
		this.id = id;
	}
	
	public void setLibelle(String libelle) throws TypeProduitException{
		if(libelle==null || libelle.isBlank()) throw new TypeProduitException("Le nom de categorie vide ou null non validé !");
		this.libelle = libelle;
	}
	
	public void setDescription(String description) throws TypeProduitException{
		if(description==null || description.isBlank()) throw new TypeProduitException("La description de categorie vide ou null non validé !");
		this.description = description;
	
	}
	
	public int getId() {
		return id;
	}
	
	public String getLibelle() {
		return libelle;
	}
	
	public String getDescription() {
		return description;
	}
}

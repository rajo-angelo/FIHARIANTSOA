package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import config.ConnectionBd;
import exception.ProduitException;
import exception.TypeProduitException;
import model.Commande;
import model.Produit;
import model.TypeProduit;

public class ProduitDao {

	private final TypeProduitDao typedao = new TypeProduitDao();
	
	public ArrayList<Produit> tousProduit() throws SQLException, ProduitException, TypeProduitException{
		ArrayList<Produit> liste = new ArrayList<>();
		String sql = "SELECT * FROM produits";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				int idCategorie = res.getInt("id_categorie");
				TypeProduit type = typedao.trouverParId(idCategorie);
				liste.add(new Produit(res.getInt("id_produit"),res.getString("nom_produit"),type,res.getInt("stock"),res.getDouble("prix_unitaire")));
			}
		}
		
		return liste;
	}
	
	public ArrayList<Produit> tousProduitParType(int idType) throws SQLException, ProduitException, TypeProduitException{
		ArrayList<Produit> liste = new ArrayList<>();
		String sql = "SELECT * FROM produits WHERE id_categorie = ?";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			ps.setInt(1, idType);
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				int idCategorie = res.getInt("id_categorie");
				TypeProduit type = typedao.trouverParId(idCategorie);
				liste.add(new Produit(res.getInt("id_produit"),res.getString("nom_produit"),type,res.getInt("stock"),res.getDouble("prix_unitaire")));
			}
		}
		
		return liste;
	}
	
	public Produit trouverParId(int id) throws SQLException, ProduitException, TypeProduitException{
		String sql = "SELECT * FROM produits WHERE id_produit = ?";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			ps.setInt(1, id);
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				int idCategorie = res.getInt("id_categorie");
				TypeProduit type = typedao.trouverParId(idCategorie);
				return new Produit(res.getInt("id_produit"),res.getString("nom_produit"),type,res.getInt("stock"),res.getDouble("prix_unitaire"));
			}
		}
		
		return null;
	}
	
	public ArrayList<Produit> rechercher(Produit produit) throws SQLException, ProduitException, TypeProduitException{
		ArrayList<Produit> liste = new ArrayList<>();
		
		String sql = creationRequette(produit,"rechercher");



		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){

			preparationRequette(ps,produit,"rechercher");
			ResultSet res = ps.executeQuery();
			while(res.next()) {
				int idCategorie = res.getInt("id_categorie");
				TypeProduit type = typedao.trouverParId(idCategorie);
				liste.add( new Produit(res.getInt("id_produit"),res.getString("nom_produit"),type,res.getInt("stock"),res.getDouble("prix_unitaire")));
			}
		}
		
		return liste;
	}
	
	public Produit trouver(Produit produit) throws SQLException, ProduitException, TypeProduitException{
		
		String sql = creationRequette(produit,"rechercher");
	
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){

			preparationRequette(ps,produit,"rechercher");
			ResultSet res = ps.executeQuery();
			while(res.next()) {
				int idCategorie = res.getInt("id_categorie");
				TypeProduit type = typedao.trouverParId(idCategorie);
				return new Produit(res.getInt("id_produit"),res.getString("nom_produit"),type,res.getInt("stock"),res.getDouble("prix_unitaire"));
			}
		}
		
		return null;
	}
	
	public void modifier(Produit produit) throws SQLException, ProduitException, TypeProduitException{
		
		String sql = creationRequette(produit,"modifier");
	
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){

			preparationRequette(ps,produit,"modifier");
			ps.executeUpdate();
		}
		
	}
	
		
		
	public void preparationRequette(PreparedStatement ps, Produit produit, String action) throws SQLException {
		int index = 1;
		

		
		if(produit.getReference() != null && !produit.getReference().isBlank()) {
			ps.setString(index, produit.getReference());
			index ++ ;
		}
		
		if(produit.getPrix() >= 0) {
			ps.setDouble(index, produit.getPrix());
			index ++ ;
		}
		
		if(produit.getStock() >= 0) {
			ps.setInt(index, produit.getStock());
			index ++ ;
		}
		
		if(produit.getTypeProduit() != null) {
			ps.setInt(index, produit.getTypeProduit().getId());
			index ++ ;
		}		
		
		if(action.equals("modifier")) ps.setInt(index, produit.getId());
	}
	
	public String creationRequette(Produit produit, String action) {
		String sql = "";
		String separation =" ";
		String assigne = "";
		
		
		if(action.equals("selection")) {
			separation = " ,";
			assigne = "";
		}
		if(action.equals("ajouter")) {
			separation = " ,";
			assigne = "";
		}
		
		if(action.equals("rechercher")) {
			separation = " AND";
			assigne = " = ?";
		}
		
		if(action.equals("modifier")) {
			separation = " ,";
			assigne = " = ? ";
		}
		
		int index = 0;
		

		
		if(produit.getReference() != null && !produit.getReference().isBlank()) {
			sql = sql + ( index==0?" ":separation)  + "nom_produit = ?";
			index ++ ;
		}
		
		if(produit.getPrix() >= 0) {
			sql += index==0?" ":separation + "prix_unitaire "+ assigne;
			index ++ ;
		}
		
		if(produit.getStock() >= 0 ) {
			sql = sql + ( index==0?" ":separation) + "stock  "+ assigne;
			index ++ ;
		}
		
		if(produit.getTypeProduit() != null) {
			sql = sql + ( index==0?" ":separation)  + "id_categorie  "+ assigne;
			index ++ ;
		}
		

		
		if(action.equals("selection")) {
			sql = "SELECT  * FROM produits";
		}
		
		if(action.equals("rechercher")) {
			sql = "SELECT  * FROM produits WHERE " + sql ;
		}
		
		if(action.equals("ajouter")) {
			String aremplir = "";
			for(int i = 1; i<= index ; i++) {
				aremplir += i==index?" ?":" ?,";
			}
			sql = "INSERT INTO produits(" + sql + " ) VALUES ("+ aremplir + ")";
		}
		
		if(action.equals("modifier")) {
			sql = "UPDATE produits SET " + sql + "WHERE id_produit = ?";
		}
		
		System.out.println("Le requette est : " + sql);
		return sql;
	}
	
}

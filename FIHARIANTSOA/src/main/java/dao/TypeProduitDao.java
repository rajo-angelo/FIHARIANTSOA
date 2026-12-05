package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import config.ConnectionBd;
import exception.TypeProduitException;
import model.Produit;
import model.TypeProduit;

public class TypeProduitDao {

	public ArrayList<TypeProduit> tousTypeProduit() throws TypeProduitException, SQLException{
		ArrayList<TypeProduit> liste = new ArrayList<>();
		String sql = "SELECT * FROM categories";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				liste.add(new TypeProduit(res.getInt("id_categorie"),res.getString("nom_categorie"),res.getString("description")));
			}
		}
		
		return liste;
	}
	
	public TypeProduit trouverParId(int id) throws TypeProduitException, SQLException{
		String sql = "SELECT * FROM categories WHERE id_categorie = ?";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			ps.setInt(1, id);
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				return new TypeProduit(res.getInt("id_categorie"),res.getString("nom_categorie"),res.getString("description"));
			}
		}
		
		return null;
	}
	
	public TypeProduit trouverParLibelle(String libelle) throws TypeProduitException, SQLException{
		String sql = "SELECT * FROM categories WHERE nom_categorie = ?";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			ps.setString(1, libelle);
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				return new TypeProduit(res.getInt("id_categorie"),res.getString("nom_categorie"),res.getString("description"));
			}
		}
		
		return null;
	}
	
	public TypeProduit rechercher(TypeProduit typeproduit) throws TypeProduitException, SQLException{
		String sql = creationRequette(typeproduit,"rechercher");
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			preparationRequette(ps, typeproduit, "rechercher");
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				return new TypeProduit(res.getInt("id_categorie"),res.getString("nom_categorie"),res.getString("description"));
			}
		}
		
		return null;
	}
	
	public void ajouter(TypeProduit typeproduit) throws SQLException {
		String sql = creationRequette(typeproduit,"ajouter");
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			preparationRequette(ps,typeproduit,"ajouter"); 
			
			ps.executeUpdate();

		}
	}
	
	public void modifier(TypeProduit typeproduit) throws SQLException {
		String sql = creationRequette(typeproduit,"modifier");
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			preparationRequette(ps,typeproduit,"modifier"); 
			
			ps.executeUpdate();

		}
	}
	
	private void preparationRequette(PreparedStatement ps, TypeProduit typeproduit, String action) throws SQLException {
		int index = 1;
		
		if(typeproduit.getId() >= 0) {
			ps.setInt(index, typeproduit.getId());
			index ++ ;
		}
		
		if(typeproduit.getLibelle() != null && !typeproduit.getLibelle().isBlank()) {
			ps.setString(index, typeproduit.getLibelle());
			index ++ ;
		}
		
		if(typeproduit.getDescription() != null && !typeproduit.getDescription().isBlank()) {
			ps.setString(index, typeproduit.getDescription());
			index ++ ;
		}
		
		if(action.equals("modifier")) ps.setInt(index, typeproduit.getId());
	}
	
	private String creationRequette(TypeProduit typeproduit, String action) {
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
			assigne = " = ?";
		}
		
		int index = 0;
		
		if(typeproduit.getId() >= 0 ) {
			sql = sql + ( index==0?" ":separation) + " id_categorie"+ assigne;
			index ++ ;
		}
		
		if(typeproduit.getLibelle() != null && !typeproduit.getLibelle().isBlank()) {
			sql = sql + ( index==0?" ":separation)  + " nom_categorie = ?";
			index ++ ;
		}
		
		if(typeproduit.getDescription() != null && !typeproduit.getDescription().isBlank()) {
			sql = sql + ( index==0?" ":separation)  + " descritpion = ?";
			index ++ ;
		}
		

		
		if(action.equals("modifier")) {
			sql = "UPDATE categories SET " + sql + " WHERE id_categorie = ?";
		}
		
		if(action.equals("selection")) {
			sql = "SELECT  * FROM categories";
		}
		
		if(action.equals("rechercher")) {
			sql = "SELECT  * FROM categories WHERE " + sql ;
		}
		
		if(action.equals("ajouter")) {
			String aremplir = "";
			for(int i = 1; i<= index ; i++) {
				aremplir += i==index?" ?":" ?,";
			}
			sql = "INSERT INTO categories(" + sql + " ) VALUES ("+ aremplir + ")";
		}
		
		return sql;
	}
}

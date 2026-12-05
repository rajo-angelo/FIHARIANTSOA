package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import config.ConnectionBd;
import exception.LigneCommandeException;
import exception.ProduitException;
import exception.TypeProduitException;
import model.LigneCommande;
import model.Produit;

public class LigneCommandeDao {
	private final ProduitDao produitdao = new ProduitDao();

	public ArrayList<LigneCommande> tousLignesCommande() throws SQLException,LigneCommandeException, ProduitException, TypeProduitException{
		ArrayList<LigneCommande> liste = new ArrayList<>();
		
		String sql = "SELECT * FROM details_commande";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				Produit produit = produitdao.trouverParId(res.getInt("id_produit"));
				liste.add(new LigneCommande(res.getInt("id_detail"),produit , res.getInt("quantite"), res.getDouble("prix_unitaire_commande")));
			}	
		}
		return liste;
	}
	
	public ArrayList<LigneCommande> tousLignesCommandeParProduit(int idProduit) throws SQLException,LigneCommandeException, ProduitException, TypeProduitException{
		ArrayList<LigneCommande> liste = new ArrayList<>();
		
		String sql = "SELECT * FROM details_commande WHERE id_produit = ?";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			ps.setInt(1, idProduit);
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				Produit produit = produitdao.trouverParId(res.getInt("id_produit"));
				liste.add(new LigneCommande(res.getInt("id_detail"),produit , res.getInt("quantite"), res.getDouble("prix_unitaire_commande")));
			}	
		}
		return liste;
	}
	
	public ArrayList<LigneCommande> tousLignesCommandeParCommande(int idCommande) throws SQLException,LigneCommandeException, ProduitException, TypeProduitException{
		ArrayList<LigneCommande> liste = new ArrayList<>();
		
		String sql = "SELECT * FROM details_commande WHERE id_commande = ?";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			ps.setInt(1, idCommande);
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				Produit produit = produitdao.trouverParId(res.getInt("id_produit"));
				liste.add(new LigneCommande(res.getInt("id_detail"),produit , res.getInt("quantite"), res.getDouble("prix_unitaire_commande")));
			}	
		}
		return liste;
	}
	
	public LigneCommande trouverParId(int id) throws SQLException,LigneCommandeException, ProduitException, TypeProduitException{
		
		String sql = "SELECT * FROM details_commande WHERE id_detail = ?";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			ps.setInt(1, id);
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				Produit produit = produitdao.trouverParId(res.getInt("id_produit"));
				return new LigneCommande(res.getInt("id_detail"),produit , res.getInt("quantite"), res.getDouble("prix_unitaire_commande"));
			}	
		}
		return null;
	}
	
	public LigneCommande trouver(LigneCommande lignecommande) throws LigneCommandeException, SQLException, ProduitException, TypeProduitException{
		ArrayList<LigneCommande> liste = new ArrayList<>();
		String sql = creationRequette(lignecommande,"rechercher");
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			preparationRequette(ps,lignecommande,"rechercher");
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				Produit produit = produitdao.trouverParId(res.getInt("id_produit"));
				return new LigneCommande(res.getInt("id_detail"),produit , res.getInt("quantite"), res.getDouble("prix_unitaire_commande"));
			}	
		}
		return null;
	}
	
	public void ajoute(LigneCommande lignecommande, int id_commande) throws LigneCommandeException, SQLException, ProduitException, TypeProduitException{
		String sql = "INSERT INTO details_commande(id_commande, id_produit, quantite, prix_unitaire_commande) VALUES (?, ?, ?, ?)";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)){
			
			ps.setInt(1, id_commande);
			ps.setInt(2, lignecommande.getProduit().getId());
			ps.setInt(3, lignecommande.getQuantite());
			ps.setDouble(4, lignecommande.getPrix());
			
			ps.executeUpdate();
		}
	}
	
	public ArrayList<LigneCommande> rechercher(LigneCommande lignecommande) throws LigneCommandeException, SQLException, ProduitException, TypeProduitException{
		ArrayList<LigneCommande> liste = new ArrayList<>();
		String sql = creationRequette(lignecommande,"rechercher");
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			preparationRequette(ps,lignecommande,"rechercher");
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				Produit produit = produitdao.trouverParId(res.getInt("id_produit"));
				liste.add(new LigneCommande(res.getInt("id_detail"),produit , res.getInt("quantite"), res.getDouble("prix_unitaire_commande")));
			}	
		}
		return liste;
	}
	
	
	
	private void preparationRequette(PreparedStatement ps, LigneCommande lignecommande, String action) throws SQLException {
		int index = 1;
		

		
		if(lignecommande.getProduit() != null ) {
			ps.setInt(index, lignecommande.getProduit().getId());
			index ++ ;
		}
		

		
		if(lignecommande.getQuantite() >= 0) {
			ps.setInt(index, lignecommande.getQuantite());
			index ++ ;
		}
		
		if(lignecommande.getPrix() >= 0) {
			ps.setDouble(index, lignecommande.getPrix());
			index ++ ;
		}
		
		
		if(action.equals("modifier")) ps.setInt(index, lignecommande.getId());
	}
	
	private String creationRequette(LigneCommande lignecommande, String action) {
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
		

		
		if(lignecommande.getProduit() != null) {
			sql = sql + ( index==0?" ":separation)  + " id_produit "+ assigne;
			index ++ ;
		}
		
		if(lignecommande.getQuantite() >= 0 ) {
			sql = sql + ( index==0?" ":separation) + "quantite  "+ assigne;
			index ++ ;
		}
		
		if(lignecommande.getPrix() >= 0) {
			sql += index==0?" ":separation + "prix_unitaire_commande "+ assigne;
			index ++ ;
		}

		
		if(action.equals("selection")) {
			sql = "SELECT  * FROM details_commande";
		}
		
		if(action.equals("rechercher")) {
			sql = "SELECT  * FROM details_commande WHERE " + sql ;
		}
		
		if(action.equals("ajouter")) {
			String aremplir = "";
			for(int i = 1; i<= index ; i++) {
				aremplir += i==index?" ?":" ?,";
			}
			sql = "INSERT INTO details_commande(" + sql + " ) VALUES ("+ aremplir + ")";
		}
		
		if(action.equals("modifier")) {
			sql = "UPDATE details_commande SET " + sql + "WHERE id_detail = ?";
		}
		
		if(action.equals("selection")) {
			sql = "SELECT  * FROM details_commande";
		}
		
		if(action.equals("rechercher")) {
			sql = "SELECT  * FROM details_commande WHERE " + sql ;
		}
		
		if(action.equals("ajouter")) {
			String aremplir = "";
			for(int i = 1; i<= index ; i++) {
				aremplir += i==index?" ?":" ?,";
			}
			sql = "INSERT INTO details_commande(" + sql + " ) VALUES ("+ aremplir + ")";
		}
		
		System.out.println("Le requette est : " + sql);
		return sql;
	}
}

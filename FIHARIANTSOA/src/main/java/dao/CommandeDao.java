package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import config.ConnectionBd;
import exception.ClientException;
import exception.CommandeException;
import exception.LigneCommandeException;
import exception.ProduitException;
import exception.TypeProduitException;
import model.Client;
import model.Commande;
import model.LigneCommande;
import outils.Methode;

public class CommandeDao {
	
	private final LigneCommandeDao lignecommandedao = new LigneCommandeDao();
	private final ProduitDao produitdao = new ProduitDao();
	
	public ArrayList<Commande> tousCommande() throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{
		ArrayList<Commande> liste = new ArrayList<>();
		
		String sql = "SELECT * FROM commandes";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet res = ps.executeQuery();
				){
			while(res.next()) {
				liste.add(remplireCommande(res));
			}
		}
		
		return liste;
	}
	
	public ArrayList<Commande> tousCommandeSansClient() throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{
		ArrayList<Commande> liste = new ArrayList<>();
		
		String sql = "SELECT * FROM commandes";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet res = ps.executeQuery();
				){
			while(res.next()) {
				liste.add(remplireCommandeSansClient(res));
			}
		}
		
		return liste;
	}
	
	public ArrayList<Commande> recherche(Commande commande) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{
		ArrayList<Commande> liste = new ArrayList<>();
		String sql = creationRequette(commande,"rechercher");
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				
				){
			preparationRequette(ps, commande, "rechercher");
			ResultSet res = ps.executeQuery();
			while(res.next()) {
				liste.add(remplireCommande(res));
			}
		}
		
		return liste;
	}
	
	public ArrayList<Commande> rechercheSansClient(Commande commande) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{
		ArrayList<Commande> liste = new ArrayList<>();
		String sql = creationRequette(commande,"rechercher");
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				
				){
			preparationRequette(ps, commande, "rechercher");
			ResultSet res = ps.executeQuery();
			while(res.next()) {
				liste.add(remplireCommandeSansClient(res));
			}
		}
		
		return liste;
	}
	
	public Commande trouver(Commande commande) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{
		String sql = creationRequette(commande,"rechercher");
//		System.out.println(commande.getClient().getId() + " " + commande.getDateCommande() + " " + commande.getMontantTotal()+ " " + commande.getModePaiement());
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				
				){
			preparationRequette(ps, commande, "recherche");
			ResultSet res = ps.executeQuery();
			if(res.next()) {
				return remplireCommande(res);
			}
		}
		
		return null;
	}
	
	public ArrayList<Commande> tousCommandeParClient(int idClient) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{
		ArrayList<Commande> liste = new ArrayList<>();
		
		String sql = "SELECT * FROM commandes WHERE id_client = ?";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				
				){
			ps.setInt(1, idClient);
			ResultSet res = ps.executeQuery();
			while(res.next()) {
				liste.add(remplireCommande(res));
			}
		}
		
		return liste;
	}
	
	public Commande trouverParId(int id) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{
				
		String sql = "SELECT * FROM commandes WHERE id_commande = ?";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				
				){
			ps.setInt(1, id);
			ResultSet res = ps.executeQuery();
			if(res.next()) {
				return remplireCommande(res);
			}
		}
		
		return null;
	}
	
	private Commande remplireCommande(ResultSet res) throws SQLException, ClientException, CommandeException, LigneCommandeException, ProduitException, TypeProduitException {
		ClientDao clientdao = new ClientDao();
		Client client = clientdao.trouverParId(res.getInt("id_client"));
		Commande commande = new Commande(res.getInt("id_commande"), client, res.getString("date_commande"), res.getDouble("montant_total"), res.getString("statut"), res.getString("mode_paiement"));
		ArrayList<LigneCommande> lignesCommande = lignecommandedao.tousLignesCommandeParCommande(res.getInt("id_commande"));
		if(res.getString("date_livraison") != null && !res.getString("date_livraison").isBlank()) commande.setDateLivraison(res.getString("date_livraison"));
		if(!lignesCommande.isEmpty() && lignesCommande != null) commande.setLigneCommande(lignesCommande);
		commande.setStatutPaiement(res.getString("statut_paiement"));
		commande.setMontantPayee(res.getInt("montant_paye"));
		
		return commande;
		
	}
	
	private Commande remplireCommandeSansClient(ResultSet res) throws SQLException, ClientException, CommandeException, LigneCommandeException, ProduitException, TypeProduitException {
		Commande commande = new Commande(res.getInt("id_commande"), res.getString("date_commande"), res.getDouble("montant_total"), res.getString("statut"), res.getString("mode_paiement"));
		ArrayList<LigneCommande> lignesCommande = lignecommandedao.tousLignesCommandeParCommande(res.getInt("id_commande"));
		if(res.getString("date_livraison") != null && !res.getString("date_livraison").isBlank()) commande.setDateLivraison(res.getString("date_livraison"));
		if(!lignesCommande.isEmpty() && lignesCommande != null) commande.setLigneCommande(lignesCommande);
		commande.setStatutPaiement(res.getString("statut_paiement"));
		commande.setMontantPayee(res.getInt("montant_paye"));
		
		return commande;
		
	}
		
	public void ajouter(Commande commande) throws SQLException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException, ClientException {
		ClientDao clientdao = new ClientDao();
		String sqlCommande = creationRequette(commande,"ajouter");
		String sqlLigneCommande =   "INSERT INTO details_commande(id_commande, id_produit, quantite, prix_unitaire_commande) VALUES (?, ?, ?, ?)";
		String sqlProduit = "UPDATE produits SET stock = ? WHERE id_produit = ? " ;
		try(Connection conn = ConnectionBd.getConnection()){
			conn.setAutoCommit(false);
			try {
				int idCommande;
				Client client = commande.getClient();
				int idClient = client.getId();
				if(idClient!=0 && clientdao.trouverParId(client.getId()) != null) {
					commande.setClient(clientdao.trouverParId(client.getId()));
				} else {
					String sqlClient = "INSERT INTO clients(nom , telephone , adresse ) VALUES (? , ?, ?) ";
					
					try(PreparedStatement ps = conn.prepareStatement(sqlClient, Statement.RETURN_GENERATED_KEYS)){
						ps.setString(1, client.getNom());
						ps.setString(2, client.getTelephone());
						ps.setString(3, client.getAdresse());
						
						ps.executeUpdate();
						
						try(ResultSet res = ps.getGeneratedKeys()){
							res.next();
							commande.getClient().setId(res.getInt(1));
						}
					}
				}
				
				try(PreparedStatement ps = conn.prepareStatement(sqlCommande, Statement.RETURN_GENERATED_KEYS)){
					preparationRequette(ps,commande,"ajouter");
					
					ps.executeUpdate();
					
					try(ResultSet res = ps.getGeneratedKeys()){
						res.next();
						idCommande = res.getInt(1);
					}
				}
				
				try (PreparedStatement ps = conn.prepareStatement(sqlLigneCommande)){
					for(LigneCommande ligne : commande.getLignesCommande()) {						
						ps.setInt(1, idCommande);
						ps.setInt(2, ligne.getProduit().getId());
						ps.setInt(3, ligne.getQuantite());
						ps.setDouble(4, ligne.getPrix());
						
						ps.addBatch();
					}
					ps.executeBatch();
				}
				
				try (PreparedStatement ps = conn.prepareStatement(sqlProduit)){
					for(LigneCommande ligne : commande.getLignesCommande()) {						
						ps.setInt(1, ligne.getProduit().getStock());
						ps.setInt(2, ligne.getProduit().getId());				
						ps.addBatch();
					}
					ps.executeBatch();
				}
				
				conn.commit();
				
			} catch (SQLException e) {
		        conn.rollback();                             // on annule tout en cas d'erreur
		        throw e;
		    }

		}
	}
	
	public void modifier(Commande commande) throws SQLException {
		
		String sql = creationRequette(commande,"modifier");
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);			
				){
			
			preparationRequette(ps, commande, "modifier");
						
			ps.executeUpdate();
		}		
	}
	

	private void preparationRequette(PreparedStatement ps, Commande commande, String action) throws SQLException {
		int index = 1;
		String assigne = "";
		if(action=="rechercher") assigne = "%";
		
		if(commande.getId() > 0) {
			ps.setInt(index, commande.getId());
			index ++ ;
		}
		
		if(commande.getClient() != null) {
			ps.setInt(index, commande.getClient().getId());
			index ++ ;
		}
		
		if(commande.getDateCommande() != null && !commande.getDateCommande().isBlank()) {
			ps.setString(index, assigne + commande.getDateCommande()+ assigne);
			index ++ ;
		}
		
		if(commande.getMontantTotal() > 0) {
			if(action=="rechercher") ps.setString(index,assigne+ Methode.formaterNombre(commande.getMontantTotal()) + assigne);
			else ps.setDouble(index, commande.getMontantTotal());
			
			index ++ ;
		}
		
		if(commande.getStatut() != null && !commande.getStatut().isBlank()) {
			ps.setString(index,assigne + commande.getStatut() + assigne);
			index ++ ;
		}
		
		if(commande.getModePaiement() != null && !commande.getModePaiement().isBlank()) {
			ps.setString(index,assigne + commande.getModePaiement() + assigne);
			index ++ ;
		}
		
		if(commande.getDateLivraison() != null && !commande.getDateLivraison().isBlank()) {
			ps.setString(index,assigne + commande.getDateLivraison() + assigne);
			index ++ ;
		}
		
		if(commande.getStatutPaiement() != null && !commande.getStatutPaiement().isBlank()) {
			ps.setString(index,assigne + commande.getStatutPaiement() + assigne);
			index ++ ;
		}
		
		if(commande.getMontantPayee() > 0) {
			if(action=="rechercher") ps.setString(index,assigne+ Methode.formaterNombre(commande.getMontantPayee()) + assigne);
			else ps.setDouble(index, commande.getMontantPayee());
			
			index ++ ;
		}
		
		
		if(action.equals("modifier")) ps.setInt(index, commande.getId());
	}
	
	private String creationRequette(Commande commande, String action) {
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
			separation = " AND ";
			assigne = " LIKE ?";
		}
		
		if(action.equals("modifier")) {
			separation = " ,";
			assigne = " = ? ";
		}
		
		int index = 0;
		
		if(commande.getId() > 0) {
			
			sql = sql + ( index==0?" ":separation) + " id_commande"+assigne;
			index ++ ;
		}
		
		if(commande.getClient() != null) {
			
			sql = sql + ( index==0?" ":separation) + " id_client"+ assigne;
			index ++ ;
		}
		
		if(commande.getDateCommande() != null && !commande.getDateCommande().isBlank()) {
			sql = sql + ( index==0?" ":separation)  + " date_commande " + assigne ;
			index ++ ;
		}
		
		
		if(commande.getMontantTotal() > 0) {
			sql = sql + (index==0?" ":separation) + " montant_total "+ assigne;
			index ++ ;
		}
		
		if(commande.getStatut() != null && !commande.getStatut().isBlank()) {
			sql = sql + ( index==0?" ":separation) + " statut"+ assigne;
			index ++ ;
		}
		
		if(commande.getModePaiement() != null && !commande.getModePaiement().isBlank()) {
			sql = sql + ( index==0?" ":separation)  + " mode_paiement "+ assigne;
			index ++ ;
		}
		
		if(commande.getDateLivraison() != null && !commande.getDateLivraison().isBlank()) {
			sql = sql + ( index==0?" ":separation) + " date_livraison  "+ assigne;
			index ++ ;
		}
		
		if(commande.getStatutPaiement() != null && !commande.getStatutPaiement().isBlank()) {
			sql = sql + ( index==0?" ":separation) + " statut_paiement  "+ assigne;
			index ++ ;
		}
		
		if(commande.getMontantPayee() > 0) {
			sql = sql + (index==0?" ":separation) + " montant_paye "+ assigne;
			index ++ ;
		}
		
		if(action.equals("selection")) {
			sql = "SELECT  * FROM commandes";
		}
		
		if(action.equals("rechercher")) {
			sql = "SELECT  * FROM commandes WHERE " + sql ;
		}
		
		if(action.equals("ajouter")) {
			String aremplir = "";
			for(int i = 1; i<= index ; i++) {
				aremplir += i==index?" ?":" ?,";
			}
			sql = "INSERT INTO commandes(" + sql + " ) VALUES ("+ aremplir + ")";
		}
		
		if(action.equals("modifier")) {
			sql = "UPDATE commandes SET " + sql + "WHERE id_commande = ?";
		}
		
		System.out.println("Le requette dans commande est : " + sql);
		return sql;
	}
	
	
}

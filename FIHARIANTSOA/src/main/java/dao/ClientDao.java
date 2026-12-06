package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import config.ConnectionBd;
import exception.ClientException;
import exception.CommandeException;
import exception.LigneCommandeException;
import exception.ProduitException;
import exception.TypeProduitException;
import model.Client;
import model.TypeProduit;
import model.Commande;

public class ClientDao {
	
	public ArrayList<Client> tousClients() throws SQLException, ClientException{
		ArrayList<Client> liste = new ArrayList<>();
		
		String sql = "SELECT * FROM clients";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				liste.add(new Client(res.getInt("id_client"),res.getString("nom"),res.getString("telephone"),res.getString("adresse")));
			}	
		}
		return liste;
	}
	
	public ArrayList<Client> tousClientsAvecCommande() throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{
		CommandeDao commandedao = new CommandeDao();
		ArrayList<Client> liste = new ArrayList<>();
		
		String sql = "SELECT * FROM clients";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				Client client = new Client(res.getInt("id_client"),res.getString("nom"),res.getString("telephone"),res.getString("adresse"));
				Commande commande = new Commande();
				commande.setClient(client);
				ArrayList<Commande> commandes = commandedao.rechercheSansClient(commande);
				if(commandes != null && !commandes.isEmpty()) {
					client.setCommandes(commandes);
					liste.add(client);
				}
			}	
		}
		return liste;
	}
	
	public Client trouverParId(int id) throws SQLException, ClientException{		
		String sql = "SELECT * FROM clients WHERE id_client = ?";
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			ps.setInt(1, id);
			ResultSet res = ps.executeQuery();
			
			if(res.next()) {
				return new Client(res.getInt("id_client"),res.getString("nom"),res.getString("telephone"),res.getString("adresse"));
			}	
		}
		return null;
	}
	
	public Client trouver(Client client) throws SQLException, ClientException{	
		String sql = creationRequette(client,"rechercher");
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			preparationRequette(ps,client,"rechercher");
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				client = new Client(res.getInt("id_client"),res.getString("nom"),res.getString("telephone"),res.getString("adresse"));
				return client;
			}	
		}
		return null;
	}
	
	public Client trouverAvecCommande(Client client) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{	
		String sql = creationRequette(client,"rechercher");
		CommandeDao commandedao = new CommandeDao();
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			preparationRequette(ps,client,"rechercher");
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				client = new Client(res.getInt("id_client"),res.getString("nom"),res.getString("telephone"),res.getString("adresse"));
				Commande commande = new Commande();
				commande.setClient(client);
				ArrayList<Commande> commandes = commandedao.rechercheSansClient(commande);
				if(commandes != null && !commandes.isEmpty()) {
					client.setCommandes(commandes);
					return client;
				}
			}	
		}
		return null;
	}
	
	public ArrayList<Client> rechercher(Client client) throws SQLException, ClientException{	
		ArrayList<Client> liste = new ArrayList<>();
		String sql = creationRequette(client,"rechercher");
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			preparationRequette(ps,client,"rechercher");
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				liste.add( new Client(res.getInt("id_client"),res.getString("nom"),res.getString("telephone"),res.getString("adresse")));
			}	
		}
		return liste;
	}
	
	public ArrayList<Client> rechercherAvecCommande(Client client) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{	
		CommandeDao commandedao = new CommandeDao();
		ArrayList<Client> liste = new ArrayList<>();
		String sql = creationRequette(client,"rechercher");
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			preparationRequette(ps,client,"rechercher");
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				client = new Client(res.getInt("id_client"),res.getString("nom"),res.getString("telephone"),res.getString("adresse"));
				Commande commande = new Commande();
				commande.setClient(client);
				ArrayList<Commande> commandes = commandedao.rechercheSansClient(commande);
				if(commandes != null && !commandes.isEmpty()) {
					client.setCommandes(commandes);
					liste.add(client);
				}
			}
		}
		return liste;
	}
	
	public ArrayList<Client> rechercherAvecCommande(Client client,Commande commande) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{
		CommandeDao commandedao = new CommandeDao();
		ArrayList<Client> liste = new ArrayList<>();
		String sql = creationRequette(client,"rechercher");
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			preparationRequette(ps,client,"rechercher");
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				client = new Client(res.getInt("id_client"),res.getString("nom"),res.getString("telephone"),res.getString("adresse"));
				commande.setClient(client);
				ArrayList<Commande> commandes = commandedao.rechercheSansClient(commande);

				if(commandes != null && !commandes.isEmpty()) {
					client.setCommandes(commandes);
					liste.add(client);
				}
			}
		}
		return liste;
	}
	
	public ArrayList<Client> rechercherAvecCommande(Commande commande) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{	
		CommandeDao commandedao = new CommandeDao();
		ArrayList<Client> liste = new ArrayList<>();
		Client client = new Client();
		String sql = creationRequette(client,"selection");
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			preparationRequette(ps,client,"selection");
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				client = new Client(res.getInt("id_client"),res.getString("nom"),res.getString("telephone"),res.getString("adresse"));
				commande.setClient(client);
				ArrayList<Commande> commandes = commandedao.rechercheSansClient(commande);
				if(commandes != null && !commandes.isEmpty()) {
					client.setCommandes(commandes);
					liste.add(client);
				}
			}
		}
		return liste;
	}
	
	public ArrayList<Client> rechercher(Client client,Commande commande) throws SQLException, ClientException{	
		ArrayList<Client> liste = new ArrayList<>();
		String sql = creationRequette(client,"rechercher");
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			preparationRequette(ps,client,"rechercher");
			ResultSet res = ps.executeQuery();
			
			while(res.next()) {
				liste.add( new Client(res.getInt("id_client"),res.getString("nom"),res.getString("telephone"),res.getString("adresse")));
			}	
		}
		return liste;
	}
	
	
	public void ajouter(Client client) throws SQLException {
		String sql = creationRequette(client,"ajouter");
		
		try(Connection conn = ConnectionBd.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				){
			preparationRequette(ps, client, "ajouter");
			
			ps.executeUpdate();
		}
	}
	
	public void preparationRequette(PreparedStatement ps, Client client, String action) throws SQLException {
		String assigne = "";
		if(action=="rechercher") assigne = "%";
		
		int index = 1;
		
		if(client.getId() > 0) {
			ps.setInt(index, client.getId());
			index ++ ;
		}
		
		if(client.getNom() != null && !client.getNom().isBlank()) {
			ps.setString(index, assigne + client.getNom()+ assigne);
			index ++ ;
		}
		
		if(client.getTelephone() != null && !client.getTelephone().isBlank()) {
			ps.setString(index, assigne + client.getTelephone() + assigne);
			index ++ ;
		}
		
		if(client.getAdresse() != null && !client.getAdresse().isBlank()) {
			ps.setString(index, assigne + client.getAdresse() + assigne);
			index ++ ;
		}
		
		if(action.equals("modifier")) ps.setInt(index, client.getId());
	}
	
	public String creationRequette(Client client, String action) {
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
		
		if(client.getId() > 0 ) {
			sql = sql + ( index==0?" ":separation) + " id_client"+ assigne;
			index ++ ;
		}
		
		if(client.getNom() != null && !client.getNom().isBlank()) {
			sql = sql + ( index==0?" ":separation)  + " nom "+ assigne;
			index ++ ;
		}
		
		if(client.getTelephone() != null && !client.getTelephone().isBlank()) {
			sql = sql + ( index==0?" ":separation)  + " telephone "+ assigne;
			index ++ ;
		}
		
		if(client.getAdresse() != null && !client.getAdresse().isBlank()) {
			sql = sql + ( index==0?" ":separation)  + " adresse "+ assigne;
			index ++ ;
		}
		

		
		if(action.equals("modifier")) {
			sql = "UPDATE clients SET " + sql + " WHERE id_client = ?";
		}
		
		if(action.equals("selection")) {
			sql = "SELECT  * FROM clients";
		}
		
		if(action.equals("rechercher")) {
			sql = "SELECT  * FROM clients WHERE " + sql ;
		}
		
		if(action.equals("ajouter")) {
			String aremplir = "";
			for(int i = 1; i<= index ; i++) {
				aremplir += i==index?" ?":" ?,";
			}
			sql = "INSERT INTO clients(" + sql + " ) VALUES ("+ aremplir + ")";
		}
		
		System.out.println("requette  client "+ sql);
		return sql;
	}
}

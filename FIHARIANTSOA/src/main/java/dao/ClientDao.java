package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import config.ConnectionBd;
import exception.ClientException;
import model.Client;
import model.TypeProduit;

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
				return new Client(res.getInt("id_client"),res.getString("nom"),res.getString("telephone"),res.getString("adresse"));
			}	
		}
		return null;
	}
	
	public ArrayList<Client> rechercher(Client client) throws SQLException, ClientException{	
		ArrayList<Client> liste = new ArrayList<>();
		System.out.println("Le nom du client a rechercher est : " + client.getNom());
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
	
	private void preparationRequette(PreparedStatement ps, Client client, String action) throws SQLException {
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
		System.out.println("Le nom du client a rechercher est (preparation): " + client.getNom());
		
		if(action.equals("modifier")) ps.setInt(index, client.getId());
	}
	
	private String creationRequette(Client client, String action) {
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
			assigne = " LIKE ?";
		}
		
		if(action.equals("modifier")) {
			separation = " ,";
			assigne = " = ?";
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
		
		System.out.println("Le nom du client a rechercher est (creation): " + client.getNom()+ " avec requette "+ sql);
		return sql;
	}
}

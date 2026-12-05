package test;

import java.sql.SQLException;
import java.util.ArrayList;

import dao.CommandeDao;
import exception.ClientException;
import exception.CommandeException;
import exception.LigneCommandeException;
import exception.ProduitException;
import exception.TypeProduitException;
import model.Commande;

public class TestCommande {
	public static void main() {
//		String sql = "SELECT * FROM commandes";
//		try(Connection conn = getConnection();
//				PreparedStatement s = conn.prepareStatement(sql);
//				ResultSet rs = s.executeQuery()
//				){
//			while(rs.next()) {
//				System.out.print(rs.getString("date_livraison"));
//			}
//
//			
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
		
		try {
			ArrayList<Commande> coms = new CommandeDao().tousCommande();
			for(Commande c : coms) {
				System.out.println(c.getClient().getNom());
			}
			
		} catch (SQLException | ClientException | LigneCommandeException | ProduitException | TypeProduitException
				| CommandeException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
	}
}

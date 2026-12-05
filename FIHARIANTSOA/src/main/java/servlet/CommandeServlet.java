package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.ClientService;
import service.CommandeService;
import service.ProduitService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Client;
import model.Commande;
import model.LigneCommande;
import model.Produit;
import exception.ClientException;
import exception.CommandeException;
import exception.LigneCommandeException;
import exception.ProduitException;
import exception.TypeProduitException;

/**
 * Servlet implementation class CommandeServlet
 */
@WebServlet("/commande/*")
public class CommandeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
     
	private final CommandeService commandeservice = new CommandeService();
	private final ProduitService produitservice = new ProduitService();
	private final ClientService clientservice = new ClientService();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CommandeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		

		String pathInfo = request.getPathInfo();
		
		if(pathInfo == "" || pathInfo=="/") {

			response.sendRedirect(request.getContextPath()+"/commande/liste");
		}
		
		String[] segments = pathInfo.split("/");
		if(segments.length < 2) {
			response.sendRedirect(request.getContextPath()+"/commande/liste");
			return;
		}
		
		switch(segments[1]) {
		case "liste":
			liste(request,response);
			break;
			
		case "registe":
			try {
				request.setAttribute("listeClient", clientservice.liste());
				request.setAttribute("listeProduit", produitservice.liste());
				request.getRequestDispatcher("/registeCommande.jsp").forward(request, response);
			} catch (ClientException | ProduitException | TypeProduitException e) {
				// TODO Auto-generated catch block
				request.setAttribute("message", e.getMessage());
				request.getRequestDispatcher("/registeCommande.jsp").forward(request, response);
			} catch (SQLException e) {
				throw new ServletException(e);
			} 
			break;
			
		case "detail":
			if(segments.length == 3) {
				int idCommande = Integer.parseInt(segments[2]);
				Commande commande = new Commande();
				try {
					commande.setId(idCommande);
					commande = commandeservice.trouver(commande);
					request.setAttribute("commande", commande);
					request.getRequestDispatcher("/detailCommande.jsp").forward(request, response);
				} catch (CommandeException | SQLException | ClientException | LigneCommandeException | ProduitException | TypeProduitException e) {
					// TODO Auto-generated catch block
					throw new ServletException(e);
				}				
			}
			break;
			
		case "livrer":
			if(segments.length == 3) {
				int idCommande = Integer.parseInt(segments[2]);
				Commande commande = new Commande();
				try {
					commande.setId(idCommande);
					commandeservice.Livrer(commande);
					response.sendRedirect(request.getContextPath()+"/commande/detail/"+idCommande);
					} catch (CommandeException | SQLException | ClientException | LigneCommandeException | ProduitException | TypeProduitException e) {
					// TODO Auto-generated catch block
					throw new ServletException(e);
				}				
			}
			break;
			
		default:
			
			break;
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String pathInfo = request.getPathInfo();
		
		if(pathInfo == "" || pathInfo=="/") {

			response.sendRedirect(request.getContextPath()+"/commande/liste");
		}
		
		String[] segments = pathInfo.split("/");
		if(segments.length < 2) {
			response.sendRedirect(request.getContextPath()+"/commande/liste");
			return;
		}
		
		switch(segments[1]) {
		case "recherche":
//			Client client = new Client();
			 
			try {
//				client.setId(Integer.parseInt(request.getParameter("valRecherche")));
				recherche(request,response);
			} catch (NumberFormatException e) {
				// TODO Auto-generated catch block
				throw new ServletException(e);
			}
			break;
			
		case "ajouter":
			Client remmetant = new Client();
			LigneCommande lignecommande = new LigneCommande();
			Produit produit = new Produit();
			Commande commande = new Commande();
			
			ArrayList<LigneCommande> lignescommande = new ArrayList<>();
			String nouveau = request.getParameter("nouveau_client");
			try {
				if(nouveau != null) {
					remmetant.setNom(request.getParameter("nom"));
					remmetant.setTelephone(request.getParameter("telephone"));
					remmetant.setAdresse(request.getParameter("adresse"));
				} else {
					remmetant.setId(Integer.parseInt(request.getParameter("id_client")));
				}
				
				produit.setId(Integer.parseInt(request.getParameter("produit")));
				lignecommande.setProduit(produit);
				lignecommande.setQuantite(Integer.parseInt(request.getParameter("quantite")));
				lignescommande.add(lignecommande);
				commande.setModePaiment(request.getParameter("mode"));
				commande.setStatut(request.getParameter("statut"));
				commande.setMontantPayee(Double.parseDouble(request.getParameter("montant_payee")));
				commandeservice.commander(commande, remmetant, lignescommande);
				response.sendRedirect(request.getContextPath()+"/commande/liste");
			} catch (NumberFormatException e) {
				request.setAttribute("message", e.getMessage());
				request.getRequestDispatcher("/commande/registe").forward(request, response);
			} catch (ClientException | LigneCommandeException | ProduitException | TypeProduitException | CommandeException e)  {
				// TODO Auto-generated catch block
				request.setAttribute("message", e.getMessage());
				request.setAttribute("client", remmetant);
				request.setAttribute("commande", commande);
				request.getRequestDispatcher("/registeCommande.jsp").forward(request, response);
		} 
				catch (SQLException e){
				// TODO Auto-generated catch block
				throw new ServletException(e);
			}
			
			
		default:
			
			break;
		}
	}
	
	private void liste(HttpServletRequest request, HttpServletResponse response) throws ServletException,IOException  {
			try {
			request.setAttribute("listecommandes", commandeservice.listeCommandes());
			request.getRequestDispatcher("/listecommande.jsp").forward(request, response);
		} catch ( ClientException | LigneCommandeException | ProduitException | TypeProduitException
				| CommandeException | IOException e) {
			// TODO Auto-generated catch block
			request.setAttribute("message", e.getMessage());
			request.getRequestDispatcher("/listecommande.jsp").forward(request, response);
		} catch (SQLException  e) {
			// TODO Auto-generated catch block
			throw new ServletException(e);
		}
	}
	
	private void recherche(HttpServletRequest request, HttpServletResponse response,Client client) throws ServletException,IOException  {
		try {
			request.setAttribute("listecommandes", commandeservice.recherche(client));
			request.getRequestDispatcher("/listecommande.jsp").forward(request, response);
		} catch ( ClientException | LigneCommandeException | ProduitException | TypeProduitException
				| CommandeException | IOException e) {
			// TODO Auto-generated catch block
			request.setAttribute("message", e.getMessage());
			request.getRequestDispatcher("/listecommande.jsp").forward(request, response);
		} catch (SQLException  e) {
			// TODO Auto-generated catch block
			throw new ServletException(e);
		}
	}
	
	private void recherche(HttpServletRequest request, HttpServletResponse response) throws ServletException,IOException  {

		try {
			request.setAttribute("valRecherche", request.getParameter("valRecherche"));
			request.setAttribute("filtre", request.getParameter("filtre"));
			request.setAttribute("listecommandes", commandeservice.recherche(request.getParameter("valRecherche"), request.getParameter("filtre")));
			request.getRequestDispatcher("/listecommande.jsp").forward(request, response);
		} catch ( ClientException | LigneCommandeException | ProduitException | TypeProduitException
				| CommandeException | IOException e) {
			// TODO Auto-generated catch block
			request.setAttribute("message", e.getMessage());
			request.getRequestDispatcher("/listecommande.jsp").forward(request, response);
		} catch (SQLException  e) {
			// TODO Auto-generated catch block
			throw new ServletException(e);
		}
	}
	
	private void chargerFormulaire(HttpServletRequest request) throws SQLException, ClientException, ProduitException, TypeProduitException {
		request.setAttribute("listeClient", clientservice.liste());
		request.setAttribute("listeProduit", produitservice.liste());
	}
	

}

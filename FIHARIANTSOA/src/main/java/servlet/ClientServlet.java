package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.ClientService;
import model.Client;

import java.io.IOException;
import java.sql.SQLException;

import exception.ClientException;
import exception.CommandeException;
import exception.LigneCommandeException;
import exception.ProduitException;
import exception.TypeProduitException;



/**
 * Servlet implementation class ClientServlet
 */
@WebServlet("/client/*")
public class ClientServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private final ClientService clientservice = new ClientService();       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ClientServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.setCharacterEncoding("UTF-8");
		
		
		String pathInfo = request.getPathInfo();
		System.out.println("Ato avec "+ pathInfo);
		if(pathInfo =="" || pathInfo=="/") {
			response.sendRedirect(request.getContextPath()+"/client/liste");
			
			return;
		}
		
		String[] segments = pathInfo.split("/");
		
		if(segments.length <2) {
			response.sendRedirect(request.getContextPath() + "/client/liste");
			return ;
		}
		
		switch(segments[1]) {
		case "liste":
			try {
				request.setAttribute("tousClient",clientservice.liste() );
				request.setAttribute("clientNonPaye", clientservice.listeClientNonPaye());
				request.setAttribute("clientPartiellementPaye", clientservice.listeClientPartiellement());
				request.getRequestDispatcher("/listeClient.jsp").forward(request, response);
			} catch (SQLException | ClientException | LigneCommandeException | ProduitException | TypeProduitException | CommandeException e) {
				// TODO Auto-generated catch block
				request.setAttribute("message", e.getMessage());
				request.getRequestDispatcher("/listeClient.jsp").forward(request, response);
			}
			break;
		case "voircommande":
			if(segments.length == 3) {
				try {
					Client client = new Client();
					client.setId(Integer.parseInt(segments[2]));
					request.setAttribute("client", clientservice.trouverAvecCommande(client));
					request.getRequestDispatcher("/listeCommandesClient.jsp").forward(request, response);
				} catch (SQLException | ClientException | LigneCommandeException | ProduitException | TypeProduitException | CommandeException e) {
					// TODO Auto-generated catch block
					request.setAttribute("message", e.getMessage());
					request.getRequestDispatcher("/listeCommandesClient.jsp").forward(request, response);
				}
			}
			break;
		case "modifier":
			
			break;
			
		default:
			response.sendRedirect(request.getContextPath()+"/client/liste");
			break;
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

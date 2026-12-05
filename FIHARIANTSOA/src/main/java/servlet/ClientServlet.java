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



/**
 * Servlet implementation class ClientServlet
 */
@WebServlet("/client")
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
		
		if(pathInfo=="" || pathInfo=="/") {
			response.sendRedirect(request.getContextPath()+"/client/liste");
		}
		
		String[] segments = pathInfo.split("/");
		
		if(segments.length <2) response.sendRedirect(request.getContextPath() + "/client/liste");
		
		switch(segments[1]) {
		case "liste":
			try {
				request.setAttribute("listeClient",clientservice.liste() );
				request.getRequestDispatcher("listeClient.jsp").forward(request, response);
			} catch (SQLException | ClientException e) {
				// TODO Auto-generated catch block
				request.setAttribute("message", e.getMessage());
				request.getRequestDispatcher("listeClient.jsp").forward(request, response);
			}
			break;
		case "modifier":
			
			break;
		case "detail":
			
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

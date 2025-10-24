package controllers;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utiles.ContadorVisitas;

@WebServlet("/ObjetosSesionController")
public class ObjetosSesionController extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public ObjetosSesionController() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		var sess = request.getSession();
		
		ContadorVisitas cont1 = (ContadorVisitas) sess
				.getAttribute("cont1");
		
		if (cont1==null) {
			cont1 = new ContadorVisitas();
			sess.setAttribute("cont1", cont1);
			
		}
		
		cont1.incrementar();
		
		

		var escritor = response.getWriter();

		escritor.append(cont1.toString());


		
		
	
	
	
	
	
	
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

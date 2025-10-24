package controllers;

import java.io.IOException;
import java.util.Optional;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.websocket.Session;

import modelos.Persona;

@WebServlet("/PruebaSesioinnController")
public class PruebaSesioinnController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public PruebaSesioinnController() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession sesion = request.getSession();
		
		response.addHeader("content-type", "text/plain; charset=utf-8");


		var escritor = response.getWriter();

		escritor.println("Tu session: " + sesion.getId());
		for (Cookie cookie : request.getCookies()) {
			escritor.println( cookie.getName() +"=" +cookie.getValue());
		}
		;
		
		Integer visitas = (Integer) sesion.getAttribute("visitas");
		
		
		
		visitas = Optional.ofNullable(visitas )
				.orElse(0)+1;
		
		//Para matar la sesioon: sesion.invalidate();
		sesion.setAttribute("visitas", visitas);
		
		escritor.println("Visitas: "+ visitas);
		
		String saludoFormal = "Hola";
		String saludoFav = saludoFormal;

		saludoFormal = "Buenas tardes";
		
		
		int num1 = 3;
		int num2 = num1;
		
		num1 = 2;
		

		Persona pepe = new Persona(1.70, 22, 75);
		Persona elMasCapo = pepe;
		
		pepe.setAltura(1.5);
		
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

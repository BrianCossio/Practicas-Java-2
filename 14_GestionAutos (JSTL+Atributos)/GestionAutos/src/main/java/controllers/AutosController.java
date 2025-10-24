package controllers;

import java.io.IOException;
import java.util.Optional;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import models.Auto;
import repos.AuutosRepo;

@WebServlet("/AutosController")
public class AutosController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private AuutosRepo repo;
	
    public AutosController() {
    	this.repo = AuutosRepo.getInstance();
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {

		String accion = Optional
				.ofNullable( request.getParameter("accion"))
				.map( String::toLowerCase )
				.orElse("index");
				
		switch (accion) {
			case "index" ->this.getIndex(request,response);
			case "alta" ->this.getAlta(request,response);
			
			
			default -> response
				.sendError(404, "No se encontro la accion: "+accion);
		}
		
	
	}


	private Object getAlta(HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub
		return null;
	}


	private void getIndex(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {
		
		//response.sendRedirect("autos/index.jsp");
		RequestDispatcher rDisp = request
				.getRequestDispatcher("/autos/index.jsp");
		
		Auto autin = repo.getAll()
				.stream().findFirst()
				.orElseGet( ()->new Auto("NO",0) );

		request.setAttribute("patentin", autin.getPatente());
		
		request.setAttribute("autitos", repo.getAll());
		
		rDisp.forward(request, response);
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String accion = Optional
				.ofNullable( request.getParameter("accion"))
				.map( String::toLowerCase )
				.orElse("index");
				
		switch (accion) {
			case "alta" ->this.postAlta(request,response);
			
			
			default -> response
				.sendError(404, "No se encontro la accion: "+accion);
		}

	}


	private void postAlta(HttpServletRequest request, HttpServletResponse response) {
		
		String patente = request.getParameter("patente");
		
		Auto nAuto = new Auto(patente, 120);
		
		repo.agregar(nAuto);
		
		
	}

}

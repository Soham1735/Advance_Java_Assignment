package com.sunbeam.servelts;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.sunbeam.daos.CadidatedDao;
import com.sunbeam.daos.CandidateDaoImpl;
import com.sunbeam.pojos.Candidate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/All")
public class AllCandidated extends HttpServlet {

@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	// TODO Auto-generated method stub
	doProcedure(req, resp);
}
@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doProcedure(req, resp);
	}

protected void doProcedure(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	// TODO Auto-generated method stub
	PrintWriter out=resp.getWriter();
	List<Candidate> list=new ArrayList<>();
	try(CadidatedDao dao=new CandidateDaoImpl())
	{
		list=dao.findAll();
		
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	out.println("<html>");
	out.println("<head>");
	out.println("<link href=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css\" rel=\"stylesheet\" integrity=\"sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB\" crossorigin=\"anonymous\">");
	out.println("<script src=\"https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js\" integrity=\"sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI\" crossorigin=\"anonymous\"></script>");
	out.println("</head>");
	out.println("<body>");
	out.println("<table class=table table-dark>");
	out.println("<thead>");
	out.println("<tr>");
	out.println("<th>Id</th>");
	out.println("<th>Name</th>");
	out.println("<th>Pary</th>");
	out.println("<th>votes</th>");
	out.println("</tr>");
	out.println("</thead>");
	for(Candidate ele:list)
	{
		out.println("<tr>");
		out.println("<td>"+ele.getId()+"</td>");
		out.println("<td>"+ele.getName()+"</td>");
		out.println("<td>"+ele.getParty()+"</td>");
		out.println("<td>"+ele.getVotes()+"</td>");
		out.println("</tr>");
		
	}
	out.println("</table>");
	out.println("</body>");
	out.println("</html>");
}
}

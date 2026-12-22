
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

@WebServlet("/candlist")
public class CandidateListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        doProcedure(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        doProcedure(req, resp);
    }

    protected void doProcedure(HttpServletRequest req,
                               HttpServletResponse resp)
            throws ServletException, IOException {

        List<Candidate> list = new ArrayList<>();

        try (CadidatedDao dao = new CandidateDaoImpl()) {

            list = dao.findAll();

        } catch (Exception e) {

            e.printStackTrace();
            throw new ServletException(
                "Unable to fetch candidate list", e
            );
        }

        resp.setContentType("text/html");
        resp.setCharacterEncoding("UTF-8");

        PrintWriter out = resp.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Candidate List</title>");
        out.println("</head>");

        out.println("<body>");

        out.println("<h2>Candidates</h2>");

        out.println("<form method='post' action='vote'>");

        for (Candidate cand : list) {

            out.printf(
                "<input type='radio' name='candidate' value='%d' required/> %s (%s) <br/>%n",
                cand.getId(),
                cand.getName(),
                cand.getParty()
            );
        }

        out.println("<br/>");
        out.println("<input type='submit' value='Vote'/>");

        out.println("</form>");

        out.println("</body>");
        out.println("</html>");
    }
}

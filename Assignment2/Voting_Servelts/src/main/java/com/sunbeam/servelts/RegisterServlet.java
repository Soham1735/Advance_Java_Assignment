
package com.sunbeam.servelts;

import java.io.IOException;
import java.io.PrintWriter;

import com.sunbeam.daos.UserDao;
import com.sunbeam.daos.UserDaoImpl;
import com.sunbeam.pojos.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.sendRedirect("register.html");
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        int cnt = 0;

        String first_name = req.getParameter("First_Name");
        String last_name = req.getParameter("Last_Name");
        String email = req.getParameter("email");
        String role = req.getParameter("role");
        String password = req.getParameter("password");
        String dob = req.getParameter("dob");

        System.out.println("First Name: " + first_name);
        System.out.println("Last Name: " + last_name);
        System.out.println("Email: " + email);
        System.out.println("Role: " + role);
        System.out.println("DOB: " + dob);

        java.sql.Date dateOfBirth = null;

        if (dob != null && !dob.isEmpty()) {
            dateOfBirth = java.sql.Date.valueOf(dob);
        }

        // Assuming ID is AUTO_INCREMENT
        User us = new User(
            0,
            first_name,
            last_name,
            email,
            password,
            dateOfBirth,
            false,
            role
        );

        try (UserDao dao = new UserDaoImpl()) {

            cnt = dao.save(us);

        } catch (Exception e) {
            e.printStackTrace();
        }

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        out.println("<html><body>");
        out.println("<h3>" + cnt + " rows affected</h3>");
        out.println("</body></html>");
    }
}

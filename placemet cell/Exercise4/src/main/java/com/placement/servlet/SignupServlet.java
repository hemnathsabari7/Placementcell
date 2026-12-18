package com.placement.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import com.placement.dao.UserDAO;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// Handle direct browser GET request
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.sendRedirect("signup.html");
    }

    // Handle signup form POST request
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            if(username == null || email == null ||
               password == null ||
               !username.matches("[A-Za-z0-9]+") ||
               !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$") ||
               password.length() < 6) {

                out.println("<h3>Invalid Details</h3>");
                out.println("<a href='signup.html'>Try Again</a>");
                return;
            }

            UserDAO dao = new UserDAO();

            boolean result =
                dao.register(username, email, password);

            if(result) {
                out.println("<h2>Registration Successful</h2>");
                out.println("<a href='login.html'>Login Now</a>");
            }

        } catch(Exception e) {

            e.printStackTrace();

            out.println("<h3>Registration Failed</h3>");

            out.println("<p>Error: " + e.getMessage() + "</p>");

            out.println("<a href='signup.html'>Try Again</a>");
        }

        out.println("<hr>Register Number: 721225ITDA14");
    }
}
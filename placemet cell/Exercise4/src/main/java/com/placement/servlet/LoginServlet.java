package com.placement.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import com.placement.dao.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// Handle GET request
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.sendRedirect("login.html");
    }

    // Handle POST request
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {

            UserDAO dao = new UserDAO();

            boolean valid = dao.login(username, password);

            if(valid) {

                HttpSession session = request.getSession();

                session.setAttribute("username", username);

                response.sendRedirect("WelcomeServlet");
                return;
            }
            else {
                out.println("<h3>Invalid username or password</h3>");
                out.println("<a href='login.html'>Try Again</a>");
            }

        } catch(Exception e) {

            out.println("<h3>Database connection error</h3>");
            out.println("<a href='login.html'>Try Again</a>");
        }

        out.println("<hr>Register Number: 721225ITDA14");
    }
}
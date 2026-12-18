package com.placement.servlet;

import java.io.*;
import java.util.List;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import com.placement.dao.UserDAO;
import com.placement.model.User;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String escape(String s) {
        if(s == null) return "";

        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if(session == null ||
           session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        String username =
            (String) session.getAttribute("username");

        try {

            UserDAO dao = new UserDAO();

            List<User> users = dao.getAllUsers();

            out.println("<html><body>");

            out.println("<h2>Welcome, " +
                        escape(username) + "!</h2>");

            out.println("<h3>Login Successful.</h3>");

            out.println("<h3>Registered Users</h3>");

            out.println("<table border='1' cellpadding='10'>");

            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Username</th>");
            out.println("<th>Email</th>");
            out.println("<th>Created</th>");
            out.println("</tr>");

            for(User u : users) {

                out.println("<tr>");

                out.println("<td>" + u.getId() + "</td>");

                out.println("<td>" +
                            escape(u.getUsername()) + "</td>");

                out.println("<td>" +
                            escape(u.getEmail()) + "</td>");

                out.println("<td>" +
                            escape(u.getCreated()) + "</td>");

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("<br><a href='LogoutServlet'>Logout</a>");

            out.println("<hr>");
            out.println("Register Number: YOUR_REGISTER_NUMBER");
            out.println("<br>Server Time: " +
                        new java.util.Date());

            out.println("</body></html>");

        }
        catch(Exception e) {

            out.println("<h3>Unable to load users.</h3>");
            out.println("<hr>Register Number: 721225ITDA14");
        }
    }
}
package com.placement.servlet;

import java.io.*;
import java.util.Date;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if(session != null) {
            session.invalidate();
        }

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        out.println("<h2>You have logged out successfully!</h2>");

        out.println("<a href='login.html'>Login Again</a>");

        out.println("<hr>");

        out.println("Register Number:721225ITDA14");

        out.println("<br>Server Time: " + new Date());

        out.println("</body></html>");
    }
}
package com.add;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/add")
public class AddServlet extends HttpServlet
{
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
	    int i = Integer.parseInt(req.getParameter("number1"));
	    int j = Integer.parseInt(req.getParameter("number2"));
	    int k = i + j;
	    
	    
	    Cookie cookie=new Cookie("k", k +"");
	    res.addCookie(cookie);
	    
	    
	    
//	    
//	    HttpSession session=req.getSession();           #use of Http session
//	    session.setAttribute("k", k);
	    
	    
//	   req.setAttribute("k", k);    #one way to send the attribute to another servlet page 
//	    RequestDispatcher rd=req.getRequestDispatcher("/sq");
//	    rd.forward(req, res);
	    
//	    res.sendRedirect("sq?k="+k);      //this concept comes under session management where send the value from one servlet to another servlet
	    
	    
	    res.sendRedirect("sq");
	    
	    //printing k value in the broswer
//	    PrintWriter out = res.getWriter();
//	    out.println("Result is: " + k);
	}
 
}

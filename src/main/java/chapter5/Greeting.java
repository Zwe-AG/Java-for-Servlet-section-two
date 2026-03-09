package chapter5;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns= {"/greeting"})
public class Greeting extends HttpServlet{
   public void doGet(HttpServletRequest req,HttpServletResponse rep)throws ServletException, IOException{
	   rep.setContentType("text/html;charset=UTF-8");
	   
	   req.setCharacterEncoding("UTF-8");
	   PrintWriter out = rep.getWriter();
	   

	   String name = req.getParameter("user");
	   
//	   Page.header(out);
	   out.println("<p>Hello "+name+"さん"+"</p>");
//	   Page.footer(out);
	   	
	   			   
  }
}

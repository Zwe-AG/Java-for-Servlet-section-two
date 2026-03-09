package chapter10;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns= {"/chapter10/hello"})
public class Mondai9 extends HttpServlet {
	public void doGet(HttpServletRequest request,HttpServletResponse response)
	throws ServletException,IOException{
		response.setContentType("text/plain;charset=UTF-8");
		
		PrintWriter out = response.getWriter();
		out.println("hello zwe htet");
		out.println("こんにちは");
		out.println(new Date());
	}
}


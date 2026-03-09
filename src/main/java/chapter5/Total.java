package chapter5;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/total")
public class Total extends HttpServlet{
	public void doPost(HttpServletRequest req,HttpServletResponse rep)throws ServletException,IOException{
		rep.setContentType("text/html;charset=UTF-8");
		req.setCharacterEncoding("UTF-8");
		int first = Integer.parseInt(req.getParameter("first"));
		int second = Integer.parseInt(req.getParameter("second"));
		rep.getWriter().printf("計算ー＞%d × %d = %d",first,second,first*second);
	}
}
package Controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/jrlogout")
public class jrlogout extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession hs = req.getSession(false);
		
		if(hs!=null)
		{
			hs.invalidate();
			resp.sendRedirect("jobrecruiterSignin.jsp");
		}else
		{
			resp.sendRedirect("sessionExpired.html");
		}
	}

	
}

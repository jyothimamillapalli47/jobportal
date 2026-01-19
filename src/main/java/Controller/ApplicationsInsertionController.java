package Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.ApplicationsDAO;
import model.ApplicationsPojo;

@WebServlet("/Applicationsinsertion")
public class ApplicationsInsertionController extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter pw= resp.getWriter();
		
		int app_id=Integer.parseInt(req.getParameter("job_id"));
		String recruiter_id = req.getParameter("recruiter_id");
		Timestamp t = Timestamp.valueOf(LocalDateTime.now());
		HttpSession hs = req.getSession(false);
		if(hs!=null)
		{
			hs.setAttribute("jpapp_id", app_id);
			hs.setAttribute("jr_recruiter_id", recruiter_id);
			String jsemail = (String)hs.getAttribute("jsemail");
			
			ApplicationsPojo ap = new ApplicationsPojo(app_id, jsemail, recruiter_id, t);
			try {
				ApplicationsDAO apdao = new ApplicationsDAO();
				apdao.insertApplications(ap);
				resp.sendRedirect("appliedjobs.html");
			} catch (ClassNotFoundException | SQLException e) {
				
				e.printStackTrace();
			}
			
			
		}
		
	}

	
}

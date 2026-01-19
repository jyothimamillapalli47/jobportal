package Controller;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.JobRecruiterDAO;
import model.JobRecruiterPojo;
import model.JobsPostedDAO;
import model.JobsPostedPojo;

@WebServlet("/upload")
public class JobsUploadController extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String cmpname = req.getParameter("companyname");
		String loc = req.getParameter("location");
		String rolesreq = req.getParameter("rolesreq");
		String vacancies = req.getParameter("vacancies");
		Date stdate = Date.valueOf(req.getParameter("stdate"));
		Date enddate = Date.valueOf(req.getParameter("enddate"));
		String jbtype = req.getParameter("jobtype");
		String sal = req.getParameter("salary");
		
		HttpSession hs = req.getSession(false);
		
		if(hs!=null)
		{
			
			String recruiter_id = (String)hs.getAttribute("recruiter_Id");
			JobsPostedPojo jpp = new JobsPostedPojo(cmpname, loc,rolesreq, vacancies, jbtype, sal,recruiter_id, stdate,enddate);
			
				try {
					JobsPostedDAO jpdao = new JobsPostedDAO();
					jpdao.postingjobs(jpp);
					hs.setAttribute("jobcmpname", cmpname);
					hs.setAttribute("jobloc", loc);
					hs.setAttribute("jobrolesreq", rolesreq);
					hs.setAttribute("jobvacancies", vacancies);
					hs.setAttribute("stdate", stdate);
					hs.setAttribute("enddate", enddate);
					hs.setAttribute("jobtype", jbtype);
					hs.setAttribute("jobsal", sal);
					resp.sendRedirect("JobPostsDashboard.jsp");
				} catch (ClassNotFoundException | SQLException e) {
					
					e.printStackTrace();
				}
	
			
		}else
		{
			resp.sendRedirect("sessionExpired.html");
		}
		
	}
	
	

}

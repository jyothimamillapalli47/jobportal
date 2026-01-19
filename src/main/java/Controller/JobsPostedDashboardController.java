package Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import java.util.ListIterator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.JobsPostedDAO;
import model.JobsPostedPojo;

@WebServlet("/jsapplications")
public class JobsPostedDashboardController extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		PrintWriter pw= resp.getWriter();
		try {
			JobsPostedDAO jpdao= new JobsPostedDAO();
			List<JobsPostedPojo> jobslist = jpdao.getAllJobs();
			ListIterator<JobsPostedPojo>jobIterator = jobslist.listIterator();
			
			pw.print("<table border=\"2\">\r\n"
					+ "<tr>\r\n"
					+ "<th>S.No</th><th>Company Name</th><th>Location</th><th>Roles required</th><th>Vacancies</th><th>Start Date</th><th>End Date</th>\r\n"
					+ "<th>Job Type</th><th>Salary</th><th>Recruiter_ID</th>");
			int i=1;
			while (jobIterator.hasNext()) {
				JobsPostedPojo ele = jobIterator.next();
				pw.print("<tr><td>"+i+"</td><td>"+ele.getCompanyname()+"</td><td>"+ele.getLocation()+"</td><td>"
						+ele.getRolesreq()+"</td><td>"+ele.getVacancies()+"</td><td>"+ele.getStartdate()+"</td><td>"
						+ele.getEnddate()+"</td><td>"+ele.getJobtype()+"</td><td>"+ele.getSalary()+"</td><td>"
						+ele.getRecruiter_id()+"</td></tr>");
				i++;
			}
			pw.print("</table>");
			
			pw.print("<a href='jrhomepage.html'><input type='button' value='Back'/></a> "
					+ "<a href='UploadPage.html'><input type='button' value='Postnewjobs'/></a>");
			
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
		
	}
	
	

}

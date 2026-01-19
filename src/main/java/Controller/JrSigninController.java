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
import javax.servlet.http.HttpSession;

import model.JobRecruiterDAO;
import model.JobRecruiterPojo;

@WebServlet("/jrsignin")
public class JrSigninController extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String email = req.getParameter("email");
		String pswd = req.getParameter("password");

		try {
			JobRecruiterDAO jrdao = new JobRecruiterDAO();
			List<JobRecruiterPojo> jrlist = jrdao.getAllRecruiters();
			ListIterator<JobRecruiterPojo> li = jrlist.listIterator();
			boolean found = false;
			while (li.hasNext()) {
				JobRecruiterPojo ele = li.next();
				if (ele.getEmail().equals(email) && ele.getPswd().equals(pswd)) {
					found = true;
					HttpSession jrsession = req.getSession();
					if (jrsession != null) {
						jrsession.setAttribute("jrName", ele.getName());
						jrsession.setAttribute("jrEmail", ele.getEmail());
						jrsession.setAttribute("jrPhone", ele.getPhone());
						jrsession.setAttribute("jrPassword", ele.getPswd());
						jrsession.setAttribute("jrDegree", ele.getDegree());
						jrsession.setAttribute("jrCompany Name", ele.getCmpname());
						jrsession.setAttribute("jrRole", ele.getRole());
						jrsession.setAttribute("jrLocation", ele.getLoc());
						jrsession.setAttribute("recruiter_Id", ele.getRecruiter_Id());
					} else {
						resp.sendRedirect("sessionExpired.html");
					}

				}
			}

			if (found)
				resp.sendRedirect("jrhomepage.html");
			else
				resp.sendRedirect("InvalidCredentials.html");

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}

	}

}

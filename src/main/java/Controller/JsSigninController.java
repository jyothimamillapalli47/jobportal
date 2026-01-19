package Controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.ListIterator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.JobSeekerDAO;
import model.JobSeekerPojo;

@WebServlet("/jssignin")
public class JsSigninController extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String email = req.getParameter("email");
		String pswd = req.getParameter("password");

		try {
			JobSeekerDAO jsdao = new JobSeekerDAO();
			List<JobSeekerPojo> jslist = jsdao.getAllSeekers();
			ListIterator<JobSeekerPojo> li = jslist.listIterator();

			boolean found = false;
			while (li.hasNext()) {
				JobSeekerPojo ele = li.next();

				if (ele.getEmail().equals(email) && ele.getPswd().equals(pswd)) {

					found = true;
					HttpSession hs = req.getSession();
					if (hs != null) {
						hs.setAttribute("jsname", ele.getName());
						hs.setAttribute("jsemail", ele.getEmail());
						hs.setAttribute("jsphone", ele.getPhone());
						hs.setAttribute("jspswd", ele.getPswd());
						hs.setAttribute("jsdegree", ele.getDegree());
						hs.setAttribute("jsjobtype", ele.getJobtype());
						hs.setAttribute("jsaddress", ele.getAddress());
						hs.setAttribute("jsgender", ele.getGender());
					} else {
						resp.sendRedirect("sessionExpired.html");
					}
				}
			}
			if (found) {
				resp.sendRedirect("JobSeekerDashboard.html");

			} else {
				resp.sendRedirect("InvalidCredentials.html");
			}

		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();
		}

	}

}

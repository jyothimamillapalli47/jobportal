package Controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.ListIterator;
import java.util.Random;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.JobRecruiterDAO;
import model.JobRecruiterPojo;

@WebServlet("/jrsignup")
public class JrSignUpController extends HttpServlet {

	public static String getRecruiterId() {
		Random r = new Random();
		int len = 8 + r.nextInt(5);
		String res = "";

		for (int i = 0; i < len; i++) {
			res += (r.nextInt(len) + 1);
		}
		return res;
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String name = req.getParameter("jsname");
		String email = req.getParameter("jsemail");
		String phone = req.getParameter("jsphone");
		String pswd = req.getParameter("jspswd");
		String degree = req.getParameter("HighestDegree");

		String companyname = req.getParameter("companyname");
		String role = req.getParameter("role");
		String loc = req.getParameter("companyloc");
		String recruiter_Id = getRecruiterId();

		JobRecruiterPojo jrp = new JobRecruiterPojo(name, email, phone, pswd, degree, companyname, role, loc,
				recruiter_Id);

		try {
			JobRecruiterDAO jrdao = new JobRecruiterDAO();
			jrdao.insertIntojrdb(jrp);
			resp.sendRedirect("jobrecruiterSignin.jsp");
		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();
		}

	}

}

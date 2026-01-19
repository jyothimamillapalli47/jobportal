package Controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.JobSeekerDAO;
import model.JobSeekerPojo;

@WebServlet("/jssignup")
public class JsSignupController extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String name = req.getParameter("jsname");
		String email = req.getParameter("jsemail");
		String phone = req.getParameter("jsphone");
		String pswd = req.getParameter("jspswd");
		String degree = req.getParameter("HighestDegree");
		String jobtype = req.getParameter("jobtype");
		String address = req.getParameter("address");
		String gender = req.getParameter("Gender");

		JobSeekerPojo jsp = new JobSeekerPojo(name, email, address, pswd, phone, degree, jobtype, gender);

		try {
			JobSeekerDAO jspdao = new JobSeekerDAO();
			jspdao.insertintoJSDB(jsp);
			System.out.println(" Data inserted");
			resp.sendRedirect("jobseekerSignin.jsp");
		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();
		}
	}

}

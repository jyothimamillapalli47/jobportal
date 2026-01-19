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

import model.AllAppliedlistForRecruitersPojo;
import model.AllAppliedrDAO;

@WebServlet("/viewappliedjobs")
public class ViewAppliedJoblistsController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html; charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter pw = resp.getWriter();
        HttpSession hs = req.getSession(false);

        if (hs != null) {
            String r_id = (String) hs.getAttribute("recruiter_Id");

            try {
                AllAppliedrDAO aprdao = new AllAppliedrDAO();
                List<AllAppliedlistForRecruitersPojo> myrlist = aprdao.getAllJobSeekers(r_id);
                ListIterator<AllAppliedlistForRecruitersPojo> li = myrlist.listIterator();

                // ---------- STYLED HTML ----------
                pw.println("<html><head><title>Applied Job Seekers</title>");
                pw.println("<style>");
                pw.println("body {font-family: 'Poppins', sans-serif; background: linear-gradient(135deg, #74ABE2, #5563DE); "
                        + "display: flex; justify-content: center; align-items: center; min-height: 100vh; margin: 0;}");
                pw.println(".container {background: #fff; padding: 40px 50px; border-radius: 15px; "
                        + "box-shadow: 0 5px 20px rgba(0,0,0,0.3); width: 95%; max-width: 1200px; text-align: center;}");
                pw.println("h2 {color: #333; margin-bottom: 25px; font-size: 26px;}");
                pw.println("table {width: 100%; border-collapse: collapse; border-radius: 10px; overflow: hidden;}");
                pw.println("th, td {padding: 14px; text-align: center; border-bottom: 1px solid #ddd; font-size: 15px;}");
                pw.println("th {background-color: #5563DE; color: white;}");
                pw.println("tr:hover {background-color: #f2f2f2;}");
                pw.println(".back-btn {margin-top: 25px; background-color: #5563DE; color: white; border: none; "
                        + "padding: 12px 20px; border-radius: 6px; cursor: pointer; transition: 0.3s; font-weight: 600;}");
                pw.println(".back-btn:hover {background-color: #333; transform: scale(1.05);}");
                pw.println("</style></head><body>");

                pw.println("<div class='container'>");
                pw.println("<h2>📋 Job Seekers Who Applied for Your Jobs</h2>");

                pw.println("<table>");
                pw.println("<tr><th>S.No</th><th>Name</th><th>Email</th><th>Phone</th>"
                        + "<th>Company Name</th><th>Recruiter ID</th><th>Location</th>"
                        + "<th>Role Required</th><th>Vacancies</th><th>Applied Date</th></tr>");

                int i = 1;
                while (li.hasNext()) {
                    AllAppliedlistForRecruitersPojo ele = li.next();
                    pw.println("<tr>");
                    pw.println("<td>" + i + "</td>"
                            + "<td>" + ele.getName() + "</td>"
                            + "<td>" + ele.getEmail() + "</td>"
                            + "<td>" + ele.getPhone() + "</td>"
                            + "<td>" + ele.getCompanyname() + "</td>"
                            + "<td>" + ele.getR_id() + "</td>"
                            + "<td>" + ele.getLoc() + "</td>"
                            + "<td>" + ele.getRoles_req() + "</td>"
                            + "<td>" + ele.getVacancies() + "</td>"
                            + "<td>" + ele.getApplied_date() + "</td>");
                    pw.println("</tr>");
                    i++;
                }

                pw.println("</table>");
                pw.println("<form action='jrhomepage.html'>"
                        + "<button class='back-btn'>⬅ Back to Dashboard</button>"
                        + "</form>");
                pw.println("</div></body></html>");

            } catch (ClassNotFoundException | SQLException e) {
                e.printStackTrace();
            }
        } else {
            resp.sendRedirect("sessionExpired.html");
        }
    }
}

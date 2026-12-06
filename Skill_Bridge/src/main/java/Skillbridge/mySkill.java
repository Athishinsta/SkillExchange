package Skillbridge;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class mySkill
 */
@WebServlet("/mySkill")
public class mySkill extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public mySkill() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		HttpSession session = request.getSession(false);

		if(session == null || session.getAttribute("user_id") == null) {

			response.sendRedirect("login.html");
			return;

		}

		int userId = (Integer)session.getAttribute("user_id");

		try {

			String query = "SELECT * FROM skills WHERE user_id=? ORDER BY skill_id DESC";

			PreparedStatement ps = myconnection.getConnection().prepareStatement(query);

			ps.setInt(1,userId);

			ResultSet rs = ps.executeQuery();

			out.println("<!DOCTYPE html>");
			out.println("<html>");
			out.println("<head>");
			out.println("<title>My Skills</title>");
			out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
			out.println("</head>");
			out.println("<body class='bg-light'>");

			out.println("<nav class='navbar navbar-dark bg-dark'>");
			out.println("<div class='container'>");
			out.println("<a class='navbar-brand' href='dashboard.html'>SkillBridge</a>");
			out.println("<a href='dashboard.html' class='btn btn-warning'>Dashboard</a>");
			out.println("</div>");
			out.println("</nav>");

			out.println("<div class='container mt-5'>");

			out.println("<div class='d-flex justify-content-between mb-3'>");
			out.println("<h2>My Skills</h2>");
			out.println("<a href='addSkill.html' class='btn btn-primary'>Add Skill</a>");
			out.println("</div>");

			out.println("<table class='table table-bordered table-hover'>");

			out.println("<tr class='table-dark'>");
			out.println("<th>ID</th>");
			out.println("<th>Skill</th>");
			out.println("<th>Category</th>");
			out.println("<th>Type</th>");
			out.println("<th>Description</th>");
			out.println("<th>Action</th>");
			out.println("</tr>");

			while(rs.next()) {

				out.println("<tr>");
				out.println("<td>"+rs.getInt("skill_id")+"</td>");
				out.println("<td>"+rs.getString("skill_name")+"</td>");
				out.println("<td>"+rs.getString("category")+"</td>");
				out.println("<td>"+rs.getString("skill_type")+"</td>");
				out.println("<td>"+rs.getString("description")+"</td>");
				out.println("<td>");
				out.println("<a href='editSkill?id="+rs.getInt("skill_id")+"' class='btn btn-success btn-sm'>Edit</a> ");
				out.println("<a href='deleteSkill?id="+rs.getInt("skill_id")+"' class='btn btn-danger btn-sm' onclick=\"return confirm('Are you sure you want to delete this skill?');\">Delete</a>");
				out.println("</td>");
				out.println("</tr>");

			}

			out.println("</table>");
			out.println("</div>");
			out.println("</body>");
			out.println("</html>");

		}catch(Exception e){
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

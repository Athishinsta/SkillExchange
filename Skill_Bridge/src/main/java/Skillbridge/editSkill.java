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
 * Servlet implementation class editSkill
 */
@WebServlet("/editSkill")
public class editSkill extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public editSkill() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();
		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("user_id") == null) {
			response.sendRedirect("login.html");
			return;
		}

		int userId = (Integer) session.getAttribute("user_id");
		int skillId = Integer.parseInt(request.getParameter("id"));

		try {

			String query = "SELECT * FROM skills WHERE skill_id=? AND user_id=?";

			PreparedStatement ps = myconnection.getConnection().prepareStatement(query);

			ps.setInt(1, skillId);
			ps.setInt(2, userId);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				out.println("<!DOCTYPE html>");
				out.println("<html>");
				out.println("<head>");
				out.println("<title>Edit Skill</title>");
				out.println(
						"<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
				out.println("</head>");

				out.println("<body class='bg-light'>");

				out.println("<div class='container mt-5'>");
				out.println("<div class='row justify-content-center'>");
				out.println("<div class='col-md-6'>");

				out.println("<div class='card shadow'>");

				out.println("<div class='card-header bg-warning'>");
				out.println("<h3>Edit Skill</h3>");
				out.println("</div>");

				out.println("<div class='card-body'>");

				out.println("<form action='editSkill' method='post'>");

				out.println("<input type='hidden' name='skillId' value='" + rs.getInt("skill_id") + "'>");

				out.println("<div class='mb-3'>");
				out.println("<label>Skill Name</label>");
				out.println("<input type='text' name='skillName' class='form-control' value='"
						+ rs.getString("skill_name") + "' required>");
				out.println("</div>");

				out.println("<div class='mb-3'>");
				out.println("<label>Category</label>");
				out.println("<input type='text' name='category' class='form-control' value='" + rs.getString("category")
						+ "' required>");
				out.println("</div>");

				out.println("<div class='mb-3'>");
				out.println("<label>Skill Type</label>");
				out.println("<select name='skillType' class='form-select'>");

				String type = rs.getString("skill_type");

				if (type.equals("Teach")) {

					out.println("<option selected>Teach</option>");
					out.println("<option>Learn</option>");

				} else {

					out.println("<option>Teach</option>");
					out.println("<option selected>Learn</option>");

				}

				out.println("</select>");
				out.println("</div>");

				out.println("<div class='mb-3'>");
				out.println("<label>Description</label>");
				out.println("<textarea name='description' class='form-control'>" + rs.getString("description")
						+ "</textarea>");
				out.println("</div>");

				out.println("<button type='submit' class='btn btn-warning'>");
				out.println("Update Skill");
				out.println("</button>");

				out.println(" <a href='mySkill' class='btn btn-secondary'>Cancel</a>");

				out.println("</form>");

				out.println("</div>");
				out.println("</div>");
				out.println("</div>");
				out.println("</div>");
				out.println("</div>");
				out.println("</body>");
				out.println("</html>");

			}
		} catch (Exception e) {

			e.printStackTrace();

		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
//		doGet(request, response);

		response.setContentType("text/html");
		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("user_id") == null) {

			response.sendRedirect("login.html");
			return;

		}

		int userId = (Integer) session.getAttribute("user_id");
		int skillId = Integer.parseInt(request.getParameter("skillId"));

		String skillName = request.getParameter("skillName");
		String category = request.getParameter("category");
		String skillType = request.getParameter("skillType");
		String description = request.getParameter("description");

		try {

			String query = "UPDATE skills SET skill_name=?,category=?,skill_type=?,description=? WHERE skill_id=? AND user_id=?";

			PreparedStatement ps = myconnection.getConnection().prepareStatement(query);

			ps.setString(1, skillName);
			ps.setString(2, category);
			ps.setString(3, skillType);
			ps.setString(4, description);
			ps.setInt(5, skillId);
			ps.setInt(6, userId);

			ps.executeUpdate();

			response.sendRedirect("mySkill");

		} catch (Exception e) {

			e.printStackTrace();

		}
	}

}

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

/**
 * Servlet implementation class viewProfile
 */
@WebServlet("/viewProfile")
public class viewProfile extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public viewProfile() {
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

		int userId = Integer.parseInt(request.getParameter("user_id"));

		try {

			String query1 = "select * from users where user_id=?";

			PreparedStatement psUser = myconnection.getConnection().prepareStatement(query1);

			psUser.setInt(1, userId);

			ResultSet rsUser = psUser.executeQuery();

			out.println("<!DOCTYPE html>");
			out.println("<html>");
			out.println("<head>");

			out.println("<title>User Profile</title>");

			out.println(
					"<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

			out.println(
					"<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.6.0/css/all.min.css'>");

			out.println("</head>");

			out.println("<body class='bg-light'>");

			out.println("<nav class='navbar navbar-expand-lg navbar-dark bg-dark'>");
			out.println("<div class='container'>");
			out.println("<a class='navbar-brand fw-bold' href='dashboard.html'>");
			out.println("<i class='fa-solid fa-handshake-angle'></i> SkillBridge");
			out.println("</a>");
			out.println("</div>");
			out.println("</nav>");

			out.println("<div class='container my-5'>");

			if (rsUser.next()) {

				out.println("<div class='card shadow bg-light'>");

				out.println("<div class='card-body'>");

				out.println("<h2 class='text-primary mb-4'>");
				out.println(rsUser.getString("full_name"));
				out.println("</h2>");

				out.println("<p><strong>Email :</strong> " + rsUser.getString("email") + "</p>");

				out.println("<p><strong>City :</strong> " + rsUser.getString("city") + "</p>");

				out.println("<p><strong>Bio :</strong> " + rsUser.getString("bio") + "</p>");

				out.println("<hr>");

				out.println("<h4 class='mb-3'>Skills</h4>");

				String query2 = "select * from skills where user_id=?";

				PreparedStatement psSkill = myconnection.getConnection().prepareStatement(query2);

				psSkill.setInt(1, userId);

				ResultSet rsSkill = psSkill.executeQuery();

				boolean skillFound = false;

				out.println("<table class='table table-bordered'>");

				out.println("<thead class='table-dark'>");

				out.println("<tr>");
				out.println("<th>Skill</th>");
				out.println("<th>Category</th>");
				out.println("<th>Skill Type</th>");
				out.println("<th>Description</th>");
				out.println("</tr>");

				out.println("</thead>");

				out.println("<tbody>");

				while (rsSkill.next()) {

					skillFound = true;

					out.println("<tr>");

					out.println("<td>");
					out.println(rsSkill.getString("skill_name"));
					out.println("</td>");

					out.println("<td>");
					out.println(rsSkill.getString("category"));
					out.println("</td>");

					out.println("<td>");
					out.println(rsSkill.getString("skill_type"));
					out.println("</td>");

					out.println("<td>");
					out.println(rsSkill.getString("description"));
					out.println("</td>");

					out.println("</tr>");

				}

				out.println("</tbody>");

				out.println("</table>");

				if (!skillFound) {

					out.println("<div class='alert alert-warning'>");

					out.println("No Skills Added.");

					out.println("</div>");

				}

				out.println("<div class='mt-4'>");
				out.println("<a href='request.html?receiver_id=" + userId + "' class='btn btn-primary'>");
				out.println("<i class='fa-solid fa-paper-plane'></i> Send Request");
				out.println("</a>");
				out.println("<a href='search.html' class='btn btn-secondary'>");
				out.println("<i class='fa-solid fa-arrow-left'></i> Back");
				out.println("</a>");
				out.println("</div>");
				out.println("</div>");
				out.println("</div>");

			}

			else {
				out.println("<div class='alert alert-danger'>");
				out.println("User Not Found.");
				out.println("</div>");
			}

			out.println("</div>");
			out.println(
					"<script src='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js'></script>");
			out.println("</body>");
			out.println("</html>");

			rsUser.close();
			psUser.close();
		}

		catch (Exception e) {

			e.printStackTrace();
			out.println("<h3>" + e.getMessage() + "</h3>");

		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

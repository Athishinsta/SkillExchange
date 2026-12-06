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
 * Servlet implementation class searchSkill
 */
@WebServlet("/searchSkill")
public class searchSkill extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public searchSkill() {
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

		String keyword = request.getParameter("keyword");

		if (keyword == null) {
			keyword = "";
		}

		try {

			String query = "SELECT users.user_id, users.full_name, users.city, skills.skill_name, skills.category "
					+ "FROM users INNER JOIN skills ON users.user_id = skills.user_id "
					+ "WHERE skills.skill_name LIKE ? "
					+ "OR skills.category LIKE ? "
					+ "OR users.city LIKE ? "
					+ "ORDER BY users.full_name";

			PreparedStatement ps = myconnection.getConnection().prepareStatement(query);

			ps.setString(1, "%" + keyword + "%");
			ps.setString(2, "%" + keyword + "%");
			ps.setString(3, "%" + keyword + "%");

			ResultSet rs = ps.executeQuery();

			out.println("<!DOCTYPE html>");
			out.println("<html>");
			out.println("<head>");

			out.println("<title>Search Result</title>");

			out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

			out.println("<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.6.0/css/all.min.css'>");

			out.println("<link rel='stylesheet' href='css/search.css'>");

			out.println("</head>");

			out.println("<body>");

			out.println("<nav class='navbar navbar-expand-lg navbar-dark bg-dark'>");
			out.println("<div class='container'>");
			out.println("<a class='navbar-brand fw-bold' href='dashboard.html'>");
			out.println("<i class='fa-solid fa-handshake-angle'></i> SkillBridge");
			out.println("</a>");
			out.println("</div>");
			out.println("</nav>");

			out.println("<div class='container my-5'>");

			out.println("<h2 class='text-center mb-4'>Search Results</h2>");

			out.println("<div class='mb-4'>");
			out.println("<a href='search.html' class='btn btn-secondary'>");
			out.println("<i class='fa-solid fa-arrow-left'></i> Back");
			out.println("</a>");
			out.println("</div>");

			boolean found = false;

			while (rs.next()) {

				found = true;

				out.println("<div class='result-card'>");

				out.println("<h4>");
				out.println(rs.getString("full_name"));
				out.println("</h4>");

				out.println("<p>");
				out.println("<i class='fa-solid fa-location-dot'></i> ");
				out.println(rs.getString("city"));
				out.println("</p>");

				out.println("<p>");
				out.println("<strong>Skill :</strong> ");
				out.println(rs.getString("skill_name"));
				out.println("</p>");

				out.println("<p>");
				out.println("<strong>Category :</strong> ");
				out.println(rs.getString("category"));
				out.println("</p>");

				out.println("<a href='viewProfile?user_id=");
				out.println(rs.getInt("user_id"));
				out.println("' class='btn btn-primary'>");

				out.println("View Profile");

				out.println("</a>");

				out.println("</div>");

			}

			if (!found) {

				out.println("<div class='alert alert-warning text-center'>");
				out.println("<h4>No Skills Found</h4>");
				out.println("<p>No users matched your search.</p>");
				out.println("</div>");

			}

			out.println("</div>");

			out.println("<script src='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js'></script>");

			out.println("</body>");
			out.println("</html>");

		} catch (Exception e) {

			e.printStackTrace();
			out.println("<h3>Error : " + e.getMessage() + "</h3>");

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

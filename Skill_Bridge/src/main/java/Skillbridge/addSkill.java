package Skillbridge;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class addSkill
 */
@WebServlet("/addSkill")
public class addSkill extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public addSkill() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		
		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		HttpSession session = request.getSession(false);

		if(session == null || session.getAttribute("user_id") == null) {

			response.sendRedirect("login.html");
			return;

		}

		int userId = (Integer) session.getAttribute("user_id");

		String skillName = request.getParameter("skillName");
		String category = request.getParameter("category");
		String skillType = request.getParameter("skillType");
		String description = request.getParameter("description");

		try {

			String query = "INSERT INTO skills(user_id,skill_name,category,skill_type,description) VALUES(?,?,?,?,?)";

			PreparedStatement ps = myconnection.getConnection().prepareStatement(query);

			ps.setInt(1, userId);
			ps.setString(2, skillName);
			ps.setString(3, category);
			ps.setString(4, skillType);
			ps.setString(5, description);

			if(ps.executeUpdate() > 0) {

				out.println("<script>");
				out.println("alert('Skill Added Successfully');");
				out.println("window.location='dashboard.html';");
				out.println("</script>");

			}else {

				out.println("<script>");
				out.println("alert('Failed to Add Skill');");
				out.println("window.location='addSkill.html';");
				out.println("</script>");

			}
			
		}catch(Exception e) {

			e.printStackTrace();

			out.println("<script>");
			out.println("alert('Something Went Wrong');");
			out.println("window.location='addSkill.html';");
			out.println("</script>");

		}
	}

}

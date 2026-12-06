package Skillbridge;

import java.io.IOException;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class deleteSkill
 */
@WebServlet("/deleteSkill")
public class deleteSkill extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public deleteSkill() {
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
		HttpSession session = request.getSession(false);

		if(session == null || session.getAttribute("user_id") == null) {

			response.sendRedirect("login.html");
			return;

		}

		int userId = (Integer)session.getAttribute("user_id");

		int skillId = Integer.parseInt(request.getParameter("id"));

		try {

			String query = "DELETE FROM skills WHERE skill_id=? AND user_id=?";

			PreparedStatement ps = myconnection.getConnection().prepareStatement(query);

			ps.setInt(1, skillId);
			ps.setInt(2, userId);
			
			ps.executeUpdate();

			response.sendRedirect("mySkill");

		}catch(Exception e){

			e.printStackTrace();

			response.sendRedirect("mySkill");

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

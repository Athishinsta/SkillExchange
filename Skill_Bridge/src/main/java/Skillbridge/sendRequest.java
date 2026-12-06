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
 * Servlet implementation class sendRequest
 */
@WebServlet("/sendRequest")
public class sendRequest extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public sendRequest() {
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
//		doGet(request, response);
		
		response.setContentType("text/html");

		PrintWriter out = response.getWriter();
		
		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("user_id") == null) {
		    response.sendRedirect("login.html");
		    return;
		}

		int senderId = (Integer) session.getAttribute("user_id");
		int receiverId = Integer.parseInt(request.getParameter("receiver_id"));

		try {

			
			String senderSkill = request.getParameter("sender_skill");
			String receiverSkill = request.getParameter("receiver_skill");
			String message = request.getParameter("message");

			String query = "INSERT INTO exchange_requests "
					+ "(sender_id, receiver_id, sender_skill, receiver_skill, message, status) "
					+ "VALUES (?, ?, ?, ?, ?, ?)";

			PreparedStatement ps = myconnection.getConnection().prepareStatement(query);

			ps.setInt(1, senderId);
			ps.setInt(2, receiverId);
			ps.setString(3, senderSkill);
			ps.setString(4, receiverSkill);
			ps.setString(5, message);
			ps.setString(6, "Pending");

			if (ps.executeUpdate() > 0) {

				out.println("<script>");
				out.println("alert('Request Sent Successfully');");
				out.println("location='dashboard.html';");
				out.println("</script>");

			}

			else {

				out.println("<script>");
				out.println("alert('Failed to Send Request');");
				out.println("location='request.html';");
				out.println("</script>");

			}
		}

		catch (Exception e) {

			e.printStackTrace();
			out.println("<h3>Error : " + e.getMessage() + "</h3>");

		}
	}

}

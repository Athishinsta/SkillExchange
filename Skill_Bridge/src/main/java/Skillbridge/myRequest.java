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
 * Servlet implementation class myRequest
 */
@WebServlet("/myRequest")
public class myRequest extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public myRequest() {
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

		try {

			HttpSession session = request.getSession();

			int userId = (Integer) session.getAttribute("user_id");

			String query = "SELECT er.request_id, u.full_name, er.sender_skill, "
					+ "er.receiver_skill, er.message, er.status, er.request_date "
					+ "FROM exchange_requests er "
					+ "INNER JOIN users u ON er.sender_id = u.user_id "
					+ "WHERE er.receiver_id=? "
					+ "ORDER BY er.request_date DESC";

			PreparedStatement ps = myconnection.getConnection().prepareStatement(query);

			ps.setInt(1, userId);

			ResultSet rs = ps.executeQuery();

			out.println("<!DOCTYPE html>");
			out.println("<html>");
			out.println("<head>");

			out.println("<title>My Requests</title>");

			out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

			out.println("<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.6.0/css/all.min.css'>");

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

			out.println("<h2 class='text-center mb-4'>My Skill Exchange Requests</h2>");

			boolean found = false;

			while (rs.next()) {

				found = true;

				out.println("<div class='card shadow mb-4'>");

				out.println("<div class='card-body'>");

				out.println("<h4 class='text-primary'>");
				out.println(rs.getString("full_name"));
				out.println("</h4>");
				out.println("<p><strong>Offering :</strong> "
						+ rs.getString("sender_skill") + "</p>");
				out.println("<p><strong>Wants :</strong> "
						+ rs.getString("receiver_skill") + "</p>");
				out.println("<p><strong>Message :</strong> "
						+ rs.getString("message") + "</p>");
				out.println("<p><strong>Status :</strong> "
						+ rs.getString("status") + "</p>");
				out.println("<p><strong>Date :</strong> "
						+ rs.getString("request_date") + "</p>");
				
				if (rs.getString("status").equals("Pending")) {

					out.println("<a href='updateRequest?request_id="
							+ rs.getInt("request_id")
							+ "&status=Accepted' class='btn btn-success me-2'>");
					out.println("<i class='fa-solid fa-check'></i> Accept");
					out.println("</a>");
					out.println("<a href='updateRequest?request_id="
							+ rs.getInt("request_id")
							+ "&status=Rejected' class='btn btn-danger'>");
					out.println("<i class='fa-solid fa-xmark'></i> Reject");
					out.println("</a>");

				}

				out.println("</div>");
				out.println("</div>");

			}

			if (!found) {

				out.println("<div class='alert alert-info text-center'>");
				out.println("<h4>No Requests Found</h4>");
				out.println("<p>You haven't received any skill exchange requests yet.</p>");
				out.println("</div>");

			}

			out.println("</div>");
			out.println("</body>");
			out.println("</html>");

		}

		catch (Exception e) {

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

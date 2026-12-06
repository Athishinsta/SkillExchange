package Skillbridge;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class updateRequest
 */
@WebServlet("/updateRequest")
public class updateRequest extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public updateRequest() {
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

		try {

			int requestId = Integer.parseInt(request.getParameter("request_id"));
			String status = request.getParameter("status");

			String query = "UPDATE exchange_requests SET status=? WHERE request_id=?";

			PreparedStatement ps = myconnection.getConnection().prepareStatement(query);

			ps.setString(1, status);
			ps.setInt(2, requestId);

			if (ps.executeUpdate() > 0) {

				out.println("<script>");
				out.println("alert('Request " + status + " Successfully');");
				out.println("location='myRequest';");
				out.println("</script>");

			} else {

				out.println("<script>");
				out.println("alert('Failed to Update Request');");
				out.println("location='myRequest';");
				out.println("</script>");

			}

		} catch (Exception e) {

			e.printStackTrace();
			out.println("<script>");
			out.println("alert('Something went wrong');");
			out.println("location='myRequest';");
			out.println("</script>");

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

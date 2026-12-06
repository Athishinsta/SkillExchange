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
 * Servlet implementation class register
 */
@WebServlet("/Register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public Register() {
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
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);

		response.setContentType("text/html");

		String fullName = request.getParameter("fullname");
		String email = request.getParameter("email");
		String mobile = request.getParameter("mobile");
		String city = request.getParameter("city");
		String bio = request.getParameter("bio");
		String password = request.getParameter("password");

		try {

			String checkquery = "SELECT * FROM users WHERE email=? OR mobile=?";
			PreparedStatement ps1 = myconnection.getConnection().prepareStatement(checkquery);

			ps1.setString(1, email);
			ps1.setString(2, mobile);

			ResultSet rs = ps1.executeQuery();
			PrintWriter out = response.getWriter();

			if (rs.next()) {

				out.print("<script>alert('Email or Mobile already exists');"
						+ " location='register.html'; </script>");
				return;

			} else {

				String query = "INSERT INTO users(full_name,email,mobile,city,bio,password) VALUES(?,?,?,?,?,?)";

				PreparedStatement ps = myconnection.getConnection().prepareStatement(query);

				ps.setString(1, fullName);
				ps.setString(2, email);
				ps.setString(3, mobile);
				ps.setString(4, city);
				ps.setString(5, bio);
				ps.setString(6, password);

				if (ps.executeUpdate() > 0) {

					out.print("<script>alert('Registration Successful');"
							+ " location='login.html'; </script>");

				} else {

					out.println("<script>");
					out.println("alert('Registration Failed');");
					out.println("location='register.html';");
					out.println("</script>");

				}

			}

		} catch (Exception e) {

			e.printStackTrace();

		}
	}

}

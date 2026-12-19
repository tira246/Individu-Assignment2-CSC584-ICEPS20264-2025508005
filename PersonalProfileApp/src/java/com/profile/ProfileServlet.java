
package com.profile;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String studentId = request.getParameter("studentId");
        String program = request.getParameter("program");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String intro = request.getParameter("intro");

        String url = "jdbc:derby://localhost:1527/student_profiles";
        String username = "app";
        String password = "nyel";

        String sql = "INSERT INTO PROFILES "
                + "(STUDENT_ID, NAME, EMAIL, PROGRAMME, HOBBY, INTRO) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            Connection conn = DriverManager.getConnection(
                    url, username, password);

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, studentId);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, program);
            ps.setString(5, hobbies);
            ps.setString(6, intro);

            ps.executeUpdate();

            ps.close();
            conn.close();

            request.setAttribute("nameKey", name);
            request.setAttribute("idKey", studentId);
            request.setAttribute("progKey", program);
            request.setAttribute("emailKey", email);
            request.setAttribute("hobbiesKey", hobbies);
            request.setAttribute("introKey", intro);

            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("profile.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Database error: " + e.getMessage(), e);
        }
    }
}

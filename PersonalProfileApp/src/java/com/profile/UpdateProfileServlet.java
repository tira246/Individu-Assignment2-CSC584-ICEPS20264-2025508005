
package com.profile;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UpdateProfileServlet")
public class UpdateProfileServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        String studentId = request.getParameter("studentId");
        String name = request.getParameter("name");
        String program = request.getParameter("program");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String intro = request.getParameter("intro");

        String url = "jdbc:derby://localhost:1527/student_profiles";
        String username = "app";
        String password = "nyel";

        String sql = "UPDATE PROFILES SET STUDENT_ID=?, NAME=?, "
                + "EMAIL=?, PROGRAMME=?, HOBBY=?, INTRO=? WHERE ID=?";

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            try (Connection conn = DriverManager.getConnection(
                    url, username, password);
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, studentId);
                ps.setString(2, name);
                ps.setString(3, email);
                ps.setString(4, program);
                ps.setString(5, hobbies);
                ps.setString(6, intro);
                ps.setInt(7, id);

                ps.executeUpdate();
            }

            response.sendRedirect("ViewProfileServlet");

        } catch (Exception e) {
            throw new ServletException("Error updating profile: "
                    + e.getMessage(), e);
        }
    }
}

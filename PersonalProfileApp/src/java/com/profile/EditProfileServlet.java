
package com.profile;

import com.profile.model.ProfileBean;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EditProfileServlet")
public class EditProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        String url = "jdbc:derby://localhost:1527/student_profiles";
        String username = "app";
        String password = "nyel";

        String sql = "SELECT * FROM PROFILES WHERE ID = ?";

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            try (Connection conn = DriverManager.getConnection(
                    url, username, password);
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        ProfileBean profile = new ProfileBean();

                        profile.setId(rs.getInt("ID"));
                        profile.setStudentId(rs.getString("STUDENT_ID"));
                        profile.setName(rs.getString("NAME"));
                        profile.setEmail(rs.getString("EMAIL"));
                        profile.setProgramme(rs.getString("PROGRAMME"));
                        profile.setHobby(rs.getString("HOBBY"));
                        profile.setIntro(rs.getString("INTRO"));

                        request.setAttribute("profile", profile);

                        request.getRequestDispatcher("editProfile.jsp")
                                .forward(request, response);
                    } else {
                        response.sendError(
                                HttpServletResponse.SC_NOT_FOUND,
                                "Profile not found");
                    }
                }
            }

        } catch (Exception e) {
            throw new ServletException("Error loading profile: "
                    + e.getMessage(), e);
        }
    }
}

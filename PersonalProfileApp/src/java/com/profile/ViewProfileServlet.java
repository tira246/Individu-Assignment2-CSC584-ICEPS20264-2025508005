
package com.profile;

import com.profile.model.ProfileBean;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ViewProfileServlet")
public class ViewProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String url = "jdbc:derby://localhost:1527/student_profiles";
        String username = "app";
        String password = "nyel";

        List<ProfileBean> profiles = new ArrayList<ProfileBean>();

        String sql = "SELECT * FROM PROFILES ORDER BY ID";

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            try (Connection conn = DriverManager.getConnection(
                    url, username, password);
                 PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    ProfileBean profile = new ProfileBean();

                    profile.setId(rs.getInt("ID"));
                    profile.setStudentId(rs.getString("STUDENT_ID"));
                    profile.setName(rs.getString("NAME"));
                    profile.setEmail(rs.getString("EMAIL"));
                    profile.setProgramme(rs.getString("PROGRAMME"));
                    profile.setHobby(rs.getString("HOBBY"));
                    profile.setIntro(rs.getString("INTRO"));

                    profiles.add(profile);
                }
            }

            request.setAttribute("profiles", profiles);

            request.getRequestDispatcher("viewProfiles.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Unable to retrieve profiles: "
                    + e.getMessage(), e);
        }
    }
}

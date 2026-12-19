
<%@page import="java.util.List"%>
<%@page import="com.profile.model.ProfileBean"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Student Profiles</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container mt-5">
    <h2 class="text-center mb-4">Student Profiles</h2>

    <div class="card shadow-sm">
        <div class="card-body">

            <%
                List<ProfileBean> profiles =
                    (List<ProfileBean>) request.getAttribute("profiles");

                if (profiles != null && !profiles.isEmpty()) {
            %>

            <div class="table-responsive">
                <table class="table table-bordered table-striped">
                    <thead class="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Student ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Programme</th>
                            <th>Hobbies</th>
                            <th>Introduction</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                    <%
                        for (ProfileBean p : profiles) {
                    %>
                        <tr>
                            <td><%= p.getId() %></td>
                            <td><%= p.getStudentId() %></td>
                            <td><%= p.getName() %></td>
                            <td><%= p.getEmail() %></td>
                            <td><%= p.getProgramme() %></td>
                            <td><%= p.getHobby() %></td>
                            <td><%= p.getIntro() %></td>
                            <td>
                                 <a href="EditProfileServlet?id=<%= p.getId() %>"
                                     class="btn btn-warning btn-sm">
                                     Edit
                                 </a>
                                      <a href="DeleteProfileServlet?id=<%= p.getId() %>"
                                        class="btn btn-danger btn-sm"
                                        onclick="return confirm('Are you sure you want to delete this profile?');">
                                          Delete
                                  </a>
                             </td>
                        </tr>
                    <%
                        }
                    %>
                    </tbody>
                </table>
            </div>

            <%
                } else {
            %>
                <div class="alert alert-info">
                    No student profiles found.
                </div>
            <%
                }
            %>

        </div>
    </div>
</div>

</body>
</html>

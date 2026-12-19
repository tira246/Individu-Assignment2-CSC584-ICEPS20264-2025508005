
<%@page import="com.profile.model.ProfileBean"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
ProfileBean profile = (ProfileBean) request.getAttribute("profile");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Profile</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow p-4">

        <h2 class="mb-4">Edit Student Profile</h2>

        <form action="UpdateProfileServlet" method="POST">

            <input type="hidden" name="id"
                   value="<%= profile.getId() %>">

            <div class="mb-3">
                <label class="form-label">Student ID</label>
                <input type="text" name="studentId"
                       class="form-control"
                       value="<%= profile.getStudentId() %>" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Full Name</label>
                <input type="text" name="name"
                       class="form-control"
                       value="<%= profile.getName() %>" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Programme</label>
                <input type="text" name="program"
                       class="form-control"
                       value="<%= profile.getProgramme() %>" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" name="email"
                       class="form-control"
                       value="<%= profile.getEmail() %>" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Hobbies</label>
                <input type="text" name="hobbies"
                       class="form-control"
                       value="<%= profile.getHobby() %>" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Introduction</label>
                <textarea name="intro" class="form-control"
                          rows="4" required><%= profile.getIntro() %></textarea>
            </div>

            <button type="submit" class="btn btn-primary">
                Update Profile
            </button>

            <a href="ViewProfileServlet" class="btn btn-secondary">
                Cancel
            </a>

        </form>

    </div>
</div>

</body>
</html>

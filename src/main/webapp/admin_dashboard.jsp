<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ page import="java.util.List" %>
        <%@ page import="com.feedbacksystem.model.Feedback" %>
            <!DOCTYPE html>
            <html lang="en">

            <head>
                <meta charset="utf-8">
                <meta http-equiv="X-UA-Compatible" content="IE=edge">
                <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
                <title>Admin Dashboard | Feedback System</title>
                <link href="css/app.css" rel="stylesheet">
                <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;600&display=swap"
                    rel="stylesheet">
            </head>

            <body>
                <div class="wrapper">
                    <nav id="sidebar" class="sidebar js-sidebar">
                        <div class="sidebar-content js-simplebar">
                            <a class="sidebar-brand" href="DashboardServlet">
                                <span class="align-middle">Admin Panel</span>
                            </a>
                            <ul class="sidebar-nav">
                                <li class="sidebar-item active">
                                    <a class="sidebar-link" href="DashboardServlet">
                                        <i class="align-middle" data-feather="sliders"></i> <span
                                            class="align-middle">Dashboard</span>
                                    </a>
                                </li>
                            </ul>
                        </div>
                    </nav>

                    <div class="main">
                        <nav class="navbar navbar-expand navbar-light navbar-bg">
                            <a class="sidebar-toggle js-sidebar-toggle">
                                <i class="hamburger align-self-center"></i>
                            </a>
                            <div class="navbar-collapse collapse">
                                <ul class="navbar-nav navbar-align">
                                    <li class="nav-item dropdown">
                                        <a class="nav-icon dropdown-toggle d-inline-block d-sm-none" href="#"
                                            data-bs-toggle="dropdown">
                                            <i class="align-middle" data-feather="settings"></i>
                                        </a>
                                        <a class="nav-link dropdown-toggle d-none d-sm-inline-block" href="#"
                                            data-bs-toggle="dropdown">
                                            <span class="text-dark">Hello, <%= session.getAttribute("name") %></span>
                                        </a>
                                        <div class="dropdown-menu dropdown-menu-end">
                                            <a class="dropdown-item" href="LogoutServlet">Log out</a>
                                        </div>
                                    </li>
                                </ul>
                            </div>
                        </nav>

                        <main class="content">
                            <div class="container-fluid p-0">
                                <h1 class="h3 mb-3"><strong>Admin</strong> Dashboard</h1>

                                <div class="row">
                                    <div class="col-12">
                                        <div class="card">
                                            <div class="card-header">
                                                <h5 class="card-title mb-0">All Feedbacks (Moderation)</h5>
                                            </div>
                                            <div class="table-responsive">
                                                <table class="table table-hover my-0">
                                                    <thead>
                                                        <tr>
                                                            <th>Date</th>
                                                            <th>Student</th>
                                                            <th>Teacher</th>
                                                            <th>Content</th>
                                                            <th>Visibility</th>
                                                            <th>Action</th>
                                                        </tr>
                                                    </thead>
                                                    <tbody>
                                                        <% List<Feedback> feedbacks = (List<Feedback>)
                                                                request.getAttribute("feedbacks");
                                                                if (feedbacks != null && !feedbacks.isEmpty()) {
                                                                for (Feedback fb : feedbacks) {
                                                                %>
                                                                <tr>
                                                                    <td>
                                                                        <%= fb.getCreatedAt() %>
                                                                    </td>
                                                                    <td>
                                                                        <%= fb.getStudentName() %>
                                                                    </td>
                                                                    <td>
                                                                        <%= fb.getTeacherName() %>
                                                                    </td>
                                                                    <td>
                                                                        <%= fb.getContent() %>
                                                                    </td>
                                                                    <td>
                                                                        <% String badgeClass="bg-warning" ; if
                                                                            ("PUBLIC".equals(fb.getVisibility())) {
                                                                            badgeClass="bg-success" ; } else if
                                                                            ("HIDDEN".equals(fb.getVisibility())) {
                                                                            badgeClass="bg-danger" ; } %>
                                                                            <span class="badge <%= badgeClass %>">
                                                                                <%= fb.getVisibility() %>
                                                                            </span>
                                                                    </td>
                                                                    <td>
                                                                        <form action="FeedbackServlet" method="post"
                                                                            style="display:inline;">
                                                                            <input type="hidden" name="action"
                                                                                value="update_visibility">
                                                                            <input type="hidden" name="feedback_id"
                                                                                value="<%= fb.getFeedbackId() %>">

                                                                            <% if (!"PUBLIC".equals(fb.getVisibility()))
                                                                                { %>
                                                                                <button name="status" value="PUBLIC"
                                                                                    class="btn btn-sm btn-success">Public</button>
                                                                                <% } %>
                                                                                    <% if
                                                                                        (!"HIDDEN".equals(fb.getVisibility()))
                                                                                        { %>
                                                                                        <button name="status"
                                                                                            value="HIDDEN"
                                                                                            class="btn btn-sm btn-danger">Hide</button>
                                                                                        <% } %>
                                                                        </form>
                                                                    </td>
                                                                </tr>
                                                                <% } } else { %>
                                                                    <tr>
                                                                        <td colspan="6" class="text-center">No feedbacks
                                                                            found.</td>
                                                                    </tr>
                                                                    <% } %>
                                                    </tbody>
                                                </table>
                                            </div>
                                        </div>
                                    </div>
                                </div>

                            </div>
                        </main>

                        <footer class="footer">
                            <div class="container-fluid">
                                <div class="row text-muted">
                                    <div class="col-6 text-start">
                                        <p class="mb-0"><strong>Feedback System</strong></p>
                                    </div>
                                </div>
                            </div>
                        </footer>
                    </div>
                </div>

                <script src="js/app.js"></script>
            </body>

            </html>
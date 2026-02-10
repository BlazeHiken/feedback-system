<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ page import="java.util.List" %>
        <%@ page import="com.feedbacksystem.model.User" %>
            <%@ page import="com.feedbacksystem.model.Question" %>
                <!DOCTYPE html>
                <html lang="en">

                <head>
                    <meta charset="utf-8">
                    <meta http-equiv="X-UA-Compatible" content="IE=edge">
                    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
                    <meta name="description" content="Feedback System">
                    <meta name="author" content="AdminKit">
                    <meta name="keywords"
                        content="adminkit, bootstrap, bootstrap 5, admin, dashboard, template, responsive, css, sass, html, theme, front-end, ui kit, web">

                    <link rel="preconnect" href="https://fonts.gstatic.com">
                    <link rel="shortcut icon" href="img/icons/icon-48x48.png" />

                    <title>Add Feedback | Feedback System</title>

                    <link href="css/app.css" rel="stylesheet">
                    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;600&display=swap"
                        rel="stylesheet">
                </head>

                <body>
                    <div class="wrapper">
                        <nav id="sidebar" class="sidebar js-sidebar">
                            <div class="sidebar-content js-simplebar">
                                <a class="sidebar-brand" href="index.html">
                                    <span class="align-middle">Feedback System</span>
                                </a>

                                <ul class="sidebar-nav">
                                    <li class="sidebar-header"> Pages </li>

                                    <li class="sidebar-item">
                                        <a class="sidebar-link" href="DashboardServlet">
                                            <i class="align-middle" data-feather="sliders"></i> <span
                                                class="align-middle">Dashboard</span>
                                        </a>
                                    </li>

                                    <li class="sidebar-item">
                                        <a class="sidebar-link" href="LogoutServlet">
                                            <i class="align-middle" data-feather="log-out"></i> <span
                                                class="align-middle">Log
                                                out</span>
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
                                                <span class="text-dark">
                                                    <%= session.getAttribute("name") %>
                                                </span>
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

                                    <div class="mb-3">
                                        <h1 class="h3 d-inline align-middle">New Feedback</h1>
                                    </div>

                                    <div class="row">
                                        <div class="col-12 col-lg-8">
                                            <div class="card">
                                                <div class="card-header">
                                                    <h5 class="card-title mb-0">Feedback Form</h5>
                                                </div>
                                                <div class="card-body">
                                                    <form action="FeedbackServlet" method="post">
                                                        <input type="hidden" name="action" value="submit">

                                                        <div class="mb-3">
                                                            <label class="form-label">Feedback Type</label>
                                                            <select class="form-select" name="feedback_type"
                                                                id="feedbackTypeSelect">
                                                                <% String role=(String) session.getAttribute("role"); if
                                                                    ("STUDENT".equals(role)) { %>
                                                                    <option value="ACADEMIC" selected>Academic</option>
                                                                    <% } %>
                                                                        <option value="SYSTEM">System / Infrastructure
                                                                        </option>
                                                                        <option value="GENERAL">General</option>
                                                            </select>
                                                        </div>

                                                        <!-- Teacher Selection (Conditional) -->
                                                        <% List<User> teachers = (List<User>)
                                                                request.getAttribute("teachers");
                                                                if ("STUDENT".equals(role) && teachers != null &&
                                                                !teachers.isEmpty()) {
                                                                %>
                                                                <div class="mb-3" id="teacher-container">
                                                                    <label class="form-label">Select Teacher
                                                                        (Optional)</label>
                                                                    <select class="form-select" name="teacher_id">
                                                                        <option value="">-- Select a Teacher --</option>
                                                                        <% for (User teacher : teachers) { %>
                                                                            <option value="<%= teacher.getUserId() %>">
                                                                                <%= teacher.getName() %>
                                                                            </option>
                                                                            <% } %>
                                                                    </select>
                                                                    <small class="form-text text-muted">Leave blank for
                                                                        general
                                                                        feedback.</small>
                                                                </div>
                                                                <% } %>

                                                                    <!-- Dynamic Questions with Ratings -->
                                                                    <% List<Question> questions = (List<Question>)
                                                                            request.getAttribute("questions");
                                                                            if (questions != null &&
                                                                            !questions.isEmpty()) {
                                                                            %>
                                                                            <hr>
                                                                            <h5 class="mb-3">Please rate the following:
                                                                            </h5>
                                                                            <div id="questions-container">
                                                                                <% for (Question q : questions) { String
                                                                                    qType=q.getAppliesToFeedbackType()
                                                                                    !=null ?
                                                                                    q.getAppliesToFeedbackType()
                                                                                    : "ACADEMIC" ; %>
                                                                                    <div class="mb-3 question-item"
                                                                                        data-type="<%= qType %>">
                                                                                        <label class="form-label">
                                                                                            <%= q.getQuestionText() %>
                                                                                                <span
                                                                                                    class="badge bg-secondary">
                                                                                                    <%= qType %>
                                                                                                </span>
                                                                                        </label>
                                                                                        <div
                                                                                            class="d-flex align-items-center">
                                                                                            <span
                                                                                                class="me-3 fw-bold small">Poor</span>
                                                                                            <% for(int i=1; i<=5; i++) {
                                                                                                %>
                                                                                                <div
                                                                                                    class="form-check form-check-inline mb-0 mx-2">
                                                                                                    <input
                                                                                                        class="form-check-input"
                                                                                                        type="radio"
                                                                                                        name="question_<%= q.getQuestionId() %>"
                                                                                                        id="q<%= q.getQuestionId() %>_<%= i %>"
                                                                                                        value="<%= i %>">
                                                                                                    <label
                                                                                                        class="form-check-label"
                                                                                                        for="q<%= q.getQuestionId() %>_<%= i %>">
                                                                                                        <%= i %>
                                                                                                    </label>
                                                                                                </div>
                                                                                                <% } %>
                                                                                                    <span
                                                                                                        class="ms-1 fw-bold small">Excellent</span>
                                                                                        </div>
                                                                                    </div>
                                                                                    <% } %>
                                                                            </div>
                                                                            <p id="no-questions-msg"
                                                                                class="text-muted d-none">No
                                                                                specific questions for this feedback
                                                                                type.</p>
                                                                            <hr>
                                                                            <% } %>

                                                                                <div class="mb-3">
                                                                                    <label class="form-label">Comments /
                                                                                        Details</label>
                                                                                    <textarea class="form-control"
                                                                                        name="content" rows="4"
                                                                                        placeholder="Enter your detailed feedback here..."
                                                                                        required></textarea>
                                                                                </div>

                                                                                <button type="submit"
                                                                                    class="btn btn-primary">Submit
                                                                                    Feedback</button>
                                                    </form>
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
                                            <p class="mb-0">
                                                <a class="text-muted" href="#" target="_blank"><strong>Feedback
                                                        System</strong></a> &copy;
                                            </p>
                                        </div>
                                    </div>
                                </div>
                            </footer>
                        </div>
                    </div>

                    <script src="js/app.js"></script>
                    <script>
                        document.addEventListener("DOMContentLoaded", function () {
                            const typeSelect = document.getElementById('feedbackTypeSelect');
                            const questions = document.querySelectorAll('.question-item');
                            const noQuestionsMsg = document.getElementById('no-questions-msg');
                            const teacherContainer = document.getElementById('teacher-container');

                            function updateForm() {
                                // Safety check if element exists (e.g. for HR logged in)
                                if (!typeSelect) {
                                    return;
                                }

                                const selectedType = typeSelect.value;

                                // 1. Toggle Teacher Selection
                                if (teacherContainer) {
                                    if (selectedType === 'ACADEMIC') {
                                        teacherContainer.classList.remove('d-none');
                                        // Enable inputs if visible
                                        const select = teacherContainer.querySelector('select');
                                        if (select) select.disabled = false;
                                    } else {
                                        teacherContainer.classList.add('d-none');
                                        // Disable input to ensure not sent
                                        const select = teacherContainer.querySelector('select');
                                        if (select) select.disabled = true;
                                    }
                                }

                                // 2. Filter Questions
                                let visibleCount = 0;
                                questions.forEach(q => {
                                    const qType = q.getAttribute('data-type');
                                    // Strict Match
                                    if (qType === selectedType) {
                                        q.classList.remove('d-none');
                                        q.querySelectorAll('input[type="radio"]').forEach(input => input.required = true);
                                        visibleCount++;
                                    } else {
                                        q.classList.add('d-none');
                                        q.querySelectorAll('input[type="radio"]').forEach(input => input.required = false);
                                    }
                                });

                                if (visibleCount === 0) {
                                    if (noQuestionsMsg) noQuestionsMsg.classList.remove('d-none');
                                } else {
                                    if (noQuestionsMsg) noQuestionsMsg.classList.add('d-none');
                                }
                            }

                            if (typeSelect) {
                                typeSelect.addEventListener('change', updateForm);
                                updateForm(); // Initial run
                            }
                        });
                    </script>
                </body>

                </html>
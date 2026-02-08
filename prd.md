Product Requirements Document (PRD)
Feedback System for Academic Institutions
________________________________________
1. Purpose
The purpose of this document is to define the requirements for the Feedback System for Academic Institutions, a web-based application designed to collect, display, and manage academic feedback in a transparent yet accountable manner.
The system aims to encourage honest feedback from students while preventing misuse through controlled anonymity and administrative oversight.
________________________________________
2. Problem Statement
In many academic institutions, feedback mechanisms are either informal or ineffective. Students often hesitate to provide honest feedback due to fear of identification, while fully anonymous systems may encourage misuse, disrespectful language, or false complaints.
There is a need for a structured feedback platform that allows open visibility of feedback while ensuring accountability by restricting identity access to authorized administrators only.
________________________________________
3. Solution Overview
The proposed system is a role-based web application where:
•	Students submit feedback visible to all users
•	Feedback remains anonymous to students and teachers
•	Administrators can view the identity of the feedback submitter
•	All users can view feedback for transparency and awareness
This approach balances openness, responsibility, and discipline.
________________________________________
4. Stakeholders
•	Students – Feedback providers and viewers
•	Teachers – Feedback viewers
•	Administrators – Moderators and authority figures
•	Institution Management – Decision-makers using insights
________________________________________
5. User Roles & Access Control
5.1 Student
•	Can log in using pre-registered credentials
•	Can submit feedback
•	Can view all submitted feedback
•	Cannot see the identity of any feedback submitter
•	Cannot modify or delete feedback after submission
________________________________________
5.2 Teacher
•	Can log in using pre-registered credentials
•	Can view all feedback submitted in the system
•	Feedback appears anonymous
•	Cannot see student identity
•	Cannot moderate or delete feedback
________________________________________
5.3 Admin
•	Full system access
•	Can view all feedback along with student identity
•	Can moderate feedback
•	Can take administrative actions in case of misuse
•	Can manage users and categories
________________________________________
6. Functional Requirements
6.1 Authentication & Authorization
•	All users must log in
•	No public registration
•	Role-based access control enforced
•	Secure session handling
________________________________________
6.2 Feedback Submission
•	Only students can submit feedback
•	Feedback must include:
o	Content
o	Category
o	Feedback type
•	Submission timestamp is automatically recorded
________________________________________
6.3 Feedback Visibility
•	All feedback is visible to:
o	Students
o	Teachers
o	Admin
•	Student identity is:
o	Hidden from students and teachers
o	Visible only to admin
________________________________________
6.4 Feedback Status Management
•	Feedback lifecycle:
o	Submitted
o	Reviewed
o	Resolved
•	Status updates managed by admin
________________________________________
6.5 Admin Moderation
•	Admin can flag inappropriate feedback
•	Admin can block users for misuse
•	Admin actions are logged for accountability
________________________________________
7. Non-Functional Requirements
7.1 Security
•	Role-based data access
•	Secure password storage
•	Controlled identity visibility
________________________________________
7.2 Usability
•	Clean and intuitive interface
•	Responsive UI using Bootstrap
•	Easy navigation across dashboards
________________________________________
7.3 Performance
•	Fast feedback retrieval
•	Support multiple concurrent users
________________________________________
7.4 Scalability
•	Database supports future features
•	Modular backend architecture
________________________________________
8. Data Requirements (High-Level)
•	User information
•	Feedback records
•	Categories
•	Administrative actions
(Detailed ER diagram and SQL schema provided separately)
________________________________________
9. Assumptions & Constraints
•	Users are pre-registered by the institution
•	System is used within an institutional environment
•	Internet connectivity is available
•	Mobile app is out of scope
________________________________________
10. Out of Scope
•	Public anonymous access
•	Direct messaging
•	Feedback editing after submission
•	External integrations (SMS, email)
________________________________________
11. Success Criteria
•	Increased student participation in feedback
•	Constructive and responsible feedback submissions
•	Effective administrative moderation
•	Transparent feedback visibility
________________________________________
12. Technology Stack
•	Backend: Spring Boot
•	Database: MySQL
•	ORM: JPA / Hibernate
•	Frontend: Bootstrap (ready-made template)
•	ER Modeling: MySQL Workbench
________________________________________
13. Future Enhancements
•	Upvote / Downvote system for feedback
•	Feedback analytics dashboard
•	Sentiment analysis
•	Category-wise reporting

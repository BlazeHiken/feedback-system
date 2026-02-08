-- Insert Sample Admin User
INSERT INTO users (name, email, password, role) 
VALUES ('System Admin', 'admin@feedback.com', 'admin123', 'ADMIN');

INSERT INTO users (name, email, password, role)
VALUES
('Siddharth Phadtare', 'siddharthphadtare@student.edu', 'pass123', 'STUDENT'),
('Nikhil Nalawade', 'nikhilnalawade@student.edu', 'pass123', 'STUDENT'),
('Prasad Sahotre', 'prasadsahotre@student.edu', 'pass123', 'STUDENT');

INSERT INTO users (name, email, password, role)
VALUES
('Dinesh Banswal', 'dineshbanswal@college.edu', 'pass231', 'TEACHER'),
('Jalinder Gandal', 'jalindergandal@college.edu', 'pass231', 'TEACHER'),
('Swapna Saoji', 'swapnasaoji@college.edu', 'pass231', 'TEACHER');

INSERT INTO feedback_questions (question_text) VALUES
('Explains concepts clearly'),
('Encourages student interaction'),
('Is punctual and regular'),
('Covers syllabus effectively'),
('Responds well to student doubts');
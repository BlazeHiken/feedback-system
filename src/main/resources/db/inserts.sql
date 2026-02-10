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

INSERT INTO feedback_questions (question_text, target_role, applies_to_feedback_type) VALUES
('Explains concepts clearly', 'STUDENT', 'ACADEMIC'),
('Encourages student interaction', 'STUDENT', 'ACADEMIC'),
('Is punctual and regular', 'STUDENT', 'ACADEMIC'),
('Covers syllabus effectively', 'STUDENT', 'ACADEMIC'),
('Responds well to student doubts', 'STUDENT', 'ACADEMIC');

-- DATA FOR HR AND VISITOR ROLES
INSERT INTO users (name, email, password, role) VALUES ('Arjun Deshmukh', 'arjundeshmukh@hr.com', 'hr123', 'HR');
INSERT INTO users (name, email, password, role) VALUES ('Guest Visitor', 'visitor@gmail.com', 'guest123', 'VISITOR');

-- STUDENT Questions (SYSTEM)
INSERT INTO feedback_questions (question_text, target_role, applies_to_feedback_type) VALUES
('Library facilities availability', 'STUDENT', 'SYSTEM'),
('Lab equipment condition', 'STUDENT', 'SYSTEM'),
('Canteen hygiene', 'STUDENT', 'SYSTEM');

-- HR Questions (GENERAL & SYSTEM)
INSERT INTO feedback_questions (question_text, target_role, applies_to_feedback_type) VALUES
('Work culture rating', 'HR', 'GENERAL'),
('Management transparency', 'HR', 'GENERAL'),
('Office cleanliness', 'HR', 'SYSTEM'),
('IT Infrastructure support', 'HR', 'SYSTEM');

-- VISITOR Questions (SYSTEM & GENERAL)
INSERT INTO feedback_questions (question_text, target_role, applies_to_feedback_type) VALUES
('Campus cleanliness', 'VISITOR', 'SYSTEM'),
('Parking facilities', 'VISITOR', 'SYSTEM'),
('Security staff behavior', 'VISITOR', 'GENERAL'),
('Overall visit experience', 'VISITOR', 'GENERAL');
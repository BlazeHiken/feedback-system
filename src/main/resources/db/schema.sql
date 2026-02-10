CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('STUDENT', 'TEACHER', 'ADMIN') NOT NULL,
    status ENUM('ACTIVE', 'BLOCKED') DEFAULT 'ACTIVE'
);

ALTER TABLE users
AUTO_INCREMENT = 1001;


CREATE TABLE category (
    category_id INT AUTO_INCREMENT PRIMARY KEY,
    category_name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE feedback (
    feedback_id INT AUTO_INCREMENT PRIMARY KEY,
    content TEXT NOT NULL,
    feedback_type ENUM('ACADEMIC', 'SYSTEM', 'GENERAL') NOT NULL,
    status ENUM('SUBMITTED', 'REVIEWED', 'RESOLVED') DEFAULT 'SUBMITTED',
    visibility ENUM('PENDING', 'PUBLIC', 'HIDDEN') DEFAULT 'PENDING',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,

    user_id INT NOT NULL,
    target_teacher_id INT NULL,
    category_id INT NOT NULL,

    CONSTRAINT fk_feedback_user
        FOREIGN KEY (user_id) REFERENCES users(user_id),

    CONSTRAINT fk_feedback_teacher
        FOREIGN KEY (target_teacher_id) REFERENCES users(user_id),

    CONSTRAINT fk_feedback_category
        FOREIGN KEY (category_id) REFERENCES category(category_id)
);

ALTER TABLE feedback
AUTO_INCREMENT = 2001;

CREATE TABLE feedback_questions (
    question_id INT AUTO_INCREMENT PRIMARY KEY,
    question_text VARCHAR(255) NOT NULL,
    is_active BOOLEAN DEFAULT TRUE
);

CREATE TABLE feedback_ratings (
    rating_id INT AUTO_INCREMENT PRIMARY KEY,
    feedback_id INT NOT NULL,
    question_id INT NOT NULL,
    rating INT NOT NULL CHECK (rating BETWEEN 1 AND 5),

    CONSTRAINT fk_rating_feedback
        FOREIGN KEY (feedback_id) REFERENCES feedback(feedback_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_rating_question
        FOREIGN KEY (question_id) REFERENCES feedback_questions(question_id)
);


-- category removed for now, will be added later 
ALTER TABLE feedback
DROP COLUMN category_id;

-- CHANGES FOR HR AND VISITOR ROLES
ALTER TABLE users MODIFY COLUMN role ENUM('STUDENT', 'TEACHER', 'ADMIN', 'HR', 'VISITOR') NOT NULL;

ALTER TABLE feedback_questions ADD COLUMN target_role ENUM('STUDENT', 'HR', 'VISITOR', 'TEACHER') DEFAULT 'STUDENT';

ALTER TABLE feedback_questions
ADD COLUMN applies_to_feedback_type
ENUM('ACADEMIC', 'SYSTEM', 'GENERAL')
NOT NULL DEFAULT 'ACADEMIC';
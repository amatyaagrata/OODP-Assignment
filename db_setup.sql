-- Create Database
CREATE DATABASE IF NOT EXISTS CompetitionDB;
USE CompetitionDB;

-- Create Competitors Table
CREATE TABLE IF NOT EXISTS Competitors (
    competitorID INT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    middle_name VARCHAR(50),
    last_name VARCHAR(50) NOT NULL,
    level VARCHAR(20) NOT NULL,
    age INT,
    country VARCHAR(50),
    score1 INT DEFAULT 0,
    score2 INT DEFAULT 0,
    score3 INT DEFAULT 0,
    score4 INT DEFAULT 0,
    score5 INT DEFAULT 0,
    overall_score DECIMAL(4,2),
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert sample competitors
INSERT IGNORE INTO Competitors VALUES 
(200, 'Alice', '', 'Green', 'Beginner', 19, 'USA', 4, 3, 5, 2, 4, 3.6, CURRENT_TIMESTAMP),
(201, 'Bob', '', 'Brown', 'Intermediate', 20, 'Canada', 3, 4, 4, 5, 4, 4.0, CURRENT_TIMESTAMP),
(202, 'Carol', '', 'White', 'Advanced', 22, 'UK', 5, 5, 4, 4, 5, 4.6, CURRENT_TIMESTAMP),
(203, 'David', '', 'Black', 'Advanced', 21, 'Australia', 4, 4, 5, 5, 4, 4.4, CURRENT_TIMESTAMP),
(204, 'Emma', '', 'Watson', 'Intermediate', 20, 'UK', 5, 4, 3, 4, 5, 4.2, CURRENT_TIMESTAMP);

-- Create Questions Table
DROP TABLE IF EXISTS Questions;
CREATE TABLE IF NOT EXISTS Questions (
    questionID INT AUTO_INCREMENT PRIMARY KEY,
    questionText TEXT NOT NULL,
    optionA VARCHAR(200) NOT NULL,
    optionB VARCHAR(200) NOT NULL,
    optionC VARCHAR(200) NOT NULL,
    optionD VARCHAR(200) NOT NULL,
    correctAnswer CHAR(1) NOT NULL,
    level VARCHAR(20) NOT NULL,
    category VARCHAR(50),
    points INT DEFAULT 1
);

-- 20+ Java Programming Questions (Beginner Level)
INSERT IGNORE INTO Questions (questionText, optionA, optionB, optionC, optionD, correctAnswer, level, category, points) VALUES 
('Which keyword is used to define a class in Java?', 'class', 'Class', 'define', 'struct', 'A', 'Beginner', 'Java Basics', 1),
('What is the default value of an int variable in Java?', '0', '1', 'null', 'undefined', 'A', 'Beginner', 'Java Basics', 1),
('Which of these is NOT a Java primitive data type?', 'int', 'float', 'String', 'boolean', 'C', 'Beginner', 'Java Basics', 1),
('What is the size of an int in Java?', '16 bits', '32 bits', '64 bits', 'Depends on platform', 'B', 'Beginner', 'Java Basics', 1),
('Which method is the entry point for a Java application?', 'init()', 'start()', 'main()', 'run()', 'C', 'Beginner', 'Java Basics', 1),
('Which keyword is used to create an object in Java?', 'create', 'new', 'object', 'instance', 'B', 'Beginner', 'Java Basics', 1),
('What does JVM stand for?', 'Java Virtual Machine', 'Java Variable Machine', 'Java Verified Machine', 'Java Visual Machine', 'A', 'Beginner', 'Java Basics', 1),
('Which keyword is used for inheritance in Java?', 'inherits', 'extends', 'implements', 'super', 'B', 'Beginner', 'Java OOP', 1),
('What is the parent class of all Java classes?', 'Object', 'Class', 'Main', 'Super', 'A', 'Beginner', 'Java OOP', 1),
('Which of these is used to read input from console?', 'System.out', 'Scanner', 'BufferedReader', 'Both B and C', 'D', 'Beginner', 'Java I/O', 1),
('Which operator is used for addition?', '+', '-', '*', '/', 'A', 'Beginner', 'Java Basics', 1),
('What is the default value of a boolean in Java?', 'true', 'false', 'null', '0', 'B', 'Beginner', 'Java Basics', 1),
('Which keyword is used for comments in Java?', '//', '/*', 'Both A and B', '#', 'C', 'Beginner', 'Java Basics', 1),
('What is the index of the first element in a Java array?', '0', '1', '-1', 'null', 'A', 'Beginner', 'Java Basics', 1),
('Which of these is a valid variable name?', '1var', '_var', 'var!', 'void', 'B', 'Beginner', 'Java Basics', 1),
('Which loop is guaranteed to run at least once?', 'for', 'while', 'do-while', 'foreach', 'C', 'Beginner', 'Java Control Flow', 1),
('How do you find the length of a string "s"?', 's.size()', 's.length', 's.length()', 's.len', 'C', 'Beginner', 'Java Strings', 1),
('Which access modifier provides the widest visibility?', 'public', 'private', 'protected', 'default', 'A', 'Beginner', 'Java OOP', 1),
('What is the extension of a compiled Java file?', '.java', '.class', '.jar', '.exe', 'B', 'Beginner', 'Java Basics', 1),
('Which keyword is used to access the parent class?', 'this', 'super', 'parent', 'base', 'B', 'Beginner', 'Java OOP', 1),
('What is the result of 5 % 2?', '2', '2.5', '1', '0', 'C', 'Beginner', 'Java Basics', 1),
('Which package is imported by default?', 'java.utils', 'java.io', 'java.lang', 'java.net', 'C', 'Beginner', 'Java Basics', 1);

-- Intermediate Level Java Questions
INSERT IGNORE INTO Questions (questionText, optionA, optionB, optionC, optionD, correctAnswer, level, category, points) VALUES 
('What is method overloading?', 'Same method name with different return types', 'Same method name with different parameters', 'Different method name with same parameters', 'Inheriting methods from parent class', 'B', 'Intermediate', 'Java OOP', 2),
('Which collection class allows duplicate elements?', 'Set', 'List', 'Map', 'Queue', 'B', 'Intermediate', 'Java Collections', 2),
('What is the purpose of the finally block?', 'To handle exceptions', 'To define cleanup code', 'To create objects', 'To define constants', 'B', 'Intermediate', 'Java Exception', 2),
('Which keyword is used to prevent method overriding?', 'static', 'final', 'private', 'protected', 'B', 'Intermediate', 'Java OOP', 2),
('What is polymorphism?', 'One method with multiple implementations', 'One interface with multiple implementations', 'Many methods with same name', 'Both A and B', 'D', 'Intermediate', 'Java OOP', 2),
('What does ArrayList use internally?', 'Linked List', 'Array', 'Hash Table', 'Tree', 'B', 'Intermediate', 'Java Collections', 2),
('Which interface must a class implement to be serializable?', 'Runnable', 'Serializable', 'Cloneable', 'Comparable', 'B', 'Intermediate', 'Java I/O', 2),
('What is the time complexity of ArrayList get() operation?', 'O(1)', 'O(n)', 'O(log n)', 'O(n²)', 'A', 'Intermediate', 'Java Collections', 2),
('Which keyword creates an anonymous inner class?', 'new', 'class', 'abstract', 'interface', 'A', 'Intermediate', 'Java Inner Classes', 2),
('What is autoboxing in Java?', 'Converting primitive to wrapper object', 'Converting wrapper to primitive', 'Boxing objects', 'Automatic memory management', 'A', 'Intermediate', 'Java Wrapper Classes', 2),
('Which class is thread-safe?', 'StringBuilder', 'StringBuffer', 'ArrayList', 'HashMap', 'B', 'Intermediate', 'Java Strings', 2),
('How do you create a fixed-size list from an array?', 'new ArrayList(arr)', 'Arrays.asList(arr)', 'List.of(arr)', 'arr.toList()', 'B', 'Intermediate', 'Java Collections', 2),
('Which exception is thrown when dividing by zero?', 'NullPointerException', 'ArithmeticException', 'RuntimeException', 'IOException', 'B', 'Intermediate', 'Java Exception', 2),
('What is a marker interface?', 'Interface with one method', 'Interface with no methods', 'Interface with static methods', 'Interface with default methods', 'B', 'Intermediate', 'Java OOP', 2),
('Which keyword is used to throw an exception manually?', 'throws', 'throw', 'exception', 'catch', 'B', 'Intermediate', 'Java Exception', 2),
('What is the use of the super() call in a constructor?', 'Calls parent class method', 'Calls parent class constructor', 'Accesses parent class field', 'None of the above', 'B', 'Intermediate', 'Java OOP', 2),
('Which collection stores elements in key-value pairs?', 'Set', 'List', 'Map', 'Stack', 'C', 'Intermediate', 'Java Collections', 2),
('What is an abstract class?', 'Class that cannot be instantiated', 'Class with only static methods', 'Class with no methods', 'Class that is final', 'A', 'Intermediate', 'Java OOP', 2),
('Which method of a Thread class starts execution?', 'run()', 'init()', 'start()', 'begin()', 'C', 'Intermediate', 'Java Multithreading', 2),
('What is encapsulation?', 'Hiding data and exposing behavior', 'Inheriting from multiple classes', 'Defining multiple methods', 'Using static variables', 'A', 'Intermediate', 'Java OOP', 2),
('Which method is used to remove leading and trailing whitespaces?', 'strip()', 'trim()', 'clear()', 'clean()', 'B', 'Intermediate', 'Java Strings', 2),
('What is the purpose of the break statement in a loop?', 'Exit the current iteration', 'Exit the loop immediately', 'Skip to next loop', 'Restart loop', 'B', 'Intermediate', 'Java Control Flow', 2),
('Which of these is NOT a valid access modifier in Java?', 'public', 'private', 'internal', 'protected', 'C', 'Intermediate', 'Java OOP', 2);

-- Advanced Level Java Questions
INSERT IGNORE INTO Questions (questionText, optionA, optionB, optionC, optionD, correctAnswer, level, category, points) VALUES 
('What is the difference between ArrayList and Vector?', 'ArrayList is synchronized', 'Vector is synchronized', 'ArrayList is faster', 'Both B and C', 'D', 'Advanced', 'Java Collections', 3),
('What is the diamond operator <> used for?', 'Type inference', 'Pointer operations', 'Array declaration', 'Bit shifting', 'A', 'Advanced', 'Java Generics', 3),
('What is a functional interface?', 'Interface with one abstract method', 'Interface with multiple methods', 'Interface with static methods', 'Interface with default methods', 'A', 'Advanced', 'Java 8 Features', 3),
('What is the purpose of the volatile keyword?', 'Prevents thread caching', 'Makes variable constant', 'Improves performance', 'Synchronizes methods', 'A', 'Advanced', 'Java Concurrency', 3),
('What is the difference between == and equals()?', '== compares references, equals() compares values', '== compares values, equals() compares references', 'Both are same', 'None of these', 'A', 'Advanced', 'Java Basics', 3),
('What is a deadlock in multithreading?', 'Thread waiting forever', 'Two threads waiting for each other', 'Thread running infinitely', 'Thread termination', 'B', 'Advanced', 'Java Concurrency', 3),
('What is the purpose of the transient keyword?', 'Prevents serialization', 'Makes variable volatile', 'Creates temporary variables', 'Defines thread-local variables', 'A', 'Advanced', 'Java Serialization', 3),
('What is the default capacity of ArrayList?', '5', '10', '15', '20', 'B', 'Advanced', 'Java Collections', 3),
('What is a lambda expression?', 'Anonymous function', 'Named function', 'Static method', 'Instance method', 'A', 'Advanced', 'Java 8 Features', 3),
('What does the compareTo() method return?', '0 if equal, negative if less, positive if greater', 'True if equal', 'False if not equal', 'Integer hash code', 'A', 'Advanced', 'Java Collections', 3),
('What is the purpose of the Stream API?', 'Working with files', 'Parallel processing of collections', 'Creating GUIs', 'Handling network requests', 'B', 'Advanced', 'Java 8 Features', 3),
('Which garbage collector is default in Java 17?', 'Serial GC', 'Parallel GC', 'G1 GC', 'ZGC', 'C', 'Advanced', 'JVM', 3),
('What is a "Checked" exception?', 'Verified at runtime', 'Verified at compile time', 'System level error', 'None of the above', 'B', 'Advanced', 'Java Exception', 3),
('What is inner class?', 'Class inside another class', 'Class that is static', 'Class that is final', 'Package level class', 'A', 'Advanced', 'Java OOP', 3),
('What is the purpose of the Optional class?', 'Prevents NullPointerException', 'Makes variables optional', 'Improves Performance', 'None of the above', 'A', 'Advanced', 'Java 8 Features', 3),
('Which method is used to sort a list in Java 8?', 'Collections.sort()', 'list.sort()', 'Arrays.sort()', 'Both A and B', 'D', 'Advanced', 'Java 8 Features', 3),
('What is the time complexity of HashMap put() in average case?', 'O(1)', 'O(n)', 'O(log n)', 'O(1) amortized', 'A', 'Advanced', 'Java Collections', 3),
('What is the purpose of the "yield" keyword in Java 14+ switches?', 'Returns value from direct case', 'Pauses thread', 'Stops loop', 'None of the above', 'A', 'Advanced', 'Java Features', 3),
('Which interface should be used for a thread to return a result?', 'Runnable', 'Callable', 'Thread', 'Executor', 'B', 'Advanced', 'Java Concurrency', 3),
('What is a "fail-fast" iterator?', 'Throws exception if collection modified during iteration', 'Skips elements if collection modified', 'Locks collection during iteration', 'None of the above', 'A', 'Advanced', 'Java Collections', 3),
('What is the purpose of the "sealed" keyword?', 'Restricts class inheritance', 'Makes class private', 'Prevents method overriding', 'None of the above', 'A', 'Advanced', 'Java Features', 3),
('What is a "Phaser" in Java concurrency?', 'Synchronization barrier', 'Thread pool', 'Message queue', 'None of the above', 'A', 'Advanced', 'Java Concurrency', 3),
('Which class allows atomic operations on integers?', 'AtomicInteger', 'Integer', 'ReentrantLock', 'Semaphore', 'A', 'Advanced', 'Java Concurrency', 3),
('What is the purpose of the "native" keyword?', 'Calls non-Java code', 'Defines constant', 'Optimizes memory', 'None of the above', 'A', 'Advanced', 'Java Basics', 3),
('What is the difference between fail-safe and fail-fast?', 'Fail-safe doesn''t throw exception on modification', 'Fail-fast is slower', 'Fail-safe uses locks', 'None of the above', 'A', 'Advanced', 'Java Collections', 3);

-- Additional General Questions for variety
INSERT IGNORE INTO Questions (questionText, optionA, optionB, optionC, optionD, correctAnswer, level, category, points) VALUES 
('Which data structure uses LIFO principle?', 'Queue', 'Stack', 'Array', 'Linked List', 'B', 'Beginner', 'Data Structures', 1),
('What is the time complexity of binary search?', 'O(1)', 'O(n)', 'O(log n)', 'O(n²)', 'C', 'Intermediate', 'Algorithms', 2),
('What does SQL stand for?', 'Structured Query Language', 'Simple Query Language', 'Standard Query Language', 'System Query Language', 'A', 'Beginner', 'Database', 1),
('Which protocol is used for web pages?', 'FTP', 'HTTP', 'SMTP', 'TCP', 'B', 'Beginner', 'Networking', 1),
('What is the output of: System.out.println(10 + 20 + "30")?', '3030', '60', '102030', '30', 'C', 'Intermediate', 'Java Basics', 2);

-- Create Users Table for Authentication
CREATE TABLE IF NOT EXISTS Users (
    userID INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('Admin', 'Player') DEFAULT 'Player',
    competitorID INT UNIQUE,
    FOREIGN KEY (competitorID) REFERENCES Competitors(competitorID) ON DELETE SET NULL
);

-- Default Admin User (Password: admin123)
-- In a real app, use hashed passwords. For this assignment, we'll store simple hashes or plain text if requested.
-- Here we'll store a simple string.
INSERT IGNORE INTO Users (username, password_hash, role) VALUES ('admin', 'admin123', 'Admin');

-- Create PlayerScores Table for tracking quiz attempts
CREATE TABLE IF NOT EXISTS PlayerScores (
    attemptID INT AUTO_INCREMENT PRIMARY KEY,
    competitorID INT,
    quiz_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    score INT,
    level VARCHAR(20),
    time_taken INT,
    FOREIGN KEY (competitorID) REFERENCES Competitors(competitorID)
);

-- Create HighScores View
CREATE OR REPLACE VIEW HighScores AS
SELECT c.competitorID, CONCAT(c.first_name, ' ', c.last_name) as player_name,
       c.level, MAX(ps.score) as highest_score, COUNT(ps.attemptID) as attempts
FROM Competitors c
LEFT JOIN PlayerScores ps ON c.competitorID = ps.competitorID
GROUP BY c.competitorID, c.first_name, c.last_name, c.level
ORDER BY highest_score DESC;

-- Create index for better performance
DROP INDEX IF EXISTS idx_competitor_level ON Competitors;
CREATE INDEX idx_competitor_level ON Competitors(level);

DROP INDEX IF EXISTS idx_question_level ON Questions;
CREATE INDEX idx_question_level ON Questions(level);

DROP INDEX IF EXISTS idx_score_date ON PlayerScores;
CREATE INDEX idx_score_date ON PlayerScores(quiz_date);

-- Stored procedure to update overall scores
-- DELIMITER $$
-- CREATE PROCEDURE IF NOT EXISTS UpdateOverallScores()
-- BEGIN
--     UPDATE Competitors 
--     SET overall_score = 
--         CASE level
--             WHEN 'Beginner' THEN (score1 + score2 + score3 + score4 + score5) / 5.0
--             WHEN 'Intermediate' THEN (score1 + score2 + score3 + score4 + score5 - 
--                 LEAST(score1, score2, score3, score4, score5)) / 4.0
--             WHEN 'Advanced' THEN (score1 * 0.1 + score2 * 0.15 + score3 * 0.2 + 
--                 score4 * 0.25 + score5 * 0.3)
--         END;
-- END$$
-- DELIMITER ;

-- CALL UpdateOverallScores();

SELECT 'Database setup completed successfully!' AS Message;

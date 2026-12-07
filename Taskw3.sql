/*Task 1*/


create database student_db;

use student_db;

CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    department VARCHAR(50),
    age INT,
    marks DECIMAL(5,2)
);

INSERT INTO students
(student_name, email, department, age, marks)
VALUES
('Madhan', 'madhan@gmail.com', 'CSE', 21, 85.50),
('Arun', 'arun@gmail.com', 'ECE', 22, 78.50),
('Ravi', 'ravi@gmail.com', 'IT', 20, 90.00),
('Kumar', 'kumar@gmail.com', 'CSE', 21, 88.50),
('Priya', 'priya@gmail.com', 'EEE', 22, 76.00),
('Divya', 'divya@gmail.com', 'IT', 20, 92.50),
('Suresh', 'suresh@gmail.com', 'ECE', 23, 81.00),
('Kiran', 'kiran@gmail.com', 'CSE', 21, 87.00),
('Anu', 'anu@gmail.com', 'MECH', 22, 79.50),
('Vijay', 'vijay@gmail.com', 'IT', 20, 95.00);

SELECT * FROM students;

/*Task 2*/

CREATE DATABASE companys_db;

USE companys_db;

CREATE TABLE employees (
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    employee_name VARCHAR(100),
    designation VARCHAR(50),
    department VARCHAR(50),
    salary DECIMAL(10,2),
    joining_date DATE
);

INSERT INTO employees
(employee_name, designation, department, salary, joining_date)
VALUES
('Arun', 'Manager', 'HR', 50000, '2023-01-10'),
('Ravi', 'Developer', 'IT', 35000, '2022-05-15'),
('Priya', 'Tester', 'IT', 30000, '2023-03-20'),
('Kumar', 'Accountant', 'Finance', 40000, '2021-07-12'),
('Divya', 'Developer', 'IT', 38000, '2022-09-18'),
('Suresh', 'HR Executive', 'HR', 32000, '2023-06-25'),
('Kiran', 'Designer', 'Design', 33000, '2022-11-05'),
('Anu', 'Analyst', 'Finance', 42000, '2021-04-10'),
('Vijay', 'Team Lead', 'IT', 60000, '2020-08-15'),
('Manoj', 'Assistant', 'Admin', 25000, '2024-02-01');

SELECT * FROM employees;

/*Task 3*/

CREATE DATABASE inventory_db;

USE inventory_db;

CREATE TABLE products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10,2),
    quantity INT,
    supplier VARCHAR(100)
);

INSERT INTO products
(product_name, category, price, quantity, supplier)
VALUES
('Laptop', 'Electronics', 55000, 10, 'HP Company'),
('Mobile', 'Electronics', 20000, 20, 'Samsung'),
('Keyboard', 'Accessories', 800, 30, 'Dell'),
('Mouse', 'Accessories', 500, 40, 'Logitech'),
('Monitor', 'Electronics', 12000, 15, 'LG'),
('Printer', 'Electronics', 15000, 8, 'Canon'),
('Chair', 'Furniture', 3000, 12, 'Nilkamal'),
('Table', 'Furniture', 5000, 10, 'Godrej'),
('Headphones', 'Accessories', 1500, 25, 'Boat'),
('Tablet', 'Electronics', 25000, 18, 'Lenovo');

select * from products;

SELECT product_name, price FROM products;

/*Task 4*/

CREATE DATABASE hospital_db;

USE hospital_db;

CREATE TABLE patients (
    patient_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_name VARCHAR(100),
    age INT,
    gender VARCHAR(20),
    disease VARCHAR(100),
    doctor_name VARCHAR(100),
    admission_date DATE
);

ALTER TABLE patients
ADD gender VARCHAR(20);

ALTER TABLE patients
ADD admission_date DATE;

INSERT INTO patients
(patient_name, age, gender, disease, doctor_name, admission_date)
VALUES
('Arun', 25, 'Male', 'Fever', 'Dr. Kumar', '2024-01-10'),
('Priya', 30, 'Female', 'Diabetes', 'Dr. Ravi', '2024-02-15'),
('Ravi', 45, 'Male', 'Heart Problem', 'Dr. Suresh', '2024-03-20'),
('Divya', 28, 'Female', 'Headache', 'Dr. Anu', '2024-04-12'),
('Kiran', 35, 'Male', 'Asthma', 'Dr. Kumar', '2024-05-18'),
('Anu', 22, 'Female', 'Fever', 'Dr. Priya', '2024-06-25'),
('Vijay', 50, 'Male', 'Blood Pressure', 'Dr. Ravi', '2024-07-05'),
('Manoj', 40, 'Male', 'Kidney Stone', 'Dr. Suresh', '2024-08-14'),
('Sneha', 32, 'Female', 'Migraine', 'Dr. Anu', '2024-09-22'),
('Kavya', 27, 'Female', 'Anemia', 'Dr. Priya', '2024-10-10');

SELECT * FROM patients;

SELECT patient_name, disease FROM patients;


/*Task 5*/

CREATE DATABASE library_db;

USE library_db;

CREATE TABLE books (
    book_id INT PRIMARY KEY AUTO_INCREMENT,
    book_name VARCHAR(150),
    author VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10,2),
    available_copies INT
);

ALTER TABLE books
ADD price DecIMAL(10,2);

INSERT INTO books
(book_name, author, category, price, available_copies)
VALUES
('Java Programming', 'James Gosling', 'Programming', 550, 10),
('Python Basics', 'Guido van Rossum', 'Programming', 450, 15),
('C Programming', 'Dennis Ritchie', 'Programming', 400, 12),
('Database Systems', 'Raghu Ramakrishnan', 'Database', 650, 8),
('Web Development', 'Jon Duckett', 'Web Design', 750, 10),
('Computer Networks', 'Andrew Tanenbaum', 'Networking', 600, 7),
('Operating Systems', 'Galvin', 'Computer Science', 800, 5),
('HTML and CSS', 'Jon Duckett', 'Web Design', 500, 14),
('SQL Complete Guide', 'John Smith', 'Database', 550, 9),
('Data Structures', 'Mark Allen', 'Programming', 700, 11);

select*from books;

SELECT * FROM books
WHERE category = 'Programming';


/*Task 6*/


SELECT * FROM students
WHERE marks > 80;

SELECT * FROM students
WHERE age BETWEEN 18 AND 22;

SELECT * FROM students
WHERE department = 'CSE';

SELECT * FROM students
WHERE marks BETWEEN 60 AND 90;


SELECT * FROM students
WHERE student_name LIKE 'A%';


/*Task 7*/

SELECT * FROM employees
WHERE salary > 40000;

SELECT * FROM employees
WHERE department = 'IT';

SELECT * FROM employees
WHERE salary BETWEEN 30000 AND 60000;


SELECT * FROM employees
WHERE department IN ('HR', 'Finance');

SELECT * FROM employees
WHERE joining_date > '2024-01-01';


/*Task 8*/

SELECT * FROM products
WHERE price > 1000;

SELECT * FROM products
WHERE quantity < 10;

SELECT * FROM products
WHERE category IN ('Electronics', 'Furniture');

SELECT * FROM products
WHERE product_name LIKE '%Phone%';

SELECT * FROM products
WHERE price BETWEEN 500 AND 5000;

/*Task9*/

USE hospital_db;

SELECT * FROM patients
WHERE age > 50;

SELECT * FROM patients
WHERE gender = 'Female';

SELECT * FROM patients
WHERE disease = 'Diabetes';

SELECT * FROM patients
WHERE admission_date
BETWEEN '2024-01-01' AND '2024-06-30';


SELECT * FROM patients
WHERE doctor_name LIKE 'Dr. S%';

/*Task10*/

USE library_db;

SELECT * FROM books
WHERE price < 500;

SELECT * FROM books
WHERE available_copies > 5;

SELECT * FROM books
WHERE category IN ('Science', 'Programming');


SELECT * FROM books
WHERE author = 'Jon Duckett';

SELECT * FROM books
WHERE book_name LIKE '%Java%';

/*Task11*/

USE company_db;

SELECT * FROM employees
ORDER BY salary ASC;

SELECT * FROM employees
ORDER BY salary DESC;

SELECT * FROM employees
ORDER BY salary DESC
LIMIT 5;

SELECT * FROM employees
ORDER BY employee_name ASC;

SELECT * FROM employees
ORDER BY joining_date DESC;


/*Task12*/

USE inventory_db;

UPDATE products
SET price = price * 1.10;

UPDATE products
SET quantity = 25
WHERE product_name = 'Laptop';

DELETE FROM products
WHERE quantity = 0;

SELECT * FROM products
ORDER BY price ASC;


/*Task13*/

USE student_db;

UPDATE students
SET marks = 95
WHERE student_id = 1;


UPDATE students
SET department = 'CSE'
WHERE student_id = 2;

DELETE FROM students
WHERE student_id = 10;DELETE FROM students
WHERE student_id = 10;

UPDATE students
SET marks = marks + 5;

SELECT * FROM students
ORDER BY marks DESC;


/*Task14*/

USE hospital_db;


UPDATE patients
SET doctor_name = 'Dr. Suresh'
WHERE patient_id = 1;

UPDATE patients
SET disease = 'Diabetes'
WHERE patient_id = 2;

DELETE FROM patients
WHERE patient_id = 5;

UPDATE patients
SET admission_date = '2024-12-15'
WHERE patient_id = 3;

SELECT * FROM patients
ORDER BY admission_date ASC;

/*Task15*/

USE library_db;

UPDATE books
SET price = price * 1.05;

UPDATE books
SET available_copies = available_copies + 10
WHERE book_name = 'Java Programming';


UPDATE books
SET category = 'Computer Science'
WHERE book_id = 1;

DELETE FROM books
WHERE book_id = 10;

SELECT * FROM books
ORDER BY price DESC
LIMIT 3;

/*Task16*/

USE students_db;

SELECT COUNT(*) AS total_students
FROM students;

SELECT AVG(marks) AS average_marks
FROM students;

SELECT MAX(marks) AS highest_marks
FROM students;

SELECT MIN(marks) AS lowest_marks
FROM students;

SELECT SUM(marks) AS total_marks
FROM students;

SELECT department, COUNT(*) AS total_students
FROM students
GROUP BY department;

SELECT department, AVG(marks) AS average_marks
FROM students
GROUP BY department;


/*Task17*/

USE company_db;

SELECT SUM(salary) AS total_salary
FROM employees;

SELECT AVG(salary) AS average_salary
FROM employees;

SELECT MAX(salary) AS highest_salary
FROM employees;

SELECT MIN(salary) AS lowest_salary
FROM employees;

SELECT department, COUNT(*) AS total_employees
FROM employees
GROUP BY department;

SELECT department, AVG(salary) AS average_salary
FROM employees
GROUP BY department;

SELECT department, AVG(salary) AS average_salary
FROM employees
GROUP BY department
HAVING AVG(salary) > 40000;

/*Task18*/

USE inventory_db;

SELECT COUNT(*) AS total_products
FROM products;

SELECT SUM(quantity) AS total_stock
FROM products;

SELECT MAX(price) AS highest_price
FROM products;

SELECT MIN(price) AS lowest_price
FROM products;

SELECT AVG(price) AS average_price
FROM products;

SELECT category, SUM(quantity) AS total_quantity
FROM products
GROUP BY category;

SELECT category, COUNT(*) AS total_products
FROM products
GROUP BY category
HAVING COUNT(*) > 3;

/*Task19*/

USE hospital_db;

SELECT COUNT(*) AS total_patients
FROM patients;

SELECT AVG(age) AS average_age
FROM patients;

SELECT MAX(age) AS oldest_age
FROM patients;

SELECT MIN(age) AS youngest_age
FROM patients;

SELECT disease, COUNT(*) AS total_patients
FROM patients
GROUP BY disease;

SELECT doctor_name, COUNT(*) AS total_patients
FROM patients
GROUP BY doctor_name;

SELECT doctor_name, COUNT(*) AS total_patients
FROM patients
GROUP BY doctor_name
HAVING COUNT(*) > 2;

/*Task20*/

USE library_db;

SELECT COUNT(*) AS total_books
FROM books;

SELECT AVG(price) AS average_price
FROM books;

SELECT MAX(price) AS highest_price
FROM books;

SELECT MIN(price) AS lowest_price
FROM books;

SELECT SUM(available_copies) AS total_copies
FROM books;

SELECT category, COUNT(*) AS total_books
FROM books
GROUP BY category;

SELECT category, COUNT(*) AS total_books
FROM books
GROUP BY category
HAVING COUNT(*) > 2;

/*Task21*/

CREATE DATABASE college_db;

USE college_db;

CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100)
);

CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    department_id INT,
    FOREIGN KEY (department_id)
    REFERENCES departments(department_id)
);

INSERT INTO departments VALUES
(1, 'CSE'),
(2, 'ECE'),
(3, 'EEE'),
(4, 'MECH'),
(5, 'CIVIL');

INSERT INTO students VALUES
(101, 'Madhan', 1),
(102, 'Arun', 2),
(103, 'Priya', 1),
(104, 'Ravi', 3),
(105, 'Kumar', 2),
(106, 'Divya', NULL);

SELECT s.student_name, d.department_name
FROM students s
INNER JOIN departments d
ON s.department_id = d.department_id;

SELECT d.department_id, d.department_name,
       s.student_name
FROM departments d
LEFT JOIN students s
ON d.department_id = s.department_id;


SELECT s.student_name, d.department_name
FROM students s
INNER JOIN departments d
ON s.department_id = d.department_id
WHERE d.department_name = 'CSE';

SELECT d.department_name,
       COUNT(s.student_id) AS total_students
FROM departments d
LEFT JOIN students s
ON d.department_id = s.department_id
GROUP BY d.department_id, d.department_name;

SELECT * FROM students
WHERE department_id IS NULL;

/*Task22*/

CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100),
    location VARCHAR(100)
);

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    salary DECIMAL(10,2),
    department_id INT,
    FOREIGN KEY (department_id)
    REFERENCES departments(department_id)
);


INSERT INTO departments VALUES
(1, 'IT', 'Bengaluru'),
(2, 'HR', 'Chennai'),
(3, 'Finance', 'Hyderabad'),
(4, 'Marketing', 'Bengaluru'),
(5, 'Sales', 'Mumbai');

INSERT INTO employees VALUES
(101, 'Madhan', 50000, 1),
(102, 'Arun', 35000, 2),
(103, 'Priya', 45000, 1),
(104, 'Ravi', 40000, 3),
(105, 'Kumar', 55000, 4);

SELECT e.employee_name, d.department_name
FROM employees e
INNER JOIN departments d
ON e.department_id = d.department_id;


SELECT e.employee_name, d.location
FROM employees e
INNER JOIN departments d
ON e.department_id = d.department_id
WHERE d.location = 'Bengaluru';

SELECT d.department_name, e.employee_name
FROM departments d
LEFT JOIN employees e
ON d.department_id = e.department_id;

SELECT d.department_name,
       AVG(e.salary) AS average_salary
FROM departments d
LEFT JOIN employees e
ON d.department_id = e.department_id
GROUP BY d.department_id, d.department_name;

SELECT d.department_name
FROM departments d
LEFT JOIN employees e
ON d.department_id = e.department_id
WHERE e.employee_id IS NULL;

/*Task23*/

CREATE DATABASE customer_db;

USE customer_db;

CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    city VARCHAR(50)
);

CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_id INT,
    order_date DATE,
    total_amount DECIMAL(10,2),
    FOREIGN KEY (customer_id)
    REFERENCES customers(customer_id)
);

INSERT INTO customers VALUES
(1, 'Madhan', 'Chennai'),
(2, 'Arun', 'Bengaluru'),
(3, 'Priya', 'Hyderabad'),
(4, 'Ravi', 'Mumbai'),
(5, 'Divya', 'Chennai');

INSERT INTO orders VALUES
(101, 1, '2026-01-10', 6000),
(102, 2, '2026-01-12', 3000),
(103, 1, '2026-01-15', 4500),
(104, 3, '2026-01-18', 8000),
(105, 4, '2026-01-20', 2500);

SELECT c.customer_name, o.order_id,
       o.order_date, o.total_amount
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id;

SELECT DISTINCT c.*
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id;

SELECT c.*
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;

SELECT c.customer_name,
       COALESCE(SUM(o.total_amount), 0) AS total_amount
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name;

SELECT DISTINCT c.customer_name, o.total_amount
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.total_amount > 5000;

/*Task24*/


CREATE DATABASE shopping_db;

USE shopping_db;

CREATE TABLE categories (
    category_id INT PRIMARY KEY,
    category_name VARCHAR(100)
);

CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    price DECIMAL(10,2),
    category_id INT,
    FOREIGN KEY (category_id)
    REFERENCES categories(category_id)
);

INSERT INTO categories VALUES
(1, 'Electronics'),
(2, 'Furniture'),
(3, 'Clothing'),
(4, 'Books'),
(5, 'Sports');

INSERT INTO products VALUES
(101, 'Laptop', 55000, 1),
(102, 'Mobile', 20000, 1),
(103, 'Keyboard', 1000, 1),
(104, 'Chair', 3000, 2),
(105, 'Table', 5000, 2),
(106, 'Shirt', 800, 3),
(107, 'Jeans', 1500, 3),
(108, 'Java Book', 600, 4),
(109, 'SQL Book', 500, 4);

SELECT p.product_name, c.category_name
FROM products p
INNER JOIN categories c
ON p.category_id = c.category_id;

SELECT p.product_name, p.price
FROM products p
INNER JOIN categories c
ON p.category_id = c.category_id
WHERE c.category_name = 'Electronics';

SELECT c.category_name,
       COUNT(p.product_id) AS total_products
FROM categories c
LEFT JOIN products p
ON c.category_id = p.category_id
GROUP BY c.category_id, c.category_name;

SELECT c.category_name
FROM categories c
LEFT JOIN products p
ON c.category_id = p.category_id
WHERE p.product_id IS NULL;

SELECT c.category_name,
       p.product_name,
       p.price
FROM products p
INNER JOIN categories c
ON p.category_id = c.category_id
WHERE p.price = (
    SELECT MAX(p2.price)
    FROM products p2
    WHERE p2.category_id = p.category_id
);

/*Task25*/



CREATE DATABASE hospital_db;
USE hospital_db;

CREATE TABLE doctors (
    doctor_id INT PRIMARY KEY,
    doctor_name VARCHAR(100),
    specialization VARCHAR(100)
);

CREATE TABLE appointments (
    appointment_id INT PRIMARY KEY,
    doctor_id INT,
    patient_name VARCHAR(100),
    appointment_date DATE,
    consultation_fee DECIMAL(10,2),
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id)
);



INSERT INTO doctors VALUES
(1, 'Dr. Suresh', 'Cardiology'),
(2, 'Dr. Priya', 'Neurology'),
(3, 'Dr. Kumar', 'Orthopedics'),
(4, 'Dr. Anitha', 'Dermatology'),
(5, 'Dr. Ravi', 'General Medicine');

INSERT INTO appointments VALUES
(101, 1, 'Madhan', '2026-01-10', 1000),
(102, 2, 'Arun', '2026-01-11', 1500),
(103, 1, 'Priya', '2026-01-12', 1000),
(104, 3, 'Ravi', '2026-01-13', 800),
(105, 2, 'Divya', '2026-01-14', 1500),
(106, 1, 'Kumar', '2026-01-15', 1000);





SELECT d.doctor_name, a.*
FROM doctors d
INNER JOIN appointments a
ON d.doctor_id = a.doctor_id;



SELECT *
FROM appointments
WHERE doctor_id = 1;



SELECT d.doctor_name, COUNT(a.appointment_id) AS total_appointments
FROM doctors d
LEFT JOIN appointments a
ON d.doctor_id = a.doctor_id
GROUP BY d.doctor_id, d.doctor_name;



SELECT d.doctor_name,
       COALESCE(SUM(a.consultation_fee), 0) AS total_fees
FROM doctors d
LEFT JOIN appointments a
ON d.doctor_id = a.doctor_id
GROUP BY d.doctor_id, d.doctor_name;


SELECT d.*
FROM doctors d
LEFT JOIN appointments a
ON d.doctor_id = a.doctor_id
WHERE a.appointment_id IS NULL;


/*Task26*/


USE employee_db;



SELECT *
FROM employees
WHERE salary > (SELECT AVG(salary) FROM employees);



SELECT *
FROM employees
WHERE salary = (SELECT MAX(salary) FROM employees);



SELECT *
FROM employees
WHERE salary = (
    SELECT DISTINCT salary
    FROM employees
    ORDER BY salary DESC
    LIMIT 1 OFFSET 1
);



SELECT *
FROM employees
WHERE salary = (
    SELECT salary
    FROM employees
    WHERE employee_id = 101
);



SELECT *
FROM employees e
WHERE salary > (
    SELECT AVG(e2.salary)
    FROM employees e2
    WHERE e2.department_id = e.department_id
);


/*Task27*/


USE college_db;



ALTER TABLE students
ADD marks DECIMAL(5,2);


UPDATE students SET marks = 95 WHERE student_id = 101;
UPDATE students SET marks = 85 WHERE student_id = 102;
UPDATE students SET marks = 90 WHERE student_id = 103;
UPDATE students SET marks = 75 WHERE student_id = 104;
UPDATE students SET marks = 80 WHERE student_id = 105;
UPDATE students SET marks = 88 WHERE student_id = 106;


SELECT *
FROM students
WHERE marks = (SELECT MAX(marks) FROM students);

SELECT *
FROM students
WHERE marks > (SELECT AVG(marks) FROM students);



SELECT DISTINCT marks
FROM students
ORDER BY marks DESC
LIMIT 1 OFFSET 1;



SELECT *
FROM students s
WHERE marks = (
    SELECT MAX(s2.marks)
    FROM students s2
    WHERE s2.department_id = s.department_id
);



SELECT d.department_name, AVG(s.marks) AS average_marks
FROM departments d
JOIN students s
ON d.department_id = s.department_id
GROUP BY d.department_id, d.department_name
HAVING AVG(s.marks) > (
    SELECT AVG(marks)
    FROM students
);


/*Task28*/


USE customer_db;



SELECT c.customer_name,
       SUM(o.total_amount) AS total_purchase
FROM customers c
JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
HAVING SUM(o.total_amount) > 10000;


SELECT c.customer_name, o.total_amount
FROM customers c
JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.total_amount = (
    SELECT MAX(total_amount)
    FROM orders
);



SELECT c.customer_name,
       COUNT(o.order_id) AS total_orders
FROM customers c
JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
HAVING COUNT(o.order_id) > 3;



SELECT c.customer_name,
       SUM(o.total_amount) AS total_purchase
FROM customers c
JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
HAVING SUM(o.total_amount) > (
    SELECT AVG(customer_total)
    FROM (
        SELECT SUM(total_amount) AS customer_total
        FROM orders
        GROUP BY customer_id
    ) AS purchase_data
);

SELECT c.*
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;


/*Task29*/


CREATE DATABASE company_constraints_db;
USE company_constraints_db;


CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100)
);


CREATE TABLE employee_details (
    employee_id INT PRIMARY KEY,
    email VARCHAR(100) UNIQUE,
    employee_name VARCHAR(100) NOT NULL,
    age INT CHECK (age >= 18),
    salary DECIMAL(10,2) DEFAULT 15000,
    department_id INT,
    FOREIGN KEY (department_id)
        REFERENCES departments(department_id)
);


INSERT INTO departments VALUES
(1, 'IT'),
(2, 'HR'),
(3, 'Finance'),
(4, 'Marketing');


INSERT INTO employee_details VALUES
(101, 'madhan@gmail.com', 'Madhan', 22, 30000, 1),
(102, 'arun@gmail.com', 'Arun', 25, 35000, 2),
(103, 'priya@gmail.com', 'Priya', 24, 40000, 1),
(104, 'ravi@gmail.com', 'Ravi', 28, 45000, 3);


SELECT * FROM employee_details;


INSERT INTO employee_details VALUES
(105, 'madhan@gmail.com', 'Kumar', 23, 25000, 2);

INSERT INTO employee_details VALUES
(106, 'divya@gmail.com', NULL, 22, 25000, 1);


INSERT INTO employee_details VALUES
(107, 'kiran@gmail.com', 'Kiran', 16, 20000, 3);


INSERT INTO employee_details
(employee_id, email, employee_name, age, department_id)
VALUES
(108, 'suresh@gmail.com', 'Suresh', 26, 1);


SELECT * FROM employee_details
WHERE employee_id = 108;


DELETE FROM departments
WHERE department_id = 1;

-- Task30


CREATE DATABASE training_institute_db;
USE training_institute_db;


CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15),
    department_id INT,
    admission_date DATE
);


CREATE TABLE courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100),
    course_fee DECIMAL(10,2),
    duration_months INT
);


CREATE TABLE trainers (
    trainer_id INT PRIMARY KEY,
    trainer_name VARCHAR(100),
    specialization VARCHAR(100),
    salary DECIMAL(10,2)
);


CREATE TABLE enrollments (
    enrollment_id INT PRIMARY KEY,
    student_id INT,
    course_id INT,
    trainer_id INT,
    enrollment_date DATE,
    amount_paid DECIMAL(10,2),
    status VARCHAR(30),

    FOREIGN KEY (student_id)
        REFERENCES students(student_id),

    FOREIGN KEY (course_id)
        REFERENCES courses(course_id),

    FOREIGN KEY (trainer_id)
        REFERENCES trainers(trainer_id)
);


INSERT INTO students VALUES
(1, 'Madhan', 'madhan@gmail.com', '9876543210', 1, '2026-01-01'),
(2, 'Arun', 'arun@gmail.com', '9876543211', 1, '2026-01-02'),
(3, 'Priya', 'priya@gmail.com', '9876543212', 2, '2026-01-03'),
(4, 'Ravi', 'ravi@gmail.com', '9876543213', 2, '2026-01-04'),
(5, 'Divya', 'divya@gmail.com', '9876543214', 1, '2026-01-05'),
(6, 'Kumar', 'kumar@gmail.com', '9876543215', 3, '2026-01-06'),
(7, 'Anitha', 'anitha@gmail.com', '9876543216', 2, '2026-01-07'),
(8, 'Suresh', 'suresh@gmail.com', '9876543217', 1, '2026-01-08'),
(9, 'Kiran', 'kiran@gmail.com', '9876543218', 3, '2026-01-09'),
(10, 'Meena', 'meena@gmail.com', '9876543219', 1, '2026-01-10');


INSERT INTO courses VALUES
(101, 'Java Full Stack', 30000, 6),
(102, 'Python Full Stack', 25000, 5),
(103, 'Web Development', 20000, 4),
(104, 'Data Science', 35000, 8),
(105, 'SQL Database', 15000, 3);


INSERT INTO trainers VALUES
(201, 'Rajesh', 'Java Full Stack', 50000),
(202, 'Sneha', 'Python Full Stack', 45000),
(203, 'Karthik', 'Web Development', 40000);


INSERT INTO enrollments VALUES
(1, 1, 101, 201, '2026-01-11', 30000, 'Completed'),
(2, 2, 101, 201, '2026-01-12', 20000, 'Pending'),
(3, 3, 102, 202, '2026-01-13', 25000, 'Completed'),
(4, 4, 103, 203, '2026-01-14', 10000, 'Pending'),
(5, 5, 101, 201, '2026-01-15', 15000, 'Pending'),
(6, 6, 104, 202, '2026-01-16', 35000, 'Completed'),
(7, 7, 102, 202, '2026-01-17', 15000, 'Pending'),
(8, 8, 101, 201, '2026-01-18', 30000, 'Completed'),
(9, 9, 105, 203, '2026-01-19', 5000, 'Pending'),
(10, 10, 103, 203, '2026-01-20', 20000, 'Completed'),
(11, 1, 102, 202, '2026-01-21', 25000, 'Completed'),
(12, 2, 103, 203, '2026-01-22', 10000, 'Pending'),
(13, 3, 101, 201, '2026-01-23', 30000, 'Completed'),
(14, 4, 105, 203, '2026-01-24', 15000, 'Completed'),
(15, 5, 104, 202, '2026-01-25', 20000, 'Pending');


SELECT * FROM students;
SELECT * FROM courses;
SELECT * FROM trainers;
SELECT * FROM enrollments;

SELECT s.student_name, c.course_name
FROM students s
JOIN enrollments e ON s.student_id = e.student_id
JOIN courses c ON e.course_id = c.course_id
WHERE c.course_name = 'Java Full Stack';

SELECT s.student_name, c.course_name, t.trainer_name
FROM enrollments e
JOIN students s ON e.student_id = s.student_id
JOIN courses c ON e.course_id = c.course_id
JOIN trainers t ON e.trainer_id = t.trainer_id;

SELECT SUM(amount_paid) AS total_fees_collected
FROM enrollments;

SELECT s.student_name, c.course_name,
       c.course_fee - e.amount_paid AS pending_fee
FROM students s
JOIN enrollments e ON s.student_id = e.student_id
JOIN courses c ON e.course_id = c.course_id
WHERE e.amount_paid < c.course_fee;

SELECT c.course_name,
       COUNT(DISTINCT e.student_id) AS total_students
FROM courses c
LEFT JOIN enrollments e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name; 

SELECT t.trainer_name,
       COUNT(DISTINCT e.student_id) AS total_students
FROM trainers t
JOIN enrollments e ON t.trainer_id = e.trainer_id
GROUP BY t.trainer_id, t.trainer_name
HAVING COUNT(DISTINCT e.student_id) = (
    SELECT MAX(student_count)
    FROM (
        SELECT COUNT(DISTINCT student_id) AS student_count
        FROM enrollments
        GROUP BY trainer_id
    ) AS trainer_data
);

SELECT c.course_name,
       COUNT(DISTINCT e.student_id) AS total_students
FROM courses c
JOIN enrollments e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(DISTINCT e.student_id) > 3;

SELECT s.*
FROM students s
LEFT JOIN enrollments e ON s.student_id = e.student_id
WHERE e.enrollment_id IS NULL;

SELECT s.student_name,
       SUM(GREATEST(c.course_fee - e.amount_paid, 0)) AS total_pending_fee
FROM students s
JOIN enrollments e ON s.student_id = e.student_id
JOIN courses c ON e.course_id = c.course_id
GROUP BY s.student_id, s.student_name;

SELECT c.course_name,
       SUM(e.amount_paid) AS total_revenue
FROM courses c
JOIN enrollments e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING SUM(e.amount_paid) = (
    SELECT MAX(course_revenue)
    FROM (
        SELECT SUM(amount_paid) AS course_revenue
        FROM enrollments
        GROUP BY course_id
    ) AS revenue_data
);
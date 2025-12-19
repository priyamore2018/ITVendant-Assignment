--1. Create a database named 'school_db'.
create database school_db;

--2. Create a table 'students' with columns: student_id, first_name, last_name, email, phone, course, dob, gender.
create table students (
student_id int Primary key,
first_name varchar(50),
last_name varchar(50),
email varchar(50) UNIQUE,
phone varchar(20),
course varchar(50) NOT NULL,
dob date,
gender varchar(10)
)

--3. Insert 5 sample student records.
insert into students values(101,'Priyanka','More','priyanka@gmail.com',8978675678,'QA','12-09-1998','Female');
insert into students values(102,'Kajal','Chopada','Kajal@gmail.com',988664421,'Commerce','12-09-1988','Female');
insert into students values(103,'Minal','Mahajan','Minal@gmail.com',9877543245,'Arts','12-09-1980','Female');
insert into students values(104,'Shejal','Shinde','Shejal@gmail.com',89786758900,'Science','12-09-2008','Female');
insert into students values(105,'Manish','Majrekar','Manish@gmail.com',8978670000,'Science','12-09-2001','Male');

--4. display, update, and delete student records.
select * from students;
update students1 set course='Software Testing' where student_id=101;
delete from students where student_id=101;

--5. Retrieve all students enrolled in a specific course (e.g., Science).
select * from students where course='Science';

--6. Count the number of students in each course.
select course, count(student_id)  from students group by course;

--7. Display students older than 18 years.
select * from students where dob <= current_date -Interval '18 years';
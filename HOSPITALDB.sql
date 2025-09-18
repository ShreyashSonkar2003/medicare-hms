CREATE DATABASE HOSPITALDB;
USE HOSPITALDB;

CREATE TABLE patient(
id int auto_increment primary key,
name varchar(50) not null,
age int not null,
gender varchar(50));

CREATE TABLE doctor(
id int auto_increment primary key,
name varchar(50) not null,
specialization varchar(50) not null );

CREATE TABLE appointment(
id int auto_increment primary key,
patientId int not null,
doctorId int not null,
appointment_date DATE not null,
FOREIGN KEY (patientId) REFERENCES patient(id),
FOREIGN KEY (doctorId) REFERENCES doctor(id));

INSERT INTO doctor (name, specialization)
VALUES 
    ("Rohit Das", "Cardiology"),
    ("Sandeep Kadam", "Neurology");

select * from patient;
select * from doctor;
select * from appointment;
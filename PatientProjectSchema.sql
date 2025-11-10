
SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='TRADITIONAL';
DROP SCHEMA IF EXISTS sakila;
CREATE SCHEMA sakila;
USE sakila;
--
-- Table structure for table `patient`
--
#10 columns x 100 rows 
#notnull must have a value 
CREATE TABLE patient (

patient_id INT UNSIGNED NOT NULL AUTO_INCREMENT,
first_name VARCHAR(50) NOT NULL,
last_name VARCHAR(50) NOT NULL,
dob DATE NOT NULL,
sex ENUM('M', 'F') NOT NULL,
marital_status ENUM( 'D', 'M', 'S', 'W') NOT NULL,
phone_number VARCHAR(10) NOT NULL,
adr VARCHAR(100) NOT NULL,     
state ENUM(
        'AL', 'AK', 'AZ', 'AR', 'CA', 'CO', 'CT', 'DE', 'FL', 'GA',
        'HI', 'ID', 'IL', 'IN', 'IA', 'KS', 'KY', 'LA', 'ME', 'MD',
        'MA', 'MI', 'MN', 'MS', 'MO', 'MT', 'NE', 'NV', 'NH', 'NJ',
        'NM', 'NY', 'NC', 'ND', 'OH', 'OK', 'OR', 'PA', 'RI', 'SC',
        'SD', 'TN', 'TX', 'UT', 'VT', 'VA', 'WA', 'WV', 'WI', 'WY'
    ) NOT NULL,
SSN VARCHAR(9), 
CONSTRAINT chk_ssn_length CHECK (LENGTH(SSN) = 9),


PRIMARY KEY (patient_id)
)ENGINE=InnoDB DEFAULT CHARSET=utf8;


--
-- Table structure for table `patient_history`
--

CREATE TABLE patient_history (
    patientHistory_id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    patient_firstname VARCHAR(100) NOT NULL,
    patient_lastname VARCHAR(100) NOT NULL,
    visit_date DATE NOT NULL,
    diagnosis VARCHAR(100) NOT NULL,
    PRIMARY KEY (patientHistory_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Table structure for table `plasticSurgery_procedures`
--

CREATE TABLE plasticSurgery_procedures(
procedure_id INT AUTO_INCREMENT PRIMARY KEY,
procedure_name VARCHAR (255),
procedure_date DATE,
doctor_name VARCHAR (255),
doctor_id INT,
procedure_cost DECIMAL(10, 2),
Duration TIME,
Follow_Up_Date DATE,
procedure_notes TEXT
);




CREATE DATABASE db_degree_management;
USE db_degree_management;

CREATE TABLE degrees (
	degree_id INT AUTO_INCREMENT PRIMARY KEY,
    degree_name VARCHAR (150) NOT NULL,
    emp_id VARCHAR(15) NOT NULL,
    degree_date DATETIME NOT NULL,
    school_name VARCHAR(100) NOT NULL,
    degree_year INT NOT NULL,
    degree_classification VARCHAR(20) NOT NULL
);

DELIMITER $$
CREATE PROCEDURE getAllDegrees ()
BEGIN 
	SELECT * FROM degrees;
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE addDegree (IN p_degree_name VARCHAR(150), 
IN p_emp_id VARCHAR(15), IN p_degree_date DATETIME, IN p_school_name VARCHAR(100),
IN p_degree_year INT, IN p_degree_classification VARCHAR(20)) 
BEGIN 
	INSERT INTO degrees (degree_name,emp_id,degree_date,school_name,degree_year,degree_classification)
    VALUES (p_degree_name,p_emp_id,p_degree_date,p_school_name,p_degree_year,p_degree_classification);
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE getDegreeByEmpId(IN id VARCHAR(15))
BEGIN 
	SELECT * FROM degrees WHERE emp_id LIKE id;
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE getDegreeById(IN id INT)
BEGIN 
	SELECT * FROM degrees WHERE degree_id = id;
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE updateDegree(IN p_degree_id INT,IN p_degree_name VARCHAR(150), 
IN p_emp_id VARCHAR(15), IN p_degree_date DATETIME, IN p_school_name VARCHAR(100),
IN p_degree_year INT, IN p_degree_classification VARCHAR(20))
BEGIN 
	UPDATE degrees SET 
    degree_name = p_degree_name,
    emp_id = p_emp_id,
    degree_date = p_degree_date,
    school_name = p_school_name,
    degree_year = p_degree_year,
    degree_classification = p_degree_classification
    WHERE degree_id = p_degree_id;
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE deleteDegree(IN id INT)
BEGIN 
	DELETE FROM degrees WHERE degree_id = id;
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE findByDegreeName (IN name VARCHAR(100))
BEGIN 
	SELECT * FROM degrees WHERE degree_name LIKE Concat('%',name,'%');
END $$
DELIMITER ;

SELECT * FROM degrees;
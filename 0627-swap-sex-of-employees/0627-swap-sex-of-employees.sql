# Write your MySQL query statement below
-- SET sex='f' WHERE sex='m' 
-- SET sec='m' WHERE sex='f'
-- SELECT * FROM Salary ;
UPDATE Salary
SET sex = CASE sex WHEN 'm' THEN 'f'  ELSE 'm'
END;

SELECT  e.unique_id AS unique_id , name
FROM employees s
LEFT JOIN EmployeeUNI e
ON e.id = s.id;
SELECT 
    s1.student_id, 
    s1.student_name, 
    s2.subject_name, 
    COUNT(s3.subject_name) AS attended_exams
FROM Students s1
CROSS JOIN Subjects s2
LEFT JOIN Examinations s3 
    ON s1.student_id = s3.student_id 
    AND s2.subject_name = s3.subject_name
GROUP BY 
    s1.student_id, 
    s1.student_name, 
    s2.subject_name
ORDER BY 
    s1.student_id, 
    s2.subject_name;

# Write your MySQL query statement below

select em.employee_id, em.name, count(e.reports_to) as reports_count, round(avg(e.age)) as average_age 
from Employees e
join employees em on
e.reports_to=em.employee_id
GROUP BY em.employee_id, em.name
ORDER BY em.employee_id;
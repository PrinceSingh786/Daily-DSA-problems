# Write your MySQL query statement below
select e.name as Employee from employee as e join employee m on e.managerID = m.id 
where e.salary > m.salary;
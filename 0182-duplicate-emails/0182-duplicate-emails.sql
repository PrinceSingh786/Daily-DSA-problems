# Write your MySQL query statement below
select email as Email from Person 
group by email having count(*)>1 ;
-- where email is not null;
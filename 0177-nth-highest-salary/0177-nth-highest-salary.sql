CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
  RETURN (
      # Write your MySQL query statement below.
        select (
            select distinct salary from (
                select salary,dense_rank() over (order by salary desc) as rnk from employee
            ) as salaries where rnk  = N
        ) as nthSalary 
  );
END
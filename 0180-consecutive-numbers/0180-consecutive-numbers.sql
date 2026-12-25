# Write your MySQL query statement below
Select DISTINCT num as ConsecutiveNums from (
    select num,
     Lag(num,1,-1) over (ORDER BY id) as prev1,
     Lag(num,2,-1) over (ORDER BY id) as prev2
     from Logs
) as T where num=prev1 AND num=prev2;

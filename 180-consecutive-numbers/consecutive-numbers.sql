# Write your MySQL query statement below
select Distinct num as ConsecutiveNums from (
    select num,
    Lead(num,1) over (order by id)as n1,
    Lead(num,2) over (order by id)as n2
    from Logs)t
    where num=n1 and num=n2




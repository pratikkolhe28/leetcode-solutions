# Write your MySQL query statement below

select 
    d.name as Department, 
    e1.name as Employee, 
    e1.salary as Salary
from Employee e1
inner join Department d 
    on e1.departmentId = d.id
where (
    select COUNT(DISTINCT e2.salary)
    from Employee e2
    where e2.departmentId = e1.departmentId
      AND e2.salary > e1.salary
) < 3;

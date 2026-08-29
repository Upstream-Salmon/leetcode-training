--
-- @lc app=leetcode id=181 lang=mysql
--
-- [181] Employees Earning More Than Their Managers
--

-- @lc code=start
# Write your MySQL query statement below
SELECT 
    emp.name AS Employee
FROM
    Employee AS emp
JOIN
    Employee AS managers 
    ON emp.managerId = managers.id
WHERE
    emp.salary > managers.salary
-- @lc code=end


--
-- @lc app=leetcode id=176 lang=mysql
--
-- [176] Second Highest Salary
--

-- @lc code=start
# Write your MySQL query statement below
WITH EmployeeWithRnk AS (
    SELECT
        salary,
        DENSE_RANK() OVER (ORDER BY salary DESC) AS rnk
    FROM
        Employee
)
SELECT DISTINCT
    MAX(salary) AS SecondHighestSalary
FROM
    EmployeeWithRnk
WHERE
    rnk = 2
-- @lc code=end


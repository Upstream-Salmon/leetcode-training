--
-- @lc app=leetcode id=184 lang=mysql
--
-- [184] Department Highest Salary
--

-- @lc code=start
# Write your MySQL query statement below
WITH SalaryRank AS (
    SELECT
        e.name AS Employee,
        salary AS Salary,
        RANK() OVER (PARTITION BY departmentId ORDER BY salary DESC) AS rnk,
        d.name AS Department
    FROM
        Employee AS e
    JOIN
        Department AS d
        ON d.id = e.departmentId
)
SELECT
    Department,
    Employee,
    Salary
FROM
    SalaryRank
WHERE
    rnk = 1;
-- @lc code=end


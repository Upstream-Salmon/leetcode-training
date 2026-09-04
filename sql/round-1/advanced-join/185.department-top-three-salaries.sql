--
-- @lc app=leetcode id=185 lang=mysql
--
-- [185] Department Top Three Salaries
--

-- @lc code=start
# Write your MySQL query statement below
WITH SALARIES_WITH_RANK AS (
    SELECT
        id,
        name,
        salary,
        departmentId,
        DENSE_RANK() OVER (PARTITION BY departmentId ORDER BY salary DESC) AS salary_rank
    FROM
        Employee
)
SELECT
    d.name AS Department,
    s.name AS Employee,
    s.salary AS Salary
FROM
    SALARIES_WITH_RANK AS s
JOIN
    Department AS d
    ON s.departmentId = d.id
WHERE
    s.salary_rank <= 3;
-- @lc code=end


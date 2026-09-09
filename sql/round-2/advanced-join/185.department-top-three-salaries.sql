--
-- @lc app=leetcode id=185 lang=mysql
--
-- [185] Department Top Three Salaries
--

-- @lc code=start
# Write your MySQL query statement below
WITH EmpWithRnk AS (
    SELECT
        departmentId,
        name AS Employee,
        salary AS Salary,
        DENSE_RANK() OVER (
            PARTITION BY departmentId 
            ORDER BY  salary DESC
        ) AS rnk
    FROM
        Employee
)
SELECT
    d.name AS Department,
    Employee,
    Salary
FROM
    EmpWithRnk AS e
JOIN
    Department AS d
    ON d.id = e.departmentId
WHERE
    rnk <= 3;
-- @lc code=end


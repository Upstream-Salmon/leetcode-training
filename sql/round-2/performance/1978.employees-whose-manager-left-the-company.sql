--
-- @lc app=leetcode id=1978 lang=mysql
--
-- [1978] Employees Whose Manager Left the Company
--

-- @lc code=start
# Write your MySQL query statement below
SELECT
    emp.employee_id
FROM
    Employees AS emp
LEFT JOIN
    Employees AS manager
    ON emp.manager_id = manager.employee_id
WHERE
    emp.manager_id IS NOT NULL
    AND manager.employee_id IS NULL
    AND emp.salary < 30000
ORDER BY
    employee_id;
-- @lc code=end


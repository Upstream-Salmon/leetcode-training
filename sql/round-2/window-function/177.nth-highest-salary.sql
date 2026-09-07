--
-- @lc app=leetcode id=177 lang=mysql
--
-- [177] Nth Highest Salary
--

-- @lc code=start
CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
  RETURN (
      # Write your MySQL query statement below.
      WITH EmployeeWithRnk AS (
        SELECT
          salary,
          DENSE_RANK() OVER (ORDER BY salary DESC) AS salary_rnk
        FROM
          Employee
      )
      SELECT
        MAX(salary)
      FROM
        EmployeeWithRnk
      WHERE
        salary_rnk = N
  );
END
-- @lc code=end


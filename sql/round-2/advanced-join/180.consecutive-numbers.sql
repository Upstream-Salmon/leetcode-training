--
-- @lc app=leetcode id=180 lang=mysql
--
-- [180] Consecutive Numbers
--

-- @lc code=start
# Write your MySQL query statement below
WITH NumberLogs AS (
    SELECT
        num,
        LAG(num, 1) OVER (ORDER BY id) AS prev1,
        LAG(num, 2) OVER (ORDER BY id) AS prev2
    FROM
        Logs
)
SELECT DISTINCT
    num AS ConsecutiveNums
FROM
    NumberLogs
WHERE
    num = prev1
    AND num = prev2;
-- @lc code=end


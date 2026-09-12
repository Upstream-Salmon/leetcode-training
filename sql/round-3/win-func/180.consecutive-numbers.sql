--
-- @lc app=leetcode id=180 lang=mysql
--
-- [180] Consecutive Numbers
--

-- @lc code=start
# Write your MySQL query statement below
WITH NumWithPrev AS (
    SELECT
        num,
        LAG(num, 1) OVER (ORDER BY id) AS prev_1,
        LAG(num, 2) OVER (ORDER BY id) AS prev_2
    FROM
        Logs
)
SELECT DISTINCT
    num AS ConsecutiveNums
FROM
    NumWithPrev
WHERE
    num = prev_1
    AND num = prev_2
-- @lc code=end


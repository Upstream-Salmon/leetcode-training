--
-- @lc app=leetcode id=180 lang=mysql
--
-- [180] Consecutive Numbers
--

-- @lc code=start
# Write your MySQL query statement below
WITH CONSECUTIVE_COUNT AS (
    SELECT
        num,
        LAG(num, 1) OVER (ORDER BY id) AS PREV_1,
        LAG(num, 2) OVER (ORDER BY id) AS PREV_2
    FROM
        Logs
)
SELECT DISTINCT
    num AS ConsecutiveNums
FROM
    CONSECUTIVE_COUNT
WHERE
    num = PREV_1
    AND num = PREV_2;
-- @lc code=end


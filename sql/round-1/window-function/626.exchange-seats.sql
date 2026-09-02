--
-- @lc app=leetcode id=626 lang=mysql
--
-- [626] Exchange Seats
--

-- @lc code=start
# Write your MySQL query statement below
SELECT
    CASE
        WHEN id % 2 = 1 AND id = MAX(id) OVER () THEN id
        WHEN id % 2 = 1 THEN id + 1
        ELSE id - 1
    END AS id,
    student
FROM
    Seat
ORDER BY
    id;
-- @lc code=end


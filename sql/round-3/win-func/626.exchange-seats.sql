--
-- @lc app=leetcode id=626 lang=mysql
--
-- [626] Exchange Seats
--

-- @lc code=start
# Write your MySQL query statement below
SELECT
    CASE 
        WHEN id % 2 = 0 THEN id - 1
        WHEN id = (SELECT MAX(id) FROM Seat) THEN id
        ELSE id + 1 
    END AS id,
    student
FROM
    Seat
ORDER BY
    id;
-- @lc code=end


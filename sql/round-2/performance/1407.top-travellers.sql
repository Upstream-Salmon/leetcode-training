--
-- @lc app=leetcode id=1407 lang=mysql
--
-- [1407] Top Travellers
--

-- @lc code=start
# Write your MySQL query statement below
SELECT
    name,
    COALESCE(SUM(distance), 0) AS travelled_distance
FROM
    Users AS u
LEFT JOIN
    Rides AS r
    ON u.id = r.user_id
GROUP BY
    u.id, name
ORDER BY
    travelled_distance DESC,
    name ASC;
-- @lc code=end


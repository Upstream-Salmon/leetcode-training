--
-- @lc app=leetcode id=550 lang=mysql
--
-- [550] Game Play Analysis IV
--

-- @lc code=start
# Write your MySQL query statement below
WITH FirstLogin AS (
    SELECT
        player_id,
        MIN(event_date) AS first_date
    FROM
        Activity
    GROUP BY
        player_id
)
SELECT
    ROUND(
        COUNT(a.player_id) / COUNT(f.player_id),
        2
    ) AS fraction
FROM
    FirstLogin AS f
LEFT JOIN
    Activity AS a
    ON f.player_id = a.player_id
    AND a.event_date = DATE_ADD(f.first_date, INTERVAL 1 DAY);
-- @lc code=end


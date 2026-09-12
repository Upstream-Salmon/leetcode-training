--
-- @lc app=leetcode id=550 lang=mysql
--
-- [550] Game Play Analysis IV
--

-- @lc code=start
# Write your MySQL query statement below
WITH InitPlay AS (
    SELECT
        player_id,
        MIN(event_date) AS init_play
    FROM
        Activity
    GROUP BY
        player_id
)
SELECT
    ROUND(COUNT(a.player_id) / COUNT(i.player_id), 2) AS fraction
FROM
    InitPlay AS i
LEFT JOIN
    Activity AS a
    ON i.player_id = a.player_id
    AND a.event_date = DATE_ADD(i.init_play, INTERVAL 1 DAY)
-- @lc code=end


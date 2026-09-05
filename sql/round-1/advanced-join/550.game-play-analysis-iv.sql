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
        device_id,
        event_date,
        games_played,
        MIN(event_date) OVER (PARTITION BY player_id) AS init_date
    FROM
        Activity
)
SELECT
    ROUND(
        COUNT(DISTINCT CASE
                WHEN event_date = DATE_ADD(init_date, INTERVAL 1 DAY) THEN player_id
            END)/
        COUNT(DISTINCT player_id),
    2) AS fraction
FROM
    InitPlay;
-- @lc code=end


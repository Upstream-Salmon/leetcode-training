--
-- @lc app=leetcode id=262 lang=mysql
--
-- [262] Trips and Users
--

-- @lc code=start
# Write your MySQL query statement below
With Filtered AS (
    SELECT
        request_at AS Day,
        SUM(CASE
                WHEN status = 'completed' THEN 0
                ELSE 1
            END) AS completed_cnt,
        COUNT(*) AS total_cnt
    FROM
        Trips AS t
    JOIN
        Users AS c
        ON c.users_id = t.client_id
        AND c.banned = 'NO'
    JOIN
        Users AS d
        ON d.users_id = t.driver_id
        AND d.banned = 'NO'
    WHERE
        request_at >= '2013-10-01'
        AND request_at <= '2013-10-03'
    GROUP BY
        request_at
)
SELECT
    Day,
    ROUND(completed_cnt/total_cnt, 2) AS `Cancellation Rate`
FROM
    Filtered;
-- @lc code=end


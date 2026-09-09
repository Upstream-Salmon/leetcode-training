--
-- @lc app=leetcode id=262 lang=mysql
--
-- [262] Trips and Users
--

-- @lc code=start
# Write your MySQL query statement below
WITH Filter AS (
    SELECT
        request_at,
        SUM(CASE
                WHEN status = 'cancelled_by_driver' THEN 1
                WHEN status = 'cancelled_by_client' THEN 1
                ELSE 0
            END) AS cancel_count,
        COUNT(*) AS total_count
    FROM
        Trips AS t
    JOIN
        Users AS  c
        ON t.client_id = c.users_id
        AND c.banned = 'No'
    JOIN
        Users AS d
        ON t.driver_id = d.users_id
        AND d.banned = 'No'
    WHERE
        request_at >= '2013-10-01'
        AND request_at <= '2013-10-03'
    GROUP BY
        request_at
)
SELECT
    request_at AS Day,
    ROUND((cancel_count/NULLIF(total_count, 0)), 2) AS 'Cancellation Rate'
FROM
    Filter;
-- @lc code=end


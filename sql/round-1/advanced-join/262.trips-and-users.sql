--
-- @lc app=leetcode id=262 lang=mysql
--
-- [262] Trips and Users
--

-- @lc code=start
# Write your MySQL query statement below
WITH UnbannedTrips AS (
    SELECT
        t.request_at,
        t.status
    FROM
        Trips AS t
    JOIN
        Users AS client
        ON client.users_id = t.client_id
        AND client.banned != 'Yes'
    JOIN
        Users AS driver
        ON driver.users_id = t.driver_id
        AND driver.banned != 'Yes'
    WHERE
        t.request_at BETWEEN '2013-10-01' AND '2013-10-03'
)
SELECT
    request_at AS Day,
    ROUND (SUM(
        CASE
            WHEN status != 'completed' THEN 1 
            ELSE 0 
        END
    ) / COUNT(*), 2) AS 'Cancellation Rate'
FROM
    UnbannedTrips
GROUP BY
    request_at;
-- @lc code=end


--
-- @lc app=leetcode id=1321 lang=mysql
--
-- [1321] Restaurant Growth
--

-- @lc code=start
# Write your MySQL query statement below
WITH AmountPerDay AS (
    SELECT
        visited_on,
        SUM(amount) AS amount_per_day
    FROM
        Customer
    GROUP BY
        visited_on
),
AmountWithRowNum AS (
    SELECT
        visited_on,
        SUM(amount_per_day) OVER (
            ORDER BY visited_on
            RANGE BETWEEN INTERVAL 6 DAY PRECEDING AND CURRENT ROW
        ) AS amount
    FROM
        AmountPerDay
)
SELECT
    visited_on,
    amount,
    ROUND(amount / 7, 2) AS average_amount
FROM
    AmountWithRowNum
WHERE
    visited_on >= (
        SELECT
            DATE_ADD(MIN(visited_on), INTERVAL 6 DAY)
        FROM
            AmountWithRowNum
    )
ORDER BY
    visited_on;
-- @lc code=end


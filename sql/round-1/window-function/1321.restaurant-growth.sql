--
-- @lc app=leetcode id=1321 lang=mysql
--
-- [1321] Restaurant Growth
--

-- @lc code=start
# Write your MySQL query statement below
WITH DailyAmount AS (
    SELECT
        visited_on,
        SUM(amount) AS daily_total
    FROM
        Customer
    GROUP BY
        visited_on
),
MovingAverage AS (
    SELECT
        visited_on,
        SUM(daily_total) OVER (
            ORDER BY visited_on
            ROWS BETWEEN 6 PRECEDING AND CURRENT ROW
        ) AS amount,
        ROUND(AVG(daily_total) OVER (
            ORDER BY visited_on
            ROWS BETWEEN 6 PRECEDING AND CURRENT ROW
        ), 2) AS average_amount,
        ROW_NUMBER() OVER (ORDER BY visited_on) AS rn
    FROM
        DailyAmount
)
SELECT
    visited_on,
    amount,
    average_amount
FROM
    MovingAverage
WHERE
    rn >= 7
ORDER BY
    visited_on;
-- @lc code=end


--
-- @lc app=leetcode id=1158 lang=mysql
--
-- [1158] Market Analysis I
--

-- @lc code=start
# Write your MySQL query statement below
WITH ORDER_IN_2019 AS (
    SELECT
        buyer_id,
        order_id
    FROM
        Orders
    WHERE
        order_date >= '2019-01-01'
        AND order_date <'2020-01-01'
)
SELECT
    u.user_id AS buyer_id,
    u.join_date,
    COUNT(o.order_id) AS orders_in_2019
FROM
    Users AS u
LEFT JOIN
    ORDER_IN_2019 AS o
    ON u.user_id = o.buyer_id
GROUP BY
    u.user_id,
    u.join_date;


-- @lc code=end


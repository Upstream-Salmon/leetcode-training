--
-- @lc app=leetcode id=1158 lang=mysql
--
-- [1158] Market Analysis I
--

-- @lc code=start
# Write your MySQL query statement below
SELECT
    user_id AS buyer_id,
    join_date,
    COUNT(o.order_id) AS orders_in_2019
FROM
    Users AS u
LEFT JOIN
    Orders AS o
    ON u.user_id = o.buyer_id
    AND o.order_date >= '2019-01-01'
    AND o.order_date < '2020-01-01'
GROUP BY
    user_id,
    join_date
-- @lc code=end


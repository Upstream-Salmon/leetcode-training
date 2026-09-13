--
-- @lc app=leetcode id=607 lang=mysql
--
-- [607] Sales Person
--

-- @lc code=start
# Write your MySQL query statement below
SELECT
    name
FROM
    SalesPerson AS s
WHERE
    NOT EXISTS (
        SELECT 1
        FROM Orders AS o
        JOIN Company AS c
            ON c.com_id = o.com_id
        WHERE
            s.sales_id = o.sales_id
            AND c.name = 'RED'
    )
-- @lc code=end


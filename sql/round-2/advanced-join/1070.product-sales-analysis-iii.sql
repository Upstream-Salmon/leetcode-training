--
-- @lc app=leetcode id=1070 lang=mysql
--
-- [1070] Product Sales Analysis III
--

-- @lc code=start
# Write your MySQL query statement below
WITH SalesWithFirstYear AS (
    SELECT
        product_id,
        year,
        MIN(year) OVER (PARTITION BY product_id) AS first_year,
        quantity,
        price
    FROM
        Sales
)
SELECT
    product_id,
    first_year,
    quantity,
    price
FROM
    SalesWithFirstYear
WHERE
    first_year = year;

-- @lc code=end


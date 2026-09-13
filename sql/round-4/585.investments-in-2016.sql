--
-- @lc app=leetcode id=585 lang=mysql
--
-- [585] Investments in 2016
--

-- @lc code=start
# Write your MySQL query statement below
WITH Cnt AS (
    SELECT
        tiv_2016,
        COUNT(*) OVER (PARTITION BY tiv_2015) AS 2015_cnt,
        COUNT(*) OVER (PARTITION BY lat, lon) AS loc_cnt
    FROM
        Insurance
)
SELECT
    ROUND(SUM(tiv_2016), 2) AS tiv_2016
FROM
    Cnt
WHERE
    2015_cnt > 1
    AND loc_cnt = 1;
-- @lc code=end


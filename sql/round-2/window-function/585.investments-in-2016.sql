--
-- @lc app=leetcode id=585 lang=mysql
--
-- [585] Investments in 2016
--

-- @lc code=start
# Write your MySQL query statement below
WITH InsuranceStats AS (
    SELECT
        tiv_2016,
        COUNT(pid) OVER (PARTITION BY tiv_2015) AS tiv_cnt,
        COUNT(pid) OVER (PARTITION BY lat, lon) AS loc_cnt
    FROM
        Insurance
)
SELECT
    ROUND(SUM(tiv_2016), 2) AS tiv_2016
FROM
    InsuranceStats
WHERE
    tiv_cnt >= 2
    AND loc_cnt = 1;
-- @lc code=end


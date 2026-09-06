--
-- @lc app=leetcode id=1204 lang=mysql
--
-- [1204] Last Person to Fit in the Bus
--

-- @lc code=start
# Write your MySQL query statement below
WITH CumulativeWeight AS (
    SELECT
        person_name,
        weight,
        turn,
        SUM(weight) OVER (ORDER BY turn) AS total_weight
    FROM
        Queue
)
SELECT
    person_name
FROM
    CumulativeWeight
WHERE
    total_weight <= 1000
ORDER BY
    total_weight DESC
LIMIT 1;
-- @lc code=end


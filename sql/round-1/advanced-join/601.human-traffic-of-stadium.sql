--
-- @lc app=leetcode id=601 lang=mysql
--
-- [601] Human Traffic of Stadium
--

-- @lc code=start
# Write your MySQL query statement below
WITH FilteredStadium AS (
    SELECT
        id,
        visit_date,
        people,
        id - ROW_NUMBER() OVER (ORDER BY id) AS grp
    FROM
        Stadium
    WHERE
        people >= 100
),
IslandCounts AS (
    SELECT
        id,
        visit_date,
        people,
        COUNT(*) OVER (PARTITION BY grp) AS consecutive_days
    FROM
        FilteredStadium
)
SELECT
    id,
    visit_date,
    people
FROM
    IslandCounts
WHERE
    consecutive_days >= 3
ORDER BY
    visit_date ASC;
-- @lc code=end


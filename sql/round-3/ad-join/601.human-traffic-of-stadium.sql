--
-- @lc app=leetcode id=601 lang=mysql
--
-- [601] Human Traffic of Stadium
--

-- @lc code=start
# Write your MySQL query statement below
WITH ConsecutiveGrp AS (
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
GrpCnt AS (
    SELECT
        id,
        visit_date,
        people,
        COUNT(*) OVER (PARTITION BY grp) AS grp_cnt
    FROM
        ConsecutiveGrp
)
SELECT
    id,
    visit_date,
    people
FROM
    GrpCnt
WHERE
    grp_cnt >= 3
ORDER BY
    visit_date;
-- @lc code=end


--
-- @lc app=leetcode id=196 lang=mysql
--
-- [196] Delete Duplicate Emails
--

-- @lc code=start
# Write your MySQL query statement below
DELETE p1
FROM
    Person AS p1
JOIN
    Person AS p2 
    ON p1.email = p2.email
WHERE
    p1.id > p2.id
-- @lc code=end


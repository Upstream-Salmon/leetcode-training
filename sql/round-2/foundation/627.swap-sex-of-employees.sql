--
-- @lc app=leetcode id=627 lang=mysql
--
-- [627] Swap Sex of Employees
--

-- @lc code=start
# Write your MySQL query statement below
UPDATE
    Salary
SET sex = (
    CASE sex
        WHEN 'f' THEN 'm'
        ELSE 'f'
    END
)
-- @lc code=end


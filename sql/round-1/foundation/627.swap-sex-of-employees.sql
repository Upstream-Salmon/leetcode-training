--
-- @lc app=leetcode id=627 lang=mysql
--
-- [627] Swap Sex of Employees
--

-- @lc code=start
# Write your MySQL query statement below
UPDATE
    Salary
SET
    sex = CASE sex
        WHEN 'm' THEN 'f'
        WHEN 'f' THEN 'm'
        ELSE sex
    END;
-- @lc code=end

/*
 * @lc app=leetcode id=355 lang=java
 *
 * [355] Design Twitter
 */

// @lc code=start

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;

class Twitter {
    private static int timeStamp = 0;

    private class Tweet {
        int id;
        int time;
        Tweet next;

        public Tweet(int id, int time) {
            this.id = id;
            this.time = time;
            this.next = null;
        }
    }

    private class User {
        int id;
        Set<Integer> followd;
        Tweet tweetHead;

        public User(int id) {
            this.id = id;
            followd = new HashSet<>();
            followd.add(id);
            tweetHead = null;
        }

        public void follow(int id) {
            followd.add(id);
        }

        public void unfollow(int id) {
            followd.remove(id);
        }

        public void post(int id, int time) {
            Tweet t = new Tweet(id, time);
            t.next = tweetHead;
            tweetHead = t;
        }
    }

    private Map<Integer, User> userMap;

    public Twitter() {
        userMap = new HashMap<>();
    }

    private void createUserIfNotExist(int userId) {
        if (!userMap.containsKey(userId)) {
            userMap.put(userId, new User(userId));
        }
    }

    public void postTweet(int userId, int tweetId) {
        createUserIfNotExist(userId);
        userMap.get(userId).post(tweetId, timeStamp++);
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<>();
        if (!userMap.containsKey(userId))
            return res;
        PriorityQueue<Tweet> pq = new PriorityQueue<>((a, b) -> Integer.compare(b.time, a.time));
        Set<Integer> users = userMap.get(userId).followd;
        for (int uId : users) {
            Tweet t = userMap.get(uId).tweetHead;
            if (t != null) {
                pq.add(t);
            }
        }

        int count = 0;
        while (!pq.isEmpty() && count < 10) {
            Tweet curr = pq.poll();
            res.add(curr.id);
            count++;
            if (curr.next != null) {
                pq.add(curr.next);
            }
        }

        return res;

    }

    public void follow(int followerId, int followeeId) {
        createUserIfNotExist(followerId);
        createUserIfNotExist(followeeId);
        userMap.get(followerId).follow(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (followeeId == followerId)
            return;
        createUserIfNotExist(followerId);
        createUserIfNotExist(followeeId);
        userMap.get(followerId).unfollow(followeeId);
    }
}

/**
 * Your Twitter object will be instantiated and called as such: Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId); List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId); obj.unfollow(followerId,followeeId);
 */
// @lc code=end


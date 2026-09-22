/*
 * @lc app=leetcode id=355 lang=java
 *
 * [355] Design Twitter
 */

// @lc code=start

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

class Twitter {
    private int timestampGrobal;
    private Map<Integer, User> userMap;

    private static class Tweet {
        public int timestamp;
        private int tweetId;
        public Tweet nexTweet;

        public Tweet(int tweetId, int timestamp) {
            this.tweetId = tweetId;
            this.timestamp = timestamp;
        }
    }

    private static class User {
        private int userId;
        public Tweet tweetHead;
        public Set<Integer> followerSet;

        public User(int userId) {
            this.userId = userId;
            this.followerSet = new HashSet<>();
            this.followerSet.add(userId);
        }
    }

    public Twitter() {
        this.timestampGrobal = 0;
        this.userMap = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        User user = getUser(userId);
        timestampGrobal++;
        Tweet newTweet = new Tweet(tweetId, timestampGrobal);
        newTweet.nexTweet = user.tweetHead;
        user.tweetHead = newTweet;
    }

    public List<Integer> getNewsFeed(int userId) {
        User user = getUser(userId);
        PriorityQueue<Tweet> pq =
                new PriorityQueue<>((a, b) -> Integer.compare(b.timestamp, a.timestamp));
        for (int id : user.followerSet) {
            User folowee = userMap.get(id);
            if (folowee != null && folowee.tweetHead != null)
                pq.offer(folowee.tweetHead);
        }
        int count = 0;
        List<Integer> res = new ArrayList<>();
        while (!pq.isEmpty() && count < 10) {
            Tweet tweet = pq.poll();
            res.add(tweet.tweetId);
            if (tweet.nexTweet != null) {
                pq.offer(tweet.nexTweet);
            }
            count++;
        }
        return res;
    }

    public void follow(int followerId, int followeeId) {
        User user = getUser(followerId);
        user.followerSet.add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        User user = getUser(followerId);
        if (user.followerSet.contains(followeeId)) {
            user.followerSet.remove(followeeId);
        }
    }

    private User getUser(int userId) {
        if (!userMap.containsKey(userId)) {
            User newUser = new User(userId);
            userMap.put(userId, newUser);
            return newUser;
        }
        return userMap.get(userId);
    }
}

/**
 * Your Twitter object will be instantiated and called as such: Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId); List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId); obj.unfollow(followerId,followeeId);
 */
// @lc code=end


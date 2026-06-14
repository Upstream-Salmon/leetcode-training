/*
 * @lc app=leetcode id=355 lang=java
 *
 * [355] Design Twitter
 */

// @lc code=start

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

class Twitter {
    private int globalTime;
    private Map<Integer, User> userMap;

    private class User {
        int userId;
        Set<Integer> followSet;
        Tweet latestTweet;

        public User(int userId) {
            this.userId = userId;
            this.followSet = new HashSet<>();
            followSet.add(userId);
        }
    }

    private class Tweet {
        int tweetId;
        int timestamp;
        Tweet next;

        public Tweet(int tweetId) {
            this.tweetId = tweetId;
            this.timestamp = globalTime;
        }
    }

    public Twitter() {
        this.globalTime = 0;
        this.userMap = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        User user = getOrCreateUser(userId);
        Tweet tweet = new Tweet(tweetId);
        tweet.next = user.latestTweet;
        user.latestTweet = tweet;
        globalTime++;
    }

    public List<Integer> getNewsFeed(int userId) {
        getOrCreateUser(userId);
        List<Integer> result = new ArrayList<>();
        PriorityQueue<Tweet> pq =
                new PriorityQueue<>((a, b) -> Integer.compare(b.timestamp, a.timestamp));
        for (int followeeId : userMap.get(userId).followSet) {
            User followee = getOrCreateUser(followeeId);
            if (followee.latestTweet != null)
                pq.offer(followee.latestTweet);
        }
        int count = 0;
        while (!pq.isEmpty() && count < 10) {
            Tweet curr = pq.poll();
            result.add(curr.tweetId);
            if (curr.next != null)
                pq.offer(curr.next);
            count++;
        }
        return result;
    }

    public void follow(int followerId, int followeeId) {
        User follower = getOrCreateUser(followerId);
        follower.followSet.add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        User follower = getOrCreateUser(followerId);
        follower.followSet.remove(followeeId);
    }

    private User getOrCreateUser(int userId) {
        if (!userMap.containsKey(userId)) {
            userMap.put(userId, new User(userId));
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


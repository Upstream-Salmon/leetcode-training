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
import java.util.PriorityQueue;

class Twitter {
    private Map<Integer, User> userMap;
    private int timestamp;

    private class User {
        int userId;
        Set<Integer> followerSet;
        Tweet head;

        public User(int userId) {
            this.userId = userId;
            this.followerSet = new HashSet<>();
            this.followerSet.add(userId);
        }
    }

    private class Tweet {
        int tweetId;
        int tweetedTime;
        Tweet next;

        public Tweet(int tweetId) {
            this.tweetId = tweetId;
            this.tweetedTime = timestamp;
        }
    }

    public Twitter() {
        this.userMap = new HashMap<>();
        this.timestamp = 0;
    }

    public void postTweet(int userId, int tweetId) {
        User postUser = getOrCreate(userId);
        Tweet tweet = new Tweet(tweetId);
        Tweet head = postUser.head;
        tweet.next = head;
        postUser.head = tweet;
        timestamp++;
    }

    public List<Integer> getNewsFeed(int userId) {
        getOrCreate(userId);
        List<Integer> result = new ArrayList<>();
        User followUser = getOrCreate(userId);
        PriorityQueue<Tweet> pq =
                new PriorityQueue<>((a, b) -> Integer.compare(b.tweetedTime, a.tweetedTime));
        for (int followeeId : followUser.followerSet) {
            Tweet followeeHead = userMap.get(followeeId).head;
            if (followeeHead != null)
                pq.offer(followeeHead);
        }
        while (!pq.isEmpty() && result.size() < 10) {
            Tweet curr = pq.poll();
            result.add(curr.tweetId);
            if (curr.next != null)
                pq.offer(curr.next);
        }
        return result;
    }

    public void follow(int followerId, int followeeId) {
        User followUser = getOrCreate(followerId);
        getOrCreate(followeeId);
        followUser.followerSet.add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (followeeId == followerId)
            return;
        User followUser = getOrCreate(followerId);
        getOrCreate(followeeId);
        followUser.followerSet.remove(followeeId);
    }

    private User getOrCreate(int userId) {
        return userMap.computeIfAbsent(userId, k -> new User(userId));
    }
}

/**
 * Your Twitter object will be instantiated and called as such: Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId); List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId); obj.unfollow(followerId,followeeId);
 */
// @lc code=end


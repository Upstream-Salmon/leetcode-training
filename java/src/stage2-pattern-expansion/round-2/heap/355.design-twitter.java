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
    private int time;
    private Map<Integer, User> userMap;

    private class User {
        int userId;
        Set<Integer> followSet;
        List<Tweet> tweetList;

        public User(int userId) {
            this.userId = userId;
            this.followSet = new HashSet<>();
            followSet.add(userId);
            this.tweetList = new ArrayList<>();
        }
    }

    private class Tweet {
        int tweetId;
        int userId;
        int timestamp;

        public Tweet(int tweetId, int userId) {
            this.tweetId = tweetId;
            this.userId = userId;
            this.timestamp = time;
        }
    }

    private class FeedNode {
        Tweet tweet;
        User user;
        int index;

        public FeedNode(Tweet tweet, User user, int index) {
            this.tweet = tweet;
            this.user = user;
            this.index = index;
        }
    }

    public Twitter() {
        this.userMap = new HashMap<>();
        this.time = 0;
    }

    public void postTweet(int userId, int tweetId) {
        Tweet tweet = new Tweet(tweetId, userId);
        User tweetUser = getOrCreate(userId);
        tweetUser.tweetList.add(tweet);
        time++;
    }

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<FeedNode> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(b.tweet.timestamp, a.tweet.timestamp));
        User currUser = getOrCreate(userId);
        for (int followeeId : currUser.followSet) {
            User followee = getOrCreate(followeeId); // 名前を綺麗に統一
            if (!followee.tweetList.isEmpty()) { // idではなく、Userオブジェクトのリストをチェック
                int lastIdx = followee.tweetList.size() - 1;
                Tweet lastTweet = followee.tweetList.get(lastIdx);
                pq.offer(new FeedNode(lastTweet, followee, lastIdx));
            }
        }

        List<Integer> result = new ArrayList<>();
        while (!pq.isEmpty() && result.size() < 10) {
            FeedNode curr = pq.poll();
            result.add(curr.tweet.tweetId);
            if (curr.index > 0) {
                int nextIdx = curr.index - 1;
                Tweet nextTweet = curr.user.tweetList.get(nextIdx);
                pq.offer(new FeedNode(nextTweet, curr.user, nextIdx));
            }
        }
        return result;
    }

    public void follow(int followerId, int followeeId) {
        User follower = getOrCreate(followerId);
        getOrCreate(followeeId);
        follower.followSet.add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        User follower = getOrCreate(followerId);
        follower.followSet.remove(followeeId);
    }

    private User getOrCreate(int userId) {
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


import java.util.*;

class Twitter {

    class Tweet {
        int tweetId;
        int time;
        Tweet next;

        Tweet(int tweetId, int time) {
            this.tweetId = tweetId;
            this.time = time;
        }
    }

    private HashMap<Integer, Tweet> tweets;
    private HashMap<Integer, HashSet<Integer>> following;
    private int timestamp;

    public Twitter() {
        tweets = new HashMap<>();
        following = new HashMap<>();
        timestamp = 0;
    }

    public void postTweet(int userId, int tweetId) {

        Tweet newTweet = new Tweet(tweetId, timestamp++);

        newTweet.next = tweets.get(userId);

        tweets.put(userId, newTweet);
    }

    public List<Integer> getNewsFeed(int userId) {

        List<Integer> result = new ArrayList<>();

        PriorityQueue<Tweet> maxHeap =
            new PriorityQueue<>(
                (a, b) -> Integer.compare(b.time, a.time)
            );

        // User ke khud ke latest tweet ko add karo
        if (tweets.containsKey(userId)) {
            maxHeap.offer(tweets.get(userId));
        }

        // Followed users ke latest tweets add karo
        if (following.containsKey(userId)) {

            for (int followeeId : following.get(userId)) {

                if (tweets.containsKey(followeeId)) {
                    maxHeap.offer(tweets.get(followeeId));
                }
            }
        }

        // Maximum 10 latest tweets nikalo
        while (!maxHeap.isEmpty() && result.size() < 10) {

            Tweet current = maxHeap.poll();

            result.add(current.tweetId);

            // Current user ka next older tweet add karo
            if (current.next != null) {
                maxHeap.offer(current.next);
            }
        }

        return result;
    }

    public void follow(int followerId, int followeeId) {

        if (followerId == followeeId) {
            return;
        }

        following
            .computeIfAbsent(
                followerId,
                key -> new HashSet<>()
            )
            .add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {

        if (following.containsKey(followerId)) {
            following.get(followerId).remove(followeeId);
        }
    }
}
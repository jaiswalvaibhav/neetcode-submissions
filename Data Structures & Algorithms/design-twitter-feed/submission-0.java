class Node{
        int timestamp;
        int index;
        int tweetId;
        int userId;

        public Node(int timestamp, int index, int tweetId, int userId){
            this.timestamp= timestamp;
            this.index= index;
            this.tweetId= tweetId;
            this.userId= userId;
        }
    }

class Twitter {

    // So, we store the relationship of users in a map of userid and set of followees + user himself

    // We store the arraylist of individual user's tweets in a map: Map<user id, Arraylist>

    // When asked to get news feed, we create a max heap and sort it based on timestamp; we push newest element from each followee's arraylist; the object that we create for this heap consists of the index of the element from the user's arraylist too, so when a particular value is popped, then the previous element in from the same list is pushed in the heap;

    int time =0;
    Map<Integer, ArrayList<Node>> userTweets;
    Map<Integer, Set<Integer>> usersRelation;
    PriorityQueue<Node> pq;
    public Twitter() {
        userTweets = new HashMap<>();
        usersRelation = new HashMap<>();
        pq = new PriorityQueue<>((a,b)->Integer.compare(b.timestamp,a.timestamp));
    }
    
    public void postTweet(int userId, int tweetId) {
        //Node(int timestamp, int index, int tweetId, int userId)
        time++;
        Node tweet = new Node(time, 0, tweetId, userId);
        userTweets.computeIfAbsent(userId, k->new ArrayList<>()).add(tweet);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        pq.clear();
        List<Integer> ans = new ArrayList<>();
        List<Node> userTweet;
        int index;
        Node temp;
        
        // User's latest tweet
        userTweet  = userTweets.get(userId);
        if (userTweet != null && !userTweet.isEmpty()){
            index = userTweet.size()-1;
            temp = userTweet.get(index);    
            pq.add(new Node(temp.timestamp, index, temp.tweetId, userId));
        }

        // Node(int timestamp, int index, int tweetId, int userId)
        // Followee's latest tweet
        Set<Integer> set = usersRelation.get(userId);
        if(set!=null){
            for(int followee: set){
                userTweet = userTweets.get(followee);
                if (userTweet != null && !userTweet.isEmpty()){
                    int lastIdx = userTweet.size() - 1;
                    Node latest = userTweet.get(lastIdx);
                    pq.add(new Node(latest.timestamp, lastIdx, latest.tweetId, followee));
                }
            }
        }
 
        while(pq.size()!=0 && ans.size()<10){
            Node popedNode = pq.poll();
            ans.add(popedNode.tweetId);
            process(popedNode.userId, popedNode.index);
        }
        return ans;
    }
    
    public void follow(int followerId, int followeeId) {
        usersRelation.computeIfAbsent(followerId, k->new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followees = usersRelation.get(followerId);
        if(followees!=null && !followees.isEmpty()){
            followees.remove(followeeId);
        }
    }

    private void process(int userId, int index){
        if(index<1)
            return;

        List<Node> userTweet = userTweets.get(userId);
        Node temp = userTweet.get(index-1);
        pq.add(new Node(temp.timestamp, index-1, temp.tweetId, userId));
    }
}

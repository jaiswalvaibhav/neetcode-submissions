class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashMap<String, List<String>> map = new HashMap<>();

        for(String s: wordList){
            for(int i=0; i<s.length(); i++){
                String pattern = s.substring(0,i)+"*"+ s.substring(i+1);
                map.computeIfAbsent(pattern, k->new ArrayList<>()).add(s);
            }
        }

        // BFS to find the no. of transformations req.
        // Add cat to q and then add its tranformed word with 1 letter difference and keep counting the level as no. of transformations done till you reach end word from that curr word

        // If you dont reach end word and the q empties, return 0

        ArrayDeque<String> q = new ArrayDeque<>();
        HashSet<String> visited = new HashSet<>();
        q.offer(beginWord);
        visited.add(beginWord);
        int count =0;

        while(!q.isEmpty()){
            int len = q.size();
            count++;
            for(int l=0;l<len; l++){
                String curr=q.poll();
                
                for(int i=0; i<curr.length(); i++){
                    String pattern = curr.substring(0,i)+"*"+ curr.substring(i+1);
                    if(map.containsKey(pattern)){
                        for(String s: map.get(pattern)){
                            if(s.equals(endWord))
                                return count+1;
                            if(!visited.contains(s)){
                                q.add(s);
                                visited.add(s);
                            }
                        }
                        map.remove(pattern);
                    }

                }
            }
        }

        return 0;
    }
}

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
     Queue<String> q = new LinkedList<>();
     q.offer(beginWord);
     int level = 1;
     HashSet<String> visited = new HashSet<>();
     visited.add(beginWord);
     while(!q.isEmpty()){
        int size = q.size();
        
        for(int i=0;i<size;i++){
            String word = q.poll();

            if(word.equals(endWord)) return level;
            
            for(int j=0;j<word.length();j++){
                char[] wordChar = word.toCharArray();
                for(char c = 'a';c <= 'z';c++){
                    wordChar[j] = c;
                    String newString = new String(wordChar);



                    //put in queue
                    if(wordList.contains(newString) && !visited.contains(newString)){
                        q.offer(newString);
                        visited.add(newString);
                    }
                }
            }
        }level++;
     }
     return 0;

    }
}

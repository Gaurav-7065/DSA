class Solution {
    class Pair{
        String word;
        int n;
        Pair(String word,int n){
            this.word=word;
            this.n=n;
        }
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String>set=new HashSet<>();
        int n=wordList.size();
        for(int i=0;i<n;i++){
            set.add(wordList.get(i));
        }
        if(!set.contains(endWord)){
            return 0;
        }

        Queue<Pair>q=new LinkedList<>();
        q.add(new Pair(beginWord,1));
        set.remove(beginWord);

        while(!q.isEmpty()){
            Pair p=q.poll();
            String word=p.word;
            int n1=p.n;
            if(word.equals(endWord)){
                return n1;
            }
            
            for(int i=0;i<word.length();i++){
                char ch1=word.charAt(i);
                
                for(char ch='a';ch<='z';ch++){
                  if(i==0){
                    word=ch+word.substring(1);
                  }
                  else{
                    word=word.substring(0,i)+ch+word.substring(i+1);
                  }
                 
                  if(set.contains(word)){
                    q.add(new Pair(word,n1+1));
                    set.remove(word);
                  }
              }
              if(i==0){
                word=ch1+word.substring(i+1);
              }
              else{
                word=word.substring(0,i)+ch1+word.substring(i+1);
              }
            }
        }
        return 0;
    }
}
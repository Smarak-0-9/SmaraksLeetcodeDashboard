class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int count[]=new int [26];
        int limit[]=new int [26];

        for(int i=0;i<chars.length();i++){
            limit[chars.charAt(i)-'a']=limits[i];

        }
        int score=0;
        for(char c:word.toCharArray()){
            int idx=c-'a';
            if(limit[idx] > count[idx]){
                score++;
                count[idx]++;
            }
        }
        return score;
    }
}
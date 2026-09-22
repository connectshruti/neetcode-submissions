class Solution {
    public int characterReplacement(String s, int k) {
        int answer=0;
        int[]freqArray=new int[26];
        int right=0;
        int left=0;
        int maxFreq=0;
        for(;right<s.length();right++){
            freqArray[s.charAt(right)-'A']++;
            maxFreq=Math.max(maxFreq,freqArray[s.charAt(right)-'A']);
            while(((right-left)+1)-maxFreq>k){
                freqArray[s.charAt(left)-'A']--;
                left++;
            }
            answer=Math.max(answer,(right-left)+1);
        }

        return answer;
    }
}

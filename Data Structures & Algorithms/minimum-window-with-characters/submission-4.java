class Solution {
    public String minWindow(String s, String t) {
        if(t.length()>s.length()){
            return "";
        }
        int startIndex=0;
        int minLength=Integer.MAX_VALUE;
        HashMap<Character,Integer>map=new HashMap<>();
        for(Character ch:t.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int right=0;
        int left=0;
        int formed=0;
        int required=t.length();
        for(;right<s.length();right++){
                Character chr=s.charAt(right);
                if(map.containsKey(chr)){
                    if(map.get(chr)>0){
                        formed++;
                    }
                    map.put(chr,map.get(chr)-1);
                
            }
            while(formed==required){
                int currentLength=right-left+1;
                if(minLength>currentLength){
                    minLength=currentLength;
                    startIndex=left;
                }
                Character chl=s.charAt(left);
                if(map.containsKey(chl)){
                    if(map.get(chl)==0){
                        formed--;
                    }
                    map.put(chl,map.get(chl)+1);
                }
                left++;
            }
        }
        if(minLength==Integer.MAX_VALUE){
            return "";
        }
        String str=s.substring(startIndex,startIndex+minLength);
        return str;
    }
}

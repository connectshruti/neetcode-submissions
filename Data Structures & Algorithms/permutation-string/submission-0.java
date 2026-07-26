class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()){
            return false;
        }
        int[] s1fa=new int[26];
        makeFA(s1fa,s1);
        int[] s2fa=new int[26];
        makeFA(s2fa,s2.substring(0,s1.length()));
        if(Arrays.equals(s1fa,s2fa)){
            return true;
        }
        for (int i=1;i<=s2.length()-s1.length();i++){
            updateFA(s2.charAt(i-1),s2.charAt(i+s1.length()-1),s2fa);
            if (Arrays.equals(s1fa, s2fa)){
                return true;
            }
        }

        return false;
    }
    private void makeFA(int[]fa,String str){
        for(char ch : str.toCharArray()){
            fa[ch-'a']++;
        }
    } 
    private void updateFA(char oldch, char newch,int []fa){
        fa[oldch-'a']--;
        fa[newch-'a']++;
    }
}
